package com.example.myfirstapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        } //ViewCompat
        //Code goes here vvv
        //Declaration
       val edtName =findViewById<EditText>(R.id.edtName)
       val edtAge  =findViewById<EditText>(R.id.edtAge)
        val tvTitle =findViewById<TextView>(R.id.tvMainTitle)
        val btnClick =findViewById<Button>(R.id.btnClick)
        //var
        var name: String= "User"
        var age: Int = 0
        //canstant valName: DataType = Value
        val greet: String = "Hello"
        //Logic
        //button Click
        btnClick.setOnClickListener()//tap th button
        {
            name= edtName.text.toString()
            age= edtAge.text.toString().toInt();
            //Process infomation
            tvTitle.text = "$greet $name"
            Toast.makeText(this, "$age years old", Toast.LENGTH_SHORT).show()
            edtAge.text.clear()
            edtName.text.clear()
        }


        //Code goes here ^^^
    }//onCreate
}//MainActivity
//data classes go here vvv