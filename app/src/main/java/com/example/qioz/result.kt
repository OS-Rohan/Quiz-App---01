package com.example.qioz

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.qioz.databinding.ActivityResultBinding
import com.example.qioz.databinding.ActivitySelectQsTypeBinding

class result : AppCompatActivity() {
    lateinit var binding: ActivityResultBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var total = intent.getIntExtra("total",0)
        binding.total.text="Total : $total"
        var correct = intent.getIntExtra("correct",0)
        binding.totalCorrect.text="Correct : $correct"
        var incorrect = intent.getIntExtra("incorrect",0)
        binding.totalinCorrect.text="Incorrect : $incorrect"
    }
}