package org.erthi.noor

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.*
import org.junit.runner.RunWith

/** Emulator evidence is not a TalkBack user study or physical-device approval. */
@RunWith(AndroidJUnit4::class)
class FoundationUiTest {
    @get:Rule val rule=createAndroidComposeRule<MainActivity>()
    private fun waitReady() { rule.waitUntil(30000) { rule.onAllNodesWithContentDescription(rule.activity.getString(R.string.settings)).fetchSemanticsNodes().isNotEmpty() } }

    private fun captureSettings(name: String) {
        val title = rule.activity.getString(R.string.settings)
        rule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(title))
        rule.onNodeWithText(title).assertIsDisplayed()
        runCatching {
            val output = InstrumentationRegistry.getInstrumentation().uiAutomation
                .executeShellCommand("screencap -p /data/local/tmp/erthi-screenshots/$name.png")
            android.os.ParcelFileDescriptor.AutoCloseInputStream(output).use { it.readBytes() }
        }.onFailure { android.util.Log.w("ErthiUiTest", "Screenshot capture failed", it) }
    }

    @Test fun languageChangePreservesAppearanceAndDirection() {
        waitReady()
        val prefs=rule.activity.getSharedPreferences("appearance",0)
        rule.onNodeWithContentDescription(rule.activity.getString(R.string.settings)).performClick()
        val contrast = hasText(rule.activity.getString(R.string.high_contrast)) and isToggleable()
        rule.onNode(hasScrollToIndexAction()).performScrollToNode(contrast)
        val before=prefs.getBoolean("contrast",false)
        rule.onNode(contrast).performClick()
        rule.waitForIdle()
        assertEquals(!before,prefs.getBoolean("contrast",false))
        val haptics = hasText(rule.activity.getString(R.string.practice_haptics)) and isToggleable()
        rule.onNode(hasScrollToIndexAction()).performScrollToNode(haptics)
        val hapticsBefore = prefs.getBoolean("haptics", true)
        rule.onNode(haptics).performClick()
        rule.waitForIdle()
        assertEquals(!hapticsBefore, prefs.getBoolean("haptics", true))
        // Exercise real application locale recreation, including Urdu RTL and long German UI.
        for ((code, label) in listOf("en" to "English", "ur" to "اردو", "de" to "Deutsch", "ar" to "العربية")) {
            rule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(label))
            rule.onNodeWithText(label).performClick()
            rule.waitUntil(30000) { rule.activity.resources.configuration.locales[0].language==code }
            rule.waitForIdle()
            rule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(label))
            rule.onNodeWithText(label).assertIsSelected()
            val direction=rule.activity.resources.configuration.layoutDirection
            assertEquals(if(code in listOf("ar","ur")) 1 else 0,direction)
            val localizedHaptics = hasText(rule.activity.getString(R.string.practice_haptics)) and isToggleable()
            rule.onNode(hasScrollToIndexAction()).performScrollToNode(localizedHaptics)
            if (hapticsBefore) rule.onNode(localizedHaptics).assertIsOff()
            else rule.onNode(localizedHaptics).assertIsOn()
            captureSettings("settings-$code")
            if (code == "en" || code == "ar") {
                for ((mode, resource) in listOf("light" to R.string.light, "dark" to R.string.dark)) {
                    val modeLabel = rule.activity.getString(resource)
                    rule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(modeLabel))
                    rule.onNodeWithText(modeLabel).performClick().assertIsSelected()
                    assertEquals(mode, prefs.getString("mode", null))
                    captureSettings("settings-$code-$mode")
                }
            }
        }
        assertEquals(!before,prefs.getBoolean("contrast",false))
        assertEquals(!hapticsBefore, prefs.getBoolean("haptics", true))
    }
    @Test fun appHasNoSensitivePermissionsOrBackup() {
        val app=rule.activity.applicationInfo
        assertEquals(0,app.flags and android.content.pm.ApplicationInfo.FLAG_ALLOW_BACKUP)
        val info=rule.activity.packageManager.getPackageInfo(rule.activity.packageName,android.content.pm.PackageManager.GET_PERMISSIONS)
        assertTrue(info.requestedPermissions.orEmpty().all { it == rule.activity.packageName+".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION" })
    }

    @Test fun legacyImportExplainsTheMergeAndCanBeCancelledBeforeOpeningThePicker() {
        val importLabel = rule.activity.getString(R.string.legacy_import)
        val prompt = rule.activity.getString(R.string.legacy_import_prompt)
        val choose = rule.activity.getString(R.string.legacy_choose_csv)
        val chapter = rule.activity.getString(R.string.chapter)
        rule.waitUntil(30_000) {
            rule.onAllNodesWithText(chapter, substring = true).fetchSemanticsNodes().isNotEmpty()
        }
        rule.onNode(hasScrollToIndexAction()).performScrollToNode(hasText(importLabel))
        rule.onNodeWithText(importLabel).performClick()
        rule.onNodeWithText(prompt).assertIsDisplayed()
        rule.onNodeWithText(choose).assertIsEnabled()
        rule.onNodeWithText(rule.activity.getString(R.string.back)).performClick()
        rule.onNodeWithText(choose).assertDoesNotExist()
    }
}
