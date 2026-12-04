package com.example.cryptowatch

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainViewModel : ViewModel() {

    private val repository = CryptoRepository()

    private val _currentQuote = MutableLiveData<Quote>()
    val currentQuote: LiveData<Quote> = _currentQuote

    private val _historyList = MutableLiveData<List<Quote>>(emptyList())
    val historyList: LiveData<List<Quote>> = _historyList

    private var timerJob: Job? = null

    fun updateQuote(crypto: String, fiat: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val quote = repository.fetchPrice(crypto, fiat)
            withContext(Dispatchers.Main) {
                _currentQuote.value = quote
                val currentHistory = _historyList.value.orEmpty().toMutableList()
                currentHistory.add(0, quote)
                _historyList.value = currentHistory
            }
        }
    }

    fun startTimer(crypto: String, fiat: String, intervalSeconds: Long) {
        stopTimer()
        timerJob = viewModelScope.launch(Dispatchers.IO) {
            val periodMs = (if (intervalSeconds < 1) 1 else intervalSeconds) * 1000L
            while (true) {
                val quote = repository.fetchPrice(crypto, fiat)
                withContext(Dispatchers.Main) {
                    _currentQuote.value = quote
                    val currentHistory = _historyList.value.orEmpty().toMutableList()
                    currentHistory.add(0, quote)
                    _historyList.value = currentHistory
                }
                delay(periodMs)
            }
        }
    }

    fun stopTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    override fun onCleared() {
        super.onCleared()
        stopTimer()
    }
}
