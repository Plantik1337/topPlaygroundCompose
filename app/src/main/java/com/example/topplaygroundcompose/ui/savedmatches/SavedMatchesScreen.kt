package com.example.topplaygroundcompose.ui.savedmatches

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.topplaygroundcompose.R
import com.example.topplaygroundcompose.ui.common.formatDuration
import com.example.topplaygroundcompose.ui.common.formatScore
import com.example.topplaygroundcompose.ui.common.formatStartTime
import com.example.topplaygroundcompose.ui.components.MatchCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedMatchesScreen(
    state: SavedMatchesUiState,
    onBack: () -> Unit,
    onMatchSelected: (Long) -> Unit,
    onDelete: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.saved_matches_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.action_back)
                        )
                    }
                }
            )
        }
    ) { padding ->
        if (state.matches.isEmpty()) {
            EmptyState(modifier = Modifier.padding(padding))
        } else {
            val radiantFallback = stringResource(R.string.team_radiant_default)
            val direFallback = stringResource(R.string.team_dire_default)
            val placeholderValue = stringResource(R.string.value_placeholder)
            val durationPlaceholder = stringResource(R.string.duration_placeholder)
            val scorePlaceholder = stringResource(R.string.score_placeholder)
            val separator = stringResource(R.string.text_separator)

            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(state.matches, key = { it.matchId }) { match ->
                    val radiantName = match.radiantName?.takeIf { it.isNotBlank() } ?: radiantFallback
                    val direName = match.direName?.takeIf { it.isNotBlank() } ?: direFallback
                    val durationText = match.durationSeconds?.let { formatDuration(it) } ?: durationPlaceholder
                    val startTimeText = match.startTimeEpochSeconds?.let { formatStartTime(it) } ?: placeholderValue
                    val extraInfo = buildString {
                        append(startTimeText)
                        match.leagueName?.takeIf { it.isNotBlank() }?.let { league ->
                            append(separator)
                            append(league)
                        }
                    }

                    MatchCard(
                        radiantName = radiantName,
                        direName = direName,
                        score = formatScore(match.radiantScore, match.direScore, scorePlaceholder),
                        metaInfo = durationText,
                        extraInfo = extraInfo,
                        trailingContent = {
                            TextButton(onClick = { onDelete(match.matchId) }) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = stringResource(R.string.action_delete)
                                )
                                Text(
                                    text = stringResource(R.string.action_delete),
                                    modifier = Modifier.padding(start = 4.dp)
                                )
                            }
                        },
                        onClick = { onMatchSelected(match.matchId) }
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.saved_matches_empty),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

