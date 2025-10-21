package com.rizal.post3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.rizal.post3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data dari Intent
        val fullName = intent.getStringExtra("FULL_NAME")
        val username = intent.getStringExtra("USERNAME")
        val age = intent.getStringExtra("AGE")
        val email = intent.getStringExtra("EMAIL")
        val gender = intent.getStringExtra("GENDER")
        val password = intent.getStringExtra("PASSWORD")

        // Tampilkan ke TextView (pastikan ID-nya sesuai dengan layout kamu)
        binding.tvFullName.text = "Full Name: $fullName"
        binding.tvUsername.text = "Username: $username"
        binding.tvAge.text = "Age: $age"
        binding.tvEmail.text = "Email: $email"
        binding.tvGender.text = "Gender: $gender"

    }
}
