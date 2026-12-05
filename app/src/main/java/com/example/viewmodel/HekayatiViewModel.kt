package com.example.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.StoryGeneratorService
import com.example.audio.SoundEffectsController
import com.example.data.AgeGroup
import com.example.data.AppDatabase
import com.example.data.BadgeItem
import com.example.data.ChildProfile
import com.example.data.HekayatiRepository
import com.example.data.MakerHeroOption
import com.example.data.MakerMoralOption
import com.example.data.MakerSettingOption
import com.example.data.PreloadedStories
import com.example.data.Story
import com.example.data.StoryCategory
import com.example.data.StoryStateEntity
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val TAG = "HekayatiViewModel"

enum class BottomTab {
    HOME, LIBRARY, MAKER, PROGRESS
}

sealed interface StoryMakerGenState {
    data object Idle : StoryMakerGenState
    data object Loading : StoryMakerGenState
    data class Success(
        val story: Story,
        val isSavedToLibrary: Boolean = false,
        val generatedOffline: Boolean = false
    ) : StoryMakerGenState
    data class Error(val message: String) : StoryMakerGenState
}

data class LibraryFilterState(
    val searchQuery: String = "",
    val selectedAgeGroup: AgeGroup? = null,
    val selectedCategory: StoryCategory? = null,
    val bookmarksOnly: Boolean = false,
    val interactiveOnly: Boolean = false
)

data class StoryMakerUiState(
    val step: Int = 1,
    val selectedHero: MakerHeroOption = PreloadedStories.makerHeroes.first(),
    val selectedSetting: MakerSettingOption = PreloadedStories.makerSettings.first(),
    val selectedMoral: MakerMoralOption = PreloadedStories.makerMorals.first(),
    val childNameInput: String = "",
    val generationState: StoryMakerGenState = StoryMakerGenState.Idle
)

class HekayatiViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = HekayatiRepository(AppDatabase.getInstance(application))
    private val storyGenerator = StoryGeneratorService()
    val soundEffects = SoundEffectsController()

    private val _currentTab = MutableStateFlow(BottomTab.HOME)
    val currentTab: StateFlow<BottomTab> = _currentTab.asStateFlow()

    private val _activeStory = MutableStateFlow<Story?>(null)
    val activeStory: StateFlow<Story?> = _activeStory.asStateFlow()

    private val _libraryFilter = MutableStateFlow(LibraryFilterState())
    val libraryFilter: StateFlow<LibraryFilterState> = _libraryFilter.asStateFlow()

    private val _libraryVisibleLimit = MutableStateFlow(LIBRARY_PAGE_SIZE)
    val libraryVisibleLimit: StateFlow<Int> = _libraryVisibleLimit.asStateFlow()

    private val _makerState = MutableStateFlow(StoryMakerUiState())
    val makerState: StateFlow<StoryMakerUiState> = _makerState.asStateFlow()

    val allStories: StateFlow<List<Story>> = repository.allStoriesFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = PreloadedStories.all
    )

    val storyStates: StateFlow<Map<String, StoryStateEntity>> = repository.storyStatesFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyMap()
    )

    val childProfile: StateFlow<ChildProfile> = repository.childProfileFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ChildProfile()
    )

    val badges: StateFlow<List<BadgeItem>> = combine(
        allStories,
        storyStates,
        childProfile
    ) { stories, states, profile ->
        repository.computeBadges(stories, states, profile)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = repository.computeBadges(PreloadedStories.all, emptyMap(), ChildProfile())
    )

    val filteredStories: StateFlow<List<Story>> = combine(
        allStories,
        storyStates,
        libraryFilter
    ) { stories, states, filter ->
        val query = filter.searchQuery.trim()
        stories.filter { story ->
            val matchesAge = filter.selectedAgeGroup == null || story.ageGroup == filter.selectedAgeGroup
            val matchesCat = filter.selectedCategory == null || story.category == filter.selectedCategory
            val matchesBookmark = !filter.bookmarksOnly || (states[story.id]?.isBookmarked == true)
            val matchesInteractive = !filter.interactiveOnly || story.isInteractive
            val matchesQuery = query.isEmpty() ||
                story.title.contains(query, ignoreCase = true) ||
                story.subtitle.contains(query, ignoreCase = true) ||
                story.mascot.arabicName.contains(query, ignoreCase = true) ||
                story.category.label.contains(query, ignoreCase = true)
            matchesAge && matchesCat && matchesBookmark && matchesInteractive && matchesQuery
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = PreloadedStories.all
    )

    init {
        viewModelScope.launch {
            repository.ensureDefaultProfile()
        }
        viewModelScope.launch {
            childProfile.collect { profile ->
                soundEffects.isEnabled = profile.soundEffectsEnabled
            }
        }
    }

    override fun onCleared() {
        soundEffects.release()
        super.onCleared()
    }

    fun selectTab(tab: BottomTab) {
        _currentTab.value = tab
    }

    fun openStory(story: Story) {
        _activeStory.value = story
    }

    fun closeStoryReader() {
        _activeStory.value = null
    }

    fun openLibraryForAgeGroup(ageGroup: AgeGroup) {
        _libraryFilter.value = LibraryFilterState(selectedAgeGroup = ageGroup)
        _libraryVisibleLimit.value = LIBRARY_PAGE_SIZE
        _currentTab.value = BottomTab.LIBRARY
    }

    fun openLibraryInteractive() {
        _libraryFilter.value = LibraryFilterState(interactiveOnly = true)
        _libraryVisibleLimit.value = LIBRARY_PAGE_SIZE
        _currentTab.value = BottomTab.LIBRARY
    }

    fun updateSearchQuery(query: String) {
        _libraryFilter.update { it.copy(searchQuery = query) }
        _libraryVisibleLimit.value = LIBRARY_PAGE_SIZE
    }

    fun toggleAgeFilter(ageGroup: AgeGroup?) {
        _libraryFilter.update { current ->
            val next = if (current.selectedAgeGroup == ageGroup) null else ageGroup
            current.copy(selectedAgeGroup = next)
        }
        _libraryVisibleLimit.value = LIBRARY_PAGE_SIZE
    }

    fun toggleCategoryFilter(category: StoryCategory?) {
        _libraryFilter.update { current ->
            val next = if (current.selectedCategory == category) null else category
            current.copy(selectedCategory = next)
        }
        _libraryVisibleLimit.value = LIBRARY_PAGE_SIZE
    }

    fun toggleBookmarksOnly() {
        _libraryFilter.update { it.copy(bookmarksOnly = !it.bookmarksOnly) }
        _libraryVisibleLimit.value = LIBRARY_PAGE_SIZE
    }

    fun toggleInteractiveOnly() {
        _libraryFilter.update { it.copy(interactiveOnly = !it.interactiveOnly) }
        _libraryVisibleLimit.value = LIBRARY_PAGE_SIZE
    }

    fun clearFilters() {
        _libraryFilter.value = LibraryFilterState()
        _libraryVisibleLimit.value = LIBRARY_PAGE_SIZE
    }

    fun loadMoreLibraryStories() {
        _libraryVisibleLimit.update { it + LIBRARY_PAGE_SIZE }
    }

    companion object {
        const val LIBRARY_PAGE_SIZE = 12
    }

    fun toggleBookmark(storyId: String) {
        viewModelScope.launch {
            repository.toggleBookmark(storyId)
        }
    }

    fun toggleSoundEffects() {
        viewModelScope.launch {
            repository.toggleSoundEffects()
        }
    }

    fun toggleBedtimeMode() {
        viewModelScope.launch {
            repository.toggleBedtimeMode()
        }
    }

    fun completeStory(story: Story) {
        viewModelScope.launch {
            repository.markStoryCompleted(story)
        }
    }

    suspend fun submitQuizResult(storyId: String, correctCount: Int): Int {
        return repository.submitQuizResult(storyId, correctCount)
    }

    fun updateChildProfile(name: String, age: Int) {
        viewModelScope.launch {
            repository.updateChildProfile(name, age)
        }
    }

    fun deleteCustomStory(storyId: String) {
        viewModelScope.launch {
            repository.deleteCustomStory(storyId)
        }
    }

    // --- 3-Step Story Maker Actions ---

    fun setMakerStep(step: Int) {
        _makerState.update { it.copy(step = step.coerceIn(1, 3)) }
    }

    fun selectMakerHero(hero: MakerHeroOption) {
        _makerState.update { it.copy(selectedHero = hero) }
    }

    fun selectMakerSetting(setting: MakerSettingOption) {
        _makerState.update { it.copy(selectedSetting = setting) }
    }

    fun selectMakerMoral(moral: MakerMoralOption) {
        _makerState.update { it.copy(selectedMoral = moral) }
    }

    fun updateMakerChildName(name: String) {
        _makerState.update { it.copy(childNameInput = name) }
    }

    fun resetMaker() {
        _makerState.update {
            it.copy(
                step = 1,
                generationState = StoryMakerGenState.Idle
            )
        }
    }

    fun generatePersonalizedStory() {
        val current = _makerState.value
        val profile = childProfile.value
        val childName = current.childNameInput.trim().ifBlank { profile.name }

        if (!storyGenerator.isNetworkAvailable(getApplication())) {
            val offlineStory = storyGenerator.buildOfflineTemplateStory(
                childName = childName,
                childAge = profile.age,
                hero = current.selectedHero,
                setting = current.selectedSetting,
                moral = current.selectedMoral
            )
            _makerState.update {
                it.copy(
                    generationState = StoryMakerGenState.Success(
                        story = offlineStory,
                        isSavedToLibrary = false,
                        generatedOffline = true
                    )
                )
            }
            return
        }

        viewModelScope.launch {
            _makerState.update { it.copy(generationState = StoryMakerGenState.Loading) }
            try {
                val generated = storyGenerator.generateStoryWithGemini(
                    childName = childName,
                    childAge = profile.age,
                    hero = current.selectedHero,
                    setting = current.selectedSetting,
                    moral = current.selectedMoral
                )
                _makerState.update {
                    it.copy(
                        generationState = StoryMakerGenState.Success(
                            story = generated,
                            isSavedToLibrary = false,
                            generatedOffline = false
                        )
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Story generation timed out", e)
                _makerState.update {
                    it.copy(
                        generationState = StoryMakerGenState.Error(
                            "استغرق تأليف القصة وقتاً أطول من المعتاد. يمكنك المحاولة مجدداً أو إنشاء قصة فورية بدون إنترنت."
                        )
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Story generation failed", e)
                _makerState.update {
                    it.copy(
                        generationState = StoryMakerGenState.Error(
                            "تعذّر الاتصال بخدمة تأليف القصص حالياً. يمكنك إعادة المحاولة أو إنشاء قصتك فوراً بالوضع دون إنترنت."
                        )
                    )
                }
            }
        }
    }

    fun generateOfflineStoryNow() {
        val current = _makerState.value
        val profile = childProfile.value
        val childName = current.childNameInput.trim().ifBlank { profile.name }
        val offlineStory = storyGenerator.buildOfflineTemplateStory(
            childName = childName,
            childAge = profile.age,
            hero = current.selectedHero,
            setting = current.selectedSetting,
            moral = current.selectedMoral
        )
        _makerState.update {
            it.copy(
                generationState = StoryMakerGenState.Success(
                    story = offlineStory,
                    isSavedToLibrary = false,
                    generatedOffline = true
                )
            )
        }
    }

    fun saveGeneratedStoryToLibrary() {
        val genState = _makerState.value.generationState
        if (genState !is StoryMakerGenState.Success || genState.isSavedToLibrary) return
        viewModelScope.launch {
            repository.saveCustomStory(genState.story)
            _makerState.update { state ->
                val latest = state.generationState
                if (latest is StoryMakerGenState.Success) {
                    state.copy(generationState = latest.copy(isSavedToLibrary = true))
                } else {
                    state
                }
            }
        }
    }
}
