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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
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
import com.example.bigschoolexample.ui.theme.BigSchoolExampleTheme
import components.CharacterCard
import components.CharactersSearchHeader
import components.CharactersSearchHeaderPreview
import components.SimpsonSearchBar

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
fun HomeScreen(modifier : Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Gray)
    ) {
        CharactersSearchHeaderPreview()

        var myQuery:String by remember { mutableStateOf( value = "Janaeitor")}
        CharactersSearchHeader("Simpsons","Busca tu personaje", myQuery, {newQuery -> myQuery = newQuery})


        SimpsonSearchBar(query = myQuery, onQueryChange =  { newQuery ->
            myQuery = newQuery
        })
        CharacterCard(
            name = "Maggie",
            occupation = "Bebecito",
            quote = "chupa chupete",
            imageUrl = "https://cdn.thesimpsonsapi.com/500/character/5.webp",
        )
        CharacterCard(
            name = "Bart / olomeo",
            occupation = "Skater",
            quote = "ayy caramba!!!",
            imageUrl = "https://cdn.thesimpsonsapi.com/500/character/3.webp",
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