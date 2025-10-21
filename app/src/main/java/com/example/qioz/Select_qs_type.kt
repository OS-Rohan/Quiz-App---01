package com.example.qioz

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.qioz.databinding.ActivitySelectQsTypeBinding

class Select_qs_type : AppCompatActivity() {
    lateinit var binding: ActivitySelectQsTypeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySelectQsTypeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.BgkBtn.setOnClickListener {
            var bgkintent = Intent(this, quiz_games::class.java)
            startActivity(bgkintent)
        }
    }
}