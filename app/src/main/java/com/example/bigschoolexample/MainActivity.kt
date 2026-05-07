package com.example.bigschoolexample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bigschoolexample.domain.model.Gender
import com.example.bigschoolexample.presentation.viewmodel.SimpsonViewModel
import com.example.bigschoolexample.ui.theme.BigSchoolExampleTheme
import com.example.bigschoolexample.presentation.component.CharacterCard
import com.example.bigschoolexample.presentation.component.CharactersSearchHeader
import com.example.bigschoolexample.presentation.component.GenderFilterGroup
import com.example.bigschoolexample.presentation.component.NoInternetView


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
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF87CEEB)) // Celeste cielo de los Simpson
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

        GenderFilterGroup(
            selectedGender = uiState.selectedGender,
            onGenderSelected = { viewModel.filterByGender(it) }
        )

        AnimatedContent(
            targetState = uiState,
            transitionSpec = {
                fadeIn(animationSpec = tween(300)) togetherWith fadeOut(animationSpec = tween(300))
            },
            label = "ContentAnimation"
        ) { state ->
            if (state.isLoading && state.characters.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color.Yellow)
                }
            } else if (state.error != null && state.characters.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    NoInternetView(onRetry = { viewModel.getCharacters() })
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(
                        items = state.characters,
                        key = { it.id } // Importante para las animaciones de ítems
                    ) { character ->
                        val index = state.characters.indexOf(character)
                        
                        // Trigger loading more when reaching the end
                        if (index >= state.characters.size - 1 && !state.isLoading && !state.endReached && myQuery.isEmpty()) {
                            viewModel.getCharacters()
                        }

                        CharacterCard(
                            name = character.name,
                            occupation = character.occupation,
                            imageUrl = character.imageUrl,
                            onClick = {
                                val randomQuote = character.phrases.randomOrNull() ?: "No tiene frases"
                                Toast.makeText(context, randomQuote, Toast.LENGTH_LONG).show()
                            },
                            modifier = Modifier.animateItem() // Animación básica de entrada/salida/cambio
                        )
                    }

                    if (state.isLoading) {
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