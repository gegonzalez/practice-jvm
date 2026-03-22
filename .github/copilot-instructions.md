# Copilot instructions (practice-kotlin)

These are repository-level instructions for GitHub Copilot.

## Git commit messages (required)
Follow the global Conventional Commits rules (see your global git commit instructions).

Repo-specific notes:
- Prefer these scopes when applicable: `context`, `get-max-scheduled-task`, `palindrome`, `build`

## Build & test (conditional, required)

Run the tests using the non-interactive script **only when you changed code that can affect behavior**:

- Kotlin/Java source files: `src/**`
- Test files: `test/**`
- Build / dependency config: `build.gradle.kts`, `settings.gradle.kts`, `gradle/**`
- Scripts used by build/tests: `scripts/**`

If you only changed **non-code files** (docs, instructions, markdown, editor configs, etc.), do **not** run tests.

Command:

```bash
./scripts/verify.sh
```

If you need to run a single test class:

```bash
./gradlew test --no-daemon --tests <TestClassName>
```

## Project layout

- Kotlin/Java sources: `src/`
- Tests (JUnit 5): `test/`
- Build: Gradle Kotlin DSL (`build.gradle.kts`), Java toolchain 17

## Coding expectations

- Keep existing public function names and signatures stable (tests depend on them).
- Prefer deterministic, side-effect-free functions.
- When behavior changes, update or add unit tests.
- Include edge cases in tests (empty/single input, duplicates, negatives, overflow boundaries).
- Follow SOLID principles and clean code practices (e.g., meaningful variable names, modular functions).
- Follow TDD: write tests before implementation when adding new features or fixing bugs.

## IO-style functions

Some solutions print to stdout (e.g., `miniMaxSum`). Tests should capture `System.out`.
