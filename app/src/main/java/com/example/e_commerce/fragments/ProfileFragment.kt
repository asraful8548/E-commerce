package com.example.e_commerce.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.e_commerce.R
import com.example.e_commerce.network.PhoneApiService
import com.example.e_commerce.network.PhoneResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ProfileFragment : Fragment() {

    private val apiService = PhoneApiService.create()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        val btnVerify = view.findViewById<Button>(R.id.btn_verify_phone)
        val tvResult = view.findViewById<TextView>(R.id.tv_verification_result)
        val tvPhone = view.findViewById<TextView>(R.id.tv_phone)

        btnVerify.setOnClickListener {
            val phoneNumber = tvPhone.text.toString().replace("Phone: ", "").trim()
            verifyPhoneNumber(phoneNumber, tvResult)
        }

        return view
    }

    private fun verifyPhoneNumber(phone: String, resultView: TextView) {
        resultView.text = "Verifying..."
        
        // Using a dummy key. In a real app, this should be in a secure place.
        apiService.verifyPhone(phone, "YOUR_API_KEY").enqueue(object : Callback<PhoneResponse> {
            override fun onResponse(call: Call<PhoneResponse>, response: Response<PhoneResponse>) {
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null) {
                        val status = if (body.phoneValid) "Valid" else "Invalid"
                        val carrier = body.carrier ?: "Unknown Carrier"
                        resultView.text = "Status: $status | Carrier: $carrier"
                    }
                } else {
                    resultView.text = "Error: ${response.code()}"
                }
            }

            override fun onFailure(call: Call<PhoneResponse>, t: Throwable) {
                resultView.text = "Failed: ${t.message}"
                Toast.makeText(context, "Network Error", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
