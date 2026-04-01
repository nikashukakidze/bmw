package com.example.bmw

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import coil.load

class MainActivity : AppCompatActivity() {

    private val cars = listOf(
        Triple("BMW M3 (F80 generation)", 38000.0, "https://images.unsplash.com/photo-1555215695-3004980ad54e?auto=format&fit=crop&q=80&w=400"),
        Triple("Mercedes-Benz CLA-Class (Second Generation)", 46400.0, "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?auto=format&fit=crop&q=80&w=400"),
        Triple("Porsche 911 GT3 RS (991.1 Generation)", 189000.0, "https://images.unsplash.com/photo-1503376780353-7e6692767b70?auto=format&fit=crop&q=80&w=400"),
        Triple("Ferrari 488 Spider", 260000.0, "https://images.unsplash.com/photo-1592198084033-aade902d1aae?auto=format&fit=crop&q=80&w=400")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupCard(0, R.id.card1, R.id.ivCar1, R.id.tvName1, R.id.tvPrice1)
        setupCard(1, R.id.card2, R.id.ivCar2, R.id.tvName2, R.id.tvPrice2)
        setupCard(2, R.id.card3, R.id.ivCar3, R.id.tvName3, R.id.tvPrice3)
        setupCard(3, R.id.card4, R.id.ivCar4, R.id.tvName4, R.id.tvPrice4)
    }

    private fun setupCard(index: Int, cardId: Int, imgId: Int, nameId: Int, priceId: Int) {
        val (name, price, imageUrl) = cars[index]

        findViewById<CardView>(cardId).setOnClickListener {
            val intent = Intent(this, PaymentActivity::class.java)
            intent.putExtra("CAR_NAME", name)
            intent.putExtra("CAR_PRICE", price)
            startActivity(intent)
        }

        findViewById<ImageView>(imgId).load(imageUrl) {
            crossfade(true)
        }
        findViewById<TextView>(nameId).text = name
        findViewById<TextView>(priceId).text = "$${"%,.0f".format(price)}"
    }
}