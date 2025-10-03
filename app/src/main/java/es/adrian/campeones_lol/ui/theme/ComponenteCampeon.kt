package es.adrian.campeones_lol.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import es.adrian.campeones_lol.R

@Composable
fun crearComponenteCampeon(
    modifier: Modifier = Modifier,
    campeon : Campeon
){
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ){
        AsyncImage(
            model = campeon.imagen,
            modifier = Modifier.size(60.dp).clip(CircleShape),
            contentScale = ContentScale.Crop,
            contentDescription = stringResource(R.string.ImagenMessage) + campeon.nombre
        )



        Column (
            verticalArrangement = Arrangement.SpaceEvenly,
        ){
            Text(campeon.nombre)
            Text(campeon.titulo)
        }

    }
}