# GAMEingo open-code rebuild

Duolingo-style C++ / DSA learning game in Kotlin + Jetpack Compose.

This is the open-code rebuild of GAMEingo: Duolingo-grade gamified learning for computer science, C++, and Data Structures & Algorithms.

## Features

- **Duolingo-Level Learning Path**: Serpentine winding level map with 3D circular nodes, active node pulse, floating "START" badge, and milestone reward chests.
- **Byte Mascot**: Animated Canvas mini-bot mascot with dynamic emotional reactions (`HAPPY`, `EXCITED`, `THINKING`, `WORRIED`, `CHEERING`), glowing antenna beacon, and speech bubble coaching.
- **Tactile 3D Buttons**: Signature chunky Duolingo buttons with physical press depth animation and haptic feedback.
- **Rich Question Types**:
  - Code Block Arrangement (Word bank tap-to-place).
  - Code Snippets with syntax highlighting and line numbers.
  - Output Prediction and Multiple Choice with option badges (A, B, C, D).
  - Fill-in-the-blank code tokens.
- **Instant Result Drawer**: Slide-up feedback sheet with audio tones, haptics, praise, and detailed pedagogical explanations.
- **Victory Ceremony**: Full celebration screen with animated confetti particles, stats breakdown (+XP, accuracy %, streak count, gems awarded).
- **Gamified Stats Bar**: Ported `_A 2.1.1` top bar with Byte avatar on cream disc, 4 separated stat chips (⚡ XP, 💎 Gems, 🔥 Streak, ❤️ Hearts), and animated in-lesson progress bar.
- **Unit Guidebook**: In-app cheat sheet summarizing syntax rules and DSA complexity insights.

## Curriculum (World 0: C++ & DSA Foundations)

1. **Unit 1**: Loops & Iteration (for, while, index bounds, off-by-one errors)
2. **Unit 2**: Arrays & Memory (contiguous storage, 0-indexing, out-of-bounds safety)
3. **Unit 3**: Modulo & Math Operators (`%` remainder arithmetic, integer division)
4. **Unit 4**: Functions & Scope (prototypes, definitions, pass-by-reference `&`)
5. **Unit 5**: Strings & std::vector (dynamic arrays, `.push_back()`, `.size()`)
6. **Unit 6**: Pointers & References (address-of `&`, dereference `*`, memory safety)
7. **Unit 7**: Time Complexity & Big-O (O(1), O(N), O(log N), O(N^2))

## Build locally

```bash
# Debug APK
./gradlew assembleDebug

# Release APK (unsigned)
./gradlew assembleRelease
```

Generated APKs:
- Debug: `app/build/outputs/apk/debug/app-debug.apk`
- Release: `app/build/outputs/apk/release/app-release-unsigned.apk`

## CI / CD

Push any tag starting with `v` (or push to `main`), and `.github/workflows/android-ci.yml` builds the APK and publishes it to GitHub Releases automatically:

```bash
git tag v0.1.0 && git push origin v0.1.0
```
