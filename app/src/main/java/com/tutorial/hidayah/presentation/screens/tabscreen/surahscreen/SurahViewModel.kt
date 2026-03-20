package com.tutorial.hidayah.presentation.screens.tabscreen.surahscreen

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tutorial.hidayah.domain.model.AyahItem
import com.tutorial.hidayah.utils.ayahLoad
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SurahViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
) : ViewModel() {

    private val _ayahs = MutableStateFlow<List<AyahItem>>(emptyList())
    private val _ayahs2 = MutableStateFlow<List<AyahItem>>(emptyList())
    val ayahs: StateFlow<List<AyahItem>> = _ayahs2.asStateFlow()

    fun ayahInfo(): String {
        return if (_ayahs2.value.isNotEmpty())
            "Juz " + _ayahs2.value[0].juzId + ", " + "Hizb " + _ayahs2.value[0].hizbId
        else
            "Kuch Ayah nahi hai yarr"
    }



    init {
        loadAllAyahData()
    }

    private fun loadAllAyahData() {
        viewModelScope.launch {
            val loadedData = ayahLoad(context)
            _ayahs.value = loadedData
        }
    }
    val TAG = "viewModel"
    fun loadAyahs(surahId: Int): Boolean {
        viewModelScope.launch {
            _ayahs2.value = _ayahs.value.filter { it.surahId == surahId.toString() }
            Log.d(TAG, "loadAyahs: ${_ayahs2.value}")
        }
        return true
    }
}
