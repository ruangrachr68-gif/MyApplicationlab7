package com.example.myapplicationlab5

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        val btnAdd = findViewById<Button?>(R.id.btn_add)
        // Event 1: คลิกเพื่อไปหน้าเพิ่มโน้ต
        btnAdd?.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val intent: Intent = Intent(this@MainActivity, AddNoteActivity::class.java)
                startActivity(intent)
            }
        })
    }
}
