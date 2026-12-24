package com.example.apppp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.apppp.Data_Class.MenuItem
import com.example.apppp.Data_Class.Product
import com.example.apppp.Profil_Screen.ProfileActivity
import com.example.apppp.obj.ShopStorage
import com.example.apppp.ui.theme.APPPPTheme
import kotlinx.coroutines.launch
import org.jetbrains.annotations.Async

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APPPPTheme {
                GreetingPreview()
            }
        }
    }
}


@Composable
fun MainScreen(){
    val snackbarHostState=remember{
        SnackbarHostState()
    }
    Scaffold(
        bottomBar = {
            BottomMenu(0)
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) {
            innerPading->
        Box(
            modifier = Modifier.fillMaxSize()
                .padding(innerPading)
                .consumeWindowInsets(innerPading)
        ){
            CatalogScreen(snackbarHostState)
        }
    }
}

@Composable
fun CatalogScreen(snackbarHostState: SnackbarHostState){
    var products by remember {
        mutableStateOf<List<Product>>(emptyList())
    }
    LaunchedEffect(Unit) {
        try {
            val response = RetrofitClient.api.getProducts()
            Log.d("ShopAPi", "получил товар ${response.size}")
            products = RetrofitClient.api.getProducts().map {
                Product(
                    id=it.id,
                    name = it.name,

                    description = it.description?:"",
                    price = it.price,
                    image = R.drawable.account,
                    imageUrl = it.image_url
                )
            }

        }catch (e:kotlinx.coroutines.CancellationException){
            throw e
        }catch (e: Exception){
            Log.e("ShopApi" , "ошибка загрузки товара", e)
        }
    }

    LazyVerticalGrid (
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(products,key={it.id}){ product->ProductCard(product)
        }
    }


}







@Composable
fun ProductCard(product: Product, onCart: () -> Unit = {}, onLove: () -> Unit = {}) {
    val context = LocalContext.current

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E1E22)
        ),
        onClick = {
            val intent = Intent(context, ProductActivity::class.java).apply {
                putExtra("id", product.id)
                putExtra("name", product.name)
                putExtra("image", product.image)
                putExtra("price", product.price)
                putExtra("description", product.description)
                putExtra("imageUrl", product.imageUrl
                )
            }
            context.startActivity(intent)
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
           AsyncImage(
               model = product.imageUrl,
               contentDescription =  product.name,
                       modifier = Modifier
                       .fillMaxWidth()
                   .shadow(12.dp, RoundedCornerShape(12.dp))
                   .clip(RoundedCornerShape(12.dp)),
               contentScale = ContentScale.Fit,
               placeholder = painterResource(product.image),
               error = painterResource(product.image),
               fallback = painterResource(product.image)
           )

        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = product.name,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFF2F2F2)
            )
            Text(
                text = product.description,
                color = Color(0xFFA0A0A8)
            )
            Text(
                text = "${product.price} руб",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4CAF50)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { onCart() },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2E7D32),
                        contentColor = Color.White
                    )
                ) {
                    Text("Купить")
                }
                IconButton(onClick = { onLove() }) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_favorite_24),
                        contentDescription = "избранное",
                        tint = Color(0xFFEF5350)
                    )
                }
            }
        }
    }
}

@Composable
fun BottomMenu(selected: Int = 0) {
    val context = LocalContext.current

    val menuIcons = listOf(
        MenuItem("Catalog", R.drawable.home_glav),
        MenuItem("Saved", R.drawable.saved),
        MenuItem("Cart", R.drawable.cart),
        MenuItem("Account", R.drawable.account),
    )

    NavigationBar(
        containerColor = Color(0xFF1A1A1E)
    ) {
        menuIcons.forEachIndexed { index, item ->
            NavigationBarItem(
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFF4CAF50),
                    selectedTextColor = Color(0xFF4CAF50),
                    indicatorColor = Color(0xFF28282E),
                    unselectedIconColor = Color(0xFF8E8E93),
                    unselectedTextColor = Color(0xFF8E8E93),
                    disabledIconColor = Color(0xFF55555A),
                    disabledTextColor = Color(0xFF55555A)
                ),
                selected = selected == index,
                onClick = {
                    if (selected != index) {
                        val intent = when (index) {
                            0 -> Intent(context, MainActivity::class.java)
                            1 -> Intent(context, FavoriteActivity::class.java)
                            2 -> Intent(context, CartActivity::class.java)
                            else -> Intent(context, ProfileActivity::class.java)
                        }
                        intent.addFlags(
                            Intent.FLAG_ACTIVITY_CLEAR_TOP or
                                    Intent.FLAG_ACTIVITY_SINGLE_TOP
                        )
                        context.startActivity(intent)
                    }
                },
                icon = {
                    Icon(
                        painter = painterResource(item.icon),
                        contentDescription = item.title,
                        modifier = Modifier.size(40.dp)
                    )
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview(){
    APPPPTheme{
        MainScreen()
    }
}