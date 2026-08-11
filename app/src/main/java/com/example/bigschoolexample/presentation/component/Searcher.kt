package com.example.bigschoolexample.presentation.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Composable principal que representa la cabecera de la vista de personajes.
 *
 * @param title El título principal (ej: "Personajes de Los Simpson")
 * @param subtitle El subtítulo descriptivo
 * @param searchQuery El texto actual en el buscador
 * @param onQueryChange Callback que se ejecuta al escribir en el buscador
 * @param modifier Modificador para ajustar el layout externo
 */
@Composable
fun CharactersSearchHeader(
    title: String,
    subtitle: String,
    searchQuery: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 24.dp, top = 24.dp, bottom = 4.dp), // Corregido y reducido el padding
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Título Principal
        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.ExtraBold,
                fontSize = 32.sp,
                lineHeight = 38.sp
            ),
            textAlign = TextAlign.Center,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(4.dp)) // Reducido de 8.dp a 4.dp

        // Subtítulo
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyLarge,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp)) // Reducido drásticamente de 32.dp a 12.dp

        // Barra de Búsqueda
        SimpsonSearchBar(
            query = searchQuery,
            onQueryChange = onQueryChange,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpsonSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Buscar personajes..."
) {
    TextField(
        value = query,
        onValueChange = onQueryChange,
        textStyle = MaterialTheme.typography.bodyLarge.copy(color = Color.Black), // Forzamos el color negro aquí
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        placeholder = {
            Text(
                text = placeholder,
                color = Color.Gray
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Icono de búsqueda",
                tint = Color.DarkGray
            )
        },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Borrar búsqueda",
                        tint = Color.DarkGray
                    )
                }
            }
        },
        shape = CircleShape,
        colors = TextFieldDefaults.colors(
            focusedTextColor = Color.Black,   // Aseguramos texto negro al escribir
            unfocusedTextColor = Color.Black, // Aseguramos texto negro al estar inactivo
            focusedContainerColor = Color(0xFFE3F2FD),
            unfocusedContainerColor = Color(0xFFE3F2FD),
            disabledContainerColor = Color(0xFFE3F2FD),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            cursorColor = Color.Black
        ),
        singleLine = true
    )
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFBFA)
@Composable
fun CharactersSearchHeaderPreview() {
    MaterialTheme {
        CharactersSearchHeader(
            title = "Personajes de Los Simpson",
            subtitle = "Explora personajes, frases y curiosidades",
            searchQuery = "",
            onQueryChange = {}
        )
    }
}
