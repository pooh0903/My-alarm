package com.example.mathalarm

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AlarmActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alarm)

        findViewById<Button>(R.id.btnStop).setOnClickListener {
            AlarmReceiver.currentRingtone?.stop()
            AlarmReceiver.currentRingtone = null
            finish()
        }
    }
}
