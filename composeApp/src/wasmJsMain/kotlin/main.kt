import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.CanvasBasedWindow
import androidx.compose.ui.window.ComposeViewport
import di.ComponentCreator
import kotlinx.browser.document
import kotlinx.browser.window

//@OptIn(ExperimentalComposeUiApi::class)
//fun main() {
//    val componentCreator = ComponentCreator()
//    val component = componentCreator.createAppComponent()
//    ComposeViewport(document.body!!) {
//        // FIXME: Has an issue: https://slack-chats.kotlinlang.org/t/16227323/hi-i-have-a-sample-wasmjs-app-uses-few-dom-api-everything-co
//        val currentPath = window.location.pathname.removePrefix("/")
//        val pathInput = PathInput.resolveFrom(currentPath)
//        App(pathInput = pathInput, component = component)
//    }
//}

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
//    val lifecycle = LifecycleRegistry()
//
//    val platformProviders = PlatformProviders()
//    val diComponent = AppDiComponent(
//        platformProviders = platformProviders,
//        buildInfo = BuildInfo(isLocal = AppBuildConfig.IS_LOCAL_BUILD, isProd = AppBuildConfig.IS_PROD_BUILD),
//    )
//
//    diComponent.initialLocale = parseStartingLocale(window.location.href)
//
//    val webHistoryController = DefaultWebHistoryController()
//
//    val fullPath = window.location.pathname + window.location.search
//
//    val root =
//        DefaultRootComponent(
//            diComponent = diComponent,
//            componentContext = DefaultComponentContext(lifecycle = lifecycle),
//            webHistoryController = webHistoryController,
//            deepLink = DeepLink.Web(path = fullPath),
//        )
//
//    // Attach the LifecycleRegistry to document
//    lifecycle.attachToDocument()

//    hideSpinner()

    val componentCreator = ComponentCreator()
    val component = componentCreator.createAppComponent()



    ComposeViewport(document.body!!) {
        val currentPath = window.location.pathname.removePrefix("/")
        val pathInput = PathInput.resolveFrom(currentPath)
        App(pathInput = pathInput, component = component)
    }
}

//fun hideSpinner() {
//    val spinner = document.getElementById("loading") as? HTMLElement
//    spinner?.style?.display = "none"
//}

//private fun parseStartingLocale(url: String): AppLocale? {
//    val queryString = url.substringAfter("?", "")
//
//    val params = queryString.split("&").mapNotNull {
//        val split = it.split("=")
//        if (split.size == 2) {
//            val (key, value) = it.split("=")
//            key to value
//        } else {
//            null
//        }
//    }.toMap()
//
//    return when (params["lang"]?.lowercase()) {
//        LANG_EN -> AppLocale.EN
//        LANG_SI -> AppLocale.SI
//        else -> null
//    }
//}
//
//private const val LANG_EN = "en"
//private const val LANG_SI = "si"
//
//private fun LifecycleRegistry.attachToDocument() {
//    fun onVisibilityChanged() {
//        if (visibilityState(document) == "visible") {
//            Napier.d("resuming")
//            resume()
//        } else {
//            Napier.d("stopping")
//            stop()
//        }
//    }
//    onVisibilityChanged()
//    document.addEventListener(type = "visibilitychange", callback = { onVisibilityChanged() })
//}
//
//// Workaround for Document#visibilityState not available in Wasm
//@JsFun("(document) => document.visibilityState")
//private external fun visibilityState(document: Document): String
