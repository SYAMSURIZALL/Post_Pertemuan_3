package com.rizal.post3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.rizal.post3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            val fullName = binding.etFullName.text.toString().trim()
            val username = binding.etUsername.text.toString().trim()
            val age = binding.etAge.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()
            val confirmPassword = binding.etConfirmPassword.text.toString()

            val gender = when (binding.rgGender.checkedRadioButtonId) {
                R.id.rbMale -> "Laki-laki"
                R.id.rbFemale -> "Perempuan"
                else -> "-"
            }

            // Validasi input kosong
            if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() ||
                email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()
            ) {
                Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validasi kesamaan password
            if (password != confirmPassword) {
                Toast.makeText(this, "Password dan Confirm Password tidak sama!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Jika semua valid, kirim ke ResultActivity
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("FULL_NAME", fullName)
            intent.putExtra("USERNAME", username)
            intent.putExtra("AGE", age)
            intent.putExtra("EMAIL", email)
            intent.putExtra("GENDER", gender)
            intent.putExtra("PASSWORD", password)
            startActivity(intent)
        }
    }
}
