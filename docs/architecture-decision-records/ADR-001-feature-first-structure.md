# ADR-001: Feature-First Folder Structure 📁

## Status
Accepted

## Context
JULI-E is a complex Android application with multiple distinct functional "slices" (Wake Word detection, STT, LLM, RAG, Actions execution, Smart Home integration, Settings, Onboarding). A standard "Layer-First" structure (ui/, domain/, data/) would scatter related files for a single feature across many top-level directories, making feature-oriented development and debugging difficult.

## Decision
We will use a **Feature-First** (Feature-Oriented) structure. Each core capability (e.g., `wakeword`, `stt`, `rag`) will have its own package under `feature/`.

```text
juli-e/
├── app/src/main/java/com/juliassistant/juliE/
│   ├── core/           # Shared UI, DI, and Base classes
│   ├── feature/
│   │   ├── onboarding/
│   │   ├── chat/
│   │   ├── llm/
│   │   ├── rag/
│   │   └── actions/
│   └── service/        # Foreground/Accessibility services
```

## Rationale
1. **Vertical Scalability**: Adding a new capability (e.g., "Vision") means creating a single new folder under `feature/`, rather than touching multiple layer-based packages.
2. **Reduced Navigation**: All code related to a feature is co-located, reducing the need to jump between distant packages during development.
3. **Independent Testability**: Feature boundaries are clearly defined, making it easier to mock entire modules during integration testing.
4. **Deletability**: A feature can be deleted or disabled by removing its dedicated package with minimal impact on other system components.

## Consequences
- **Positive**: High architectural clarity and feature isolation.
- **Negative**: May lead to some duplication of common UI logic if not correctly abstracted into the `core/` package.
