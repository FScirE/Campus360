package com.example.campus360.ui.screens

import android.graphics.drawable.Icon
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.foundation.text.appendInlineContent
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.ArrowRight
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.input.pointer.PointerType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.PlaceholderVerticalAlign
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.unit.em
import androidx.navigation.NavDirections
import com.example.campus360.R
import com.example.campus360.domain.graph.Edge
import com.example.campus360.domain.graph.GraphQuery
import com.example.campus360.domain.history.HistoryItem
import com.example.campus360.domain.history.HistoryQuery
import com.example.campus360.domain.history.HistoryQuery.addHistoryItem
import kotlin.math.sign

@Composable
fun NavigationScreen(
    destination: String,
    start: String
) {
    val steps = GraphQuery.navigate(
        fromLocationName = start,
        toLocationName = destination
    )?.plus(null) // Add null for last step
    var counter by remember { mutableIntStateOf(0) }

    // Save to history using HistoryQuery
    val context = LocalContext.current

    if (counter == 0 && steps != null)
        addHistoryItem(
            context,
            HistoryItem(
                fromLocation = start,
                toLocation = destination,
                pathTime = GraphQuery.getPathTime(
                    edges = steps,
                    startIndex = 0,
                )
            )
        )

    if (steps == null) {
        // Error screen

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Error,
                tint = MaterialTheme.colorScheme.secondary,
                contentDescription = "Error",
                modifier = Modifier.size(48.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Navigation Failed",
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
    else {
        // Navigation screen

        val currentStep = steps[counter]

        Column (
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                CurrentStep(
                    destination,
                    start,
                    steps,
                    counter,
                )

                VisualNavigation(
                    currentStep,
                    onForwardStep = { if (counter < steps.count() - 1) counter += 1 },
                    onBackwardStep = { if (counter > 0) counter -= 1 }
                )
            }
        }
    }
}

@Composable
fun CurrentStep(
    goalName: String,
    startName: String,
    steps: List<Edge?>,
    currentStep: Int
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(MaterialTheme.colorScheme.primary)
            .padding(start = 20.dp, end = 20.dp, bottom = 20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = startName,
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.titleMedium
            )

            Icon(
                imageVector = Icons.AutoMirrored.Default.ArrowRight,
                tint = MaterialTheme.colorScheme.onPrimary,
                contentDescription = null
            )

            Text(
                text = goalName,
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.titleMedium
            )
        }

        Spacer(Modifier.height(height = 4.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Step ${currentStep + 1} of ${steps.count()}",
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.labelLarge
            )

            val timeRemaining = GraphQuery.getPathTime(steps, currentStep)
            if (timeRemaining != "") {
                Text(
                    buildAnnotatedString {
                        appendInlineContent("clock")
                        append(" ")
                        append(timeRemaining)
                    },
                    inlineContent = mapOf(
                        "clock" to InlineTextContent(
                            Placeholder(
                                1.em,
                                1.em,
                                PlaceholderVerticalAlign.Center
                            )
                        ) {
                            Icon(
                                Icons.Default.Timer,
                                contentDescription = "Estimated time remaining",
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    ),
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.titleSmall
                )
            }
        }
    }
}

@Composable
fun VisualNavigation(
    currentStep: Edge?,
    onForwardStep: () -> Unit,
    onBackwardStep: () -> Unit
) {
    var drag by remember { mutableFloatStateOf(0f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                top = 24.dp,
                bottom = 18.dp
            )
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onDragEnd = {
                        if (drag > 0)
                            onBackwardStep()
                        else
                            onForwardStep()
                    },
                    onHorizontalDrag = { inputChange, dragAmount ->
                        drag = dragAmount
                    }
                )
            },
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AnimatedContent(
            targetState = currentStep,
            transitionSpec = {
                ContentTransform (
                    targetContentEnter = slideInHorizontally { if (drag > 0) -it else it } + fadeIn(),
                    initialContentExit = slideOutHorizontally { if (drag > 0) it else -it } + fadeOut()
                )
            },
            modifier = Modifier.weight(1f)
        ) { step ->
            Row(
                modifier = Modifier.padding(horizontal = 24.dp)
            ) {
                if (step == null)
                    FinishedNavigationCard()
                else
                    VisualNavigationCard(step)
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        ArrowButtonNavigators(
            onForwardStep = {
                drag = -1f
                onForwardStep()
            },
            onBackwardStep = {
                drag = 1f
                onBackwardStep()
            }
        )
    }
}

@Composable
fun VisualNavigationCard(
    currentStep: Edge
) {
    val painter = painterResource(id = currentStep.drawable.id)
    val description = currentStep.description
    val houseFrom = if (currentStep.fromNode.name == "O") "Outside" else "House ${currentStep.fromNode.name[0]}"
    val floorFrom = if (currentStep.fromNode.name == "O") null else ", floor ${currentStep.fromNode.floor}"
    val houseTo = "House ${currentStep.toNode.name[0]}"
    val floorTo = ", floor ${currentStep.toNode.floor}"

    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxSize()
            .border(
                1.dp,
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(8.dp)
            )
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painter,
                contentDescription = null,
                contentScale = ContentScale.Crop, // or Fit if you want no cropping
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.7f)
            )

            HorizontalDivider(
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth()
            )

            Column(
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .padding(12.dp)
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                Text(
                    text = description,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        buildAnnotatedString {
                            append(houseFrom + (floorFrom ?: ""))
                            append(" ")
                            appendInlineContent("arrow")
                            append(" ")
                            append(houseTo + floorTo)
                        },
                        inlineContent = mapOf(
                            "arrow" to InlineTextContent(
                                Placeholder(
                                    1.em,
                                    1.em,
                                    PlaceholderVerticalAlign.Center
                                )
                            ) {
                                Icon(
                                    Icons.AutoMirrored.Default.ArrowForward,
                                    contentDescription = "to",
                                    tint = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        ),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
fun FinishedNavigationCard() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxSize()
            .border(
                1.dp,
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(8.dp)
            )
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxHeight()
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.7f)
                    .background(MaterialTheme.colorScheme.secondary)
            ) {
                Icon(
                    Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSecondary,
                    modifier = Modifier.size(48.dp)
                )
            }

            HorizontalDivider(
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth()
            )

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(16.dp)
            ) {
                Text(
                    "You have reached your destination!",
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Composable
fun ArrowButtonNavigators(
    onForwardStep: () -> Unit,
    onBackwardStep: () -> Unit
) {
    Row (
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        IconButton(
            onClick = {
                onBackwardStep()
            },
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = MaterialTheme.colorScheme.secondary
            )
        ) {
            Icon(
                Icons.AutoMirrored.Default.ArrowBack,
                contentDescription = "Back",
                tint = MaterialTheme.colorScheme.onSecondary
            )
        }

        Spacer(
            modifier = Modifier.width(width = 16.dp)
        )

        IconButton(
            onClick = onForwardStep,
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = MaterialTheme.colorScheme.secondary
            )
        ) {
            Icon(
                Icons.AutoMirrored.Default.ArrowForward,
                contentDescription = "Forward",
                tint = MaterialTheme.colorScheme.onSecondary
            )
        }
    }
}