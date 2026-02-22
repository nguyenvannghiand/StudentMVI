package com.tp.student.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class BaseViewModel<S : UiState, I : UiIntent, E : UiEffect> : ViewModel() {

	abstract fun createInitialState(): S

	private val _uiState = MutableStateFlow(createInitialState())
	val uiState: StateFlow<S> = _uiState.asStateFlow()

	private val _intent = Channel<I>(Channel.UNLIMITED)
	val intent = _intent.receiveAsFlow()

	private val _effect = Channel<E>(Channel.BUFFERED)
	val effect = _effect.receiveAsFlow()

	init {
		subscribeIntents()
	}

	private fun subscribeIntents() {
		viewModelScope.launch {
			intent.collect { handleIntent(it) }
		}
	}

	abstract fun handleIntent(intent: I)

	fun postIntent(intent: I) = viewModelScope.launch { _intent.send(intent) }

	protected fun setState(reduce: S.() -> S) {
		_uiState.update { it.reduce() }
	}

	protected fun setEffect(builder: () -> E) = viewModelScope.launch { _effect.send(builder()) }

}