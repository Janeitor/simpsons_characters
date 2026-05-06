package com.example.bigschoolexample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bigschoolexample.presentation.viewmodel.SimpsonViewModel
import com.example.bigschoolexample.ui.theme.BigSchoolExampleTheme
import com.example.bigschoolexample.presentation.component.CharacterCard
import com.example.bigschoolexample.presentation.component.CharactersSearchHeader
import com.example.bigschoolexample.presentation.component.SimpsonSearchBar

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BigSchoolExampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen(Modifier.padding(paddingValues = innerPadding))
                }
            }
        }
    }
}
@Preview (showSystemUi = true)
@Composable
fun HomeScreen(
    modifier : Modifier = Modifier,
    viewModel: SimpsonViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Gray)
    ) {
        var myQuery:String by remember { mutableStateOf( value = "")}
        
        CharactersSearchHeader(
            title = "Simpsons",
            subtitle = "Busca tu personaje",
            searchQuery = myQuery,
            onQueryChange = { newQuery -> myQuery = newQuery }
        )

        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color.Yellow)
            }
        } else if (uiState.error != null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = uiState.error!!, color = Color.Red)
            }
        } else {
            uiState.character?.let { character ->
                CharacterCard(
                    name = character.name,
                    occupation = character.occupation,
                    quote = character.phrase,
                    imageUrl = character.imageUrl
                )
            }
        }
        
        // Mantener los ejemplos anteriores o quitarlos? El requerimiento pide integrar la llamada.
        // Los dejaré debajo para no romper lo que el usuario tenía.
        
        Text(text = "Ejemplos estáticos:", modifier = Modifier.padding(16.dp), color = Color.White)
        
        CharacterCard(
            name = "Maggie",
            occupation = "Bebecito",
            quote = "chupa chupete",
            imageUrl = "https://cdn.thesimpsonsapi.com/500/character/5.webp",
        )
    }
}


@Composable
fun ColumnExample() {
    Column {
        Text(text = "ejemplo de columnas")
        Row {
            Text(text = "Hola Janeitor")
            Text(text = " y Pepe")
        }
    }
}


@Composable
fun BoxExample() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .width(width = 400.dp)
            .height(height = 200.dp)
            .background(Color.Cyan)
    ) {
        Text(text = "ejemplo de box")
    }
}