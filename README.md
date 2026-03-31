# JULI-E 🤖

> **Offline-first, on-device Android personal assistant.**
> Wake-word → Voice → On-device LLM → Action.

[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)

## What is JULI-E?
JULI-E is a privacy-first, JARVIS-style voice assistant that runs 100% on your Android device. No cloud. No surveillance. Your voice commands stay on your phone.

## Architecture
JULI-E follows a **modular, feature-first architecture** to ensure reliability and independent testability of components like Wake Word detection, STT, and LLM inference.

See [docs/data-flow.md](docs/data-flow.md) for the full system data flow.

## Core Features
- **Offline LLM**: On-device inference via **llama.cpp**.
- **Offline STT**: Real-time speech recognition via **VOSK**.
- **RAG Engine**: Local knowledge base using **SQLite-VSS**.
- **Smart Home**: Integrated with Google Home SDK and Home Assistant.
- **Privacy-First**: Zero telemetry, zero cloud dependencies.

## Setup & Development
### Prerequisites
- Android Studio Jellyfish+
- Android NDK 26+
- CMake 3.22+
- Java 17

### Installation
```bash
git clone https://github.com/sp25126/JULI-E-MOBILE.git
cd JULI-E-MOBILE

# Download model assets (TinyLlama GGUF + VOSK model)
bash models/download_models.sh

# Build the project
./gradlew assembleDebug
```

## Branching Strategy
We use `main` for production-ready code and `develop` for integration. All features are developed in `feature/*` branches.

See [CONTRIBUTING.md](CONTRIBUTING.md) for contribution guidelines.

## License
Apache License 2.0 — see [LICENSE](LICENSE).
