package com.fatur.sinemalist.ui.screens.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.fatur.sinemalist.data.DummyData
import com.fatur.sinemalist.data.Movie
import com.fatur.sinemalist.ui.theme.Primary
import com.fatur.sinemalist.ui.theme.Surface
import com.fatur.sinemalist.ui.theme.SurfaceVariant
import com.fatur.sinemalist.ui.theme.TextPrimary
import com.fatur.sinemalist.ui.theme.TextSecondary


@Composable
fun MovieDetailScreen(
    movie: Movie,
    onBackClick:()-> Unit
){
    LazyColumn (
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
        contentPadding = PaddingValues(bottom = 32.dp)
    ){
        item {
            Text(
                text = "< Back",
                color = Primary,
                fontSize = 16.sp,
                modifier =Modifier.statusBarsPadding().clickable { onBackClick() }.padding(top = 24.dp, bottom = 20.dp)
            )

            AsyncImage(
                model = movie.poster,
                contentDescription = movie.title,
                modifier = Modifier.fillMaxWidth().height(360.dp).clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = movie.title,
                color = TextPrimary,
                fontSize = 28.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "* ${movie.rating} - ${movie.year}",
                color = Primary,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = movie.overview,
                color = TextSecondary,
                fontSize = 14.sp,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Official Trailer",
                color = TextPrimary,
                fontSize = 20.sp,
            )

            Spacer(modifier = Modifier.height(12.dp))

            Box(modifier =Modifier.fillMaxWidth().height(190.dp).clip(RoundedCornerShape(14.dp)).background(
                SurfaceVariant),
                contentAlignment = androidx.compose.ui.Alignment.Center
                ){
                Text("|> Watch Trailer",  color= Primary, fontSize = 15.sp)
            }
            Spacer(modifier = Modifier.height(28.dp))

            Text("user Reviews", color = TextPrimary, fontSize = 20.sp)

            Spacer(modifier = Modifier.height(16.dp))
        }

        items(DummyData.reviews){
            review -> Column (modifier = Modifier.fillMaxWidth().padding(bottom = 14.dp)
            .clip(RoundedCornerShape(12.dp)).background(Surface).padding(16.dp)){
                Text(text = review.author, color = Primary, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = review.content, color = TextSecondary, fontSize = 14.sp, lineHeight = 21.sp)
        }
        }
    }
}