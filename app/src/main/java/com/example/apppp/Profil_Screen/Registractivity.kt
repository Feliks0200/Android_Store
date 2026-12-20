package com.example.apppp.Profil_Screen

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apppp.Data_Class.Account
import com.example.apppp.MainActivity
import com.example.apppp.ProductActivity
import com.example.apppp.R
import com.example.apppp.obj.AccountStorage
import com.example.apppp.ui.theme.APPPPTheme

class Registractivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APPPPTheme {
                GreetingPreview6()
            }
        }
    }
}




@Preview(showBackground = true)
@Composable
fun GreetingPreview6() {
    APPPPTheme {
        RegistrScreen()
    }
}


@Composable
fun RegistrScreen() {
    val name = rememberTextFieldState()
    val email = rememberTextFieldState()
    val password = rememberTextFieldState()
    val context = LocalContext.current
    var enabledButton = false
    if(name.text.isNotBlank()){
        if(email.text.isNotBlank()){
            if(password.text.isNotBlank()){
                enabledButton=true
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFF1E1E1E))
    ) {


        Card(
            modifier = Modifier
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1E1E1E)
            )
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(){
                    Text("Регистрация" , color = Color.White ,
                        fontWeight = FontWeight.Bold,
                        fontSize = 30.sp
                        )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()

                        .clickable { println("Клик на профиль") }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {


                    Column(
                        modifier = Modifier.padding(start = 45.dp , end = 45.dp),

                    ) {
                        TextField(
                            state = name,
                            label ={Text("Name" , color = Color.White)},
                            shape =  RoundedCornerShape(20.dp),
                            colors = TextFieldDefaults.colors(
                                unfocusedContainerColor = Color(0XFF44444E),


                            )
                        )

                        Divider(
                            color = Color(0xFF1E1E1E),
                            thickness = 10.dp,
                            modifier = Modifier.padding(start = 16.dp, end = 16.dp)
                        )


                        TextField(
                            state = email,
                            label ={Text("Email", color = Color.White)},
                            shape =  RoundedCornerShape(20.dp),
                            colors = TextFieldDefaults.colors(
                                unfocusedContainerColor = Color(0XFF44444E),


                                )
                        )


                        Divider(
                            color = Color(0xFF1E1E1E),
                            thickness = 10.dp,
                            modifier = Modifier.padding(start = 16.dp, end = 16.dp)
                        )

                        TextField(
                            state = password,
                            label ={Text("Password" , color = Color.White)},
                            shape =  RoundedCornerShape(20.dp),
                            colors = TextFieldDefaults.colors(
                                unfocusedContainerColor = Color(0XFF44444E),
                                )
                        )

                        Divider(
                            color = Color(0xFF1E1E1E),
                            thickness = 10.dp,
                            modifier = Modifier.padding(start = 16.dp, end = 16.dp)
                        )


                        Row(
                            modifier = Modifier

                        ) {

                            Button(
                                onClick = {
                                    val intent= Intent(
                                        context, ProfileActivity::class.java
                                    )
                                    context.startActivity(intent)
                                },
                                modifier = Modifier.width(130.dp)
                            ){
                                Text("Назад")
                            }

//цвет кнопки 3959b9
                            Button(
                                enabled = enabledButton,
                                onClick = {
                                    val acc = Account(
                                        1,
                                        name.toString(),
                                        email.toString(),
                                        password.toString(),
                                        R.drawable.chel
                                    )
                                    val intent= Intent(
                                        context, ProfileActivity::class.java
                                    )
                                    AccountStorage.addUser(acc)
                                    context.startActivity(intent)
                                },

                                modifier = Modifier.width(140.dp)
                                    .padding(start = 5.dp)
                            ){
                                Text("Создать")
                            }
                        }
                    }
                }
            }
        }
    }
}