# ADR-002: Llama.cpp vs MLC-LLM 🚀

## Status
Accepted

## Context
JULI-E requires an on-device LLM runtime capable of executing quantized Large Language Models (LLMs) on modern Android devices. The runtime must be performant, support GGUF model formats, and allow for efficient JNI integration.

## Decision
We will use **llama.cpp** as our primary LLM inference engine.

## Rationale
1. **Model Versatility**: llama.cpp has the widest support for GGUF model formats, which are industry standard for quantization (`Q4_K_M`, `Q5_0`).
2. **Community Ecosystem**: Large, active contributor base ensuring continuous optimizations for ARM/NEON architectures.
3. **Control**: Low-level C++ API allows for precise memory management and thermal throttling Control, critical for mobile device longevity.
4. **Build Complexity**: While MLC-LLM (TVM-based) offers excellent GPU acceleration, its build complexity and model compilation time are significantly higher than llama.cpp.

## Alternatives Considered
- **MLC-LLM (Rejection Reason)**: Higher setup overhead and more restrictive model compilation pipeline. Lack of direct GGUF support without conversion.
- **ExecuTorch (Rejection Reason)**: Relatively new at the time of architectural planning, with fewer pre-quantized small models optimized for 4-6GB RAM devices.

## Consequences
- **Positive**: Direct access to thousands of pre-quantized models on Hugging Face. Reliable CPU/GPU offloading on modern Snapdragon/Mediatek chips.
- **Negative**: Requires manual JNI bridge development and JNI memory management.
