# JULI-E Data Flow 🌀

This document describes the flow of voice and text data through the JULI-E assistant components.

## Overall System Data Flow

```text
┌─────────────────────────────────────────────────────────────────────────┐
│                         JULI-E DATA FLOW                                │
│                                                                         │
│  [Microphone]                                                           │
│       │  AudioRecord stream (16kHz, 16-bit PCM)                        │
│       ▼                                                                 │
│  [WakeWordDetector]  ──── no hotword ────► (discard frame, loop)       │
│       │  hotword detected                                               │
│       ▼                                                                 │
│  [VadController]     ──── silence ───────► (wait for speech)           │
│       │  utterance boundary detected                                    │
│       ▼                                                                 │
│  [SpeechToTextEngine]                                                   │
│       │  transcript: String (confidence: Float)                        │
│       ▼                                                                 │
│  [RagPipeline]  ◄──── [OnnxMiniLmEmbedder] ◄──── transcript           │
│       │  embed query → vector search → top-3 context strings           │
│       ▼                                                                 │
│  [PromptTemplate.build(transcript, contexts)]                           │
│       │  full prompt string                                             │
│       ▼                                                                 │
│  [LlmEngine.runInference(prompt)]   (JNI → llama.cpp on NDK thread)    │
│       │  response: String (JSON intent OR freeform answer)             │
│       ▼                                                                 │
│  [IntentParser.parse(response)]                                         │
│       │                                                                 │
│       ├── IntentType.QUERY_KNOWLEDGE ──► TTS(response text)            │
│       │                                                                 │
│       └── IntentType.ACTION_X ──────────► [ActionExecutor]             │
│                                               │                        │
│               ┌───────────────────────────────┤                        │
│               │                               │                        │
│         Android APIs                    SmartHome APIs                 │
│    (PackageManager, AudioManager,    (Google Home SDK,                 │
│     BluetoothAdapter, AlarmManager,  HomeAssistant REST,               │
│     AccessibilityService nodes)      Local LAN HTTP)                   │
│               │                               │                        │
│               └───────── Result ──────────────┘                        │
│                               │                                        │
│                               ▼                                        │
│                    [TextToSpeech.speak(confirmation)]                  │
│                    [ChatViewModel.addEntry()] → [Room DB]              │
│                    [ChatScreen recompose via StateFlow]                │
└─────────────────────────────────────────────────────────────────────────┘
```

## Key Components
1.  **Audio In**: Captures raw PCM data.
2.  **Wake-word**: Porcupine engine monitors the audio stream for the "JULI-E" keyword.
3.  **STT**: VOSK transforms voice to text locally.
4.  **RAG**: SQLite-VSS performs vector search for context injection.
5.  **LLM**: TinyLlama (via llama.cpp) generates responses or intents.
6.  **Intent Engine**: Routes commands to system executors or smart home APIs.
7.  **Text Rendering**: Displays results in the chat UI and initiates TTS.
