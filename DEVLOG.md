# DEVLOG

## 2026-11-20 - Project start: open-code Kotlin rebuild

Started GAMINGO_OPEN_CODE — a from-scratch Kotlin + Jetpack Compose rebuild of
GAMEingo's Duolingo-style C++/DSA learning game.

Goal: one mechanic, one screen at a time, built unaided and verified before it
ships. Native Android APK is built by GitHub Actions CI on every `v*` tag and
attached to the release page — no secret build step, no dependence on the VM's
broken Gradle daemon.

Nav bar: ported the `_A 2.1.1` reference look — black rounded pane, Byte's
avatar on a cream disc anchored to the bar's left edge (hanging past top and
bottom edges like the reference), four separated stat chips after it with
visible gaps: bolt/XP, gem/gems, flame/streak, heart/hearts — icon + number
only. Hearts is one heart icon + count, not five hearts in a row.

World 0 question set committed: loops, arrays, the `%` operator, functions,
strings, vectors. Six questions, each solved by hand first.

CI: `.github/workflows/android-ci.yml` builds the release APK on `v*` tags
and attaches it to the GitHub release page. Test on a Pixel: download the APK
from the release page, allow install-from-this-source, play through World 0.
