package org.erthi.noor

import com.nexvary.hifzai.learning.PracticeKind
import com.nexvary.hifzai.learning.PracticeSession
import com.nexvary.hifzai.learning.QuranCorpus
import com.nexvary.hifzai.learning.VerifiedVerse

enum class VerseDirection(val step: Int) { PREVIOUS(-1), NEXT(1) }

internal fun QuranCorpus.adjacentVerse(
    session: PracticeSession,
    direction: VerseDirection,
): VerifiedVerse? {
    find(session.chapter, session.ayah + direction.step)?.let { return it }
    if (session.stage != PracticeKind.READ) return null

    val adjacentChapter = chapter(session.chapter + direction.step)
    return when (direction) {
        VerseDirection.PREVIOUS -> adjacentChapter.lastOrNull()
        VerseDirection.NEXT -> adjacentChapter.firstOrNull()
    }
}
