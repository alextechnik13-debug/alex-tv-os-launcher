package de.alextvos.launcher

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

data class DockApp(
    val title: String,
    val packageName: String
)

class MainActivity : AppCompatActivity() {

    private lateinit var wallpaper: ImageView
    private lateinit var dockContainer: LinearLayout

    private val defaultApps = listOf(
        DockApp("YouTube", "com.amazon.firetv.youtube"),
        DockApp("Disney+", "com.disney.disneyplus"),
        DockApp("Netflix", "com.netflix.ninja"),
        DockApp("Silk Browser", "com.amazon.cloud9")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_launcher)

        wallpaper = findViewById(R.id.wallpaperView)
        dockContainer = findViewById(R.id.dockContainer)

        setupDock()
    }

    private fun setupDock() {
        dockContainer.removeAllViews()
        for (app in defaultApps) {
            val button = Button(this).apply {
                text = app.title
                setOnClickListener { launchApp(app.packageName) }
            }
            dockContainer.addView(button)
        }
    }

    private fun launchApp(packageName: String) {
        val launchIntent = packageManager.getLaunchIntentForPackage(packageName)
        if (launchIntent != null) {
            startActivity(launchIntent)
        } else {
            Toast.makeText(this, "$packageName nicht installiert", Toast.LENGTH_SHORT).show()
        }
    }
}
