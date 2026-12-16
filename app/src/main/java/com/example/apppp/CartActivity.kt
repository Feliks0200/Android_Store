package com.example.apppp

import android.R.attr.onClick
import android.os.Bundle
import android.renderscript.Allocation
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
    var products = ShopStorage.cart
    var tovars by remember{ mutableIntStateOf(0) }
    var aboba by remember { mutableStateOf(true) }
    if(products.size<=0){
        aboba=false
    }else{
        aboba=true
    }
    tovars=products.size
//    var products = mutableListOf<Product>()
//    for(i: Int in 1..350){
//        products.add(Product(i,"Наушники$i","Беспроводные$i",i*i,R.drawable.aboba))
//        tovars+=1
//    }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {BottomMenu(selected = 2)}
    ) {innerPadding->
        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            Box() {
                Column(modifier = Modifier.padding(16.dp,16.dp,0.dp,0.dp)) {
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
            Box(modifier= Modifier.fillMaxSize()) {
                if (aboba) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(1),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(products, key = { it.id }) { index -> ProductCard2(index) }
                    }
                } else {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column() {
                            Image(
                                painter = painterResource(R.drawable.baseline_shopping_cart_24),
                                contentDescription = "Cart",
                                modifier = Modifier.fillMaxWidth().size(100.dp),
                                contentScale = ContentScale.Fit
                            )
                            Text(
                                "Ваша Корзина пуста",
                                fontWeight = FontWeight.Bold,
                                fontSize = 28.sp
                            )
                            Text(
                                "нажмите на сердечко чтобы добавить в корзину",
                                fontWeight = FontWeight.Light
                            )
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun ProductCard2(product: Product) {
    val quantity = ShopStorage.getQuanity(product.id)
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Image(
                    painter = painterResource(product.image),
                    contentDescription = product.name,
                    modifier = Modifier
                        .size(90.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = product.name,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = product.description,
                        color = Color.Gray
                    )

                    Text(
                        text = "${product.price} руб",
                        color = Color.Blue,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                IconButton(onClick = { ShopStorage.deleteCart(product)}) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_delete_24),
                        contentDescription = "Удалить из избранного",
                        tint = Color.Red
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            HorizontalDivider()
            Spacer(Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Количество")
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TextButton(
                        enabled = quantity>1,
                        onClick = {
                            ShopStorage.decrease(product.id)
                        }
                    ) {
                        Text("-", fontSize = 27.sp)
                    }
                    Text("$quantity")
                    TextButton(
                        onClick = {ShopStorage.increase(product.id)}
                    ) {
                        Text("+", fontSize = 20.sp)
                    }
                }
            }
        }
    }
}