# Test plan

## Routine verification

1. Run `python3 tools/prepare_assets.py` and `python3 tools/verify_foundation.py`.
2. With JDK 17, Gradle 8.11.1 and Android SDK 35, run `gradle :app:testDebugUnitTest :app:lintDebug :app:assembleDebug :app:dependencyInventory`.
3. On API 26 and 35, run the instrumentation and force-stop steps in [Android CI](../.github/workflows/android.yml). Retain XML reports, APK digest, permission output and device screenshots for the tested commit.

## Acceptance coverage

| Area | Scope |
| --- | --- |
| Quran | Asset hashes, 6,236 ordered addresses, all presentation round trips, source marks and opening exceptions, search, numbered-ayah practice and masked semantics |
| Learning | Mask and reveal, next-ayah bridge, grades, scheduling boundaries and time-zone changes, daily plan, restart and saved state |
| Documents | Valid and repeated legacy CSV import, malformed and oversized input, concurrent import, cancelled picker, read/write failure, migration, export recovery when implemented |
| Local audio | Invalid file, playback commands, focus loss, headset removal, rotation, long sessions, background service only when implemented |
| Interface | Compose navigation and state, locale parity, small phone and tablet, 200% text, dark mode, RTL/LTR and rotation |
| Privacy | Manifest and APK permissions, backup, imported data isolation, offline operation, privacy of logs and any recording paths |
| Performance | Measure cold start, Quran search, navigation, long practice/audio sessions, APK size and peak memory on representative low-end ARM devices |
| Human review | Physical-device TalkBack, native-language proofreading and scholarly review tracked independently |

Associate device results and screenshots with the tested commit, environment and test case. Track gaps and failures in the requirement matrix.
