package com.example.a05112025_mob_1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.a05112025_mob_1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {

            minusBtn.setOnClickListener{

                var amount = amountTv.text.toString().toInt()
                amount--
                amountTv.text = amount.toString()
            }

            nextBtn.setOnClickListener {

                val price = priceTV.text.toString()

                val intent = Intent(this@MainActivity, CartActivity::class.java)

                intent.putExtra("AMOUNTS",price)

                startActivity(intent)
            }

        }

    }
}