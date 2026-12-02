package com.example.pipertts.data

/**
 * Data model untuk TTS Flashcard
 *
 * ID otomatis di-generate dari hash (tema + jenis + japanese).
 * Jadi kamu TIDAK perlu tulis `id = ...` di setiap data.
 */

data class TextItem(
    val bidang: String,
    val tema: String,
    val jenis: String,
    val japanese: String,
    val romaji: String,
    val indonesian: String,
) {
    // ID otomatis: hash dari kombinasi unik
    val id: Int = (tema + jenis + japanese).hashCode()
}