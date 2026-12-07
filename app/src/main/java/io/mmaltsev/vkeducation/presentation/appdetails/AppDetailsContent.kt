package io.mmaltsev.vkeducation.presentation.appdetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.mmaltsev.vkeducation.domain.appdetails.AppDetails
import io.mmaltsev.vkeducation.domain.appdetails.Category
import io.mmaltsev.vkeducation.domain.appdetails.SimilarApp
import io.mmaltsev.vkeducation.presentation.theme.VkEducationTheme

private val WideLayoutMinWidth = 720.dp
private val WideLayoutMaxWidth = 1200.dp
private val WideLayoutHorizontalPadding = 24.dp
private val WideLayoutColumnSpacing = 24.dp
private val NarrowLayoutHorizontalPadding = 16.dp

@Composable
fun AppDetailsContent(
    content: AppDetailsState.Content,
    onBackClick: () -> Unit,
    onShareClick: () -> Unit,
    onInstallClick: () -> Unit,
    onReadMoreClick: () -> Unit,
    onDeveloperClick: () -> Unit,
    onSimilarAppDownloadClick: (SimilarApp) -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()

    BoxWithConstraints(modifier = modifier, contentAlignment = Alignment.TopCenter) {
        val isWide = maxWidth >= WideLayoutMinWidth
        val containerPadding = if (isWide) WideLayoutHorizontalPadding else 0.dp
        val sectionPadding = if (isWide) 0.dp else NarrowLayoutHorizontalPadding

        Column(
            Modifier
                .widthIn(max = WideLayoutMaxWidth)
                .fillMaxWidth()
                .verticalScroll(scrollState)
                .padding(horizontal = containerPadding)
        ) {
            Toolbar(
                onBackClick = onBackClick,
                onShareClick = onShareClick,
            )
            Spacer(Modifier.height(8.dp))
            AppDetailsSections(
                isWide = isWide,
                overview = { sectionModifier ->
                    AppOverview(
                        appDetails = content.appDetails,
                        similarApps = content.similarApps,
                        onInstallClick = onInstallClick,
                        onSimilarAppDownloadClick = onSimilarAppDownloadClick,
                        modifier = sectionModifier.padding(horizontal = sectionPadding),
                    )
                },
                information = { sectionModifier ->
                    AppInformation(
                        appDetails = content.appDetails,
                        descriptionCollapsed = content.descriptionCollapsed,
                        showEmptyGallery = !isWide,
                        onReadMoreClick = onReadMoreClick,
                        onDeveloperClick = onDeveloperClick,
                        horizontalPadding = sectionPadding,
                        modifier = sectionModifier,
                    )
                },
            )
        }
    }
}

@Composable
private fun AppDetailsSections(
    isWide: Boolean,
    overview: @Composable (Modifier) -> Unit,
    information: @Composable (Modifier) -> Unit,
) {
    if (isWide) {
        Row(horizontalArrangement = Arrangement.spacedBy(WideLayoutColumnSpacing)) {
            overview(Modifier.weight(1f))
            information(Modifier.weight(1f))
        }
    } else {
        overview(Modifier)
        Spacer(Modifier.height(12.dp))
        information(Modifier)
    }
}

@Composable
private fun AppOverview(
    appDetails: AppDetails,
    similarApps: List<SimilarApp>,
    onInstallClick: () -> Unit,
    onSimilarAppDownloadClick: (SimilarApp) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier) {
        AppDetailsHeader(appDetails = appDetails)
        Spacer(Modifier.height(16.dp))
        InstallButton(
            onClick = onInstallClick,
            modifier = Modifier.fillMaxWidth(),
        )
        if (similarApps.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            SimilarApps(
                apps = similarApps,
                onDownloadClick = onSimilarAppDownloadClick,
            )
        }
    }
}

@Composable
private fun AppInformation(
    appDetails: AppDetails,
    descriptionCollapsed: Boolean,
    showEmptyGallery: Boolean,
    onReadMoreClick: () -> Unit,
    onDeveloperClick: () -> Unit,
    horizontalPadding: Dp,
    modifier: Modifier = Modifier,
) {
    val screenshotUrls = appDetails.screenshotUrlList.orEmpty()

    Column(modifier) {
        if (showEmptyGallery || screenshotUrls.isNotEmpty()) {
            ScreenshotsList(
                screenshotUrlList = screenshotUrls,
                contentPadding = PaddingValues(horizontal = horizontalPadding),
            )
            Spacer(Modifier.height(12.dp))
        }
        AppDescription(
            description = appDetails.description,
            collapsed = descriptionCollapsed,
            onReadMoreClick = onReadMoreClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = horizontalPadding),
        )
        Spacer(Modifier.height(12.dp))
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = horizontalPadding),
            color = MaterialTheme.colorScheme.outlineVariant,
        )
        Spacer(Modifier.height(12.dp))
        Developer(
            name = appDetails.developer,
            onClick = onDeveloperClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = horizontalPadding),
        )
    }
}

@Preview(name = "Телефон", widthDp = 360, heightDp = 800)
@Preview(name = "Планшет", widthDp = 1024, heightDp = 600)
@Composable
private fun Preview() {
    VkEducationTheme {
        AppDetailsContent(
            content = AppDetailsState.Content(
                appDetails = AppDetails(
                    id = "fa2e31b8-1234-4cf7-9914-108a170a1b01",
                    name = "Гильдия Героев: Экшен ММО РПГ",
                    developer = "VK Play",
                    category = Category.GAME,
                    ageRating = 12,
                    size = 223.7f,
                    screenshotUrlList = listOf(
                        "https://static.rustore.ru/imgproxy/-y8kd-4B6MQ-1OKbAbnoAIMZAzvoMMG9dSiHMpFaTBc/preset:web_scr_lnd_335/plain/https://static.rustore.ru/apk/393868735/content/SCREENSHOT/dfd33017-e90d-4990-aa8c-6f159d546788.jpg@webp",
                        "https://static.rustore.ru/imgproxy/dZCvNtRKKFpzOmGlTxLszUPmwi661IhXynYZGsJQvLw/preset:web_scr_lnd_335/plain/https://static.rustore.ru/apk/393868735/content/SCREENSHOT/60ec4cbc-dcf6-4e69-aa6f-cc2da7de1af6.jpg@webp",
                        "https://static.rustore.ru/imgproxy/g5whSI1uNqaL2TUO7TFfM8M63vXpWXNCm2vlX4Ahvc4/preset:web_scr_lnd_335/plain/https://static.rustore.ru/apk/393868735/content/SCREENSHOT/c2dde8bc-c4ab-482a-80a5-2789149f598d.jpg@webp",
                        "https://static.rustore.ru/imgproxy/TjeurtC7BczOVJt74XhjGYuQnG1l4rx6zpDqyMb00GY/preset:web_scr_lnd_335/plain/https://static.rustore.ru/apk/393868735/content/SCREENSHOT/08318f76-7a9c-43aa-b4a7-1aa878d00861.jpg@webp",
                    ),
                    iconUrl = "https://static.rustore.ru/imgproxy/APsbtHxkVa4MZ0DXjnIkSwFQ_KVIcqHK9o3gHY6pvOQ/preset:web_app_icon_62/plain/https://static.rustore.ru/apk/393868735/content/ICON/3f605e3e-f5b3-434c-af4d-77bc5f38820e.png@webp",
                    description = "Легендарный рейд героев в Фэнтези РПГ. Станьте героем гильдии и зразите мастера подземелья!"
                ),
                similarApps = List(15) { index ->
                    SimilarApp(
                        id = "similar-app-$index",
                        name = "Гильдия Героев: Экшен ММО РПГ: $index",
                        iconUrl = "https://static.rustore.ru/imgproxy/APsbtHxkVa4MZ0DXjnIkSwFQ_KVIcqHK9o3gHY6pvOQ/preset:web_app_icon_62/plain/https://static.rustore.ru/apk/393868735/content/ICON/3f605e3e-f5b3-434c-af4d-77bc5f38820e.png@webp",
                    )
                },
                descriptionCollapsed = false,
            ),
            onReadMoreClick = {},
            onBackClick = {},
            onShareClick = {},
            onInstallClick = {},
            onDeveloperClick = {},
            onSimilarAppDownloadClick = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}
