package com.tutorial.hidayah.presentation.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SurahViewModel2 @Inject constructor(
): ViewModel() {
    private val _selectedTabIndex = mutableStateOf(0)
    val selectedTabIndex: State<Int> = derivedStateOf { _selectedTabIndex.value }

    fun setSelectedTabIndex(currentPage: Int) {
        _selectedTabIndex.value = currentPage
    }
}