package com.example.lab2_mobile.artspace.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.lab2_mobile.artspace.data.Artwork
import com.example.lab2_mobile.artspace.data.ArtworkRepository

class ArtSpaceViewModel(
    private val savedStateHandle: SavedStateHandle   // обязательно private val
) : ViewModel() {

    private val artworks: List<Artwork> = ArtworkRepository.artworks

    companion object {
        private const val KEY_INDEX = "current_index"
    }

    // Используем mutableIntStateOf для Int (более эффективно)
    private var _currentIndex by mutableIntStateOf(
        savedStateHandle.get<Int>(KEY_INDEX) ?: 0
    )

    // Публичное поле только для чтения
    val currentIndex: Int get() = _currentIndex

    val currentArtwork: Artwork
        get() = artworks[_currentIndex]

    val isPreviousEnabled: Boolean
        get() = _currentIndex > 0

    val isNextEnabled: Boolean
        get() = _currentIndex < artworks.size - 1

    fun nextArtwork() {
        if (isNextEnabled) {
            _currentIndex++
            savedStateHandle[KEY_INDEX] = _currentIndex   // индексный доступ вместо set
        }
    }

    fun previousArtwork() {
        if (isPreviousEnabled) {
            _currentIndex--
            savedStateHandle[KEY_INDEX] = _currentIndex
        }
    }
}