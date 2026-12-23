package com.example.apppp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apppp.Profil_Screen.ProfileActivity
import com.example.apppp.ui.theme.APPPPTheme

class OrderActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APPPPTheme {
                OrderMenu()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun OrderMenu(){
    val context = LocalContext.current
    var isDelivery by remember { mutableStateOf(false) }
    val  phoneuser = rememberTextFieldState()
    val  emailuser = rememberTextFieldState()
    var statusButton  by rememberSaveable {mutableIntStateOf(0)  }
    var shopAddress by rememberSaveable { mutableStateOf("")}
    var homeAddress by rememberSaveable { mutableStateOf("")}
    Scaffold(
        modifier = Modifier.fillMaxSize(),

    ) {innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize()
                .background(color = Color(0xFF141414)
                )
        ) {
            Column(modifier = Modifier
                .padding(innerPadding)
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth()
                    ,

                    ){

                    Row() {
                        Icon(
                            painter = painterResource(R.drawable.white_left_row),
                            contentDescription = null,
                            modifier = Modifier.size(35.dp)
                                .clickable{
                                    val intent = Intent(context, CartActivity::class.java)
                                    context.startActivity(intent)
                                },
                            tint = Color.White

                        )

                        Text("Оформление заказа",
                            fontSize = 30.sp,
                            modifier = Modifier.padding(start = 25.dp),
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
                Box(modifier = Modifier.padding(top = 10.dp, start = 15.dp)) {
                    Text("1. Данные покупателя",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,)
                }
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 15.dp, end = 15.dp , top = 10.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF1E1E1E),
                    )
                ) { Column() {
                            TextField(
                                state = phoneuser,
                                placeholder = { Text("Номер телефона", color = Color(0xFF807C7C)) },
                                shape =  RoundedCornerShape(20.dp),
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color(0xFF525151),
                                    unfocusedContainerColor = Color(0xFF525151),
                                    ),
                                modifier = Modifier.padding(start = 40.dp , top = 10.dp)
                            )

                            TextField(
                                state = emailuser,
                                placeholder = { Text("Ваш email", color = Color(0xFF807C7C)) },
                                shape =  RoundedCornerShape(20.dp),
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color(0xFF525151),
                                    unfocusedContainerColor = Color(0xFF525151),
                                ),
                                modifier = Modifier.padding(start = 40.dp , bottom = 10.dp)
                                    .padding(top = 10.dp)
                            )
                        }
                }



                  Column(
                      modifier = Modifier

                          .padding(16.dp),
                      verticalArrangement = Arrangement.spacedBy(16.dp)
                  ) {
                      Text("2.Способ получение",
                          color = Color.White,
                          fontSize = 20.sp,
                          fontWeight = FontWeight.Bold,
                          modifier = Modifier.padding(start = 15.dp))

                      Row() {

                            TabButton(
                                text = "Самовывоз",
                                Selected = statusButton == 0,
                                onClick = { statusButton= 0 },
                                modifier = Modifier.weight(1f)
                            )

                          TabButton(
                              text = "Доставка",
                              Selected = statusButton == 1,
                              onClick = { statusButton= 1 },
                              modifier = Modifier.weight(1f),
                          )

                          TabButton(
                              text = "Пункт выдачи",
                              Selected = statusButton == 2,
                              onClick = { statusButton= 2 },
                              modifier = Modifier.weight(1f),
                          )


                          }


                      if (statusButton == 0){
                          Text("Ближайший к вам адрес магазина поставлен по умолчанию",
                              color = Color.White,
                              fontWeight = FontWeight.Bold)

                          Text("3.Способ оплаты",
                              color = Color.White,
                              fontSize = 20.sp,
                              fontWeight = FontWeight.Bold,
                              modifier = Modifier.padding(start = 15.dp))

                          Column(
                              modifier = Modifier,
                              verticalArrangement = Arrangement.spacedBy(16.dp)
                          ) {


                              Row() {
                                  TabButton(
                                      text = "Онлайн",
                                      Selected = statusButton == 0,
                                      onClick = { statusButton= 0 },
                                      modifier = Modifier.weight(1f)
                                  )

                                  TabButton(
                                      text = "При получении",
                                      Selected = statusButton == 1,
                                      onClick = { statusButton= 1},
                                      modifier = Modifier.weight(1f)
                                  )

                                  TabButton(
                                      text = "В кредит",
                                      Selected = statusButton == 2,
                                      onClick = { statusButton= 2},
                                      modifier = Modifier.weight(1f)
                                  )
                              }
                          }

                      }

                      if (statusButton == 1){
                          OutlinedTextField(
                              value = homeAddress,
                              onValueChange = { homeAddress = it },
                              label = { Text("Введите ваш адрес") },
                              modifier = Modifier.fillMaxWidth(),
                              shape = RoundedCornerShape(14.dp)
                          )
                          Text("3.Способ оплаты",
                              color = Color.White,
                              fontSize = 20.sp,
                              fontWeight = FontWeight.Bold,
                              modifier = Modifier.padding(start = 15.dp))



                      }

                      if (statusButton == 2){
                          Text("Ближайший к вам адрес пункта выдачи поставлен по умолчанию",
                              color = Color.White,
                              fontWeight = FontWeight.Bold)
                          Text("3.Способ оплаты",
                              color = Color.White,
                              fontSize = 20.sp,
                              fontWeight = FontWeight.Bold,
                              modifier = Modifier.padding(start = 15.dp))
                      }



                  }



                }

            }
        }

    }



@Composable
fun TabButton(text: String, Selected: Boolean, onClick: () -> Unit ,  modifier: Modifier = Modifier ) {
    Box(
        modifier = modifier

            .clip(RoundedCornerShape(10.dp))
            .background(if (Selected) Color.White else Color.Transparent)
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (Selected) Color.Black else Color(0xFF777777),
            fontWeight = if (Selected) FontWeight.Bold else FontWeight.Normal,
            fontSize = 14.sp
        )
    }
}
