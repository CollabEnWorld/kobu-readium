package com.margelo.nitro.kobureadiumrn

import android.view.View
import android.widget.FrameLayout
import androidx.core.graphics.toColorInt
import com.facebook.proguard.annotations.DoNotStrip
import com.facebook.react.uimanager.ThemedReactContext
import kotlinx.coroutines.*
import org.readium.r2.shared.publication.Publication
import org.readium.r2.shared.util.asset.AssetRetriever
import org.readium.r2.shared.util.http.DefaultHttpClient
import org.readium.r2.streamer.PublicationOpener
import org.readium.r2.streamer.parser.DefaultPublicationParser
import org.readium.r2.navigator.epub.EpubNavigatorFragment

@DoNotStrip
class HybridKobuReadiumRn(val context: ThemedReactContext) : HybridKobuReadiumRnSpec() {

    // The view that will host the EPUB navigator
    override val view: FrameLayout = FrameLayout(context)

    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())
    private val httpClient = DefaultHttpClient()
    private lateinit var assetRetriever: AssetRetriever
    private lateinit var publicationOpener: PublicationOpener
    private var publication: Publication? = null
    private var navigatorFragment: EpubNavigatorFragment? = null

    // Event callbacks
    var onPageChanged: ((locator: Map<String, Any>) -> Unit)? = null
    var onSelectionChanged: ((selection: Map<String, Any>?) -> Unit)? = null

    override fun initialize() {
        super.initialize()

        val ctx = context
        assetRetriever = AssetRetriever(ctx.contentResolver, httpClient)

        publicationOpener = PublicationOpener(
            publicationParser = DefaultPublicationParser(
                context = ctx,
                httpClient = httpClient,
                assetRetriever = assetRetriever,
                pdfFactory = null
            )
        )
    }
}
