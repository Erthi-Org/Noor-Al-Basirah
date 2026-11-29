package org.erthi.noor

import com.nexvary.hifzai.learning.DifficultyTag
import com.nexvary.hifzai.learning.PracticeKind
import com.nexvary.hifzai.learning.PracticeSession
import com.nexvary.hifzai.learning.QuranCorpus
import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class VerseNavigationTest {
    private val corpus = QuranCorpus.parse(
        File("src/main/assets/quran/uthmani-v1.1.txt").readText(),
        File("src/main/assets/quran/surah-metadata.txt").readText(),
    )

    @Test fun readingFollowsCanonicalOrderInBothDirections() {
        corpus.verses.forEachIndexed { index, verse ->
            val session = PracticeSession(verse.chapter, verse.verse, PracticeKind.READ, 0, false, DifficultyTag.NONE)
            assertEquals(corpus.verses.getOrNull(index - 1), corpus.adjacentVerse(session, VerseDirection.PREVIOUS))
            assertEquals(corpus.verses.getOrNull(index + 1), corpus.adjacentVerse(session, VerseDirection.NEXT))
        }
    }

    @Test fun exercisesStopAtSurahBoundaries() {
        val first = PracticeSession(2, 1, PracticeKind.RECALL, 0, false, DifficultyTag.NONE)
        val last = first.copy(ayah = corpus.info(2).ayahCount, stage = PracticeKind.BRIDGE)
        assertNull(corpus.adjacentVerse(first, VerseDirection.PREVIOUS))
        assertNull(corpus.adjacentVerse(last, VerseDirection.NEXT))
        assertEquals(corpus.find(2, 2), corpus.adjacentVerse(first, VerseDirection.NEXT))
    }
}
