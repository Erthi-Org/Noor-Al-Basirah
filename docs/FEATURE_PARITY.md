# Feature parity and acceptance matrix

**Verified** records a specific passing check. **Implemented** awaits verification against the integrated head. **Partial** covers a subset. **Missing** marks unfinished work. **Blocked** identifies an external prerequisite or release gate. Update these rows with evidence as the integrated PR advances.

| ID | Acceptance criterion | Status | Evidence or remaining work |
| --- | --- | --- | --- |
| P0-01 | Audit branches, commits, PRs and CI | Verified | Baseline and upstream references in the development log |
| P0-02 | Engineering guide, charter, matrix, architecture, security, accessibility, tests and release checklist | Implemented | Review the linked documents against the running app |
| P1-01 | Keep #2, #3 and #4 history on a combined branch | Verified | PR #5 merge parents and identical local/remote tree |
| P1-02 | Run all checks against the integrated Android tree | Verified | Build and API 26/35 succeeded at d69efad in run 46208154656 |
| P2-01 | Preserve core memorization, recall and scheduling from HifzAI | Implemented | Existing JVM suites and import manifest |
| P2-02 | Daily goals, sessions, reports and notebook | Partial | Goal and current session exist; richer records, reports and notebook remain |
| P2-03 | Port audio queue, playback service and range support | Partial | Local player exists; evaluate the focused upstream branches below |
| P2-04 | Port progress export and compatible legacy import | Partial | Legacy counters import; export and complete restoration remain |
| P2-05 | Verify MIT notices and per-file source provenance | Verified | Foundation gate passes for pinned imports; review new files when added |
| P3-01 | Verify exact Tanzil Uthmani 1.1 bytes and all registered asset hashes | Verified | Local foundation gate, upstream manifest and byte comparison against the official Tanzil download |
| P3-02 | Verify 114 surahs and 6,236 ordered, nonempty ayahs | Verified | Full address comparison against pinned metadata |
| P3-03 | Preserve ayah rendering, recitation marks and source slices | Implemented | Existing corpus round-trip and opening JVM tests; visual and scholarly checks pending |
| P3-04 | Show opening separately in reading and omit it from search/practice | Implemented | Search, 95:1 and masked Compose regression; 1:1/9:1 JVM checks |
| P3-05 | Verify search, verse navigation and hidden-answer semantics | Partial | Existing tests cover selected journeys; human TalkBack and broader visual cases pending |
| P4-01 | Reading, masking, recall, bridge, hints, reveal and retry | Implemented | Existing engine and UI tests |
| P4-02 | Self-grading, practice difficulty and progression | Partial | Grade limits exist; evaluate explicit difficulty controls and complete retry workflows |
| P4-03 | Spaced review and prioritization of difficult verses | Partial | Scheduling exists; personalized prioritization and broader date tests remain |
| P4-04 | Daily target, progress history, saved sessions and reports | Partial | Current target and session are stored; history and reports remain |
| P4-05 | Test date limits, timezone changes and repeated sessions | Partial | Due date, rotation and restart tested on source branches; broader dates and time zones remain |
| P5-01 | Semantics, labels, selected states, focus and announcements | Partial | Compose assertions exist; extend to errors, data, audio and navigation |
| P5-02 | Hidden answer stays absent from accessibility under recall | Implemented | 95:1 Compose test; manual TalkBack pending |
| P5-03 | RTL/LTR, contrast, 200% text, touch targets and orientation | Partial | Locale/appearance/rotation tests exist; run the full device matrix |
| P5-04 | Optional haptics, Switch Access and external keyboards | Partial | Practice vibration setting and persistence test added; alternative input validation remains |
| P5-05 | Blind and low-vision users complete core journeys with TalkBack | Blocked | Recruit participants and test physical Android devices |
| P6-01 | System picker, local play/pause, seek, speed and file loop | Implemented | LocalRecitationTest covers opening, valid clip and invalid file |
| P6-02 | Prove documented ayah ranges, loops, queues and resume | Missing | Evaluate upstream cursor, range and queue components |
| P6-03 | Background playback, MediaSession, lock-screen controls and notifications | Missing | Adapt with lifecycle and permission checks |
| P6-04 | Audio focus, calls, headset disconnect and release | Partial | Focus, screen-stop and audio-route handling exist; add full interruption coverage |
| P6-05 | Verify permissions and recording redistribution terms | Blocked | Individual audio rights required before bundling any recording |
| P7-01 | Review ASR engine/model rights, checksums and NDK/JNI | Partial | Upstream evidence identified below; independent acceptance remains |
| P7-02 | Optional offline ASR, explicit microphone use and failure handling | Missing | No microphone or model in Noor; evaluate as a separate experiment |
| P7-03 | ARM64, size, memory, battery, latency and representative speech accuracy | Blocked | Authorized model access, representative devices and licensed evaluation data needed |
| P7-04 | Separate expected text from uncertain draft transcription and verify claims | Missing | Required before an experiment can be enabled; no automatic tajweed claim |
| P8-01 | Persist settings, bookmarks, cards, sessions and imported counters | Implemented | SharedPreferences plus private CSV with restart tests |
| P8-02 | Reject duplicate and malformed CSV and preserve previous good data | Implemented | Bounded parser and existing rollback instrumentation |
| P8-03 | Prevent lost updates on simultaneous legacy imports | Verified | In-process serialization and device regression passed on API 26/35 at eb06efa |
| P8-04 | Versioned export, restoration and compatibility across releases | Missing | Design a versioned schema and test old and new snapshots |
| P8-05 | Verify cancel, full storage, interrupted write and process recovery | Partial | Restart and truncated CSV covered; storage failure scenarios remain |
| P8-06 | Clear confirmations for replacement, import and deletion | Partial | Import explains the merge before the picker; full replacement and deletion workflows remain |
| P9-01 | Reading, ayah selection, search, practice, review and bookmarks | Partial | Sequential reading across surahs is covered by a JVM test across all 6,236 ayahs; dedicated review flows remain |
| P9-02 | Player, progress, goals, privacy, accessibility, help and source screens | Partial | Playback and goal controls exist; dedicated progress and help views remain |
| P9-03 | Loading/error/empty states and four appearance modes | Partial | Core loading/error and appearance controls exist; verify all screen states |
| P10-01 | Arabic, English, French, Turkish, Urdu, Indonesian, German and Spanish resources | Verified | Source gate verifies resource keys, nonempty strings and placeholders |
| P10-02 | Locale switches, RTL/LTR, dates, numbers, plurals and long labels | Partial | Existing switch/rotation test; other locale-specific cases remain |
| P10-03 | Native review of all interface translations | Blocked | Review by native speakers of each supported locale |
| P11-01 | Offline and no tracking, ads, recording, broad storage or backup | Partial | Source manifest and packaged permissions checked at d69efad; independent dependency review pending |
| P11-02 | Source guards against keys and private records | Partial | Key guard and ignore rules exist; full privacy review and history audit remain |
| P11-03 | Bound input, review intents, manifests, providers and sensitive logs | Partial | Size-bounded parser and descriptor-only playback; full Android review remains |
| P11-04 | Shared devices, children and local data deletion | Partial | Android storage clearing available; product deletion and shared-device review remain |
| P12-01 | Retain minimum API 26 and validate on API 35 | Implemented | Build definition and CI device matrix |
| P12-02 | Measure startup, search, navigation, memory, CPU and battery | Missing | Record benchmark baselines and device profiles |
| P12-03 | Low-end ARM, APK size, ANR and audio endurance | Blocked | Low-end physical device access; APK evidence available from CI when complete |
| P13-01 | JVM, Lint, corpus, Compose, instrumentation and process restart | Implemented | Workflow runs each class of existing checks |
| P13-02 | Broader offline, storage, security, locale and performance regressions | Partial | Extend acceptance to test plan cases |
| P14-01 | Preserve Apache-2.0, MIT, Tanzil and OFL attribution | Verified | Source files, notice, digests and pinned assets pass local checks |
| P14-02 | Verify every external dependency and produce an SBOM | Partial | CycloneDX Debug runtime SBOM and artifact inventory; independently pinned Gradle verification remains |
| P14-03 | Validate distribution rights for third-party audio and models | Blocked | Separate rights and evidence for proposed assets |
| P15-01 | Assemble source registry, visual evidence and scholarly review scope | Partial | Sources and digests recorded; complete reviewed package and open observations |
| P15-02 | Validate text, marks, Basmala, practice and recitation with specialists | Blocked | Requires independent human scholarly review |
| P16-01 | Arabic/English user, TalkBack, learning, audio and data guides | Partial | Arabic and English user guides and TalkBack testing plan exist; extend alongside new features |
| P16-02 | Developer, build, test, contribution, privacy and rights documentation | Partial | Core documents exist; complete bilingual coverage |
| P17-01 | Real emulator screenshots tied to commit and CI | Verified | Instrumentation includes reading, recall, settings and recitation capture on API 26/35 |
| P17-02 | Light/dark, Arabic/English, other locales, 200% and compact screen coverage | Partial | Arabic/English light/dark settings capture added; 200% text and more layouts remain |
| P18-01 | Publish integration commit and open a reviewable PR | Verified | PR #5 and fetched Git history |
| P18-02 | Confirm each reviewed commit’s CI and keep development log current | Implemented | Use PR #5 checks and development log |
| P18-03 | ERTHI Space Work Profile isolation, updates and SAF policy compatibility | Missing | Validate on a managed Android profile with administrator policies |
| P19-01 | Reproducible release candidate, APK/AAB, SBOM, digests and release notes | Blocked | Production packaging gate; Debug build for verification |
| P19-02 | Upgrade/recovery, authorized signing and publication | Blocked | Upgrade tests and explicit owner/signing approvals required |

## HifzAI reference selection

HifzAI `main` at `fb60693b85e0642a313aa4b35c13d47ba55bf64b` holds public OSS documentation. `dev/foundation` at `6ba5290836582d80fdc76d749dadb5d46e3cb96e` contains native ASR and Android work. The pin for the existing Noor import is `ceb2e79b960f962ab897b5842ff69b85ff21b25c`. Review focused diffs from that pin. Evaluate their individual tests and retain file-level attributions before adoption.

| Candidate | Upstream revision | Review scope |
| --- | --- | --- |
| Export and provider lifecycle | `ceb2e79b960f962ab897b5842ff69b85ff21b25c` | Assess progress export and picker behavior for Noor's own storage schema |
| Local recitation library | `2646f1b3d175c3eb6356671e493bb4c902c9859e` | Evaluate library selection, documented ranges and media lifecycle |
| Delayed review priorities and bridge | `7b86b3c923894c1be6d674e134bc603332506a12` | Evaluate overdue ordering, anti-starvation and reverse-bridge behavior |
| Whisper draft review | `8649de7ca6b1eeae5484d4058895f86e3a2e283b` | Evaluate explicit recording, draft token display, NDK/JNI and device behavior |
| ASR held-out metrics | `569ba407c400fa1e2f7b15d2a16ef5b24102cb21` | Review evaluation and dataset separation; representative Noor evaluation is pending |
