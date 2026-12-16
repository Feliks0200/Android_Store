package com.example.apppp

import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.BlendMode.Companion.Color
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apppp.ui.theme.APPPPTheme

class ProductActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val id=intent.getIntExtra("id",0)
        val name=intent.getStringExtra("name")?:""
        val price=intent.getIntExtra("price",0)
        val image=intent.getIntExtra("image",0)
        val description=intent.getStringExtra("description")?:""

        setContent {
            APPPPTheme {
                ProductScreen(id,name,price,image,description,
                    onBack = {
                        finish()
                    })
            }
        }
    }
}

@Composable
fun ProductScreen(id:Int,name:String,price:Int,image:Int,description:String,onBack:()-> Unit) {
    var count by remember { mutableIntStateOf(1) }
    val product = Product(id,name,description,price,image)
    Column(modifier = Modifier.fillMaxSize().safeDrawingPadding().padding(32.dp)) {
        Text(text="Карточка товара",
            fontSize=20.sp,
            fontWeight = FontWeight.Bold
        )
        Card(modifier = Modifier.fillMaxSize(),shape = RoundedCornerShape(16.dp)){
            Image(
                painter = painterResource(image),
                contentDescription = name,
                modifier = Modifier.padding(20.dp).shadow(20.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Fit
            )
            Text(text=name, modifier = Modifier.padding(12.dp), fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color(0xFF000000))
            Text(text=description, modifier = Modifier.padding(12.dp))
            Text(text="$$price", modifier = Modifier.padding(12.dp), fontSize = 35.sp, fontWeight = FontWeight.Bold, color = Color(0xFF000080))
            Text("-------------------------------------------------------------------")
            Row(modifier = Modifier.fillMaxWidth(),horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(text="Количество", modifier = Modifier.padding(12.dp), fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF000000))
                Box(){
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Button(
                            onClick = {count--},
                            modifier = Modifier,
                        ){ Text("-") }
                        Text(" $count ", fontSize = 25.sp)
                        Button(
                            onClick = {count++},
                            modifier = Modifier,
                        ){ Text("+") }
                    }
                }
            }
            Text("-------------------------------------------------------------------")
            Row(modifier = Modifier.fillMaxWidth(),horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Итого")
                Text("${price*count}")
            }
            Button(onClick={ShopStorage.addCart(product)
                onBack()}, modifier = Modifier.fillMaxWidth().padding(top=12.dp)){Text("В корзину")}
            }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview5() {
    APPPPTheme {
        ProductScreen(0,"aboba",333,R.drawable.aboba,"abobas",{})
    }
}