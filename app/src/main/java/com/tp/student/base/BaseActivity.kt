package com.tp.student.base

import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.viewbinding.ViewBinding
import kotlinx.coroutines.launch

abstract class BaseActivity<VB : ViewBinding, S : UiState, I : UiIntent, E : UiEffect, VM : BaseViewModel<S, I, E>>(
	private val inflate: (LayoutInflater) -> VB,
) : AppCompatActivity() {
	protected lateinit var binding: VB
	protected abstract val viewModel: VM

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		binding = inflate(layoutInflater)
		setContentView(binding.root)

		initViews()
		observeViewModel()
	}

	private fun observeViewModel() {
		lifecycleScope.launch {
			repeatOnLifecycle(Lifecycle.State.STARTED) {
				launch { viewModel.uiState.collect { render(it) } }
				launch { viewModel.effect.collect { handleEffect(it) } }
			}
		}
	}

	protected fun sendIntent(intent: I) = viewModel.postIntent(intent)
	protected abstract fun render(state: S)
	protected abstract fun handleEffect(effect: E)
	protected open fun initViews() {}

}