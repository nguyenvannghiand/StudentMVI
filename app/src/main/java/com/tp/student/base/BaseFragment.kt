package com.tp.student.base

import android.os.Bundle
import android.view.View
import androidx.annotation.LayoutRes
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.viewbinding.ViewBinding
import com.tp.student.analytics.AnalyticsEvent
import com.tp.student.analytics.AnalyticsManager
import kotlinx.coroutines.launch
import javax.inject.Inject

abstract class BaseFragment<VB : ViewBinding, S : UiState, I : UiIntent, E : UiEffect, VM : BaseViewModel<S, I, E>>(
	@LayoutRes layoutId: Int
) : Fragment(layoutId) {

	@Inject
	lateinit var analyticsManager: AnalyticsManager

	protected abstract val binding: VB
	protected abstract val viewModel: VM

	override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
		super.onViewCreated(view, savedInstanceState)
		initView()
		observeViewModel()
	}

	private fun observeViewModel() {
		viewLifecycleOwner.lifecycleScope.launch {
			viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
				launch { viewModel.uiState.collect { render(it) } }
				launch { viewModel.effect.collect { handlerEffect(it) } }
			}
		}
	}


	protected fun sendIntent(intent: I) = viewModel.postIntent(intent)

	protected abstract fun render(state: S)

	protected abstract fun handlerEffect(effect: E)
	protected open fun initView() {}

	protected fun trackEvent(event: AnalyticsEvent) {
		analyticsManager.track(event)
	}

}