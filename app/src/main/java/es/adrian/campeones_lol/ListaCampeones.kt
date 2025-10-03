package es.adrian.campeones_lol

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import es.adrian.campeones_lol.ui.theme.Campeon
import es.adrian.campeones_lol.ui.theme.crearComponenteCampeon

var campeones = listOf(
    Campeon("annie", "La Hija de la Oscuridad", "https://cmsassets.rgpub.io/sanity/images/dsfx7636/game_data_live/220684b035ca0a0dc0d93c17ee058872d7c2a4e9-496x560.jpg?auto=format&fit=fill&q=80&w=415"),
    Campeon("diana", "El Desdén de la Luna", "https://cmsassets.rgpub.io/sanity/images/dsfx7636/game_data_live/f7ad13d4cc98803ddfcf53c008a1a102b8e0f1a7-496x560.jpg?auto=format&fit=fill&q=80&w=496"),
    Campeon("Fizz", "El Gamberro de las Mareas", "https://cmsassets.rgpub.io/sanity/images/dsfx7636/game_data_live/d62b56e6f606e6e225a59879be46e0903a973dd0-496x560.jpg?auto=format&fit=fill&q=80&w=496"),
    Campeon("David Larrubia", "La cabra", "https://statics-maker.llt-services.com/mga/images/2025/07/22/xlarge/d92e2b58-461b-4931-9c81-1b938cd9802e-241.png"),
    Campeon("Irelia", "la Danza de las Cuchillas", "https://cmsassets.rgpub.io/sanity/images/dsfx7636/game_data_live/baa25073a0560dbfffa5fafa9eeebe3bd27c4206-496x560.jpg?auto=format&fit=fill&q=80&w=496"),
    Campeon("Leona","El Amanecer Radiante","https://cmsassets.rgpub.io/sanity/images/dsfx7636/game_data_live/ca5514aba585f54d0f193189d5be105a3b2bc510-496x560.jpg?auto=format&fit=fill&q=80&w=496"),
    Campeon("Mordekaiser", "La Pesadilla de Hierro", "https://cmsassets.rgpub.io/sanity/images/dsfx7636/game_data_live/1b94f6681d951a6618b4c2db1cc93825af1422eb-496x560.jpg?auto=format&fit=fill&q=80&w=496"),
    Campeon("Neeko","La Camaleona Curiosa","https://cmsassets.rgpub.io/sanity/images/dsfx7636/game_data_live/19bcf3f8a2ef5006235be5b9c35931f323a03620-496x560.jpg?auto=format&fit=fill&q=80&w=415"),
    Campeon("Senna", "La redentora", "https://cmsassets.rgpub.io/sanity/images/dsfx7636/game_data_live/719125ca9f21739ccb8d1a1fae91d7c943fe79dc-496x560.jpg?auto=format&fit=fill&q=80&w=496"),
    Campeon("Taric", "El Escudo de Valoran", "https://cmsassets.rgpub.io/sanity/images/dsfx7636/game_data_live/bb1089300ccc01a26cfaeb516f139344971827fa-496x560.jpg?auto=format&fit=fill&q=80&w=496"),
    Campeon("Teemo", "El explorador veloz", "https://cmsassets.rgpub.io/sanity/images/dsfx7636/game_data/64438d63b60f942297a010bf34ac30c2162ce98b-496x560.jpg?auto=format&fit=fill&q=80&w=496"),
    Campeon("Vi", "La Agente de Piltover", "https://cmsassets.rgpub.io/sanity/images/dsfx7636/game_data_live/1d86e26e1b6ec9840b60d9386ae330d6eceacbf0-496x560.jpg?auto=format&fit=fill&q=80&w=496"),
    Campeon("Ziggs", "El Experto en Hexplosivos", "https://cmsassets.rgpub.io/sanity/images/dsfx7636/game_data_live/78698b396af1dad5be4a076d1272025032b954f4-496x560.jpg?auto=format&fit=fill&q=80&w=496")
)

@Composable
fun ListaCampeones(
    modifier : Modifier = Modifier
){
    LazyColumn(
        modifier = modifier
    ) {
        items(
            campeones,
        ){
            campeon -> crearComponenteCampeon(
                campeon = campeon,
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = colorResource(R.color.black),
                        shape = RoundedCornerShape(40.dp)
                    )
            )
        }
    }
}
