package com.example

import com.example.config.BusinessConfig
import com.example.data.PaintCatalog
import com.example.ui.StudioViewModel
import com.example.util.QrCodeGenerator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun `business config contains Jakeer Paintings details`() {
        assertEquals("Jakeer Paintings", BusinessConfig.BUSINESS_NAME)
        assertEquals("Lenin Nagar, Piduguralla", BusinessConfig.LOCATION)
        assertEquals("12+ Years", BusinessConfig.EXPERIENCE_YEARS)
        assertEquals("150+ Houses", BusinessConfig.COMPLETED_HOUSES)
        assertEquals(35, BusinessConfig.ACTIVE_MEMBERS_COUNT)
        assertEquals("8179516340", BusinessConfig.WHATSAPP_NUMBER_LOCAL)
        assertEquals("918179516340", BusinessConfig.whatsappInternationalNumber)
    }

    @Test
    fun `quote validation requires customer name and formats WhatsApp message`() {
        val viewModel = StudioViewModel()
        assertNull(viewModel.validateAndBuildQuoteMessage())
        assertNotNull(viewModel.uiState.value.nameError)

        viewModel.updateCustomerName("Ramesh Babu")
        viewModel.updateLocality("Lenin Nagar, Piduguralla")
        viewModel.selectQuoteBrand("Birla Opus")
        viewModel.applySwatchToQuote(PaintCatalog.swatches.first())

        val message = viewModel.validateAndBuildQuoteMessage()
        assertNotNull(message)
        assertNull(viewModel.uiState.value.nameError)
        assertTrue(message!!.contains("Ramesh Babu"))
        assertTrue(message.contains("Lenin Nagar, Piduguralla"))
        assertTrue(message.contains("Birla Opus"))
        assertTrue(message.contains(BusinessConfig.OFFER_TITLE))
    }

    @Test
    fun `cost estimator calculates min and max budget from sq ft`() {
        val viewModel = StudioViewModel()
        viewModel.updateEstimatorArea("1000")
        viewModel.selectFinishTier(PaintCatalog.finishTiers[1])

        assertEquals(22000, viewModel.uiState.value.estimatedMinCost)
        assertEquals(28000, viewModel.uiState.value.estimatedMaxCost)
    }

    @Test
    fun `active members roster is configured and includes founder`() {
        val activeMembers = BusinessConfig.ACTIVE_MEMBERS.filter { it.isActive }
        assertTrue(BusinessConfig.ACTIVE_MEMBERS_COUNT > 0)
        assertTrue(activeMembers.isNotEmpty())
        assertEquals("Jakeer", activeMembers.first().name)
    }

    @Test
    fun `qr code generator encodes download url into valid matrix`() {
        val matrix = QrCodeGenerator.encodeMatrix(BusinessConfig.APP_DOWNLOAD_URL, 256)
        assertEquals(256, matrix.width)
        assertEquals(256, matrix.height)
    }

    @Test
    fun `gallery contains curated photos and supports adding user photos`() {
        assertEquals(11, PaintCatalog.galleryPhotos.size)

        val viewModel = StudioViewModel()
        assertTrue(viewModel.uiState.value.userPhotos.isEmpty())

        viewModel.addUserPhoto("content://media/picker/0/com.android.providers.media.photopicker/media/42")
        assertEquals(1, viewModel.uiState.value.userPhotos.size)

        val addedId = viewModel.uiState.value.userPhotos.first().id
        viewModel.removeUserPhoto(addedId)
        assertTrue(viewModel.uiState.value.userPhotos.isEmpty())
    }
}
