package com.example.lab2_mobile.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab2_mobile.R
import com.example.lab2_mobile.artspace.data.Artwork
import com.example.lab2_mobile.artspace.viewmodel.ArtSpaceViewModel
import androidx.compose.ui.text.style.TextAlign

@Composable
fun ArtSpaceScreen(
    viewModel: ArtSpaceViewModel = viewModel()
) {
    val artwork = viewModel.currentArtwork
    val isPreviousEnabled = viewModel.isPreviousEnabled
    val isNextEnabled = viewModel.isNextEnabled

    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE

    if (isLandscape) {
        LandscapeLayout(
            artwork = artwork,
            isPreviousEnabled = isPreviousEnabled,
            isNextEnabled = isNextEnabled,
            onPrevious = { viewModel.previousArtwork() },
            onNext = { viewModel.nextArtwork() }
        )
    } else {
        PortraitLayout(
            artwork = artwork,
            isPreviousEnabled = isPreviousEnabled,
            isNextEnabled = isNextEnabled,
            onPrevious = { viewModel.previousArtwork() },
            onNext = { viewModel.nextArtwork() }
        )
    }
}

@Composable
fun PortraitLayout(
    artwork: Artwork,
    isPreviousEnabled: Boolean,
    isNextEnabled: Boolean,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    val imageDescription = stringResource(artwork.titleResId)
    val previousButtonDescription = stringResource(R.string.button_previous)
    val nextButtonDescription = stringResource(R.string.button_next)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Card(
            modifier = Modifier
                .weight(2f)
                .fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = artwork.imageResId),
                contentDescription = imageDescription,
                modifier = Modifier
                    .fillMaxSize()
                    .semantics { contentDescription = imageDescription },
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = stringResource(artwork.titleResId),
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.fillMaxWidth(), // Добавлено
                    textAlign = TextAlign.Center        // Добавлено для явного центрирования текста
                )

                Text(
                    text = stringResource(artwork.artistResId),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth(), // Добавлено
                    textAlign = TextAlign.Center        // Добавлено
                )

                Text(
                    text = stringResource(artwork.yearResId),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.fillMaxWidth(), // Добавлено
                    textAlign = TextAlign.Center        // Добавлено
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = onPrevious,
                enabled = isPreviousEnabled,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
                    .semantics { contentDescription = previousButtonDescription }
            ) {
                Text(stringResource(R.string.button_previous))
            }
            Button(
                onClick = onNext,
                enabled = isNextEnabled,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 8.dp)
                    .semantics { contentDescription = nextButtonDescription }
            ) {
                Text(stringResource(R.string.button_next))
            }
        }
    }
}

@Composable
fun LandscapeLayout(
    artwork: Artwork,
    isPreviousEnabled: Boolean,
    isNextEnabled: Boolean,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    val imageDescription = stringResource(artwork.titleResId)
    val previousButtonDescription = stringResource(R.string.button_previous)
    val nextButtonDescription = stringResource(R.string.button_next)

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        ) {
            Image(
                painter = painterResource(id = artwork.imageResId),
                contentDescription = imageDescription,
                modifier = Modifier
                    .fillMaxSize()
                    .semantics { contentDescription = imageDescription },
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = stringResource(artwork.titleResId),
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = stringResource(artwork.artistResId),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = stringResource(artwork.yearResId),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = onPrevious,
                    enabled = isPreviousEnabled,
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp)
                        .semantics { contentDescription = previousButtonDescription }
                ) {
                    Text(stringResource(R.string.button_previous))
                }
                Button(
                    onClick = onNext,
                    enabled = isNextEnabled,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp)
                        .semantics { contentDescription = nextButtonDescription }
                ) {
                    Text(stringResource(R.string.button_next))
                }
            }
        }
    }
}