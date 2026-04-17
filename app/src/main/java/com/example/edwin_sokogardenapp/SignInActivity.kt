package com.example.edwin_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        CODE COMES HERE

//        VARRIABLES FOR ALL VIEWS
        val emailEditText : EditText = findViewById(R.id.email)
        val passwordEditText : EditText = findViewById(R.id.password)
        val loginBtn : Button = findViewById(R.id.login_btn)
        val signupText: TextView= findViewById(R.id.signup_txt)

//        intent to go to sign up
        signupText.setOnClickListener {
            val intent = Intent (applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }
//        end of sign up ui

//        handle lod in
        loginBtn.setOnClickListener {

//            create user data
            val userData = RequestParams()

//            retreave data ie email and password from views
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

//            add email and password to user data
           if (email != "" && password != "") {
               userData.put("email", email)
               userData.put("password", password)

//            api signIn endpoint
               val api = "https://edwink.alwaysdata.net/api/signin"
//            send data to api
               val helper = ApiHelper(applicationContext)
               helper.post_login(api, userData)
           } else {
               Toast.makeText(applicationContext, "Please fill out the form", Toast.LENGTH_SHORT)
           }


        }


    }
}