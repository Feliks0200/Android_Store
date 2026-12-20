package com.example.apppp.obj
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import com.example.apppp.Data_Class.Product

object ShopStorage {
    val cart= mutableStateListOf<Product>()
    val quanity = mutableStateMapOf<Int, Int>()
    val favorite = mutableStateListOf<Product>()

    fun addLove(product: Product){
        if(favorite.none{it.id==product.id}){
            favorite.add(product)
        }
    }
    fun deleteLove(product: Product){
        if(favorite.none{it.id==product.id}){

        }else{
            favorite.remove(product)
        }
    }
    fun addCart(product: Product){
        if(cart.none{it.id==product.id}){
            cart.add(product)
        }
    }
    fun deleteCart(product: Product){
        if(cart.none{it.id==product.id}){

        }else{
            cart.remove(product)
        }
    }
    fun getQuanity(id:Int):Int{
        return quanity[id]?:1
    }
    fun increase(id:Int){
        quanity[id]=getQuanity(id)+1
    }
    fun decrease(id:Int){
        if(getQuanity(id)>1){
            quanity[id]=getQuanity(id)-1
        }
    }
}