package ui.image

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.memory.MemoryCache
import coil3.request.crossfade
import coil3.util.DebugLogger

@Composable
fun imageLoader(): ImageLoader {
    val ctx = LocalPlatformContext.current
    return remember {
        val defaultMemCache = MemoryCache.Builder()
            .maxSizePercent(ctx)
            .build()

        ImageLoader(ctx).newBuilder()
            .memoryCache(defaultMemCache)
            .crossfade(true)
            .logger(
                DebugLogger()
            ).build()
    }
}

@Composable
fun UrlImage(url: String, modifier: Modifier = Modifier, contentScale: ContentScale = ContentScale.Inside) {
    val loader = imageLoader()

    AsyncImage(
        model = url,
        contentDescription = null,
        imageLoader = loader,
        modifier = modifier,
        contentScale = contentScale,
    )
}

