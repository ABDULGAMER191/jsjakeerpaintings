package com.example.util

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import com.example.config.BusinessConfig
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.common.BitMatrix
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel

object QrCodeGenerator {

    private const val FOREGROUND_COLOR = 0xFF18382B.toInt()
    private const val BACKGROUND_COLOR = Color.WHITE

    fun encodeMatrix(content: String, sizePx: Int = 512): BitMatrix {
        val safeContent = content.trim().ifEmpty { BusinessConfig.APP_DOWNLOAD_URL }
        val hints = mapOf(
            EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.M,
            EncodeHintType.MARGIN to 2,
            EncodeHintType.CHARACTER_SET to "UTF-8"
        )
        return QRCodeWriter().encode(safeContent, BarcodeFormat.QR_CODE, sizePx, sizePx, hints)
    }

    fun generateQrBitmap(content: String, sizePx: Int = 512): Bitmap {
        val matrix = encodeMatrix(content, sizePx)
        val width = matrix.width
        val height = matrix.height
        val pixels = IntArray(width * height)
        for (y in 0 until height) {
            val rowOffset = y * width
            for (x in 0 until width) {
                pixels[rowOffset + x] = if (matrix.get(x, y)) FOREGROUND_COLOR else BACKGROUND_COLOR
            }
        }
        return Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888).apply {
            setPixels(pixels, 0, width, 0, 0, width, height)
        }
    }

    /**
     * Renders a branded, printable/shareable poster PNG containing the QR code,
     * Jakeer Paintings header, and Piduguralla contact details.
     */
    fun generateSharePosterBitmap(content: String, subtitle: String): Bitmap {
        val posterWidth = 840
        val posterHeight = 1080
        val poster = Bitmap.createBitmap(posterWidth, posterHeight, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(poster)

        // Warm alabaster background
        canvas.drawColor(0xFFFAF7F2.toInt())

        // Deep forest emerald top banner
        val headerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = FOREGROUND_COLOR
        }
        canvas.drawRect(0f, 0f, posterWidth.toFloat(), 210f, headerPaint)

        // Gold accent stripe
        val goldPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFFA97B2C.toInt()
        }
        canvas.drawRect(0f, 210f, posterWidth.toFloat(), 220f, goldPaint)

        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 52f
            textAlign = Paint.Align.CENTER
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        canvas.drawText(BusinessConfig.BUSINESS_NAME, posterWidth / 2f, 108f, titlePaint)

        val subHeaderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFFF5E6C4.toInt()
            textSize = 26f
            textAlign = Paint.Align.CENTER
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }
        canvas.drawText(
            "${BusinessConfig.LOCATION} · ${BusinessConfig.EXPERIENCE_YEARS}",
            posterWidth / 2f,
            162f,
            subHeaderPaint
        )

        // White QR card container
        val cardRect = RectF(110f, 275f, posterWidth - 110f, 895f)
        val cardPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
        }
        val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFFD1C7B7.toInt()
            style = Paint.Style.STROKE
            strokeWidth = 3f
        }
        canvas.drawRoundRect(cardRect, 36f, 36f, cardPaint)
        canvas.drawRoundRect(cardRect, 36f, 36f, borderPaint)

        val qrSize = 520
        val qrBitmap = generateQrBitmap(content, qrSize)
        val qrLeft = (posterWidth - qrSize) / 2f
        canvas.drawBitmap(qrBitmap, qrLeft, 325f, null)

        val captionPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFF1D1B18.toInt()
            textSize = 30f
            textAlign = Paint.Align.CENTER
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        canvas.drawText(subtitle, posterWidth / 2f, 955f, captionPaint)

        val footerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFFB8532B.toInt()
            textSize = 25f
            textAlign = Paint.Align.CENTER
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        canvas.drawText(
            "${BusinessConfig.OFFER_TITLE} · WhatsApp ${BusinessConfig.WHATSAPP_NUMBER_LOCAL}",
            posterWidth / 2f,
            1008f,
            footerPaint
        )

        return poster
    }
}
