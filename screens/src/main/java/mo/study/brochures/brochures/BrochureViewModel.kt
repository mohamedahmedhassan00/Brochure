@file:OptIn(ExperimentalCoroutinesApi::class)

package mo.study.brochures.brochures

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import mo.study.brochures.domain.brochures.models.Brochure
import mo.study.brochures.domain.brochures.usecase.GetBrochuresUseCase
import javax.inject.Inject

sealed interface BrochureUiState {
    data object Loading : BrochureUiState
    data class Success(val brochures: List<Brochure>) : BrochureUiState
    data class Error(val message: String) : BrochureUiState
}

@HiltViewModel
class BrochureViewModel @Inject constructor(
    private val getBrochuresUseCase: GetBrochuresUseCase
) : ViewModel() {
    private val refreshEvents = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    val uiState: StateFlow<BrochureUiState> =
        refreshEvents
            .onStart { emit(Unit) } // initial load
            .flatMapLatest { loadBrochures() }
            .catch { throwable ->
                emit(BrochureUiState.Error(throwable.message ?: "Something went wrong"))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = BrochureUiState.Loading
            )

    fun refresh() {
        refreshEvents.tryEmit(Unit)
    }

    private fun loadBrochures() = flow {
        emit(BrochureUiState.Loading)
        val brochures = getBrochuresUseCase()
        emit(BrochureUiState.Success(brochures))
    }
}
