package com.example.topplaygroundcompose.ui.matchdetail

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ElevatedCard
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
import com.example.topplaygroundcompose.data.model.MatchDetail
import com.example.topplaygroundcompose.ui.common.formatDuration
import com.example.topplaygroundcompose.ui.common.formatScore
import com.example.topplaygroundcompose.ui.common.formatStartTime
import com.example.topplaygroundcompose.ui.common.winnerTextRes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatchDetailScreen(
    state: MatchDetailUiState,
    isSaved: Boolean,
    onBack: () -> Unit,
    onRefresh: () -> Unit,
    onToggleSave: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(R.string.match_details_title))
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.action_back)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onToggleSave, enabled = state.match != null) {
                        Icon(
                            imageVector = if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = stringResource(R.string.action_save_match)
                        )
                    }
                }
            )
        }
    ) { padding ->
        when {
            state.isLoading -> MatchDetailLoading(modifier = Modifier.padding(padding))
            state.errorMessageResId != null -> MatchDetailError(
                messageResId = state.errorMessageResId,
                onRetry = onRefresh,
                modifier = Modifier.padding(padding)
            )
            else -> state.match?.let { match ->
                MatchDetailContent(
                    match = match,
                    isSaved = isSaved,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp)
                )
            }
        }
    }
}

@Composable
private fun MatchDetailLoading(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun MatchDetailError(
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
private fun MatchDetailContent(
    match: MatchDetail,
    isSaved: Boolean,
    modifier: Modifier = Modifier
) {
    val radiantFallback = stringResource(R.string.team_radiant_default)
    val direFallback = stringResource(R.string.team_dire_default)
    val placeholderValue = stringResource(R.string.value_placeholder)
    val durationPlaceholder = stringResource(R.string.duration_placeholder)

    val radiantName = match.radiantName?.takeIf { it.isNotBlank() } ?: radiantFallback
    val direName = match.direName?.takeIf { it.isNotBlank() } ?: direFallback
    val durationText = match.durationSeconds?.let { formatDuration(it) } ?: durationPlaceholder
    val startTimeText = match.startTimeEpochSeconds?.let { formatStartTime(it) } ?: placeholderValue
    val leagueText = match.leagueName?.takeIf { it.isNotBlank() } ?: placeholderValue
    val avgMmrText = match.averageMmr?.toString() ?: placeholderValue
    val gameModeText = match.gameMode?.toString() ?: placeholderValue
    val lobbyTypeText = match.lobbyType?.toString() ?: placeholderValue
    val winnerText = stringResource(winnerTextRes(match.radiantWin))
    val scorePlaceholder = stringResource(R.string.score_placeholder)

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = radiantName,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = direName,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = formatScore(match.radiantScore, match.direScore, scorePlaceholder),
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = winnerText,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InfoRow(
                    label = stringResource(R.string.match_duration),
                    value = durationText
                )
                InfoRow(
                    label = stringResource(R.string.match_start_time),
                    value = startTimeText
                )
                InfoRow(
                    label = stringResource(R.string.match_league),
                    value = leagueText
                )
                InfoRow(
                    label = stringResource(R.string.match_avg_mmr),
                    value = avgMmrText
                )
                InfoRow(
                    label = stringResource(R.string.match_game_mode),
                    value = gameModeText
                )
                InfoRow(
                    label = stringResource(R.string.match_lobby_type),
                    value = lobbyTypeText
                )
                match.replayUrl?.let { url ->
                    InfoRow(
                        label = stringResource(R.string.match_replay),
                        value = url
                    )
                }
            }
        }

        Text(
            text = if (isSaved) stringResource(R.string.match_saved_hint) else stringResource(R.string.match_unsaved_hint),
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun InfoRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(text = label, style = MaterialTheme.typography.labelMedium)
        Text(text = value, style = MaterialTheme.typography.bodyLarge)
    }
}

