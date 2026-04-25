package com.vibegen.app

object AiEngine {

    fun generate(style: String, mood: String, bpm: String): String {

        val beat = when(style.lowercase()) {
            "trap" -> "808 + hi-hats + bass"
            "lofi" -> "soft piano + vinyl noise"
            "dancehall" -> "dembow rhythm"
            else -> "basic beat"
        }

        val emotion = when(mood.lowercase()) {
            "happy" -> "major melody"
            "sad" -> "minor chords"
            "chill" -> "ambient pads"
            else -> "neutral tone"
        }

        return """
🎧 VIBEGEN AI MUSIC
-------------------
Style: $style
Mood: $mood
BPM: $bpm

Beat:
- $beat
- $emotion

⚡ AI simulation v1
        """.trimIndent()
    }
}
