package com.example.bmw

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
/**
 * Screen 2 - გადახდის გვერდი.
 * წინა გვერდიდან მიიღება ავტომობილის სახელი და ფასი.
 * ავტომატურად გამოიქვითება 5% ფასდაკლება.
 * Express მიწოდების არჩევისას, ემატება $1,700.
 * "Pay" ღილაკზე დაჭერისას გადადის ConfirmationActivity-ზე.
 */
class PaymentActivity : AppCompatActivity() {
    // მიწოდების საფასური
    private val EXPRESS_FEE = 1700.0
    private val DISCOUNT_RATE = 0.05 // 5%

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        // Intent-იდან ვიღებთ მონაცემებს
        val carName = intent.getStringExtra("CAR_NAME") ?: "Unknown"
        val originalPrice = intent.getDoubleExtra("CAR_PRICE", 0.0)
        // 5% ფასდაკლების გამოთვლა

        val discountedPrice = originalPrice * (1 - DISCOUNT_RATE)
        // UI ელემენტები
        val tvItemName = findViewById<TextView>(R.id.tvItemName)
        val tvItemPrice = findViewById<TextView>(R.id.tvItemPrice)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)
        val rbStandard = findViewById<RadioButton>(R.id.rbStandard)
        val rbExpress = findViewById<RadioButton>(R.id.rbExpress)
        val btnPay = findViewById<Button>(R.id.btnPay)

        tvItemName.text = carName
        tvItemPrice.text = "$${"%,.0f".format(discountedPrice)}"
        rbExpress.text = "Express  +$${"%,.0f".format(EXPRESS_FEE)}"

        // Initial total
        updateTotal(tvTotal, discountedPrice, false)

        // Manual handling for nested RadioButtons
        rbStandard.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                rbExpress.isChecked = false
                updateTotal(tvTotal, discountedPrice, false)
            }
        }

        rbExpress.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                rbStandard.isChecked = false
                updateTotal(tvTotal, discountedPrice, true)
            }
        }

        btnPay.setOnClickListener {
            val isExpress = rbExpress.isChecked
            val finalTotal = if (isExpress) discountedPrice + EXPRESS_FEE else discountedPrice

            val intent = Intent(this, ConfirmationActivity::class.java).apply {
                putExtra("FINAL_TOTAL", finalTotal)
            }
            startActivity(intent)
        }
    }

    private fun updateTotal(tvTotal: TextView, basePrice: Double, isExpress: Boolean) {
        val total = if (isExpress) basePrice + EXPRESS_FEE else basePrice
        tvTotal.text = "Total  $${"%,.0f".format(total)}"
    }
}