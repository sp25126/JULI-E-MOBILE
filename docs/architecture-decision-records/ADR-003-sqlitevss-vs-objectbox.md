# ADR-003: SQLite-VSS vs ObjectBox 🗃️

## Status
Accepted

## Context
JULI-E performs Retrieval-Augmented Generation (RAG) to provide contextual answers from local user data. This requires an embedded vector database capable of semantic search (cosine similarity/L2 distance) on 128-512 dimension embeddings (MiniLM-L6-v2).

## Decision
We will use **SQLite with the VSS extension** as the primary vector store.

## Rationale
1. **Zero Additional Dependency**: SQLite is already built into Android; the VSS extension is extremely lightweight and can be linked into the native library easily.
2. **Standardized Querying**: Familiar SQL syntax for metadata filtering combined with vector search.
3. **Maturity**: Proven reliability across millions of SQLite-based mobile applications.
4. **Integration with Room**: While Room doesn't natively support VSS, raw query support allows for seamless integration into existing Room-based data flows.

## Alternatives Considered
- **ObjectBox (Rejection Reason)**: Requires a proprietary NoSQL engine and higher binary size. Excellent for general object storage but more complex than SQLite-VSS for pure vector search integration.
- **ChromaDB / Qdrant (Rejection Reason)**: Designed as server-side vector databases; not suitable for embedded Android use.

## Consequences
- **Positive**: Low memory footprint and high query performance for local datasets (< 100K documents).
- **Negative**: Requires custom native build to include the `sqlite-vss` extension.
