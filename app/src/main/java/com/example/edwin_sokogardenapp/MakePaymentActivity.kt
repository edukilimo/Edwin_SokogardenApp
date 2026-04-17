package com.example.edwin_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class MakePaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_make_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        CODE COMES HERE

//        CReate variables for the views
        val productNameTxt : TextView = findViewById(R.id.product_name)
        val productDescText : TextView = findViewById(R.id.product_description)
        val productCostTxt : TextView = findViewById(R.id.product_cost)
        val productImgView : ImageView = findViewById(R.id.product_photo)

//        retrieve product information from the intent
        val productName = intent.getStringExtra("product_name")
        val productCost = intent.getIntExtra("product_cost", 0)
        val productDesc = intent.getStringExtra("product_description")
        val productImg = intent.getStringExtra("product_image")

//        put product info inthe correasponding view
        productNameTxt.text = productName
        productCostTxt.text = "Ksh $productCost"
        productDescText.text = productDesc

//        for the image - we define the api
        val imgUrl = "https://edwink.alwaysdata.net/static/image/$productImg"

//        use glide to load the image from the url above
        Glide.with(applicationContext)
            .load(imgUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImgView)
//        end of product image

//        handle pay now
//        find views
        val phoneEditText : EditText = findViewById(R.id.phoneTxt)
        val payBtn : Button = findViewById(R.id.payBtn)


        payBtn.setOnClickListener {
            val data = RequestParams()

            val phone = phoneEditText.text.toString()
            if (phone.length != 12){
                Toast.makeText(applicationContext, "Enter a valid number", Toast.LENGTH_SHORT)

            } else {
                data.put("phone", phone)
                data.put("amount", productCost)
                val api ="https://edwink.alwaysdata.net/api/make_product"

//                get the
                val helper = ApiHelper(applicationContext)
                helper.post(api, data)
            }
        }


    }
}