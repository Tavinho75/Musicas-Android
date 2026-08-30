package br.com.tavinho.musicasandroid.core

import android.content.Context
import com.ffmpegkit.ytdlp.YtDlp
import com.ffmpegkit.ytdlp.YtDlpException

class YtDlpExtractorEngine(
    context: Context
) : ExtractorEngine {

    private var initialized = false

    init {
        initialized = try {
            YtDlp.init(context.applicationContext)
            true
        } catch (error: YtDlpException) {
            false
        }
    }

    override suspend fun probe(url: String): ExtractorProbeResult {
        return if (initialized) {
            ExtractorProbeResult(
                initialized = true,
                message = "yt-dlp-android inicializado; integração Kotlin → ExtractorEngine disponível."
            )
        } else {
            ExtractorProbeResult(
                initialized = false,
                message = "Falha ao inicializar yt-dlp-android."
            )
        }
    }
}
