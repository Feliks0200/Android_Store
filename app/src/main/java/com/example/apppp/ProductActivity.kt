package com.example.apppp

import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apppp.ui.theme.APPPPTheme

class ProductActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val name=intent.getStringExtra("name")?:""
        setContent {
            APPPPTheme {
                ProductScreen(name,
                    onBack = {
                        finish()
                    })
            }
        }
    }
}

@Composable
fun ProductScreen(name:String,onBack:()-> Unit) {
    Column(modifier = Modifier.fillMaxSize().safeDrawingPadding().padding(16.dp)) {
        Text(text="Информация о товаре($name)",
            fontSize=20.sp,
            fontWeight = FontWeight.Bold
        )
        Button(onClick={onBack()}){Text("Назад")}
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview5() {
    APPPPTheme {
        ProductScreen("aboba",{})
    }
}