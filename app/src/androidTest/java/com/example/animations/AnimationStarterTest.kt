package com.example.animations

import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.assertRangeInfoEquals
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextReplacement
import androidx.test.espresso.Espresso
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class AnimationStarterTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Before
    fun startApp() {
        compose.runOnIdle {
            allTasks.forEach { it.isDone.value = false }
        }
    }

    @After
    fun resetTasks() {
        compose.runOnIdle {
            allTasks.forEach { it.isDone.value = false }
        }
    }

    @Test
    fun completionUpdatesSummaryProgressAndLabelInBothDirections() {
        compose.onNodeWithText("20 tasks left").assertIsDisplayed()
        compose.onAllNodesWithText("Completed").assertCountEquals(0)

        compose.onAllNodes(isToggleable()).onFirst().performClick()

        compose.onNodeWithText("19 tasks left").assertIsDisplayed()
        compose.onNodeWithText("Completed").assertIsDisplayed()
        compose.onNode(
            SemanticsMatcher.keyIsDefined(SemanticsProperties.ProgressBarRangeInfo)
        ).assertRangeInfoEquals(ProgressBarRangeInfo(0.05f, 0f..1f))

        compose.onAllNodes(isToggleable()).onFirst().performClick()

        compose.onNodeWithText("20 tasks left").assertIsDisplayed()
        compose.onAllNodesWithText("Completed").assertCountEquals(0)
        compose.onNode(
            SemanticsMatcher.keyIsDefined(SemanticsProperties.ProgressBarRangeInfo)
        ).assertRangeInfoEquals(ProgressBarRangeInfo(0f, 0f..1f))
    }

    @Test
    fun filteringKeepsTaskIdentityAndCompletionThroughEmptyResults() {
        compose.onAllNodes(isToggleable()).onFirst().performClick()
        compose.onNodeWithText("Search tasks").performTextReplacement("BUY")

        compose.onNodeWithText("Buy groceries").assertIsDisplayed()
        compose.onNodeWithText("Buy birthday gift").assertIsDisplayed()
        compose.onAllNodes(isToggleable()).assertCountEquals(2)
        compose.onAllNodes(isToggleable())[0].assertIsOn()
        compose.onAllNodes(isToggleable())[1].assertIsOff()
        compose.onNodeWithText("19 tasks left").assertIsDisplayed()

        compose.onNodeWithText("Search tasks").performTextReplacement("no-such-task")
        compose.onNodeWithText("No matching tasks").assertIsDisplayed()
        compose.onAllNodes(isToggleable()).assertCountEquals(0)

        compose.onNodeWithText("Search tasks").performTextClearance()
        compose.onNodeWithText("Buy groceries").assertIsDisplayed()
        compose.onAllNodes(isToggleable()).onFirst().assertIsOn()
        compose.onNodeWithText("19 tasks left").assertIsDisplayed()
    }

    @Test
    fun completionSurvivesScrollingAwayAndBack() {
        compose.onAllNodes(isToggleable()).onFirst().performClick()
        val list = compose.onNode(
            SemanticsMatcher.keyIsDefined(SemanticsActions.ScrollToIndex)
        )
        list.performScrollToIndex(19)
        compose.onNodeWithText("Schedule car service").assertIsDisplayed()
        list.performScrollToIndex(0)
        compose.onAllNodes(isToggleable()).onFirst().assertIsOn()
        compose.onNodeWithText("Completed").assertIsDisplayed()
    }

    @Test
    fun navigationShowsSelectedTaskAndRestoresSearchAndCompletion() {
        compose.onAllNodes(isToggleable()).onFirst().performClick()
        compose.onNodeWithText("Search tasks").performTextReplacement("groceries")
        compose.onNodeWithText("Buy groceries").performClick()

        compose.onNodeWithText("Task Details").assertIsDisplayed()
        compose.onNodeWithText("Buy groceries").assertIsDisplayed()
        compose.onNodeWithText("Status: Done").assertIsDisplayed()
        compose.onNodeWithText("Task ID: 1").assertIsDisplayed()
        compose.onNodeWithText("Back").performClick()

        compose.onNodeWithText("Search tasks").assertTextContains("groceries")
        compose.onAllNodes(isToggleable()).assertCountEquals(1)
        compose.onAllNodes(isToggleable()).onFirst().assertIsOn()
        compose.onNodeWithText("19 tasks left").assertIsDisplayed()
    }

    @Test
    fun systemBackReturnsFromTheSelectedTask() {
        compose.onAllNodes(isToggleable()).onFirst().performClick()
        compose.onNodeWithText("Search tasks").performTextReplacement("Buy")
        compose.onNodeWithText("Buy birthday gift").performClick()

        compose.onNodeWithText("Task Details").assertIsDisplayed()
        compose.onNodeWithText("Buy birthday gift").assertIsDisplayed()
        compose.onNodeWithText("Status: Not done").assertIsDisplayed()
        compose.onNodeWithText("Task ID: 18").assertIsDisplayed()
        Espresso.pressBack()

        compose.onNodeWithText("Search tasks").assertTextContains("Buy")
        compose.onAllNodes(isToggleable()).assertCountEquals(2)
        compose.onAllNodes(isToggleable())[0].assertIsOn()
        compose.onAllNodes(isToggleable())[1].assertIsOff()
        compose.onNodeWithText("19 tasks left").assertIsDisplayed()
    }
}
