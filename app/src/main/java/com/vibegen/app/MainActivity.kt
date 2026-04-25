package com.vibegen.app

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL

        val style = EditText(this)
        style.hint = "Style (trap, lofi, dancehall)"

        val mood = EditText(this)
        mood.hint = "Mood (happy, sad, chill)"

        val bpm = EditText(this)
        bpm.hint = "BPM (eg: 90)"

        val btn = Button(this)
        btn.text = "Generate AI Music"

        val result = TextView(this)

        btn.setOnClickListener {
            result.text = AiEngine.generate(
                style.text.toString(),
                mood.text.toString(),
                bpm.text.toString()
            )
        }

        layout.addView(style)
        layout.addView(mood)
        layout.addView(bpm)
        layout.addView(btn)
        layout.addView(result)

        setContentView(layout)
    }
}
