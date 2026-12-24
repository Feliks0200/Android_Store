package com.example.apppp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.apppp.Data_Class.Product
import com.example.apppp.obj.ShopStorage
import com.example.apppp.ui.theme.APPPPTheme
import kotlinx.coroutines.launch
import kotlin.jvm.java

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
    val snackbarHostState=remember{
        SnackbarHostState()
    }
    val scope = rememberCoroutineScope()
    var aboba by remember { mutableStateOf(false) }
    var order_access by remember { mutableStateOf(false) }

    var showDialogTrans by remember{mutableStateOf(false)}

    val context = LocalContext.current


    val products = ShopStorage.cart
//    var products = mutableListOf<Product>()
//    for(i: Int in 1..350){
//        products.add(Product(i,"Наушники$i","Беспроводные$i",i*i,R.drawable.aboba))
//    }

    if(products.isEmpty()){
        aboba=false
        order_access=false
    }else{
        aboba=true
        order_access=true
    }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFF121215),
        bottomBar = { BottomMenu(selected = 2) },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text(
                text = "Корзина",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFF2F2F2)
            )
            Text(
                text = "Товаров в Корзине: ${products.size}",
                color = Color(0xFFA0A0A8)
            )
            Spacer(Modifier.height(16.dp))

            if (aboba) {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(products, key = { it.id }) { product ->
                        ProductCard2(
                            product = product,
                            onDelete = {
                                val qantity = ShopStorage.getQuanity(product.id)
                                ShopStorage.deleteCart(product)
                                scope.launch {
                                    val result = snackbarHostState.showSnackbar(
                                        message = "Товар удален",
                                        actionLabel = "Отменить",
                                        duration = SnackbarDuration.Long
                                    )
                                    if (result == SnackbarResult.ActionPerformed) {
                                        if (ShopStorage.cart.none { it.id == product.id }) {
                                            ShopStorage.addCart(product)
                                            ShopStorage.quanity[product.id] = qantity
                                        }
                                    }
                                }
                            }
                        )
                    }
                }
            } else {
                Box(modifier = Modifier.weight(1f)) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.cart),
                            contentDescription = "Cart",
                            modifier = Modifier.size(100.dp),
                            tint = Color(0xFF55555A)
                        )
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = "Пока товаров нету",
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                            color = Color(0xFFF2F2F2),
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Нажмите на 'купить', чтобы добавить в корзину",
                            fontWeight = FontWeight.Light,
                            color = Color(0xFFA0A0A8),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            HorizontalDivider(color = Color(0xFF2C2C32))
            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "ИТОГО:",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFF2F2F2)
                )
                Text(
                    text = "${products.sumOf { it.price * ShopStorage.getQuanity(it.id) }} руб",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4CAF50)
                )
            }

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = { showDialogTrans = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2E7D32),
                    contentColor = Color.White
                ),
                enabled = order_access
            ) {
                Text("Оформить заказ", fontSize = 18.sp)
            }
        }

        if (showDialogTrans) {
            AlertDialog(
                onDismissRequest = { showDialogTrans = false },
                containerColor = Color(0xFF1E1E22),
                titleContentColor = Color(0xFFF2F2F2),
                textContentColor = Color(0xFFA0A0A8),
                title = {
                    Text("Подтвердить оформление заказа")
                },
                text = {
                    Text("Вы уверены, что хотите оформить заказ?")
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            val intent = Intent(context, OrderActivity::class.java)
                            context.startActivity(intent)
                            showDialogTrans = false
                        }
                    ) {
                        Text("Подтвердить", color = Color(0xFF4CAF50))
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = { showDialogTrans = false }
                    ) {
                        Text("Отмена", color = Color(0xFFA0A0A8))
                    }
                }
            )
        }
    }
}


@Composable
fun ProductCard2(product: Product, onDelete: () -> Unit) {
    val quantity = ShopStorage.getQuanity(product.id)
    var showDialog by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E1E22)
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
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

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = product.name,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFF2F2F2)
                    )

                    Text(
                        text = product.description,
                        color = Color(0xFFA0A0A8)
                    )

                    Text(
                        text = "${product.price * quantity} руб",
                        color = Color(0xFF4CAF50),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                IconButton(onClick = { showDialog = true }) {
                    Icon(
                        painter = painterResource(R.drawable.baseline_delete_24),
                        contentDescription = "Удалить из корзины",
                        tint = Color(0xFFEF5350)
                    )
                }
            }

            Spacer(Modifier.height(12.dp))
            HorizontalDivider(color = Color(0xFF2C2C32))
            Spacer(Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Количество",
                    color = Color(0xFFA0A0A8)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TextButton(
                        enabled = quantity > 1,
                        onClick = { ShopStorage.decrease(product.id) },
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = Color(0xFFF2F2F2),
                            disabledContentColor = Color(0xFF55555A)
                        )
                    ) {
                        Text("-", fontSize = 24.sp)
                    }
                    Text(
                        text = "$quantity",
                        color = Color(0xFFF2F2F2),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    TextButton(
                        onClick = { ShopStorage.increase(product.id) },
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = Color(0xFF4CAF50)
                        )
                    ) {
                        Text("+", fontSize = 20.sp)
                    }
                }
            }

            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    containerColor = Color(0xFF1E1E22),
                    titleContentColor = Color(0xFFF2F2F2),
                    textContentColor = Color(0xFFA0A0A8),
                    title = {
                        Text("Удаление товара")
                    },
                    text = {
                        Text("Вы уверены, что хотите удалить товар ${product.name}?")
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                onDelete()
                                showDialog = false
                            }
                        ) {
                            Text("Удалить", color = Color(0xFFEF5350))
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { showDialog = false }) {
                            Text("Не удалять", color = Color(0xFFA0A0A8))
                        }
                    }
                )
            }
        }
    }
}