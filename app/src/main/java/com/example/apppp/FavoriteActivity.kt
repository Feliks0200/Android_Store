package com.example.apppp

import android.media.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apppp.ui.theme.APPPPTheme

class FavoriteActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APPPPTheme {
                GreetingPreview2()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    APPPPTheme {
        StartScreen2()
    }
}

@Composable
fun StartScreen2(){
    var aboba by remember { mutableStateOf(true) }
//    var products = mutableListOf<Product>()
    var products = ShopStorage.favorite
//    for(i: Int in 1..100){
//        products.add(Product(i,"Наушники$i","Беспроводные$i",i*i,R.drawable.aboba))
//    }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {BottomMenu(selected = 1)}
    ) {innerPadding->
        Box(
            modifier= Modifier.fillMaxSize().padding(innerPadding)
        ){
            Text(
                text = "Избранное:",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )
        }
        Box(modifier = Modifier.padding(20.dp,60.dp,20.dp,20.dp).fillMaxSize()){
            if(aboba){
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(products,key={it.id}){index ->ProductCard1(index)}
                }
            }else{
                Box(modifier = Modifier.fillMaxSize(),contentAlignment = Alignment.Center) {
                    Column() {
                        Image(
                            painter = painterResource(R.drawable.baseline_heart_broken_24),
                            contentDescription = "Favority",
                            modifier = Modifier.fillMaxWidth().size(100.dp),
                            contentScale = ContentScale.Fit
                        )
                        Text("Ваша Избранное пуста", fontWeight = FontWeight.Bold, fontSize = 28.sp)
                        Text("нажмите на сердечко чтобы добавить в избранное", fontWeight = FontWeight.Light)
                        Button(onClick = {aboba=!aboba}) {Text("aboba") }
                    }
                }
            }
        }
    }
}

@Composable
fun ProductCard1(product: Product){
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ){
            Image(
                painter = painterResource(product.image),
                contentDescription = product.name,
                modifier = Modifier.fillMaxWidth().shadow(20.dp).clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Fit
            )
        }
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text=product.name,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text=product.description,
                color = Color.Gray
            )
            Text(
                text="$${product.price}",
                color = Color.Green,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}