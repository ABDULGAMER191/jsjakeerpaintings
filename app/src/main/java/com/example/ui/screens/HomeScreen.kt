package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.FormatPaint
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.config.BusinessConfig
import com.example.data.GalleryPhoto
import com.example.data.PaintCatalog
import com.example.data.PaintSwatch
import com.example.ui.StudioUiState
import com.example.ui.components.GalleryPhotoImage
import com.example.ui.components.PhotoLightboxDialog
import com.example.ui.components.SectionHeading
import com.example.ui.components.StudioTopHeader
import com.example.ui.components.WhatsAppPrimaryButton
import com.example.util.IntentLauncher

@Composable
fun HomeScreen(
    uiState: StudioUiState,
    onBookFreeVisitClick: () -> Unit,
    onExploreServicesClick: () -> Unit,
    onSelectSwatch: (PaintSwatch) -> Unit,
    onUseSwatchInQuote: (PaintSwatch) -> Unit,
    onShowQrSheet: () -> Unit,
    onAddUserPhoto: (String) -> Unit,
    onRemoveUserPhoto: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedPhoto by remember { mutableStateOf<GalleryPhoto?>(null) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: SecurityException) {
                // Temporary read permission is still valid for the active session
            }
            onAddUserPhoto(uri.toString())
        }
    }

    val allGalleryPhotos = remember(uiState.userPhotos) {
        uiState.userPhotos + PaintCatalog.galleryPhotos
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            item {
                StudioTopHeader(
                    onQrClick = onShowQrSheet,
                    onCallClick = { IntentLauncher.openDialer(context) },
                    onWhatsAppClick = {
                        IntentLauncher.openWhatsApp(
                            context,
                            "Hello ${BusinessConfig.BUSINESS_NAME} (${BusinessConfig.LOCATION}), I'd like to enquire about painting services and book a Free Site Visit & Quotation."
                        )
                    }
                )
            }

            // Editorial Hero Banner Card
            item {
                HeroShowcaseCard(
                    onBookFreeVisitClick = onBookFreeVisitClick,
                    onWhatsAppDirectClick = {
                        IntentLauncher.openWhatsApp(
                            context,
                            "Hello ${BusinessConfig.BUSINESS_NAME}, I would like to book a Free Site Visit & Quotation in Piduguralla."
                        )
                    },
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            // 3 Trust Pillar Cards
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    TrustMetricTile(
                        icon = Icons.Filled.WorkspacePremium,
                        value = BusinessConfig.EXPERIENCE_YEARS,
                        label = "Experience",
                        modifier = Modifier.weight(1f)
                    )
                    TrustMetricTile(
                        icon = Icons.Filled.EventAvailable,
                        value = BusinessConfig.COMPLETED_HOUSES,
                        label = "Completed",
                        modifier = Modifier.weight(1f)
                    )
                    TrustMetricTile(
                        icon = Icons.Filled.FormatPaint,
                        value = "${BusinessConfig.ACTIVE_MEMBERS_COUNT}+ Crew",
                        label = "Active Painters",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Project Photo Gallery Carousel
            item {
                Column {
                    SectionHeading(
                        eyebrow = "Completed Work",
                        title = "Project Photo Gallery",
                        actionLabel = "+ Add Photo",
                        onActionClick = {
                            photoPickerLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        },
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(allGalleryPhotos, key = { it.id }) { photo ->
                            GalleryPhotoCard(
                                photo = photo,
                                onClick = { selectedPhoto = photo }
                            )
                        }
                        item {
                            AddPhotoTile(
                                onClick = {
                                    photoPickerLauncher.launch(
                                        PickVisualMediaRequest(
                                            ActivityResultContracts.PickVisualMedia.ImageOnly
                                        )
                                    )
                                }
                            )
                        }
                    }
                }
            }

            // Interactive Wall Shade Previewer
            item {
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    SectionHeading(
                        eyebrow = "Interactive Shade Studio",
                        title = "Preview Your Wall Tone"
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    InteractiveShadeStudioCard(
                        selectedSwatch = uiState.selectedSwatch,
                        onSelectSwatch = onSelectSwatch,
                        onUseSwatchInQuote = { onUseSwatchInQuote(uiState.selectedSwatch) },
                        onSendShadeOnWhatsApp = {
                            val swatch = uiState.selectedSwatch
                            IntentLauncher.openWhatsApp(
                                context,
                                "Hello ${BusinessConfig.BUSINESS_NAME}, I liked the *${swatch.name}* (${swatch.code} · ${swatch.finishHint}) shade in your app. Can we check similar samples during a Free Site Visit?"
                            )
                        }
                    )
                }
            }

            // Trusted Paint Brands Carousel
            item {
                Column {
                    SectionHeading(
                        eyebrow = "Authorized Application",
                        title = "Trusted Paint Brands",
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(PaintCatalog.brands) { brand ->
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                                ),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.width(190.dp)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .size(12.dp)
                                                .clip(CircleShape)
                                                .background(brand.accentColor)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = brand.name,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = brand.specialty,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Featured Services Preview
            item {
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    SectionHeading(
                        eyebrow = "What We Craft",
                        title = "Signature Services",
                        actionLabel = "See All",
                        onActionClick = onExploreServicesClick
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        PaintCatalog.services.take(3).forEach { service ->
                            Card(
                                onClick = onExploreServicesClick,
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                                ),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("home_service_card_${service.id}")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Image(
                                        painter = painterResource(id = service.imageRes),
                                        contentDescription = service.title,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .size(84.dp)
                                            .clip(RoundedCornerShape(14.dp))
                                    )
                                    Spacer(modifier = Modifier.width(14.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = service.category.label.uppercase(),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.secondary,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = service.title,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Spacer(modifier = Modifier.height(3.dp))
                                        Text(
                                            text = service.recommendedBrands,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 2
                                        )
                                    }
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = "View service",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.padding(start = 8.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Bottom Direct CTA Card
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "${BusinessConfig.OFFER_TITLE} · ${BusinessConfig.ACTIVE_MEMBERS_LABEL}".uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Planning a fresh coat for your home in Piduguralla?",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = BusinessConfig.OFFER_SUBTITLE,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            WhatsAppPrimaryButton(
                                text = "WhatsApp Quote",
                                onClick = {
                                    IntentLauncher.openWhatsApp(
                                        context,
                                        "Hello ${BusinessConfig.BUSINESS_NAME}, I want to request a Free Site Visit & Quotation."
                                    )
                                },
                                testTag = "home_bottom_whatsapp_btn",
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedButton(
                                onClick = { IntentLauncher.openDialer(context) },
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(
                                    1.dp,
                                    MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.45f)
                                ),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier
                                    .height(54.dp)
                                    .testTag("home_bottom_call_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Call,
                                    contentDescription = "Call Now",
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Call")
                            }
                        }
                    }
                }
            }
        }
    }

    selectedPhoto?.let { photo ->
        PhotoLightboxDialog(
            photo = photo,
            onDismiss = { selectedPhoto = null },
            onAskSimilarOnWhatsApp = { chosen ->
                selectedPhoto = null
                IntentLauncher.openWhatsApp(
                    context,
                    "Hello ${BusinessConfig.BUSINESS_NAME}, I saw \"${chosen.title}\" (${chosen.brandFinish}) in your Photo Gallery and would like a Free Site Visit for a similar finish."
                )
            },
            onRemoveUserPhoto = onRemoveUserPhoto
        )
    }
}

@Composable
private fun GalleryPhotoCard(
    photo: GalleryPhoto,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .width(236.dp)
            .testTag("gallery_photo_${photo.id}")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
        ) {
            GalleryPhotoImage(
                source = photo.source,
                contentDescription = photo.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.15f),
                                Color(0xFF0E1D16).copy(alpha = 0.88f)
                            )
                        )
                    )
            )
            Surface(
                shape = CircleShape,
                color = Color.Black.copy(alpha = 0.50f),
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(10.dp)
            ) {
                Text(
                    text = photo.category,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(14.dp)
            ) {
                Text(
                    text = photo.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = photo.brandFinish,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFF5E6C4),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun AddPhotoTile(onClick: () -> Unit) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .width(148.dp)
            .height(210.dp)
            .testTag("gallery_add_photo_tile")
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Filled.AddPhotoAlternate,
                contentDescription = "Add site photo from phone",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(34.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Add Site Photo",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "From Phone",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun HeroShowcaseCard(
    onBookFreeVisitClick: () -> Unit,
    onWhatsAppDirectClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(28.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(330.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_real_modern_home),
                contentDescription = "Jakeer Paintings completed modern home exterior project",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF102119).copy(alpha = 0.30f),
                                Color(0xFF102119).copy(alpha = 0.58f),
                                Color(0xFF0E1D16).copy(alpha = 0.94f)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color(0xFFF5E6C4),
                    contentColor = Color(0xFF312104)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Brush,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "${BusinessConfig.OFFER_TITLE} · ${BusinessConfig.EXPERIENCE_YEARS}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Column {
                    Text(
                        text = "Walls Finished\nWith ${BusinessConfig.EXPERIENCE_YEARS}\nof Mastery",
                        style = MaterialTheme.typography.displaySmall,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Serving ${BusinessConfig.LOCATION} with Asian Paints, Berger & Birla Opus.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.88f)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = onBookFreeVisitClick,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.secondary,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("hero_book_visit_btn")
                        ) {
                            Text(
                                text = "Free Site Visit",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                        OutlinedButton(
                            onClick = onWhatsAppDirectClick,
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.65f)),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("hero_whatsapp_btn")
                        ) {
                            Text(
                                text = "WhatsApp",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TrustMetricTile(
    icon: ImageVector,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun InteractiveShadeStudioCard(
    selectedSwatch: PaintSwatch,
    onSelectSwatch: (PaintSwatch) -> Unit,
    onUseSwatchInQuote: () -> Unit,
    onSendShadeOnWhatsApp: () -> Unit
) {
    val animatedWallColor by animateColorAsState(
        targetValue = selectedSwatch.color,
        animationSpec = tween(durationMillis = 320),
        label = "wall_swatch_color"
    )
    val contentOnWall = if (selectedSwatch.isDarkWall) Color.White else Color(0xFF1D1B18)

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Live simulated wall preview block
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(124.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                animatedWallColor,
                                animatedWallColor.copy(alpha = 0.86f)
                            )
                        )
                    )
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = contentOnWall.copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = "${selectedSwatch.code} · ${selectedSwatch.family}",
                                style = MaterialTheme.typography.labelSmall,
                                color = contentOnWall,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Icon(
                            imageVector = Icons.Filled.Palette,
                            contentDescription = null,
                            tint = contentOnWall.copy(alpha = 0.85f),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Column {
                        Text(
                            text = selectedSwatch.name,
                            style = MaterialTheme.typography.headlineMedium,
                            color = contentOnWall
                        )
                        Text(
                            text = "Recommended Finish: ${selectedSwatch.finishHint}",
                            style = MaterialTheme.typography.bodySmall,
                            color = contentOnWall.copy(alpha = 0.85f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Swatch selector row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                PaintCatalog.swatches.forEach { swatch ->
                    val isSelected = swatch.code == selectedSwatch.code
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .clickable { onSelectSwatch(swatch) }
                            .testTag("swatch_${swatch.code}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(if (isSelected) 40.dp else 34.dp)
                                .clip(CircleShape)
                                .background(swatch.color)
                                .border(
                                    width = if (isSelected) 2.5.dp else 1.dp,
                                    color = if (isSelected) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.outlineVariant
                                    },
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Filled.Check,
                                    contentDescription = "Selected ${swatch.name}",
                                    tint = if (swatch.isDarkWall) Color.White else Color(0xFF1D1B18),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onUseSwatchInQuote,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("swatch_use_in_quote_btn")
                ) {
                    Text("Add to Quote", style = MaterialTheme.typography.labelLarge)
                }
                OutlinedButton(
                    onClick = onSendShadeOnWhatsApp,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("swatch_whatsapp_btn")
                ) {
                    Text("Ask Shade", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}
