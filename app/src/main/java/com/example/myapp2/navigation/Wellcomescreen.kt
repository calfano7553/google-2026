package com.example.myapp2.navigation


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController


@Composable
fun Wellcomescreen(myname: String, navController: NavHostController) {
    Column(
        modifier= Modifier
            .fillMaxSize()
            .padding(horizontal = 70.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Spacer(modifier = Modifier.padding(vertical = 7.dp))
        Text(
            text = "Thank you for all And wellcome to my page "


            ,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.padding(vertical = 7.dp))
        Button(
            onClick = {
                navController.navigate(mynavfile.Google(details = ""))

            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                contentColor= Color.White,
                containerColor = Color.Black,

                ),

            ) {
            Text(text = "Next",
                fontSize = 18.sp)
        }
    }

}