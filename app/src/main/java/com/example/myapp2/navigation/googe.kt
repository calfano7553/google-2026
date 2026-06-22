package com.example.myapp2.navigation



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Mic




@Composable
fun googe(details: String, navController: NavHostController) {
    var url by remember { mutableStateOf("") }
    Box(
        modifier = Modifier.fillMaxSize().background(color = Color(0xFF131313)),

    ) {


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally


        ) {
            Spacer(modifier = Modifier.padding(vertical = 8.dp))

            Row(
                modifier = Modifier
                    .background(color = Color.Transparent),
            ) {

                IconButton(
                    onClick = {
                        navController.navigate(mynavfile.LoginScreen)
                    },

                    ) {
                    Icon(
                        imageVector = Icons.Default.Home,
                        contentDescription = "Home Button",
                        tint = Color.White
                    )
                }
                Spacer(modifier = Modifier.padding(horizontal = 90.dp))
                IconButton(
                    onClick = {}
                ) {
                    Icon(
                        imageVector = Icons.Default.AccountCircle,
                        contentDescription = "Home Button",
                        tint = Color.Magenta
                    )
                }
                IconButton(
                    onClick = {}
                ) {
                    Icon(
                        imageVector = Icons.Default.AddCircleOutline,
                        contentDescription = "Home Button",
                        tint = Color.White
                    )
                }
                IconButton(
                    onClick = {}
                ) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "Home Button",
                        tint = Color.White
                    )
                }


            }//first
            Spacer(modifier = Modifier.padding(vertical = 12.dp))
            Row(

            ) {
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(color = Color(0xFF4285F4))) { // Blue
                            append("G")
                        }
                        withStyle(SpanStyle(color = Color(0xFFEA4335))) { // Red
                            append("o")
                        }
                        withStyle(SpanStyle(color = Color(0xFFFBBC05))) { // Yellow
                            append("o")
                        }
                        withStyle(SpanStyle(color = Color(0xFF4285F4))) { // Blue
                            append("g")
                        }
                        withStyle(SpanStyle(color = Color(0xFF34A853))) { // Green
                            append("l")
                        }
                        withStyle(SpanStyle(color = Color(0xFFEA4335))) { // Red
                            append("e")
                        }
                    },
                    fontSize = 55.sp,
                    fontWeight = FontWeight.Bold
                )

            }//second
            Spacer(modifier = Modifier.padding(vertical = 20.dp))
            Row(
                modifier = Modifier.background(color = Color(0xFFFFFFFF)),
                verticalAlignment = Alignment.CenterVertically


            ) {
                OutlinedTextField(
                    value = url,
                    onValueChange = { url = it },
                    modifier = Modifier.weight(1f).height(60.dp).background (Color(0xFF131313)),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFF404651),
                        unfocusedContainerColor = Color(0xFF404651),
//                        focusedTextColor = Color.White,
//                        unfocusedTextColor = Color.White

                    ),
                    leadingIcon = {

                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            tint = Color.White

                        )

                    },

                    placeholder = {
                        Text(
                            "Search Google or type URL",
                            fontWeight = FontWeight.Black,
                            fontSize = 15.sp,
                            color = Color.White
                        )
                    },

                    shape = CircleShape,
                    singleLine = true,
                    trailingIcon = {
                        Row() {
                            IconButton(
                                onClick = {},

                                ) {
                                Icon(
                                    imageVector = Icons.Default.Mic,
                                    contentDescription = "mic",
                                    tint = Color.White
                                )

                            }
                            IconButton(
                                onClick = {},

                                ) {
                                Icon(
                                    imageVector = Icons.Default.CameraAlt,
                                    contentDescription = "mic",
                                    tint = Color.White
                                )

                            }

                        }

                    }
                )


//
            }//thirt
            Spacer(modifier = Modifier.padding(vertical = 2.dp))

            Row(
                modifier = Modifier.fillMaxWidth()

            ) {
                Button(
                    onClick = {},
                    modifier = Modifier.weight(.2f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF404651),
                        contentColor = Color.White
                    )


                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "search",

                        )
                    Text(text = "Ai mode")
                }
                Spacer(modifier = Modifier.padding(vertical = 4.dp))
                Button(
                    onClick = {},
                    modifier = Modifier.weight(.2f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF404651),
                        contentColor = Color.White
                    )


                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "incognito",

                        )
                    Text(text = "Incognito")
                }

            }
            Row() {

            }



        }


    }
}
