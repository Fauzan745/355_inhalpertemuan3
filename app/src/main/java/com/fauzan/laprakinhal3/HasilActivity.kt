package com.fauzan.laprakinhal3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.fauzan.laprakinhal3.databinding.ActivityHasilBinding

class HasilActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHasilBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHasilBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nama = intent.getStringExtra(DATA_NAMA)
        val username = intent.getStringExtra(DATA_USERNAME)
        val umur = intent.getStringExtra(DATA_UMUR)
        val email = intent.getStringExtra(DATA_EMAIL)
        val kelamin = intent.getStringExtra(DATA_KELAMIN)

        binding.apply {
            tampilNama.text = "Full Name: $nama"
            tampilUsername.text = "Username: $username"
            tampilUmur.text = "Age: $umur"
            tampilEmail.text = "Email: $email"
            tampilKelamin.text = "Gender: $kelamin"
        }
    }

    companion object {
        const val DATA_NAMA = "data_nama"
        const val DATA_USERNAME = "data_username"
        const val DATA_UMUR = "data_umur"
        const val DATA_EMAIL = "data_email"
        const val DATA_KELAMIN = "data_kelamin"
        const val DATA_PASSWORD = "data_password"
    }
}
