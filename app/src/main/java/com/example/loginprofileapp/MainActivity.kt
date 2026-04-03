package com.example.loginprofileapp

import android.os.Bundle
import android.os.Handler
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var etUser: EditText
    lateinit var etPass: EditText
    lateinit var btnLogin: Button
    lateinit var btnLogout: Button
    lateinit var progressBar: ProgressBar
    lateinit var profileCard: LinearLayout
    lateinit var tvForgot: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etUser = findViewById(R.id.etUsername)
        etPass = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnLogout = findViewById(R.id.btnLogout)
        progressBar = findViewById(R.id.progressBar)
        profileCard = findViewById(R.id.profileCard)
        tvForgot = findViewById(R.id.tvForgot)

        // Forgot password
        tvForgot.setOnClickListener {
            Toast.makeText(this, "Password reset link sent", Toast.LENGTH_SHORT).show()
        }

        // Login
        btnLogin.setOnClickListener {
            val user = etUser.text.toString()
            val pass = etPass.text.toString()

            if (user == "admin" && pass == "1234") {

                progressBar.visibility = ProgressBar.VISIBLE

                Handler().postDelayed({
                    progressBar.visibility = ProgressBar.GONE

                    // Hide login
                    etUser.visibility = EditText.GONE
                    etPass.visibility = EditText.GONE
                    btnLogin.visibility = Button.GONE
                    tvForgot.visibility = TextView.GONE

                    // Show profile
                    profileCard.visibility = LinearLayout.VISIBLE

                }, 2000)

            } else {
                Toast.makeText(this, "Invalid Login", Toast.LENGTH_SHORT).show()
            }
        }

        // Logout
        btnLogout.setOnClickListener {
            profileCard.visibility = LinearLayout.GONE

            etUser.visibility = EditText.VISIBLE
            etPass.visibility = EditText.VISIBLE
            btnLogin.visibility = Button.VISIBLE
            tvForgot.visibility = TextView.VISIBLE

            etUser.text.clear()
            etPass.text.clear()
        }
    }
}