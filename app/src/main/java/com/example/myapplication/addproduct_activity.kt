package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity

class addproduct_activity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_addproduct)
        findViewById<>()
    var id = 9
    var nom = "produit1"
    val intent = intent(this, activity_addproduct::class.java)
    intent.putExtra("id",id)
    intent.putExtra("nom",nom)
        startActivity(intent)
}


}