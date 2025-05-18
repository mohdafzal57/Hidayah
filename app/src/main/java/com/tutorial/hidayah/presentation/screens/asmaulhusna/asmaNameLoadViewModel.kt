package com.tutorial.hidayah.presentation.screens.asmaulhusna

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tutorial.hidayah.domain.model.AsmaUlHusnaItem
import com.tutorial.hidayah.utils.allahNameLoad
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AsmaNameLoadViewModel@Inject constructor(
    @ApplicationContext private val context: Context // Injecting the Application context
) : ViewModel() {

    private val _allahNames = MutableStateFlow<List<AsmaUlHusnaItem>>(emptyList())
    val allahNames: StateFlow<List<AsmaUlHusnaItem>> = _allahNames.asStateFlow()

    init {
        loadAyahData()
    }

    private fun loadAyahData() {
        viewModelScope.launch {
            val loadedData = allahNameLoad(context)
            _allahNames.value = loadedData
        }
    }
}