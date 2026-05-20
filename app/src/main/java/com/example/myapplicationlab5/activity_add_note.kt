package com.example.myapplicationlab5

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Date

class AddNoteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtName = findViewById<EditText?>(R.id.edt_name)
        val edtId = findViewById<EditText?>(R.id.edt_id)
        val edtTitle = findViewById<EditText?>(R.id.edt_title)
        val edtContent = findViewById<EditText?>(R.id.edt_content)
        val rbPremium = findViewById<RadioButton?>(R.id.rb_premium)
        val rbChecklist = findViewById<RadioButton?>(R.id.rb_checklist_note)
        val btnSave = findViewById<Button?>(R.id.btn_save)

        // Event 2: คลิกเพื่อบันทึกข้อมูล
        btnSave?.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                // 1. สร้าง User ตามเงื่อนไข (Model logic)
                val user: User
                if (rbPremium?.isChecked == true) {
                    user = UserVIP(
                        edtName?.text.toString(),
                        "Unknown",
                        edtId?.text.toString(),
                        "Gold",
                        0.1
                    )
                } else {
                    user = User(edtName?.text.toString(), "Unknown", edtId?.text.toString())
                }

                // 2. สร้าง Note ตามเงื่อนไข (Model logic)
                val note: Note?
                val date: String? = Date().toString()
                if (rbChecklist?.isChecked == true) {
                    note = CheckListNote(
                        edtTitle?.text.toString(),
                        edtContent?.text.toString(),
                        date
                    )
                } else {
                    note = TextNote(
                        edtTitle?.text.toString(),
                        edtContent?.text.toString(),
                        date,
                        "Brief info"
                    )
                }

                // สั่งประมวลผลข้อมูล (เรียกใช้ Method จากคลาสที่ออกแบบไว้)
                user.print()
                note?.getSummary()

                Toast.makeText(
                    this@AddNoteActivity,
                    "บันทึกโน้ตของ " + user.name + " แล้ว",
                    Toast.LENGTH_SHORT
                ).show()
                finish() // กลับหน้าหลัก
            }
        })
    }
}
