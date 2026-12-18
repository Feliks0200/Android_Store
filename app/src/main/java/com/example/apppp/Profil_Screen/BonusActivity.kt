package com.example.apppp.Profil_Screen

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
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
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apppp.R
import com.example.apppp.ui.theme.APPPPTheme

class BonusActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APPPPTheme {
                    GreetingPreview7()
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview7() {
    APPPPTheme {
        BonusScreen()
    }
}


@Composable
fun BonusScreen() {

    val context = LocalContext.current
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFF141414))
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {



            Row(


            ) {
                Box(
                     modifier = Modifier.fillMaxWidth()

                ) {
                    Icon(
                        painter = painterResource(R.drawable.white_left_row),
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(30.dp)
                            .clickable {
                                val intent = Intent(context, ProfileActivity::class.java)
                                context.startActivity(intent)
                            }
                        ,



                        )



                    Text(
                        text = "Мои бонусы",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier.padding(start = 110.dp)
                    )


                }




            }

            Box(
                modifier = Modifier.padding(top = 270.dp),
                contentAlignment = Alignment.Center
            ){

                Icon(
                    painter = painterResource(R.drawable.sad),
                    contentDescription = null,
                    modifier = Modifier.size(190.dp)

                )

            }
            Text("У вас пока что нету бонусов",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text("что бы получить бонусы",
                modifier = Modifier.padding(top = 200.dp),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White)
            Text("нужно преобрести товары в  магазине",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
            )

        }
    }
}