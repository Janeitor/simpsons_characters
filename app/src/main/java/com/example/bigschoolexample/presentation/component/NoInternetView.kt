package com.example.bigschoolexample.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Vista que se muestra cuando no hay conexión a internet o hay un error de carga.
 * Utiliza un tono sarcástico al estilo de Los Simpson.
 *
 * @param onRetry Callback que se ejecuta al pulsar el botón de reintentar
 * @param modifier Modificador para el contenedor
 */
@Composable
fun NoInternetView(
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFFFEBEE)) // Fondo rosado/rojo muy claro
            .padding(start = 4.dp) // Para el borde lateral rojo
            .background(Color(0xFFD32F2F)) // El borde lateral rojo oscuro
            .padding(start = 4.dp) // Espacio para que se vea el borde
            .background(Color(0xFFFFEBEE)) // Volvemos al fondo claro
            .padding(16.dp)
    ) {
        Column {
            Row(
                verticalAlignment = Alignment.Top,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = "Alerta",
                    tint = Color(0xFFD32F2F),
                    modifier = Modifier.size(32.dp)
                )
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column {
                    Text(
                        text = "¡D'oh! Error de conexión",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFB71C1C)
                        )
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Text(
                        text = "Parece que el sistema de Springfield ha fallado (otra vez). Ni siquiera una rosquilla puede arreglar esto. Verifica tu internet antes de que el Sr. Burns se entere.",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Color(0xFFD32F2F),
                            lineHeight = 20.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onRetry,
                modifier = Modifier.align(Alignment.End),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFD32F2F),
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(text = "Reintentar")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NoInternetViewPreview() {
    Box(modifier = Modifier.padding(16.dp)) {
        NoInternetView(onRetry = {})
    }
}
