# Security audit evidence

| Scope | Finding | Verification |
| --- | --- | --- |
| Packaged permissions | Debug baseline requests only its app-specific signature permission | `aapt2` report and local `tools/check_apk.py` on the CI APK |
| Package identity | `org.erthi.noor`, Debug-signed | `apksigner verify --print-certs` |
| Component exposure | Launch activity is exported. Locale metadata service is disabled and private in source. | Source manifest review and foundation gate |
| File import | Legacy CSV input is capped at 512 KiB, restricted to validated numeric rows, and merged through serialized atomic replacement. | JVM parser and Android rollback/concurrent-import tests |
| Recitation input | Uses a system-selected document descriptor. No recordings are bundled. | Source review and existing invalid-file instrumentation |
| ASR | Baseline packages no microphone permission or ASR model. | APK gate and source review |

CI generates a CycloneDX Debug runtime SBOM with resolved artifact digests. Its license-policy values reflect the build allowlist. The content registry and notices cover bundled assets separately. Independent digest validation, a dependency vulnerability scan, merged-manifest component review, history-wide secret scanning and Work Profile acceptance remain open. See [release gates](RELEASE_GATES.md).

Baseline APK SHA-256 is `35f1c13c5b0491d73cd7bb89e11188a5bfbc53e2b762bdb436fbf747133d9dd6` (17,636,252 bytes). [CI evidence](https://github.com/Erthi-Org/Noor-Al-Basirah/actions/runs/46208154656)
