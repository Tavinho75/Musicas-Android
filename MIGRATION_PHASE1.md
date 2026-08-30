# ETAPA 3 — FASE 1

## Snapshot
A versão funcional anterior foi preservada sem alterações no branch:

`snapshot/pre-android-migration-2026-08-30`

A implementação Android desta fase está isolada em:

`migration/android-phase-1`

Nenhum arquivo da versão Python/Windows foi removido.

## Escopo desta fase
- base Capacitor preparada;
- projeto Android mínimo com minSdk 29;
- ABI arm64-v8a;
- smoke test isolado do yt-dlp-android;
- abstração ExtractorEngine;
- abstração MediaProcessor;
- validação da dependência FFmpeg com MP3/LAME.

Não há fila, autenticação, downloads completos ou interface final nesta fase.
