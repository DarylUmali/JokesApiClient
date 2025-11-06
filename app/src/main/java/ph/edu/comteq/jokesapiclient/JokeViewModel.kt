package ph.edu.comteq.jokesapiclient


import androidx.lifecycle.ViewModel // 1. Import the ViewModel class
import androidx.lifecycle.viewModelScope // 2. Import the viewModelScope extension
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch // 3. Import the launch coroutine builder
import java.lang.Exception

// --- Your UiState remains the same ---
sealed class JokesUiState {
    object Idle : JokesUiState()
    object Loading : JokesUiState()
    data class Success(val jokes: List<Joke>) : JokesUiState()
    data class Error(val message: String) : JokesUiState()
}

// 4. Modify the class to inherit from ViewModel()
class JokeViewModel : ViewModel() {
    private val api = RetrofitInstance.jokesAPI

    private val _uiState = MutableStateFlow<JokesUiState>(JokesUiState.Idle)
    val uiState: StateFlow<JokesUiState> = _uiState

    fun getJokes() {
        // 5. Now viewModelScope is resolved, and this block is a coroutine
        viewModelScope.launch {
            _uiState.value = JokesUiState.Loading
            try {
                // The call to the suspend function 'api.getJokes()' is now valid
                val jokes = api.getJokes()
                _uiState.value = JokesUiState.Success(jokes)
            } catch (e: Exception) {
                _uiState.value = JokesUiState.Error(
                    e.message ?: "Unknown error"
                )
            }
        }
    }

    fun addJoke(setup: String, punchline: String) {
        // This is also now a valid coroutine scope
        viewModelScope.launch {
            _uiState.value = JokesUiState.Loading
            try {
                val newJoke = Joke(id = null, setup = setup, punchline = punchline)
                // The call to the suspend function 'api.addJoke()' is now valid
                api.addJoke(newJoke)
                // Refresh the list after adding a new joke
                getJokes()
            } catch (e: Exception) {
                _uiState.value = JokesUiState.Error(
                    e.message ?: "Unknown error"
                )
            }
        }
    }
}