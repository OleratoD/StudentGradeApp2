package com.example.studentgradeapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var txtStudentNo : EditText
    lateinit var txtName : EditText
    lateinit var txtAge : EditText
    lateinit var txtSubject : EditText
    lateinit var txtMark : EditText
    lateinit var btnComplete : Button
    lateinit var btnClear : Button
    lateinit var txtOutput : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        txtStudentNo = findViewById(R.id.txtStudentNo)
        txtName = findViewById(R.id.txtName)
        txtAge = findViewById(R.id.txtAge)
        txtSubject = findViewById(R.id.txtSubject)
        txtMark = findViewById(R.id.txtMark)
        btnComplete = findViewById(R.id.btnComplete)
        btnClear = findViewById(R.id.btnClear)
        txtOutput = findViewById(R.id.txtOutput)

        btnComplete.setOnClickListener {
            val studentNo = txtStudentNo.text.toString()
            val name = txtName.text.toString()
            val ageText = txtAge.text.toString()
            val subject = txtSubject.text.toString()
            val markText = txtMark.text.toString()

            if (studentNo.isEmpty()|| name.isEmpty() || ageText.isEmpty() || subject.isEmpty() || markText.isEmpty()){
                txtOutput.text = "Please fill all fields"
            }else{
                val age = ageText.toIntOrNull()

                if (age == null || age <= 0){
                    txtOutput.text = "Please enter a valid age"
                }else{
                    val mark = markText.toDoubleOrNull()

                    if (mark == null || mark <0.0 || mark > 100.0){
                        txtOutput.text = "Enter a valid mark between 0 and 100"
                    }else{
                        val grade: String

                        if (mark >= 90.0){
                            grade = "A"
                        }else if (mark >=80.0){
                            grade = "B"
                        }else if (mark >= 70.0){
                            grade = "C"
                        }else if (mark >= 60.0){
                            grade ="D"
                        }else if(mark >= 50.0){
                            grade = "E"
                        }else{
                            grade = "F"
                        }
                        txtOutput.text =
                            "Student No.: " + studentNo + "\n" +
                                    "Name: " + name + "\n" +
                                    "Age: " + age + "\n" +
                                    "Subject: " + subject + "\n" +
                                    "Mark obtained: " + mark + "\n" +
                                    "Grade: " + grade
                    }
                }
            }
        }

        btnClear.setOnClickListener {
            txtStudentNo.text.clear()
            txtName.text.clear()
            txtAge.text.clear()
            txtSubject.text.clear()
            txtMark.text.clear()
            txtOutput.text = ""
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}