package com.example.webviewandroid

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SportsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sports)

        findViewById<ImageView>(R.id.icc_button).setOnClickListener { openUrl("https://www.icc-cricket.com") }
        findViewById<ImageView>(R.id.cricbuzz_button).setOnClickListener { openUrl("https://www.cricbuzz.com") }
        findViewById<ImageView>(R.id.fifa_button).setOnClickListener { openUrl("https://www.fifa.com") }
        findViewById<ImageView>(R.id.table_tennis_button).setOnClickListener { openUrl("https://www.ittf.com") }
        findViewById<ImageView>(R.id.badminton_button).setOnClickListener { openUrl("https://bwfbadminton.com") }
        findViewById<ImageView>(R.id.swimming_button).setOnClickListener { openUrl("https://www.worldaquatics.com") }
        findViewById<ImageView>(R.id.lawn_tennis_button).setOnClickListener { openUrl("https://www.atptour.com") }
        findViewById<ImageView>(R.id.basketball_button).setOnClickListener { openUrl("https://www.nba.com") }
        findViewById<ImageView>(R.id.taekwondo_button).setOnClickListener { openUrl("https://www.worldtaekwondo.org") }
    }

    private fun openUrl(url: String) {
        val intent = Intent(Intent.ACTION_VIEW)
        intent.data = Uri.parse(url)
        startActivity(intent)
    }
}
