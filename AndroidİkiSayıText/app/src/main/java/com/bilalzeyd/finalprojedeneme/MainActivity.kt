package com.bilalzeyd.finalprojedeneme

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var birinciSayiEditText: EditText
    private lateinit var ikinciSayiEditText: EditText
    private lateinit var toplamaButton: Button
    private lateinit var cikarmaButton: Button
    private lateinit var carpmaButton: Button
    private lateinit var bolmeButton: Button
    private lateinit var sonucTextView: TextView

    override fun onCreate(bundle: Bundle?) {
        super.onCreate(bundle)
        setContentView(R.layout.activity_main)

        birinciSayiEditText = findViewById(R.id.sayi1)
        ikinciSayiEditText = findViewById(R.id.sayi2)
        toplamaButton = findViewById(R.id.topla)
        cikarmaButton = findViewById(R.id.cikar)
        carpmaButton = findViewById(R.id.carp)
        bolmeButton = findViewById(R.id.bol)
        sonucTextView = findViewById(R.id.sonuc)

        toplamaButton.setOnClickListener { islemYap("+") }
        cikarmaButton.setOnClickListener { islemYap("-") }
        carpmaButton.setOnClickListener { islemYap("*") }
        bolmeButton.setOnClickListener { islemYap("/") }
    }

    private fun islemYap(islem: String) {
        val birinciSayiStr = birinciSayiEditText.text.toString()
        val ikinciSayiStr = ikinciSayiEditText.text.toString()

        val birinciSayi = birinciSayiStr.toDoubleOrNull() ?: 0.0
        val ikinciSayi = ikinciSayiStr.toDoubleOrNull() ?: 0.0
        var sonuc = 0.0

        when (islem) {
            "+" -> sonuc = birinciSayi + ikinciSayi
            "-" -> sonuc = birinciSayi - ikinciSayi
            "*" -> sonuc = birinciSayi * ikinciSayi
            "/" -> sonuc = birinciSayi / ikinciSayi
        }
        sonucTextView.text = "Sonuç: $sonuc"
    }
}
