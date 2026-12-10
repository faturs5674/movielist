package com.fatur.sinemalist.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fatur.sinemalist.data.model.Genre
import com.fatur.sinemalist.ui.theme.SurfaceVariant
import com.fatur.sinemalist.ui.theme.TextPrimary
import com.fatur.sinemalist.ui.theme.TextSecondary

@Composable
fun GenreCard(
    genre:Genre,
    onClick:()-> Unit
){
    Box(
        modifier = Modifier.fillMaxWidth().height(110.dp).background(
            SurfaceVariant, RoundedCornerShape(14.dp)
        ).clickable { onClick() }.padding(16.dp),
        contentAlignment = Alignment.CenterStart
    ){
        Column {
            Text(
                text = genre.name,
                color = TextPrimary,
                fontSize = 18.sp
            )
            Spacer(modifier =Modifier.height(6.dp))

            Text(
                text ="Explore movies",
                color = TextSecondary,
                fontSize = 12.sp
            )
        }
    }
}