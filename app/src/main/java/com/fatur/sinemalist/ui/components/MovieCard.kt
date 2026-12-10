package com.fatur.sinemalist.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.fatur.sinemalist.data.Movie
import com.fatur.sinemalist.ui.theme.Primary
import com.fatur.sinemalist.ui.theme.TextPrimary
import com.fatur.sinemalist.ui.theme.TextSecondary

@Composable
fun MovieCard(
    movie:Movie,
    onClick:() -> Unit
){
    Column (modifier = Modifier.fillMaxWidth().clickable { onClick() }){
        AsyncImage(
            model = movie.poster,
            contentDescription = movie.title,
            modifier = Modifier.fillMaxWidth().height(220.dp).clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text=movie.title,
            color = TextPrimary,
            fontSize = 14.sp,
            maxLines = 1
        )
        Spacer(modifier = Modifier.height(4.dp))

        Row (
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            Text(
                text = movie.year,
                color = TextSecondary,
                fontSize = 12.sp
            )

            Text(
                text = "* ${movie.rating}",
                color = Primary,
                fontSize = 12.sp
            )
        }
    }
}