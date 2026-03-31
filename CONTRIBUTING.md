# Contributing to JULI-E 🤖

Thank you for your interest in contributing to JULI-E! This document outlines our branch strategy, commit conventions, and pull request process.

## Branch Strategy
We follow a variation of GitFlow:

- `main`: Production-ready code only. Protected branch.
- `develop`: Integration branch. All features merge here first.
- `feature/*`: New features (e.g., `feature/stt-optimization`).
- `hotfix/*`: Critical production bugs.
- `release/*`: Release candidate stabilization.

### Workflow:
1. Branch from `develop`.
2. Implement changes.
3. Open a Pull Request (PR) to `develop`.
4. After approval and CI pass, squash and merge into `develop`.

## Commit Message Convention
We use **Conventional Commits**:
`<type>(<scope>): <description>`

### Types:
- `feat`: New feature
- `fix`: Bug fix
- `perf`: Performance improvement
- `refactor`: Code restructure
- `test`: Adding/updating tests
- `docs`: Documentation only
- `ci`: CI/CD changes
- `chore`: Build system, dependency updates

### Scopes:
`wakeword`, `stt`, `llm`, `rag`, `actions`, `smarthome`, `ui`, `nav`, `service`, `security`, `onboarding`, `settings`

### Example:
`feat(llm): integrate llama.cpp JNI bridge with Q4_K_M support`

## Pull Request Process
1. Ensure the PR description follows the [template](.github/PULL_REQUEST_TEMPLATE.md).
2. All unit tests must pass.
3. Lint checks must pass.
4. At least one maintainer review is required.
