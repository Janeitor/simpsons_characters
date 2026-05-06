package components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

/**
 * Componente de tarjeta para mostrar información de un personaje.
 *
 * @param name Nombre del personaje
 * @param occupation Ocupación o descripción corta
 * @param quote Frase célebre
 * @param imageUrl URL de la imagen (usando Coil)
 * @param modifier Modificador para márgenes o tamaños externos
 */
@Composable
fun CharacterCard(
    name: String,
    occupation: String,
    quote: String,
    imageUrl: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically)
        {
            // Imagen del personaje con Coil
            AsyncImage(
                model = imageUrl,
                contentDescription = "Imagen de $name",
                modifier = Modifier
                    .size(110.dp) // Tamaño cuadrado y más pequeño
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFE3F2FD)), // Fondo por si la imagen tarda en cargar
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp)) // Espacio entre imagen y texto

            Column(
                modifier = Modifier.weight(1f)
            ) {
                // Nombre
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = Color.Black
                )

                // Ocupación
                Text(
                    text = "Ocupación: $occupation",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,

                )

                Spacer(modifier = Modifier.height(8.dp))

                // Cuadro de la frase (Quote)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = Color(0xFFF5F5F5), RoundedCornerShape(8.dp))// Gris muy clarito
                        .padding(8.dp)
                   ) {
                    Text(
                        text = "\"$quote\"",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.DarkGray
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CharacterCardPreview() {
    CharacterCard(
        name = "Homer Simpson",
        occupation = "Inspector de Seguridad Nuclear",
        quote = "¡D'oh!",
        imageUrl = "https://ejemplo.com/homer.png" // En el preview no cargará la URL real sin internet
    )
}