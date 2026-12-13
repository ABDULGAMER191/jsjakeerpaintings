package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.config.BusinessConfig
import com.example.data.FinishTier
import com.example.data.GalleryPhoto
import com.example.data.PaintCatalog
import com.example.data.PaintSwatch
import com.example.data.PhotoSource
import com.example.data.ServiceCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.NumberFormat
import java.util.Locale

data class StudioUiState(
    val selectedSwatch: PaintSwatch = PaintCatalog.swatches.first(),
    val selectedServiceCategory: ServiceCategory = ServiceCategory.ALL,
    val estimatorAreaSqFt: String = "1200",
    val selectedFinishTier: FinishTier = PaintCatalog.finishTiers[1],
    val customerName: String = "",
    val customerPhone: String = "",
    val locality: String = "",
    val selectedQuoteServices: Set<String> = setOf("Interior Painting"),
    val selectedBrand: String = "Asian Paints",
    val propertySize: String = "2 BHK Home",
    val approxSqFt: String = "",
    val preferredSwatchName: String? = null,
    val visitWindow: String = PaintCatalog.visitWindows.first(),
    val notes: String = "",
    val nameError: String? = null,
    val userPhotos: List<GalleryPhoto> = emptyList()
) {
    val parsedEstimatorSqFt: Int
        get() = estimatorAreaSqFt.filter { it.isDigit() }.toIntOrNull()?.coerceIn(100, 50000) ?: 0

    val estimatedMinCost: Int
        get() = parsedEstimatorSqFt * selectedFinishTier.minRatePerSqFt

    val estimatedMaxCost: Int
        get() = parsedEstimatorSqFt * selectedFinishTier.maxRatePerSqFt
}

class StudioViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(StudioUiState())
    val uiState: StateFlow<StudioUiState> = _uiState.asStateFlow()

    fun selectSwatch(swatch: PaintSwatch) {
        _uiState.update { it.copy(selectedSwatch = swatch) }
    }

    fun applySwatchToQuote(swatch: PaintSwatch) {
        _uiState.update {
            it.copy(
                selectedSwatch = swatch,
                preferredSwatchName = "${swatch.name} (${swatch.code} · ${swatch.finishHint})"
            )
        }
    }

    fun clearPreferredSwatch() {
        _uiState.update { it.copy(preferredSwatchName = null) }
    }

    fun selectServiceCategory(category: ServiceCategory) {
        _uiState.update { it.copy(selectedServiceCategory = category) }
    }

    fun addUserPhoto(uriString: String) {
        val nextIndex = _uiState.value.userPhotos.size + 1
        val newPhoto = GalleryPhoto(
            id = "user_photo_${System.currentTimeMillis()}_$nextIndex",
            title = "Site Photo #$nextIndex",
            category = "My Site Photo",
            brandFinish = "Uploaded from Device",
            source = PhotoSource.UserPicked(uriString),
            isUserAdded = true
        )
        _uiState.update { state ->
            state.copy(userPhotos = listOf(newPhoto) + state.userPhotos)
        }
    }

    fun removeUserPhoto(photoId: String) {
        _uiState.update { state ->
            state.copy(userPhotos = state.userPhotos.filterNot { it.id == photoId })
        }
    }

    fun updateEstimatorArea(areaText: String) {
        val digitsOnly = areaText.filter { it.isDigit() }.take(6)
        _uiState.update { it.copy(estimatorAreaSqFt = digitsOnly) }
    }

    fun selectFinishTier(tier: FinishTier) {
        _uiState.update { it.copy(selectedFinishTier = tier) }
    }

    fun prefillServiceForQuote(serviceTitle: String) {
        val mapped = when {
            serviceTitle.contains("Interior", ignoreCase = true) -> "Interior Painting"
            serviceTitle.contains("Texture", ignoreCase = true) -> "Royal Texture & Stencils"
            serviceTitle.contains("Exterior", ignoreCase = true) -> "Exterior Painting"
            serviceTitle.contains("Waterproof", ignoreCase = true) -> "Waterproofing"
            serviceTitle.contains("Wood", ignoreCase = true) -> "Wood & Metal Polish"
            else -> "Full Home Repaint"
        }
        _uiState.update { state ->
            state.copy(selectedQuoteServices = state.selectedQuoteServices + mapped)
        }
    }

    fun updateCustomerName(value: String) {
        _uiState.update { it.copy(customerName = value, nameError = null) }
    }

    fun updateCustomerPhone(value: String) {
        val sanitized = value.filter { it.isDigit() || it == '+' || it == ' ' }.take(15)
        _uiState.update { it.copy(customerPhone = sanitized) }
    }

    fun updateLocality(value: String) {
        _uiState.update { it.copy(locality = value) }
    }

    fun toggleQuoteService(service: String) {
        _uiState.update { state ->
            val updated = if (state.selectedQuoteServices.contains(service)) {
                if (state.selectedQuoteServices.size > 1) {
                    state.selectedQuoteServices - service
                } else {
                    state.selectedQuoteServices
                }
            } else {
                state.selectedQuoteServices + service
            }
            state.copy(selectedQuoteServices = updated)
        }
    }

    fun selectQuoteBrand(brand: String) {
        _uiState.update { it.copy(selectedBrand = brand) }
    }

    fun selectPropertySize(size: String) {
        _uiState.update { it.copy(propertySize = size) }
    }

    fun updateApproxSqFt(value: String) {
        _uiState.update { it.copy(approxSqFt = value.filter { ch -> ch.isDigit() }.take(6)) }
    }

    fun selectVisitWindow(window: String) {
        _uiState.update { it.copy(visitWindow = window) }
    }

    fun updateNotes(value: String) {
        _uiState.update { it.copy(notes = value) }
    }

    fun resetQuoteForm() {
        _uiState.update {
            it.copy(
                customerName = "",
                customerPhone = "",
                locality = "",
                selectedQuoteServices = setOf("Interior Painting"),
                selectedBrand = "Asian Paints",
                propertySize = "2 BHK Home",
                approxSqFt = "",
                preferredSwatchName = null,
                visitWindow = PaintCatalog.visitWindows.first(),
                notes = "",
                nameError = null
            )
        }
    }

    fun buildEstimatorWhatsAppMessage(): String {
        val state = _uiState.value
        val formatter = NumberFormat.getNumberInstance(Locale("en", "IN"))
        val sqFt = state.parsedEstimatorSqFt.coerceAtLeast(500)
        val minRupees = formatter.format(sqFt * state.selectedFinishTier.minRatePerSqFt)
        val maxRupees = formatter.format(sqFt * state.selectedFinishTier.maxRatePerSqFt)

        return buildString {
            appendLine("Hello *${BusinessConfig.BUSINESS_NAME}* (${BusinessConfig.LOCATION}),")
            appendLine("I checked your Paint Estimate Calculator and would like a *Free Site Visit & Exact Quotation*.")
            appendLine()
            appendLine("*Estimated Paint Area:* $sqFt sq. ft.")
            appendLine("*Finish Tier:* ${state.selectedFinishTier.name} (${state.selectedFinishTier.brandExamples})")
            appendLine("*App Ballpark Range:* ₹$minRupees – ₹$maxRupees")
            appendLine()
            append("Please share available timings for a free site inspection.")
        }
    }

    fun buildQuotePreviewMessage(): String {
        val state = _uiState.value
        val nameDisplay = state.customerName.trim().ifEmpty { "[Your Name]" }
        val areaDisplay = state.locality.trim().ifEmpty { "Piduguralla / Nearby" }
        val servicesDisplay = state.selectedQuoteServices.joinToString(", ")

        return buildString {
            appendLine("Hello *${BusinessConfig.BUSINESS_NAME}*,")
            appendLine("I would like to book a *${BusinessConfig.OFFER_TITLE}*.")
            appendLine()
            appendLine("*Name:* $nameDisplay")
            if (state.customerPhone.isNotBlank()) {
                appendLine("*Phone:* ${state.customerPhone.trim()}")
            }
            appendLine("*Location:* $areaDisplay")
            appendLine("*Service Needed:* $servicesDisplay")
            appendLine("*Preferred Brand:* ${state.selectedBrand}")
            appendLine("*Property Type:* ${state.propertySize}")
            if (state.approxSqFt.isNotBlank()) {
                appendLine("*Approx. Area:* ${state.approxSqFt} sq. ft.")
            }
            state.preferredSwatchName?.let { shade ->
                appendLine("*Liked Shade:* $shade")
            }
            appendLine("*Preferred Visit Time:* ${state.visitWindow}")
            if (state.notes.isNotBlank()) {
                appendLine("*Notes:* ${state.notes.trim()}")
            }
            appendLine()
            append("Please confirm the free site visit schedule.")
        }
    }

    fun validateAndBuildQuoteMessage(): String? {
        val trimmedName = _uiState.value.customerName.trim()
        if (trimmedName.isEmpty()) {
            _uiState.update {
                it.copy(nameError = "Please enter your name before sending on WhatsApp")
            }
            return null
        }
        _uiState.update { it.copy(nameError = null) }
        return buildQuotePreviewMessage()
    }
}
