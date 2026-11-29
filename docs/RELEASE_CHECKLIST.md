# Alpha acceptance and remaining release work

- [ ] Full human scholarly inspection of every shipped religious text/display and teaching method.
- [ ] Verify exact ownership/private assignment requirements without publishing personal documents.
- [ ] Finish component-by-component notices and dependency verification against independent trusted digests.
- [ ] Native-speaker review of the eight interface translations. These are interface translations, not translations of Quran meanings.
- [ ] Physical Android ARM phones/tablets, 200% font, small screens, landscape, light/dark/high contrast.
- [ ] Real TalkBack navigation and feedback review by blind/low-vision users in RTL and LTR.
- [ ] Offline, storage failure, process death, upgrades, shared-device/child privacy review.
- [ ] Content/source registry with named reviewers stored privately where appropriate; public review status only.
- [ ] Secure release signing and reproducible distribution process; no private signing material in GitHub.

Debug is only for technical testing and is signed with a disposable Debug certificate. Production Gradle packaging is blocked. Debug APK availability does not mean the above gates passed. No real religious lessons are fabricated to fill empty screens.

## Evidence to assemble for the release candidate

- [ ] Link the integrated commit, passing Android CI, physical device matrix and screenshot provenance.
- [ ] Demonstrate export and restore, storage failure handling and upgrade continuity with synthetic data.
- [ ] Attach dependency verification and SBOM with independently reviewed digests and component notices.
- [ ] Assemble the scholarly review package with registry, source fingerprints, screenshots and human review status.
- [ ] Confirm the authorized production signing identity, then verify the signed APK/AAB and publish their SHA-256 with installation, upgrade and recovery instructions.
- [ ] Record explicit owner publication approval.

See [release gates and current evidence](RELEASE_GATES.md).
