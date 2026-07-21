package com.example.e_commerce.network

import com.google.gson.annotations.SerializedName

data class PhoneResponse(
    @SerializedName("status") val status: String,
    @SerializedName("phone") val phone: String,
    @SerializedName("phone_valid") val phoneValid: Boolean,
    @SerializedName("phone_type") val phoneType: String?,
    @SerializedName("carrier") val carrier: String?,
    @SerializedName("country") val country: String?
)
