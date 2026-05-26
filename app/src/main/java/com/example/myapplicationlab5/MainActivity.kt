package com.example.myapplicationlab5

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val btnLoadData = findViewById<Button>(R.id.btnLoadData)
        val btnBrowsePage = findViewById<Button>(R.id.btnBrowsePage)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)

        btnLoadData.setOnClickListener {
            progressBar.visibility = View.VISIBLE
            btnLoadData.isEnabled = false

            Thread {
                try {
                    Thread.sleep(2000) // ดีเลย์ 2 วินาทีตามเงื่อนไขโจทย์
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                }

                runOnUiThread {
                    progressBar.visibility = View.GONE
                    btnLoadData.isEnabled = true
                    val intent = Intent(this, AddNoteActivity::class.java)
                    startActivity(intent)
                }
            }.start()
        }
        btnBrowsePage.setOnClickListener {
            val intent = Intent(this, BrowseNoteActivity::class.java)
            startActivity(intent)
        }
    }
}