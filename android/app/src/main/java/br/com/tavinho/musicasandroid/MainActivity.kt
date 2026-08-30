package br.com.tavinho.musicasandroid

import android.app.Activity
import android.os.Bundle
import android.util.Log
import br.com.tavinho.musicasandroid.core.YtDlpExtractorEngine
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : Activity() {
    private val scope = CoroutineScope(Dispatchers.Default)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val extractor = YtDlpExtractorEngine(applicationContext)
        scope.launch {
            val result = extractor.probe("https://example.com/")
            Log.i("Phase1Probe", result.message)
        }
    }
}
