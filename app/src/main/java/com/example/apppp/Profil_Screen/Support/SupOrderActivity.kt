package com.example.apppp.Profil_Screen.Support

import android.content.Intent
import android.media.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apppp.CartActivity
import com.example.apppp.Profil_Screen.Support.ui.theme.APPPPTheme
import com.example.apppp.R

class SupOrderActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APPPPTheme {
                GaidOrderScreen()
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GaidOrderScreen(){
    val context = LocalContext.current

    Box(
        modifier = Modifier.fillMaxSize()
            .background(color = Color(0xFF141414)
    ) ){

        Column() {
            Row() {
                Icon(
                    painter = painterResource(R.drawable.white_left_row),
                    contentDescription = null,
                    modifier = Modifier.size(35.dp)
                        .clickable{
                            val intent = Intent(context, SupOrderActivity::class.java)
                            context.startActivity(intent)
                        },
                    tint = Color.White

                )

                Text("Как оформить заказ",
                    fontSize = 30.sp,
                    modifier = Modifier.padding(start = 25.dp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                )
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1E1E1E)),
            ) {

                    Text("Этапы оформление заказа",
                        modifier = Modifier.padding(start=  30.dp),
                        fontSize = 25.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,)

                Row() {
//                    Image(
//                        painter = painterResource(R.drawable.geosup_background),
//                        contentDescription = null
//                    )
                }
            }

        }
            }
}