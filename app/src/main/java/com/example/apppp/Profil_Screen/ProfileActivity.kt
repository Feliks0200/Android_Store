package com.example.apppp.Profil_Screen

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apppp.BottomMenu
import com.example.apppp.CartActivity
import com.example.apppp.Profil_Screen.Support.SupportActivity
import com.example.apppp.R
import com.example.apppp.ui.theme.APPPPTheme

class ProfileActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APPPPTheme {
                GreetingPreview4()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview4() {
    APPPPTheme {
        StartScreen3()
    }
}


@Composable
fun StartScreen3() {
    val context = LocalContext.current

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = { BottomMenu(selected = 3) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFF141414))
                .verticalScroll(rememberScrollState()
                )) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.Center ,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Профиль",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold ,
                    color = Color.White

                )

            }
            //-----------------------------------------------------------
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1E1E1E)
                )
            ) {
                Column{

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()

                            .clickable {
                                val intent = Intent(
                                    context, Registractivity::class.java
                                )
                                context.startActivity(intent)
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Image(
                            painter = painterResource(R.drawable.chel),
                            contentDescription = null,
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = "Челик",
                                color = Color.White,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Почта",
                                color = Color.Gray,
                                fontWeight = FontWeight.Bold ,
                                fontSize = 18.sp
                            )
                        }
                        Icon(
                            painter = painterResource(R.drawable.arrow),
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Divider(
                        color = Color(0xFF333333),
                        thickness = 5.dp,
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                val intent = Intent(context, BonusActivity::class.java)
                                context.startActivity(intent)
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.account),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                        Text(
                            text = "Бонусы",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold ,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            painter = painterResource(R.drawable.arrow),
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Divider(
                        color = Color(0xFF333333),
                        thickness = 5.dp,
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp)
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                val intent = Intent(context , NotificationActivity:: class.java)
                                context.startActivity(intent)
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.notifications),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                        Text(
                            text = "Уведомления",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold ,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            painter = painterResource(R.drawable.arrow),
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }
//    ---------------------------------------------------------------------------------------
            Card(  modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1E1E1E) )) {
                Column {
                    Row(
                        modifier = Modifier

                            .fillMaxWidth()
                            .clickable { println("Клик по локации") }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.location),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                        Text("Краснодар" ,
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold ,
                            modifier = Modifier.weight(1f))
                        Icon(
                            painter = painterResource(R.drawable.arrow),
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                    }


                    Divider(
                        color = Color(0xFF333333),
                        thickness = 5.dp,
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp)
                    )


                    Row(
                        modifier = Modifier

                            .fillMaxWidth()
                            .clickable { println("Клик Магазин по умолчанию") }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.store_icon_profil),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                        Text("Магазин по умолчанию" ,
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold ,
                            modifier = Modifier.weight(1f))
                        Icon(
                            painter = painterResource(R.drawable.arrow),
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }
//            ------------------------------------------------------------------------------

            Card(  modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1E1E1E) )) {
                Column {
                    Row(
                        modifier = Modifier

                            .fillMaxWidth()
                            .clickable {
                                val intent = Intent(context, CartActivity::class.java)
                                context.startActivity(intent)
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.order),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                        Text("Заказы" ,
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f))
                        Icon(
                            painter = painterResource(R.drawable.arrow),
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                    }


                    Divider(
                        color = Color(0xFF333333),
                        thickness = 5.dp,
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp)
                    )


                    Row(
                        modifier = Modifier

                            .fillMaxWidth()
                            .clickable {
                                val intent = Intent(context, ReviewsActivity::class.java)
                                context.startActivity(intent)
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.reviews),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                        Text("Мои отзывы" ,
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold ,
                            modifier = Modifier.weight(1f))
                        Icon(
                            painter = painterResource(R.drawable.arrow),
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    Divider(
                        color = Color(0xFF333333),
                        thickness = 5.dp,
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp)
                    )

                    Row(
                        modifier = Modifier

                            .fillMaxWidth()
                            .clickable { println("Клик Сравнение") }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.comparison),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                        Text("Сравнение" ,
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold ,
                            modifier = Modifier.weight(1f))
                        Icon(
                            painter = painterResource(R.drawable.arrow),
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    Divider(
                        color = Color(0xFF333333),
                        thickness = 5.dp,
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp)
                    )

                    Row(
                        modifier = Modifier

                            .fillMaxWidth()
                            .clickable { println("Клик Подписка") }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.subscriptions),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                        Text("Подписки" ,
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold ,
                            modifier = Modifier.weight(1f))
                        Icon(
                            painter = painterResource(R.drawable.arrow),
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                }
            }

            Card(  modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1E1E1E) )) {

                Column {
                    Row(
                        modifier = Modifier

                            .fillMaxWidth()
                            .clickable {
                                val intent = Intent(context , SupportActivity():: class.java)
                                context.startActivity(intent)
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.support),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                        Text("Поддержка" ,
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold ,
                            modifier = Modifier.weight(1f))
                        Icon(
                            painter = painterResource(R.drawable.arrow),
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Divider(
                        color = Color(0xFF333333),
                        thickness = 5.dp,
                        modifier = Modifier.padding(start = 16.dp, end = 16.dp)
                    )

                    Row(
                        modifier = Modifier

                            .fillMaxWidth()
                            .clickable { println("Клик Настройки") }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.settings),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(30.dp)
                        )
                        Text("Настройки" ,
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold ,
                            modifier = Modifier.weight(1f))
                        Icon(
                            painter = painterResource(R.drawable.arrow),
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                }
            }

        }
    }
}