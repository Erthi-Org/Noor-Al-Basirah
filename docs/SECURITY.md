# Security engineering

The merged manifest and Debug APK are checked for permissions. Keep Android backup disabled and audit every proposed exported component. Inspect launcher and picker intent boundaries when changing navigation or document access.

The app receives a document through the system picker and reads the URI through Android's content resolver. Legacy CSV input is size-bounded, validates all records before writing, rejects duplicate addresses, checks each address against the pinned corpus, and uses an in-directory atomic replacement. The importer retains the highest attempt count for each verse. Audio is opened through a descriptor and remains outside app-managed storage.

Verify regressions with synthetic inputs. Cover truncated CSV, concurrent import, storage failure, process restart and picker cancellation. Review provider behavior and sharing before implementing export. Avoid emitting progress, recordings, document URIs or credentials in logs or reports.

Report security and privacy issues privately to admin@erthi.org. See [privacy policy](../PRIVACY.md) and [release checklist](RELEASE_CHECKLIST.md).
