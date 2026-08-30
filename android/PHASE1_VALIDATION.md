# Validação prática prevista — Fase 1

## ExtractorEngine
Dependência fixada:

`dev.ffmpegkit-maintained:yt-dlp-android:2.0.2`

Smoke test:

1. instalar APK arm64-v8a;
2. iniciar MainActivity;
3. verificar Logcat com tag `Phase1Probe`;
4. resultado esperado: inicialização do runtime CPython/yt-dlp sem dependência externa.

## MP3
A dependência escolhida é:

`dev.ffmpegkit-maintained:ffmpeg-kit-audio:8.1.7`

O artefato declara incluir LAME e é LGPL. Antes da adoção definitiva na próxima fase, o teste obrigatório é executar:

`ffmpeg -encoders`

pela API do FFmpegKit e confirmar a presença de `libmp3lame`, seguido de uma conversão real de arquivo de teste.

Se esse runtime não expuser `libmp3lame` apesar da declaração do artefato, ele será rejeitado antes da integração do pipeline principal.
