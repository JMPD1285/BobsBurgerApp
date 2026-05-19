package com.example.bobsburger.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.bobsburger.viewmodel.CharacterViewModel
import kotlinx.coroutines.launch

@Composable
fun CharacterScreen(viewModel: CharacterViewModel) {

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    val sortedCharacters = viewModel.characters.sortedBy {
        it.name.lowercase()
    }

    val letters = sortedCharacters.map {

        val first = it.name.firstOrNull()?.uppercaseChar()

        if (first != null && first.isLetter()) {
            first.toString()
        } else {
            "#"
        }

    }.distinct()

    // LETRA ACTUAL
    val currentCharacter =
        sortedCharacters
            .getOrNull(listState.firstVisibleItemIndex)

    val currentLetter = run {

        val first =
            currentCharacter
                ?.name
                ?.firstOrNull()
                ?.uppercaseChar()

        if (first != null && first.isLetter()) {
            first.toString()
        } else {
            "#"
        }
    }

    Row(
        modifier = Modifier.fillMaxSize()
    ) {

        // LISTA PRINCIPAL
        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f)
        ) {

            itemsIndexed(sortedCharacters) { _, character ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        AsyncImage(
                            model = character.image,
                            contentDescription = character.name,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp)
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(
                            text = character.name,
                            style =
                                MaterialTheme.typography.titleLarge
                        )

                        Text(
                            text =
                                "Gender: ${character.gender}"
                        )

                        Text(
                            text =
                                "First Episode: ${character.firstEpisode}"
                        )
                    }
                }
            }
        }

        // BARRA LATERAL
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .padding(end = 6.dp),

            verticalArrangement =
                Arrangement.Center,

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            letters.forEach { letter ->

                val isSelected =
                    currentLetter == letter

                Box(
                    contentAlignment = Alignment.Center,

                    modifier = Modifier
                        .padding(3.dp)
                        .size(28.dp)

                        .background(
                            color =
                                if (isSelected)
                                    Color.Blue
                                else
                                    Color.Transparent,

                            shape = CircleShape
                        )

                        .clickable {

                            val targetIndex =
                                sortedCharacters.indexOfFirst {

                                    val first =
                                        it.name.firstOrNull()
                                            ?.uppercaseChar()

                                    if (first != null &&
                                        first.isLetter()
                                    ) {
                                        first.toString() == letter
                                    } else {
                                        "#" == letter
                                    }
                                }

                            if (targetIndex >= 0) {

                                coroutineScope.launch {

                                    listState.scrollToItem(
                                        targetIndex
                                    )
                                }
                            }
                        }
                ) {

                    Text(
                        text = letter,

                        color =
                            if (isSelected)
                                Color.White
                            else
                                Color.Gray
                    )
                }
            }
        }
    }
}