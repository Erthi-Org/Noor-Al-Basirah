# Android architecture

- `MainActivity` hosts the Compose application. `HomeScreen` connects verse navigation, search, recall, agenda, bookmarks and settings. UI text lives in eight Android resource sets.
- `QuranCorpus` verifies the packaged text and surah metadata before parsing. Its immutable records retain source text. `QuranPresentation` exposes a separate opening and numbered ayah. The local search index consumes the ayah slice.
- `HifzEngine`, `AdaptivePractice`, `RecallLadder` and `PracticeSession` implement scheduling, practice and mask behavior separately from Compose. `NoorModel` coordinates them with the current session and local date.
- `NoorRepository` persists session, target, bookmarks and review cards in the private `noor-learning-v1` preferences. Legacy HifzAI counters are kept in a separate private CSV. They are imported as counters and remain separate from scheduled review cards.
- `LocalRecitationModel` manages the selected system document descriptor, MediaPlayer, focus and foreground playback state. The app pauses playback when the screen stops. Background playback and persistent document grants require a design and privacy review.
- Debug CI materializes pinned assets, runs the source checks, builds with JDK 17 and Gradle 8.11.1, verifies the APK and exercises emulators at API 26 and 35.

- `VerseNavigation` drives reading controls and model transitions from the same corpus addresses. Reading follows the canonical sequence across surahs. Exercise navigation stays within the selected surah.
