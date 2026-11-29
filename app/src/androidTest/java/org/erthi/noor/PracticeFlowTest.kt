package org.erthi.noor

import androidx.appcompat.app.AppCompatDelegate
import android.content.pm.ActivityInfo
import android.content.res.Configuration
import android.os.ParcelFileDescriptor
import androidx.compose.ui.test.*
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.core.os.LocaleListCompat
import androidx.test.platform.app.InstrumentationRegistry
import com.nexvary.hifzai.learning.PracticeKind
import com.nexvary.hifzai.learning.RecallLadder
import com.nexvary.hifzai.learning.VerseMask
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import java.time.LocalDate

class PracticeFlowTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    private fun click(label: String) {
        rule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(label))
        rule.onNodeWithText(label).assertIsEnabled().performSemanticsAction(SemanticsActions.OnClick) { it() }
    }

    private fun enterRecall(repo: NoorRepository) {
        val nextStage = rule.activity.getString(R.string.next_stage)
        for (stage in listOf(PracticeKind.MASK_LIGHT, PracticeKind.MASK_HEAVY, PracticeKind.RECALL)) {
            click(nextStage)
            rule.waitUntil(10_000) { repo.session().stage == stage }
        }
    }

    private fun captureScreenshot(name: String) {
        runCatching {
            val output = InstrumentationRegistry.getInstrumentation().uiAutomation
                .executeShellCommand("screencap -p /data/local/tmp/erthi-screenshots/$name.png")
            ParcelFileDescriptor.AutoCloseInputStream(output).use { it.readBytes() }
        }.onFailure { android.util.Log.w("ErthiUiTest", "Screenshot capture failed", it) }
    }

    @Test fun openingIsSeparateInReadingAndExcludedFromRecall() {
        val repo = NoorRepository(rule.activity.application)
        val corpus = repo.loadCorpus()
        val firstChapter = rule.activity.getString(R.string.chapter) + ": " +
            corpus.info(repo.session().chapter).arabicName
        rule.waitUntil(30000) { rule.onAllNodesWithText(firstChapter).fetchSemanticsNodes().isNotEmpty() }
        click(firstChapter)
        val verse = requireNotNull(corpus.find(95, 1))
        val presentation = corpus.presentation(verse)
        val opening = requireNotNull(presentation.opening)
        rule.onNode(hasSetTextAction()).performTextInput("95:1")
        rule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(presentation.ayahText))
        rule.onNodeWithText(presentation.ayahText).assertIsDisplayed()
        rule.onNodeWithText(verse.text).assertDoesNotExist()
        click(rule.activity.getString(R.string.verse_address, 95, 1))
        rule.waitUntil(10000) { repo.session().chapter == 95 && repo.session().ayah == 1 }

        rule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(opening))
        rule.onNodeWithText(opening).assertIsDisplayed()
        rule.onNodeWithText(presentation.ayahText).assertExists()
        rule.onNodeWithText(verse.text).assertDoesNotExist()
        captureScreenshot("reading-95-1")

        enterRecall(repo)
        val masked = VerseMask.display(presentation.ayahText, RecallLadder.concealment(PracticeKind.RECALL), verse.id)
        rule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(masked))
        rule.onNodeWithText(masked).assertIsDisplayed()
        rule.onNodeWithText(opening).assertDoesNotExist()
        rule.onNodeWithText(presentation.ayahText).assertDoesNotExist()
        rule.onNodeWithText(presentation.ayahText, useUnmergedTree = true).assertDoesNotExist()
        rule.onNodeWithContentDescription(presentation.ayahText, substring = true, useUnmergedTree = true)
            .assertDoesNotExist()
        captureScreenshot("recall-95-1")
        click(rule.activity.getString(R.string.reveal))
        rule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(presentation.ayahText))
        rule.onNodeWithText(presentation.ayahText).assertIsDisplayed()
        rule.onNodeWithText(opening).assertDoesNotExist()
    }

    @Test fun chooseAyahRepeatRecallAndPreserveScheduleAcrossConfigurationChanges() {
        val repo = NoorRepository(rule.activity.application)
        val corpus = repo.loadCorpus()
        val chapter = rule.activity.getString(R.string.chapter)
        val firstChapter = chapter + ": " + corpus.info(repo.session().chapter).arabicName
        rule.waitUntil(30000) { rule.onAllNodesWithText(firstChapter).fetchSemanticsNodes().isNotEmpty() }
        click(firstChapter)
        val search = rule.activity.getString(R.string.search)
        rule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(search))
        rule.onNode(hasSetTextAction()).performTextInput("112:2")
        click(rule.activity.getString(R.string.verse_address, 112, 2))
        rule.waitUntil(10000) { repo.session().chapter == 112 && repo.session().ayah == 2 }

        enterRecall(repo)
        click(rule.activity.getString(R.string.again))
        rule.waitUntil(10000) { repo.cards()[112002]?.intervalDays == 0 }
        enterRecall(repo)
        click(rule.activity.getString(R.string.good))
        rule.waitUntil(10000) { repo.cards()[112002]?.intervalDays == 1 }
        val scheduled = repo.cards().getValue(112002)
        assertEquals(LocalDate.now().toEpochDay() + 1, scheduled.dueEpochDay)
        click(rule.activity.getString(R.string.next_stage))
        rule.waitUntil(10000) { repo.session().stage == PracticeKind.MASK_LIGHT }
        val session = repo.session()
        val previousLocales = AppCompatDelegate.getApplicationLocales()
        val code = if (rule.activity.resources.configuration.locales[0].language == "en") "ar" else "en"
        try {
            InstrumentationRegistry.getInstrumentation().runOnMainSync {
                AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(code))
            }
            rule.waitUntil(30000) { rule.activity.resources.configuration.locales[0].language == code }
            rule.activityRule.scenario.onActivity {
                it.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
            }
            rule.waitUntil(30000) {
                rule.activity.resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
            }
            val address = rule.activity.getString(R.string.verse_address, 112, 2)
            rule.waitUntil(30000) {
                rule.onAllNodes(hasScrollToIndexAction()).fetchSemanticsNodes().isNotEmpty()
            }
            rule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(address))
            rule.onNodeWithText(address).assertIsDisplayed()
            assertEquals(session, repo.session())
            assertEquals(scheduled, repo.cards()[112002])
        } finally {
            InstrumentationRegistry.getInstrumentation().runOnMainSync {
                AppCompatDelegate.setApplicationLocales(previousLocales)
            }
        }
    }
}
