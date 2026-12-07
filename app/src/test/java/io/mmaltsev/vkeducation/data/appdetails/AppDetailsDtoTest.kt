package io.mmaltsev.vkeducation.data.appdetails

import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Test

class AppDetailsDtoTest {
    @Test
    fun decodesScreenshotUrlsFromCatalogField() {
        val json = Json { ignoreUnknownKeys = true }
        val response = """
            {
              "id": "fa2e31b8-1234-4cf7-9914-108a170a1b01",
              "name": "Example app",
              "developer": "Example developer",
              "category": "Приложения",
              "ageRating": 3,
              "size": 8.0,
              "iconUrl": "https://example.test/icon.png",
              "screenshotUrlList": [
                "https://example.test/first.png",
                "https://example.test/second.png"
              ],
              "description": "Example description"
            }
        """.trimIndent()

        val details = json.decodeFromString<AppDetailsDto>(response)

        assertEquals(
            listOf("https://example.test/first.png", "https://example.test/second.png"),
            details.screenshots,
        )
    }
}
