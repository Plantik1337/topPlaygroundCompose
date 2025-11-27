package com.example.topplaygroundcompose.ui.publicmatches

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.annotation.StringRes
import com.example.topplaygroundcompose.R
import com.example.topplaygroundcompose.ui.common.formatDuration
import com.example.topplaygroundcompose.ui.common.formatScore
import com.example.topplaygroundcompose.ui.common.formatStartTime
import com.example.topplaygroundcompose.ui.components.MatchCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PublicMatchesScreen(
    state: PublicMatchesUiState,
    onRetry: () -> Unit,
    onMatchSelected: (Long) -> Unit,
    onSavedClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.public_matches_title)) },
                actions = {
                    IconButton(onClick = onRetry) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = stringResource(R.string.action_refresh)
                        )
                    }
                    IconButton(onClick = onSavedClick) {
                        Icon(
                            imageVector = Icons.Default.Save,
                            contentDescription = stringResource(R.string.action_saved_matches)
                        )
                    }
                }
            )
        }
    ) { padding ->
        when {
            state.isLoading -> LoadingState(modifier = Modifier.padding(padding))
            state.errorMessageResId != null -> ErrorState(
                messageResId = state.errorMessageResId,
                onRetry = onRetry,
                modifier = Modifier.padding(padding)
            )
            else -> MatchList(
                state = state,
                onMatchSelected = onMatchSelected,
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@Composable
private fun LoadingState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorState(
    @StringRes messageResId: Int,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = stringResource(messageResId), style = MaterialTheme.typography.bodyLarge)
            TextButton(onClick = onRetry) {
                Text(text = stringResource(R.string.action_retry))
            }
        }
    }
}

@Composable
private fun MatchList(
    state: PublicMatchesUiState,
    onMatchSelected: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val radiantFallback = stringResource(R.string.team_radiant_default)
    val direFallback = stringResource(R.string.team_dire_default)
    val placeholderValue = stringResource(R.string.value_placeholder)
    val durationPlaceholder = stringResource(R.string.duration_placeholder)
    val scorePlaceholder = stringResource(R.string.score_placeholder)
    val separator = stringResource(R.string.text_separator)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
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
                onClick = { onMatchSelected(match.matchId) }
            )
        }
    }
}

