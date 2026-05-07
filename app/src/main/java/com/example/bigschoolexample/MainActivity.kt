package com.example.bigschoolexample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
        var myQuery by remember { mutableStateOf("") }
        
        CharactersSearchHeader(
            title = "Simpsons",
            subtitle = "Busca tu personaje",
            searchQuery = myQuery,
            onQueryChange = { newQuery -> 
                myQuery = newQuery
                viewModel.searchCharacters(newQuery)
            }
        )

        if (uiState.isLoading && uiState.characters.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color.Yellow)
            }
        } else if (uiState.error != null && uiState.characters.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = uiState.error!!, color = Color.Red)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(uiState.characters.size) { index ->
                    val character = uiState.characters[index]
                    
                    // Trigger loading more when reaching the end
                    if (index >= uiState.characters.size - 1 && !uiState.isLoading && !uiState.endReached && myQuery.isEmpty()) {
                        viewModel.getCharacters()
                    }

                    CharacterCard(
                        name = character.name,
                        occupation = character.occupation,
                        quote = character.phrase,
                        imageUrl = character.imageUrl
                    )
                }

                if (uiState.isLoading) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = Color.Yellow)
                        }
                    }
                }
            }
        }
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