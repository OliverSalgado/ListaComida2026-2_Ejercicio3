package com.example.listacomida2026_2.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.listacomida2026_2.Model.Platillo

@Composable
fun MenuCard(platillo: Platillo, modifier: Modifier = Modifier){

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {

        Row(
            modifier = Modifier.padding(16.dp)
        ) {

            Image(
                painter = painterResource(platillo.drawableResourceId),
                contentDescription = null,
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(10.dp))

            Column {

                Text(
                    text = LocalContext.current.getString(platillo.stringResouceId),
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = "Precio: ${platillo.precio}",
                    style = MaterialTheme.typography.bodyMedium
                )

                Text(
                    text = "Oferta: ${platillo.oferta}",
                    color = Color.Blue,
                    modifier = Modifier
                        .padding(top = 25.dp)
                )

            }
        }
    }
}