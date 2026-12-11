package com.example.apppp

import android.os.Bundle
import android.renderscript.Allocation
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apppp.ui.theme.APPPPTheme

class CartActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APPPPTheme {
                GreetingPreview3()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview3() {
    APPPPTheme {
        StartScreen()
    }
}

@Composable
fun StartScreen(){
    var tovars by remember{ mutableIntStateOf(0) }
    var aboba by remember { mutableStateOf(false) }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {BottomMenu(selected = 2)}
    ) {innerPadding->
        Box(
            modifier= Modifier.fillMaxSize().padding(innerPadding),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Корзина:",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = "Количество товаров: $tovars",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Light,
                )
            }
        }
        Box(modifier = Modifier.padding(40.dp).fillMaxSize()){
            if(aboba){
                Text("IDK lol")
            }else{
                Box(modifier = Modifier.fillMaxSize(),contentAlignment = Alignment.Center) {
                    Column() {
                        Image(
                            painter = painterResource(R.drawable.baseline_shopping_cart_24),
                            contentDescription = "Cart",
                            modifier = Modifier.fillMaxWidth().size(100.dp),
                            contentScale = ContentScale.Fit
                        )
                        Text("Ваша Корзина пуста", fontWeight = FontWeight.Bold, fontSize = 28.sp)
                        Text("нажмите на сердечко чтобы добавить в корзину", fontWeight = FontWeight.Light)
                    }
                }
            }
        }
    }
}
