package com.example.apppp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
fun StartScreen3(){
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {BottomMenu(selected = 3)}
    ) {innerPadding->
        Box(
            modifier= Modifier.fillMaxSize().padding(innerPadding),
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Настройки:",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
        Box(modifier = Modifier.padding(40.dp).fillMaxSize()){
            Column(modifier = Modifier.padding(40.dp).fillMaxSize()) {
                Image(
                    painter = painterResource(R.drawable.account),
                    contentDescription = "Cart",
                    modifier = Modifier.fillMaxWidth().size(100.dp),
                    contentScale = ContentScale.Fit
                )
                Text(text="-----------------------------------------------",
                    modifier = Modifier.padding(top = 140.dp))
                Text(text = "Preferences",
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,)
                Text("-----------------------------------------------")
                Text(text = "Account",
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,)
                Text("-----------------------------------------------")
                Text(text = "Help",
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,)
                Text("-----------------------------------------------")
                Text(text = "aboba",
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,)

            }
        }
    }
}