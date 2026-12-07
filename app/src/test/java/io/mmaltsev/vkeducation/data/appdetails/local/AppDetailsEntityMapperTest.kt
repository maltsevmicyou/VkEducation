package io.mmaltsev.vkeducation.data.appdetails.local

import io.mmaltsev.vkeducation.domain.appdetails.AppDetails
import io.mmaltsev.vkeducation.domain.appdetails.Category
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AppDetailsEntityMapperTest {
    private val mapper = AppDetailsEntityMapper()

    @Test
    fun roundTripsMultipleScreenshotUrls() {
        val screenshots = listOf(
            "https://example.test/first.png",
            "https://example.test/second.png",
        )

        val entity = mapper.toEntity(appDetails(screenshots))
        val restored = mapper.toDomain(entity)

        assertEquals(screenshots, restored.screenshotUrlList)
    }

    @Test
    fun preservesEmptyScreenshotList() {
        val entity = mapper.toEntity(appDetails(emptyList()))

        assertEquals("[]", entity.screenshots)
        assertEquals(emptyList<String>(), mapper.toDomain(entity).screenshotUrlList)
    }

    @Test
    fun preservesMissingScreenshotList() {
        val entity = mapper.toEntity(appDetails(null))

        assertNull(entity.screenshots)
        assertNull(mapper.toDomain(entity).screenshotUrlList)
    }

    @Test
    fun readsExistingDatabaseRowsWithoutScreenshots() {
        val oldEntity = AppDetailsEntity(
            id = "old-app",
            name = "Old app",
            developer = "Old developer",
            category = Category.APP,
            ageRating = 3,
            size = 8f,
            iconUrl = "https://example.test/icon.png",
            screenshots = null,
            description = "Old description",
        )

        assertNull(mapper.toDomain(oldEntity).screenshotUrlList)
    }

    private fun appDetails(screenshots: List<String>?) = AppDetails(
        id = "app-id",
        name = "Example app",
        developer = "Example developer",
        category = Category.APP,
        ageRating = 3,
        size = 8f,
        iconUrl = "https://example.test/icon.png",
        screenshotUrlList = screenshots,
        description = "Example description",
    )
}
