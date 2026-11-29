# Development log

## 2026-11-29 — Integration and verification baseline

- The current main base was `595f3cac7a79b0683bcae7ff3b7f6885568d5aaa`. PR #2 at `df5b4230a29dd14caf18d75c4b904b581573751f` is an ancestor of both #3 and #4.
- Draft [PR #5](https://github.com/Erthi-Org/Noor-Al-Basirah/pull/5) preserves the original branch histories. Its integration commit is [a62a219](https://github.com/Erthi-Org/Noor-Al-Basirah/commit/a62a2191b2f758d3a2ab6f0632bfacb15d9672c0), with #3 `4d4b1cc` and #4 `82dd634` as parents. See [integration CI](https://github.com/Erthi-Org/Noor-Al-Basirah/actions/runs/46207189514).
- The integration baseline passed build, Lint, JVM and API 26. API 35 reported one recall test failure when a LazyColumn action disappeared between semantics queries. This follow-up stabilizes practice item keys, waits for persisted stage transitions and preserves screenshots even on emulator failure.
- The foundation check passed on the integrated tree. This follow-up adds independent registry asset checks, verifies every ordered Quran address, and serializes concurrent legacy imports from separate repository instances in the app process. An Android regression exercises simultaneous import of different ayahs.
- HifzAI remains the reference for export, recitation range playback, late review priorities, notebooks and experimental ASR. [Feature parity](FEATURE_PARITY.md) lists the starting references and open acceptance work.

- The corrected integrated commit [eb06efa](https://github.com/Erthi-Org/Noor-Al-Basirah/commit/eb06efac0e56f6da7fb69f089c1629054cace044) passed the build, Lint, JVM and API 26/35 instrumentation jobs. [CI and artifacts](https://github.com/Erthi-Org/Noor-Al-Basirah/actions/runs/46207675542).

## Accessibility and documentation follow-up

- Added a persistent practice vibration switch in eight locales and a localized confirmation before opening the legacy CSV picker. Compose tests exercise toggle state across locale changes, cancellation of the import confirmation and settings screenshots in Arabic and English with light and dark appearance.
- Added Arabic and English user guides for reading, practice, TalkBack, recitation and legacy import.
- Ran the HifzAI reference's Python suite at `7b86b3c923894c1be6d674e134bc603332506a12`. All 75 tests passed on that reference. Its experimental ASR evaluation code is separate from a device/model quality evaluation.

## Resumption

Check the head of PR #5 and its workflow results for the build, Lint, JVM tests, API 26/35, force-stop recovery and screenshots. Fix any failing checks before expanding portability and background recitation. Track human scholarly, accessibility and translation review against the matching build.

## 2026-11-29 — Integrated evidence and sequential reading

- Verified that the three source PR heads are ancestors of integration head `d69efad`. At that head, CI reports 30 JVM tests, 11 connected tests plus a separate restart scenario on each of API 26 and 35, and Lint with 0 errors and 42 warnings.
- Compared the complete pinned Quran asset byte-for-byte against the official Tanzil Uthmani 1.1 download. Source and packaged Quran digests match; the source gate verifies 6,236 ordered addresses.
- Enabled cross-surah navigation in reading. Local JUnit execution passed all 32 tests, including sequence checks in both directions and practice boundaries. Android acceptance for the change depends on this commit's CI.
- Audited the HifzAI source at `ceb2e79`: the learning core is present in Noor; range/partition practice, learning-period trends, personal notes and full export are incomplete. The upstream teacher notebook contains student and guardian records that require a product/privacy redesign before adoption. The upstream recitation queue/service relies on a catalog and per-recording rights. The offline ASR experiment references a 77,691,713-byte Whisper model and needs independent model rights, Arabic Quran accuracy and ARM64 acceptance. The MIT notice remains packaged.

- Added a CycloneDX 1.6 Debug runtime SBOM generated from the resolved artifact inventory. Verified three different historical Debug certificate fingerprints and logged them in the [release gates](RELEASE_GATES.md).
