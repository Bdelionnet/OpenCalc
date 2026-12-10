package com.calc.opencalculator.activities

import android.os.Bundle
import android.view.ViewGroup
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.calc.opencalculator.BuildConfig
import com.calc.opencalculator.MyPreferences
import com.calc.opencalculator.R
import com.calc.opencalculator.Themes
import com.calc.opencalculator.databinding.ActivityAboutBinding
import com.calc.opencalculator.dialogs.DonationDialog

class AboutActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAboutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Themes
        val themes = Themes(this)
        themes.applyDayNightOverride()
        setTheme(themes.getTheme())

        // Change the status bar color
        if (MyPreferences(this).theme == 1) { // Amoled theme
            window.statusBarColor = ContextCompat.getColor(this, R.color.amoled_background_color)
        } else {
            window.statusBarColor = ContextCompat.getColor(this, R.color.background_color)
        }

        binding = ActivityAboutBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        // Set app version
        val versionName =  this.getString(R.string.about_other_version) + " "+ BuildConfig.VERSION_NAME + " (" + BuildConfig.VERSION_CODE + ")"
        binding.aboutAppVersion.text = versionName

        // back button
        binding.aboutBackButton.setOnClickListener {
            finish()
        }
        binding.aboutBackButtonHitbox.setOnClickListener {
            finish()
        }

        // License (GPL text bundled in assets)
        binding.aboutLicense.setOnClickListener {
            val text = assets.open("gpl.txt").bufferedReader().use { it.readText() }
            val message = TextView(this).apply {
                this.text = text
                setPadding(48, 24, 48, 24)
            }
            AlertDialog.Builder(this)
                .setTitle(R.string.about_other_license)
                .setView(ScrollView(this).apply { addView(message) })
                .setPositiveButton(android.R.string.ok, null)
                .show()
        }
        // Easter egg
        var clickAppVersionCount = 0
        binding.aboutAppVersion.setOnClickListener {
            clickAppVersionCount++
            if (clickAppVersionCount > 3) {
                Toast.makeText(this, this.getString(R.string.about_easter_egg), Toast.LENGTH_SHORT).show()
                clickAppVersionCount = 0
            }
        }
    }
}
