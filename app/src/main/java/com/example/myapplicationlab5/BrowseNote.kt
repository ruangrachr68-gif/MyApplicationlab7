package com.example.myapplicationlab5
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class BrowseNoteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_browse_note)

        val edtSearchUser = findViewById<EditText>(R.id.edtSearchUser)
        val btnSearch = findViewById<Button>(R.id.btnSearch)
        val searchProgressBar = findViewById<ProgressBar>(R.id.searchProgressBar)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnSearch.setOnClickListener {
            txtResult.text = ""
            searchProgressBar.visibility = View.VISIBLE
            btnSearch.isEnabled = false
            Thread {
                try {
                    Thread.sleep(2000)
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                }
                runOnUiThread {
                    searchProgressBar.visibility = View.GONE
                    btnSearch.isEnabled = true
                    txtResult.text = "ไม่พบข้อมูล"
                }
            }.start()
        }
    }
}