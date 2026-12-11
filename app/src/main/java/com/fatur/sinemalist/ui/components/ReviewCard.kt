package com.fatur.sinemalist.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.fatur.sinemalist.data.model.Review
import androidx.compose.runtime.*

@Composable
fun ReviewCard(review: Review) {
    var isExpanded by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .background(
                Color(0xFF161B22),
                RoundedCornerShape(12.dp)
            )
            .padding(16.dp)
    ) {
        Text(
            text = review.author,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = review.createdAt.take(10),
            color = Color.Gray,
            style = MaterialTheme.typography.labelSmall
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = review.content,
            color = Color.LightGray,
            maxLines = if (isExpanded) Int.MAX_VALUE else 4,
            style = MaterialTheme.typography.bodyMedium
        )

        if (review.content.length > 150) {
            Text(
                text = if (isExpanded) "Show Less" else "Read More",
                color = Color(0xFFFFB547),
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier
                    .clickable {
                        isExpanded = !isExpanded
                    }
                    .padding(top = 8.dp)
            )
        }
    }
}