package com.example.apppp.Data_Class

data class Product(
    val id:Int,
    val name:String,
    val description:String,
    val price: Double, //изменил на дабл
    val image: Int,
    val imageUrl: String?=null
)
