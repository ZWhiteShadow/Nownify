package com.wadehelquist.nownify.ui

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wadehelquist.nownify.R
import com.wadehelquist.nownify.entity.Lesson
import com.wadehelquist.nownify.ui.theme.NownifyTheme
import java.io.IOException

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NownifyTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .windowInsetsPadding(WindowInsets.statusBars),
                ) {
                    InterfaceScreen()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun InterfaceScreen() {

    // remember is used to keep values persistent
    val lessonManager = remember { Lesson() }

    var currentSentenceIndex by remember {
        //What location the Sentence is at
        mutableIntStateOf(lessonManager.getCurrentSentenceIndex())
    }

    var currentVocabIndex by remember {
        // What location the vocab is at
        mutableIntStateOf(lessonManager.getSentenceAtIndex(currentSentenceIndex).getVocabIndex())
    }

    val onSentenceChange = { newIndex: Int ->
        currentSentenceIndex = newIndex
        //switch to new vocab
        currentVocabIndex = lessonManager.getSentenceAtIndex(currentSentenceIndex).getVocabIndex()
    } // This updates the Compose state for Sentence to the saved index

    var isVocabSaved by remember {
        mutableStateOf(
            lessonManager
                .getSentenceAtIndex(currentSentenceIndex).getVocabAtIndex(currentVocabIndex)
                .getSaved()
        )
    }

    val onVocabChange = { newIndex: Int ->
        currentVocabIndex = newIndex
        // This updates the Compose state for Vocab!
        isVocabSaved = lessonManager.getSentenceAtIndex(currentSentenceIndex).getVocabAtIndex(currentVocabIndex).getSaved()
        lessonManager.getSentenceAtIndex(currentSentenceIndex).setVocabIndex(newIndex)
    } // This updates the Compose state for vocab to the saved index

    Column(
        modifier = Modifier
            .background(Color.Black),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        DifficultyDisplay(lessonManager)
        SentenceSection(lessonManager, currentSentenceIndex, currentVocabIndex, onSentenceChange)
        MiddleImage(lessonManager, currentSentenceIndex, currentVocabIndex)
        VocabSection(lessonManager, currentSentenceIndex, currentVocabIndex, onVocabChange, isVocabSaved)
    }
}

//Difficulty Display Section
@Composable
private fun DifficultyDisplay(lessonManager: Lesson) {
    RainbowLine()
    Text(
        text = "📚 Lesson Difficulty: ${lessonManager.difficultyDisplay}",
        fontSize = 20.sp,
        color = Color.White,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black)
            .padding(vertical = 8.dp)
    )
}

//Top Sentence Section
@Composable
private fun SentenceSection(
    lessonManager: Lesson,
    currentSentenceIndex: Int,
    currentVocabIndex: Int,
    onSentenceChange: (Int) -> Unit
) {
    CountHeadline(
        lessonManager,
        "Sentence",
        true,
        onClick = {},
        currentSentenceIndex = currentSentenceIndex,
        currentVocabIndex = currentVocabIndex,
        onVocabChange = onSentenceChange
    )
    SentenceNav(lessonManager, currentSentenceIndex, currentVocabIndex, onSentenceChange)
}

//Bottom Vocab Section
@Composable
private fun VocabSection(
    lessonManager: Lesson,
    currentSentenceIndex: Int,
    currentVocabIndex: Int,
    onVocabChange: (Int) -> Unit,
    isVocabSaved: Boolean
) {
    CountHeadline(lessonManager, "Vocab", false, onClick = {}, 5, currentSentenceIndex, currentVocabIndex, onVocabChange)
    AiConfidence(lessonManager, currentSentenceIndex, currentVocabIndex, onVocabChange)
    VocabHeading(lessonManager, currentSentenceIndex, currentVocabIndex, true, onVocabChange)
    VocabNav(lessonManager, currentSentenceIndex, currentVocabIndex, onVocabChange, isVocabSaved)
    VocabHeading(lessonManager, currentSentenceIndex, currentVocabIndex, false, onVocabChange)
}

//Clickable Button With Text
@Composable
fun RowScope.ClickableIconWithText(
    @DrawableRes iconId: Int,
    labelId: Int,
    onClick: () -> Unit
) {  //Column to Center the Icon and Label
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
            .padding(2.dp)
            .clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally,

        ) {
        Image(
            painter = painterResource(id = iconId),
            contentDescription = stringResource(id = labelId),
            modifier = Modifier.size(55.dp),
        )

        Text(
            text = stringResource(id = labelId),
            fontSize = 16.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun SentenceNav(
    lessonManager: Lesson,
    currentSentenceIndex: Int,
    currentVocabIndex: Int,
    onSentenceChange: (Int) -> Unit
) {
    RainbowLine()
    var isAutoPlayOn by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ClickableIconWithText(
            iconId = R.drawable.left,
            labelId = R.string.previous,
            onClick = {
                val newIndex = if (currentSentenceIndex == 0) {
                    lessonManager.sentenceListSize - 1
                } else {
                    currentSentenceIndex - 1
                }
                onSentenceChange(newIndex)
            }

        )
        ClickableIconWithText(
            iconId = R.drawable.delete,
            labelId = R.string.delete,
            onClick = { /* TODO: Delete Sentence */ }
        )
        ClickableIconWithText(
            iconId = R.drawable.new_logo,
            labelId = R.string.add_Sentence,
            onClick = { /* TODO: Add Sentence */ }
        )
        ClickableIconWithText(
            iconId = if (isAutoPlayOn) R.drawable.play_sound else R.drawable.auto_play_off,
            labelId = R.string.auto_play,
            onClick = { isAutoPlayOn = !isAutoPlayOn }
        )
        ClickableIconWithText(
            iconId = R.drawable.right,
            labelId = R.string.next,
            onClick = {
                val newIndex = if (currentSentenceIndex == lessonManager.sentenceListSize - 1) {
                    0
                } else {
                    currentSentenceIndex + 1
                }
                onSentenceChange(newIndex)
            }
        )
    }

}

// Add this new composable for the middle image
@Composable
fun MiddleImage(
    lessonManager: Lesson,
    currentSentenceIndex: Int,
    currentVocabIndex: Int
) {
    RainbowLine()
    // Temporary placeholder - we'll replace this with real image handling
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(350.dp)
            .background(Color.DarkGray)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(
                painter = painterResource(id = R.drawable.camera_icon),
                contentDescription = "Camera Icon",
                modifier = Modifier.size(120.dp)
            )

            Text(
                text = "📸 Image Upload Area",
                fontSize = 26.sp,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp)
            )

            Text(
                text = "Camera/Gallery upload coming soon!",
                fontSize = 20.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 42.dp)
            )
        }
    }
}

@Composable
private fun VocabNav(
    lessonManager: Lesson,
    currentSentenceIndex: Int,
    currentVocabIndex: Int,
    onVocabChange: (Int) -> Unit,
    isVocabSaved: Boolean
) {
    RainbowLine()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ClickableIconWithText(
            iconId = R.drawable.left,
            labelId = R.string.previous,
            onClick = {
                val newIndex = if (currentVocabIndex == 0) {
                    lessonManager.getSentenceAtIndex(currentSentenceIndex).getVocabListSize() - 1
                } else {
                    currentVocabIndex - 1
                }
                onVocabChange(newIndex)
            }
        )
        ClickableIconWithText(
            iconId = R.drawable.delete,
            labelId = R.string.delete,
            onClick = { /* TODO: Delete Vocab */ }
        )
        ClickableIconWithText(
            iconId = R.drawable.book,
            labelId = R.string.expand_vocab,
            onClick = { lessonManager.testLessonGeneration() }
        )
        ClickableIconWithText(
            iconId = if (isVocabSaved) R.drawable.star_filled else R.drawable.star_unfilled,
            labelId = if (isVocabSaved) R.string.un_save else R.string.save,
            onClick = {
                lessonManager.getSentenceAtIndex(currentSentenceIndex).getVocabAtIndex(currentVocabIndex).setSaved(!isVocabSaved)
                onVocabChange(currentVocabIndex)
            }
        )
        ClickableIconWithText(
            iconId = R.drawable.right,
            labelId = R.string.next,
            onClick = {
                val newIndex = if (currentVocabIndex == lessonManager.getSentenceAtIndex(currentSentenceIndex).getVocabListSize() - 1) {
                    0
                } else {
                    currentVocabIndex + 1
                }
                onVocabChange(newIndex)
            }
        )
    }
}


@Composable
fun RainbowLine(
    valueOfTopBorder: Int = 5,
) {
    Image(
        painter = painterResource(id = R.drawable.line),
        contentDescription = "Rainbow line",
        modifier = Modifier
            .fillMaxWidth()
            .height(15.dp)
            .padding(bottom = 5.dp)
            .padding(top = valueOfTopBorder.dp),
        contentScale = ContentScale.FillWidth
    )
}


@Composable
fun CountHeadline(
    lesson: Lesson,
    label: String,
    showSentenceIcon: Boolean = false,
    onClick: () -> Unit,
    topBorder: Int = 0,
    currentSentenceIndex: Int = 0,
    currentVocabIndex: Int = 0,
    onVocabChange: (Int) -> Unit,

    ) {
    val (currentCount, totalCount) = if (showSentenceIcon) {
        (currentSentenceIndex + 1) to (lesson.sentenceListSize)
    } else {
        (currentVocabIndex + 1) to (lesson.getSentenceAtIndex(currentSentenceIndex).vocabListSize)
    }

    RainbowLine(topBorder)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$label $currentCount/$totalCount",
            fontSize = 20.sp,
            color = Color.White,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.Black)
                .padding(start = 65.dp)
        )
        IconButton(
            onClick = onClick
        ) {
            Image(
                painter = painterResource(id = R.drawable.menu),
                contentDescription = "Menu",
                modifier = Modifier
                    .size(65.dp)
                    .alpha((if (showSentenceIcon) 1f else 0f))
            )
        }
    }
}

@Composable
fun VocabHeading(
    lesson: Lesson,
    currentSentenceIndex: Int,
    currentVocabIndex: Int,
    isEnglish: Boolean,
    onVocabChange: (Int) -> Unit
) {
    val currentSentence = lesson.getSentenceAtIndex(currentSentenceIndex)
    val currentVocab = currentSentence.getVocabAtIndex(currentVocabIndex)
    val vocabToDisplay = if (isEnglish) {
        "🇺🇸 " + currentVocab.englishVocab
    } else {
        "🇲🇽 " + currentVocab.spanishVocab
    }
    RainbowLine()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = vocabToDisplay,
            fontSize = 22.sp,
            color = Color.White,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.Black)
                .padding(start = 65.dp)
        )
        IconButton(
            onClick = { },
        ) {
            Image(
                painter = painterResource(id = R.drawable.play_sound),
                contentDescription = "Play",
                modifier = Modifier
                    .size(65.dp)
            )
        }
    }
    if (!isEnglish) {
        RainbowLine(0)
    }
}

@Composable
fun AiConfidence(
    lesson: Lesson,
    currentSentenceIndex: Int,
    currentVocabIndex: Int,
    onVocabChange: (Int) -> Unit
) {
    RainbowLine()
    val currentSentence = lesson.getSentenceAtIndex(currentSentenceIndex)
    val currentVocab = currentSentence.getVocabAtIndex(currentVocabIndex)
    val confidence = "100" //convert to INT
    Text(
        text = "🤖 AI Confidence: $confidence%",
        fontSize = 20.sp,
        color = Color.White,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black)
            .padding(vertical = 5.dp)
    )
}