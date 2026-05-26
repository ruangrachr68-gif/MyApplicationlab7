package com.example.myapplicationlab5
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
class AddNoteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        val btnSaveNote = findViewById<Button>(R.id.btnSaveNote)
        val saveProgressBar = findViewById<ProgressBar>(R.id.saveProgressBar)

        btnSaveNote.setOnClickListener {
            saveProgressBar.visibility = View.VISIBLE
            btnSaveNote.visibility = View.GONE

            Thread {
                try {
                    Thread.sleep(2000)
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                }

                runOnUiThread {
                    saveProgressBar.visibility = View.GONE
                    btnSaveNote.visibility = View.VISIBLE
                    Toast.makeText(this, "บันทึกข้อมูลโน้ตเรียบร้อยแล้ว!", Toast.LENGTH_SHORT).show()
                }
            }.start()
        }
    }
}