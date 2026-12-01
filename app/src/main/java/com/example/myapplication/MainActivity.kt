package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.calculator)
    val N1=findViewById<Button>(R.id.button1)
    val N2=findViewById<Button>(R.id.button2)
        val N3=findViewById<Button>(R.id.button3)
        val N4=findViewById<Button>(R.id.button4)
        val N5=findViewById<Button>(R.id.button5)
        val N6=findViewById<Button>(R.id.button6)
        val N7=findViewById<Button>(R.id.button7)

        val N8=findViewById<Button>(R.id.button8)

        val N9=findViewById<Button>(R.id.button9)
        val N10=findViewById<Button>(R.id.button10)

        val N11=findViewById<Button>(R.id.button11)

        val N12=findViewById<Button>(R.id.button12)


        val N13=findViewById<Button>(R.id.button13)


        var res =""
        val resolutes = findViewById<TextView>(R.id.textView)
        val historyList = ArrayList<String>()
        val history = findViewById<TextView>(R.id.history)
        N1.setOnClickListener {
            res = res + "1"

            resolutes.text = res
        }
        N2.setOnClickListener {

            res = res + "2"

            resolutes.text=res}
        N3.setOnClickListener {

            res = res + "3"

            resolutes.text=res}
        N4.setOnClickListener {

            res = res + "4"

            resolutes.text=res}
        N5.setOnClickListener {

            res = res + "5"

            resolutes.text=res}
        N6.setOnClickListener {

            res = res + "6"

            resolutes.text=res}

    N7.setOnClickListener {

        res = res + "7"

        resolutes.text=res}
    N8.setOnClickListener {

        res = res + "8"

        resolutes.text=res}

        N9.setOnClickListener {

            res = res + "9"

            resolutes.text=res}
        N10.setOnClickListener {
            res = res + "+"

            resolutes.text=res}
        N11.setOnClickListener {

            res = res + "-"

            resolutes.text=res}

        N12.setOnClickListener {
            var tab = res.split("+")
            var s = 0

            for(i in 0 until tab.size){
                s = s + tab[i].toInt()
            }

            resolutes.text = res + "=" + s.toString()

            historyList.add(res + "=" + s.toString())

            history.text = "History:\n" + historyList.joinToString("\n")
          }
        N13.setOnClickListener {

            res = ""

            resolutes.text=""}
        }

}

