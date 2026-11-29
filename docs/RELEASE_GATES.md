# Release gates

The [integration run](https://github.com/Erthi-Org/Noor-Al-Basirah/actions/runs/46208154656) provides a Debug verification baseline for `d69efad`. Use the [checklist](RELEASE_CHECKLIST.md) for production sign-off and track engineering work in the [matrix](FEATURE_PARITY.md).

| ID | Gate | Required evidence | Status |
| --- | --- | --- | --- |
| G-01 | Integrated Debug build | JVM, Lint, corpus and Android tests for the candidate commit | Verified for d69efad |
| G-02 | Quran source and presentation | Exact source bytes and 6,236 ordered addresses followed by independent scholarly review of display and practice | Blocked pending scholarly review |
| G-03 | Accessible operation | Test sessions by blind and low-vision users on physical devices in RTL and LTR, with 200% font and alternate inputs | Blocked pending participants and devices |
| G-04 | Localization | Native-speaker acceptance in eight locales | Blocked pending reviewers |
| G-05 | Upgrade continuity | Approved certificate, available predecessor APKs, actual in-place upgrade retaining test data, recovery path across incompatible certificates | Blocked pending signing materials and predecessor APKs |
| G-06 | Privacy, dependency and rights clearance | Build-specific SBOM, dependency verification, vulnerability review and documented third-party rights | Partial |
| G-07 | Physical-device performance | Startup, PSS, CPU, battery, ANR and long audio sessions on low-end ARM devices | Blocked pending devices |
| G-08 | Production signing and publication | Owner approval, approved signing identity, signed APK/AAB and checksums | Blocked pending upstream gates and owner approval |

Debug certificate SHA-256 fingerprints verified with `apksigner verify --print-certs` on the archived APKs:

| Revision | Fingerprint |
| --- | --- |
| `82dd634` | `29b41a88aa08846c7e17d8aa5b7429f3bc3de79c49b909d222c1526d079390ef` |
| `eb06efa` | `1972c89ddac11439643ebf17cdbe9f0b413151a120bb2e345a3ed97d5a1c02c1` |
| `d69efad` | `7452aaa7831c9b32d0dbe641443e6fa9ed36db3a0f5738ad226affba03c7630d` |

These three APKs use different signing identities. Approve one dedicated test identity and keep its key in controlled storage for future test builds. For matching identities, exercise `adb install -r` with seeded data and verify it persists. For incompatible identities, validate a supported export/restore path before removing any installation with user data.
