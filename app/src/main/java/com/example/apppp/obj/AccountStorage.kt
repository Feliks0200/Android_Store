package com.example.apppp.obj

import androidx.compose.runtime.mutableStateListOf
import com.example.apppp.Data_Class.Account
import com.example.apppp.obj.ShopStorage.quanity
import kotlin.collections.none

object AccountStorage {
    val users=mutableStateListOf<Account>()

    fun addUser(user: Account){
        if(users.none{it.id==user.id}){
            users.add(user)
        }
    }
    fun getUser(id:Int): Account? {
        return users[id]?:null
    }
    fun deleteUser(user: Account){
        if(users.none{it.id==user.id}){

        }else{
            users.remove(user)
        }
    }
    fun changeName(user: Account, newName:String){
        if(users.none{it.id==user.id}){

        }else{
            users.remove(user)
            val id = user.id
            val password = user.password
            val image = user.image
            val email = user.email
            val newUserName = Account(id, newName, email, password, image)
            users.add(newUserName)
        }
    }
    fun changeEmail(user: Account, email:String){
        if(users.none{it.id==user.id}){

        }else{
            users.remove(user)
            val id = user.id
            val password = user.password
            val image = user.image
            val name = user.name
            val newUserName = Account(id, name, email, password, image)
            users.add(newUserName)
        }
    }
    fun changePassword(user: Account, password:String){
        if(users.none{it.id==user.id}){

        }else{
            users.remove(user)
            val id = user.id
            val email = user.email
            val image = user.image
            val name = user.name
            val newUserName = Account(id, name, email, password, image)
            users.add(newUserName)
        }
    }
    fun changeImage(user: Account, image:Int){
        if(users.none{it.id==user.id}){

        }else{
            users.remove(user)
            val id = user.id
            val password = user.password
            val email = user.email
            val name = user.name
            val newUserName = Account(id, name, email, password, image)
            users.add(newUserName)
        }
    }
}