package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import android.widget.Toast
import com.example.config.BusinessConfig
import com.example.data.PaintCatalog
import com.example.ui.StudioUiState
import com.example.ui.components.SectionHeading
import com.example.ui.components.WhatsAppPrimaryButton
import com.example.util.IntentLauncher

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuoteScreen(
    uiState: StudioUiState,
    previewMessage: String,
    onNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onLocalityChange: (String) -> Unit,
    onToggleService: (String) -> Unit,
    onSelectBrand: (String) -> Unit,
    onSelectPropertySize: (String) -> Unit,
    onApproxSqFtChange: (String) -> Unit,
    onSelectVisitWindow: (String) -> Unit,
    onNotesChange: (String) -> Unit,
    onClearPreferredSwatch: () -> Unit,
    onResetForm: () -> Unit,
    onSubmitWhatsAppQuote: () -> String?,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                SectionHeading(
                    eyebrow = BusinessConfig.OFFER_TITLE,
                    title = "Book Your Free Site Visit",
                    actionLabel = "Reset",
                    onActionClick = onResetForm
                )
            }

            // Free Offer Banner
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.EventAvailable,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Free Site Visit & Quotation in ${BusinessConfig.LOCATION}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                            Text(
                                text = "Fill your details below — opens WhatsApp (${BusinessConfig.WHATSAPP_NUMBER_LOCAL}) ready to send.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.85f)
                            )
                        }
                    }
                }
            }

            // Selected Swatch Badge if chosen from Home Shade Studio
            uiState.preferredSwatchName?.let { shade ->
                item {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Palette,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Selected Shade: $shade",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                            IconButton(
                                onClick = onClearPreferredSwatch,
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("quote_clear_swatch_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Close,
                                    contentDescription = "Remove selected shade",
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }
                }
            }

            // Customer Contact Details
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "1. Your Details",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        OutlinedTextField(
                            value = uiState.customerName,
                            onValueChange = onNameChange,
                            label = { Text("Full Name *") },
                            placeholder = { Text("Enter your name") },
                            isError = uiState.nameError != null,
                            supportingText = uiState.nameError?.let { err -> { Text(err) } },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                capitalization = KeyboardCapitalization.Words
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quote_name_input")
                        )
                        OutlinedTextField(
                            value = uiState.customerPhone,
                            onValueChange = onPhoneChange,
                            label = { Text("Mobile Number (Optional)") },
                            placeholder = { Text("10-digit phone number") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quote_phone_input")
                        )
                        OutlinedTextField(
                            value = uiState.locality,
                            onValueChange = onLocalityChange,
                            label = { Text("Area / Colony in Piduguralla") },
                            placeholder = { Text("e.g., Lenin Nagar, Main Bazar, Pillutla Road") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                capitalization = KeyboardCapitalization.Words
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quote_locality_input")
                        )
                    }
                }
            }

            // Services & Brand Selection
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "2. Work & Preferred Paint Brand",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Select Services (tap multiple)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PaintCatalog.quoteServiceTypes.forEach { service ->
                                val selected = uiState.selectedQuoteServices.contains(service)
                                FilterChip(
                                    selected = selected,
                                    onClick = { onToggleService(service) },
                                    label = { Text(service) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier.testTag("quote_service_chip_${service.lowercase().replace(" ", "_")}")
                                )
                            }
                        }

                        Text(
                            text = "Preferred Brand",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PaintCatalog.quoteBrands.forEach { brand ->
                                val selected = uiState.selectedBrand == brand
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSelectBrand(brand) },
                                    label = { Text(brand) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.secondary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onSecondary
                                    ),
                                    modifier = Modifier.testTag("quote_brand_chip_${brand.lowercase().replace(" ", "_")}")
                                )
                            }
                        }
                    }
                }
            }

            // Property Size, Visit Timing, Notes
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "3. Property & Visit Timing",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PaintCatalog.propertySizes.forEach { size ->
                                val selected = uiState.propertySize == size
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSelectPropertySize(size) },
                                    label = { Text(size) },
                                    modifier = Modifier.testTag("quote_size_chip_${size.lowercase().replace(" ", "_")}")
                                )
                            }
                        }

                        OutlinedTextField(
                            value = uiState.approxSqFt,
                            onValueChange = onApproxSqFtChange,
                            label = { Text("Approx. Area in Sq. Ft. (Optional)") },
                            placeholder = { Text("Leave blank if unsure — we measure free") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quote_sqft_input")
                        )

                        Text(
                            text = "Preferred Free Site Visit Time",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PaintCatalog.visitWindows.forEach { window ->
                                val selected = uiState.visitWindow == window
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSelectVisitWindow(window) },
                                    label = { Text(window) },
                                    modifier = Modifier.testTag("quote_visit_chip_${window.take(7).lowercase()}")
                                )
                            }
                        }

                        OutlinedTextField(
                            value = uiState.notes,
                            onValueChange = onNotesChange,
                            label = { Text("Additional Notes (Optional)") },
                            placeholder = { Text("e.g., Dampness near balcony, need texture wall in hall") },
                            minLines = 2,
                            maxLines = 4,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quote_notes_input")
                        )
                    }
                }
            }

            // Live WhatsApp Message Preview
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "WHATSAPP MESSAGE PREVIEW",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            IconButton(
                                onClick = {
                                    IntentLauncher.copyToClipboard(
                                        context,
                                        "Jakeer Paintings Quote",
                                        previewMessage
                                    )
                                    Toast.makeText(
                                        context,
                                        "Quote summary copied",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                },
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("quote_copy_preview_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ContentCopy,
                                    contentDescription = "Copy quote summary",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        Text(
                            text = previewMessage,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Primary Submit to WhatsApp Button
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    WhatsAppPrimaryButton(
                        text = "Send Quote on WhatsApp (${BusinessConfig.WHATSAPP_NUMBER_LOCAL})",
                        onClick = {
                            val message = onSubmitWhatsAppQuote()
                            if (message != null) {
                                IntentLauncher.openWhatsApp(context, message)
                            }
                        },
                        testTag = "quote_submit_whatsapp_btn",
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedButton(
                        onClick = onResetForm,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("quote_reset_bottom_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Clear Form")
                    }
                }
            }
        }
    }
}
