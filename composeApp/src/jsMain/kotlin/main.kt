import androidx.compose.material3.Text
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.CanvasBasedWindow
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document
import kotlinx.browser.window
import org.w3c.dom.url.URL
//import org.jetbrains.skiko.wasm.onWasmReady

@OptIn(ExperimentalComposeUiApi::class)
fun main() {

//    onWasmReady {
        CanvasBasedWindow("Wasm Routing") {
//                val currentPath = window.location.pathname

                Text("Hello: ")
        }
//    }

//    ComposeViewport(document.body!!) {
//
//        Text("Wassup dawg")
//
////    ComposeViewport(viewportContainerId = "root") {
////        val currentPath = window.location.pathname
////
//////        Text("Hello: " + currentPath)
////
////        App(input = currentPath)
////        when {
////            currentPath.endsWith("/test") -> TestScreen()
////            else -> MainScreen()
////        }
//    }

//    val url = window.location.href
//    val uri = URL(url)
//
//    val pathName = uri.pathname
//
//    ComposeViewport(document.body!!) {
//        Text("uri: $uri, url: $url")
////        App()
//    }
}