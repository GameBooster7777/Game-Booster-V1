package com.boost.game

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.boost.game.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvStatus.text = "Game Booster V1 Ready"
        binding.btnBoost.setOnClickListener {
            binding.tvStatus.text = "Boost Applied!"
        }
    }
}
