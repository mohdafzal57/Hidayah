package com.tutorial.hidayah

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tutorial.hidayah.domain.model.AyahItem
import com.tutorial.hidayah.utils.ayahLoad
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TestingViewModel @Inject constructor(
    @ApplicationContext
    private val context: Context,
) : ViewModel() {
    private val _ayahs = MutableStateFlow<List<AyahItem>>(emptyList())
    val ayahs: StateFlow<List<AyahItem>> = _ayahs

    init {
        loadAyahs()
    }

    private fun loadAyahs() {
        viewModelScope.launch {
            _ayahs.value = ayahLoad(context)
        }
    }

    fun getAyahsForSurahAndPage(
        surahId: String, page: String
    ): StateFlow<List<AyahItem>> {
        return ayahs.map { allAyahs->
            allAyahs.filter { it.surahId == surahId /*&& it.page == page*/ }
        }.stateIn(
            viewModelScope,
            SharingStarted.Lazily,
            emptyList()
        )
    }
}