package com.example.bmw

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

/**
 * Screen 3 - დასრულების გვერდი.
 * გამოდის წარმატებული გადახდის შეტყობინება.
 * "Go To First Page" ღილაკი მომხმარებელს უბრუნებს მთავარ გვერდზე.
 */
class ConfirmationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val btnGoFirst = findViewById<Button>(R.id.btnGoFirst)

        // "Go To First Page" - Back Stack-ს ვასუფთავებთ და MainActivity-ზე ვბრუნდებით
        btnGoFirst.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            }
            startActivity(intent)
            finish()
        }
    }
}