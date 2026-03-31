#!/bin/bash

# Configuration
MODEL_DIR="app/src/main/assets"
LLM_MODEL_URL="https://huggingface.co/TheBloke/TinyLlama-1.1B-Chat-v1.0-GGUF/resolve/main/tinyllama-1.1b-chat-v1.0.Q4_K_M.gguf"
VOSK_MODEL_URL="https://alphacephei.com/vosk/models/vosk-model-small-en-us-0.15.zip"

echo "🚀 JULI-E Model Downloader"
mkdir -p "$MODEL_DIR"

# Download LLM Model
if [ ! -f "$MODEL_DIR/tinyllama-chat.gguf" ]; then
    echo "Downloading TinyLlama (GGUF)..."
    curl -L "$LLM_MODEL_URL" -o "$MODEL_DIR/tinyllama-chat.gguf"
else
    echo "TinyLlama model already exists."
fi

# Download VOSK Model
if [ ! -d "$MODEL_DIR/vosk-model-small-en-us" ]; then
    echo "Downloading VOSK Small EN model..."
    curl -L "$VOSK_MODEL_URL" -o "$MODEL_DIR/vosk_model.zip"
    unzip "$MODEL_DIR/vosk_model.zip" -d "$MODEL_DIR"
    mv "$MODEL_DIR/vosk-model-small-en-us-0.15" "$MODEL_DIR/vosk-model-small-en-us"
    rm "$MODEL_DIR/vosk_model.zip"
else
    echo "VOSK model already exists."
fi

echo "✅ All models ready."
