package mo.study.brochures.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import mo.study.brochures.domain.models.Brochure
import mo.study.brochures.domain.usecase.GetBrochuresUseCase
import javax.inject.Inject

sealed interface BrochureUiState {
    data object Loading : BrochureUiState
    data class Success(val brochures: List<Brochure>) : BrochureUiState
    data class Error(val message: String) : BrochureUiState
}

@HiltViewModel
@OptIn(ExperimentalCoroutinesApi::class)
class BrochureViewModel @Inject constructor(
    private val getBrochuresUseCase: GetBrochuresUseCase
) : ViewModel() {
    private val refreshEvents = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    val uiState: StateFlow<BrochureUiState> = refreshEvents
        .onStart { emit(Unit) } // initial load
        .flatMapLatest {
            getBrochuresUseCase()
                .map<List<Brochure>, BrochureUiState>(BrochureUiState::Success)
                .onStart { emit(BrochureUiState.Loading) }
                .catch { e -> emit(BrochureUiState.Error(e.message ?: "Something went wrong")) }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = BrochureUiState.Loading
        )

    fun refresh() {
        refreshEvents.tryEmit(Unit)
    }
}
