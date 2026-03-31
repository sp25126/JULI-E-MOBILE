# Permissions Rationale 🛡️

JULI-E is privacy-first. This document explains why we request specific Android permissions and how we protect your data.

## Requested Permissions

| Permission | Rationale |
|---|---|
| `RECORD_AUDIO` | Required to listen for the "JULI-E" wake word and to perform on-device speech-to-text. |
| `FOREGROUND_SERVICE` | Required to keep the assistant active when the app is in the background. |
| `FOREGROUND_SERVICE_MICROPHONE` | Required for continuous hotword monitoring (Android 12+). |
| `POST_NOTIFICATIONS` | Required to show the persistent "JULI-E is listening" indicator in the notification shade. |
| `INTERNET` | **Optional.** Used only for downloading AI models (TinyLlama/VOSK) and optional Google Home/Home Assistant cloud integrations. |
| `BLUETOOTH_CONNECT` | Used for local smart light and device control via BLE. |
| `BIND_ACCESSIBILITY_SERVICE` | Required for "Global Actions" like opening notifications, clicking buttons for voice commands, or global UI navigation. |

## Privacy Guardrails
1. **Local Audio Processing**: Audio stream is processed purely in RAM. We never store raw audio on disk unless debugging is explicitly enabled by the user.
2. **No External Telemetry**: JULI-E does not send voice fragments or transcripts to any external servers.
3. **Transparency**: The persistent notification serves as a clear indicator that the microphone is active.
4. **Keystore Security**: All smart home tokens are stored in the Android Keystore-backed `EncryptedSharedPreferences`.
