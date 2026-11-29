# Accessibility acceptance

Run the same journeys with TalkBack in Arabic RTL and English LTR on actual Android hardware. Record Android version, device, TalkBack version, language, text scale, orientation and commit alongside the result. Invite blind and low-vision participants to complete each journey independently and record anonymized outcomes.

| Journey | Expected result |
| --- | --- |
| Launch, choose a chapter and search by address | Logical focus, clear selection and an announcement for the selected verse |
| Read 1:1, 9:1, and 95:1 | Numbered verse is announced correctly and the unnumbered opening is separate where it exists |
| Enter recall and reveal | Every concealed word remains absent from speech and the semantics tree until revealed |
| Grade a recall and reopen | Result and saved state are understandable without relying on color |
| Bookmark, import and play a file | Each picker returns focus to an appropriate control and feedback describes the outcome |
| Change UI language and appearance | Selection, focus and navigation remain usable in RTL/LTR and after rotation |

Repeat with a small screen, landscape, 200% text, high contrast and adjustable system feedback. Exercise Switch Access and a hardware keyboard wherever available. Cover focus order, state, announcements, touch targets and recovery after dialogs. The [Arabic Android guide](ANDROID_15_TEST_GUIDE_AR.md) documents installation and reporting.
