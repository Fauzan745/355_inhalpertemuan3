package com.fauzan.laprakinhal3

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.fauzan.laprakinhal3.databinding.ActivityMainBinding
import com.fauzan.laprakinhal3.HasilActivity.Companion.DATA_NAMA
import com.fauzan.laprakinhal3.HasilActivity.Companion.DATA_USERNAME
import com.fauzan.laprakinhal3.HasilActivity.Companion.DATA_UMUR
import com.fauzan.laprakinhal3.HasilActivity.Companion.DATA_EMAIL
import com.fauzan.laprakinhal3.HasilActivity.Companion.DATA_KELAMIN
import com.fauzan.laprakinhal3.HasilActivity.Companion.DATA_PASSWORD

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var jenisKelamin = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            btnSubmit.setOnClickListener {
                val nama = isinama.text.toString()
                val username = isiusername.text.toString()
                val umur = isiumur.text.toString()
                val email = isiemail.text.toString()
                val password = isipassword.text.toString()
                val confirm = isikonfirmasi.text.toString()

                // ambil radio button
                jenisKelamin = when {
                    rdb1.isChecked -> "Laki-laki"
                    rdb2.isChecked -> "Perempuan"
                    else -> ""
                }

                // cek validasi sederhana
                if (password != confirm) {
                    isipassword.error = "Password tidak sama"
                    isikonfirmasi.error = "Password tidak sama"
                    return@setOnClickListener
                }

                // kirim ke activity hasil
                val intent = Intent(this@MainActivity, HasilActivity::class.java)
                intent.putExtra(DATA_NAMA, nama)
                intent.putExtra(DATA_USERNAME, username)
                intent.putExtra(DATA_UMUR, umur)
                intent.putExtra(DATA_EMAIL, email)
                intent.putExtra(DATA_KELAMIN, jenisKelamin)
                intent.putExtra(DATA_PASSWORD, password)
                startActivity(intent)
            }
        }
    }
}
