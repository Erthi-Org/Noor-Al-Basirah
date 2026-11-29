# Noor Al-Basirah engineering guide

Noor Al-Basirah is Erthi’s free Android Quran memorization app. Preserve API 26 support, offline operation, the eight interface locales, and accessibility throughout the app.

## Delivery order

1. Audit current branches and CI, preserve contributor history, and use an integration PR.
2. Establish HifzAI parity and record source revisions, notices and digests before importing files.
3. Protect the Quran corpus, then extend memorization, recall, review scheduling and accessible navigation.
4. Improve local recitation and data portability. Consider offline ASR as a separate, disabled experiment after rights and device evaluation.
5. Validate privacy, localization, performance, licenses and deployment readiness. Prepare a unified scholarly review package and release candidate after the applicable gates.

Use [the requirement matrix](docs/FEATURE_PARITY.md) for individual acceptance criteria and [the development log](docs/DEVELOPMENT_LOG.md) for the latest handoff.

## Change and verification rules

- Keep Tanzil source assets byte-identical. Use the numbered-ayah presentation slice for practice, search and accessibility. Show an unnumbered opening separately during reading.
- Keep user data on the device. Use the system document picker, bounded input and atomic writes. Keep credentials, private rights documents and user data out of Git.
- Preserve MIT notices and the per-file import manifest. Apply Apache-2.0 to new Erthi work and record independent licenses for assets.
- Localize UI through Android resources. Exercise RTL, LTR, focus and hidden-answer semantics when changing practice or navigation.
- Run the source gate and relevant JVM and Android tests. Review GitHub Actions on the published commit. Record relevant real screenshots with the commit and device configuration.
- Keep a reviewable PR, leave protected branches and original PR history intact, and track physical-device and human review independently of CI.
- The build has a production packaging gate. Use Debug for technical verification and obtain the applicable approvals for production signing and publication.

See [architecture](docs/ARCHITECTURE.md), [test plan](docs/TEST_PLAN.md), [security](docs/SECURITY.md), [accessibility](docs/ACCESSIBILITY.md), and [release gates](docs/RELEASE_CHECKLIST.md).
