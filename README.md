# GAMEingo open-code rebuild

Duolingo-style C++ / DSA learning game in Kotlin + Jetpack Compose.

This is the open-code rebuild of GAMEingo: one mechanic, one screen at a time,
built unaided and verified before it ships. Native Android APK is built by
GitHub Actions CI on every `v*` tag and attached to the release page.

## Status

- `main` — latest source.
- `v*` tags — trigger CI → APK attached to the GitHub release page.
- Nav bar: the `_A 2.1.1` look ported — black rounded pane, Byte avatar on a
  cream disc at the left edge, four separated stat chips (bolt/XP, gem/gems,
  flame/streak, heart/hearts) — icon + number only. Hearts is one heart icon
  + count, not five hearts in a row.
- World 0 question set — loops, arrays, the `%` operator, functions, strings,
  vectors. C++/DSA content first solved by hand.

## Build locally

```bash
# debug
./gradlew assembleDebug

# release (unsigned)
./gradlew assembleRelease
```

Artifacts land in `app/build/outputs/apk/`.

## CI

Push any tag starting with `v` and CI builds the release APK and attaches it
to the GitHub release page automatically:

```
git tag v0.1.0 && git push origin v0.1.0
```

Test on a Pixel: download the APK from the release page, allow
install-from-this-source, open it, play through World 0.

## Version

`build.gradle`: `versionCode = 1`, `versionName = "0.1.0"`.
Bump both together, then tag `v0.1.1`, etc.
