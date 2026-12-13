package com.example.util

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.widget.Toast
import androidx.core.content.FileProvider
import com.example.config.BusinessConfig
import java.io.File
import java.io.FileOutputStream

object IntentLauncher {

    /**
     * Opens WhatsApp directly with pre-filled message text using wa.me deep link.
     * Falls back to copying the message and informing the user if no browser/WhatsApp is available.
     */
    fun openWhatsApp(context: Context, message: String) {
        val encodedText = Uri.encode(message)
        val waUrl = "https://wa.me/${BusinessConfig.whatsappInternationalNumber}?text=$encodedText"
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(waUrl)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            copyToClipboard(context, "Jakeer Paintings Quote", message)
            Toast.makeText(
                context,
                "WhatsApp not found. Quote copied — send to ${BusinessConfig.WHATSAPP_NUMBER_LOCAL}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    fun openUrl(context: Context, url: String) {
        val normalized = if (url.startsWith("http://") || url.startsWith("https://")) {
            url
        } else {
            "https://$url"
        }
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(normalized)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            copyToClipboard(context, "Jakeer Paintings Link", normalized)
            Toast.makeText(context, "Link copied to clipboard", Toast.LENGTH_SHORT).show()
        }
    }

    fun shareText(context: Context, subject: String, text: String) {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, text)
        }
        val chooser = Intent.createChooser(sendIntent, "Share via").apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(chooser)
        } catch (_: ActivityNotFoundException) {
            copyToClipboard(context, subject, text)
            Toast.makeText(context, "Copied to clipboard", Toast.LENGTH_SHORT).show()
        }
    }

    fun shareQrPoster(context: Context, posterBitmap: Bitmap, caption: String) {
        try {
            val qrDir = File(context.cacheDir, "qr_codes").apply { mkdirs() }
            val imageFile = File(qrDir, "jakeer_paintings_qr.png")
            FileOutputStream(imageFile).use { out ->
                posterBitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
            }
            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                imageFile
            )
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "image/png"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_TEXT, caption)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            val chooser = Intent.createChooser(shareIntent, "Share Jakeer Paintings QR").apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(chooser)
        } catch (_: Exception) {
            copyToClipboard(context, "Jakeer Paintings QR Link", caption)
            Toast.makeText(
                context,
                "Could not open share sheet — link copied to clipboard",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun openDialer(context: Context) {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse(BusinessConfig.PHONE_DIAL_URI)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            copyToClipboard(context, "Jakeer Paintings Phone", BusinessConfig.PHONE_DISPLAY)
            Toast.makeText(
                context,
                "Phone number copied: ${BusinessConfig.PHONE_DISPLAY}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun openEmail(context: Context, subject: String = "Painting Quote Enquiry - Jakeer Paintings") {
        val mailUri = Uri.parse(
            "mailto:${BusinessConfig.EMAIL_ADDRESS}?subject=${Uri.encode(subject)}"
        )
        val intent = Intent(Intent.ACTION_SENDTO, mailUri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            copyToClipboard(context, "Jakeer Paintings Email", BusinessConfig.EMAIL_ADDRESS)
            Toast.makeText(
                context,
                "Email copied: ${BusinessConfig.EMAIL_ADDRESS}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun openMaps(context: Context) {
        val geoUri = Uri.parse("geo:0,0?q=${Uri.encode(BusinessConfig.FULL_ADDRESS)}")
        val intent = Intent(Intent.ACTION_VIEW, geoUri).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            val webMapUri = Uri.parse(
                "https://www.google.com/maps/search/?api=1&query=${Uri.encode(BusinessConfig.FULL_ADDRESS)}"
            )
            try {
                context.startActivity(
                    Intent(Intent.ACTION_VIEW, webMapUri).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                )
            } catch (_: ActivityNotFoundException) {
                copyToClipboard(context, "Jakeer Paintings Address", BusinessConfig.FULL_ADDRESS)
                Toast.makeText(
                    context,
                    "Address copied: ${BusinessConfig.LOCATION}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    fun copyToClipboard(context: Context, label: String, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
    }
}
