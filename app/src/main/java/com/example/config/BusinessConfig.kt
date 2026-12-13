package com.example.config

/**
 * Centralized Business Details for Jakeer Paintings.
 *
 * Fields marked with // EDIT: can be updated here and will reflect across the entire app
 * (Home, Quote Builder, WhatsApp links, Call buttons, and Contact page).
 */
data class TeamMember(
    val name: String,
    val role: String,
    val specialty: String,
    val experience: String,
    val isActive: Boolean = true
)

object BusinessConfig {
    const val BUSINESS_NAME = "Jakeer Paintings"
    const val TAGLINE = "We Paint Your Dreams"
    const val LOCATION = "Lenin Nagar, Piduguralla"
    const val SERVICE_AREA = "Piduguralla, Palnadu & Surrounding Areas"
    const val EXPERIENCE_YEARS = "12+ Years"
    const val COMPLETED_HOUSES = "150+ Houses"
    const val OFFER_TITLE = "Free Site Visit & Quotation"
    const val OFFER_SUBTITLE = "On-site wall inspection, moisture check & exact estimate at zero cost."

    // EDIT: Update WhatsApp number (10-digit Indian mobile number without +91)
    const val WHATSAPP_NUMBER_LOCAL = "8179516340"

    // EDIT: Country code prefix used for WhatsApp deep links (e.g., "91" for India)
    const val WHATSAPP_COUNTRY_CODE = "91"

    // EDIT: Update Call / Phone number here (can match WhatsApp or be a separate line)
    const val PHONE_DISPLAY = "+91 8179516340"
    const val PHONE_DIAL_URI = "tel:+918179516340"

    // EDIT: Update your official business Email address here
    const val EMAIL_ADDRESS = "jakeerpaintings@gmail.com"

    // EDIT: Update working hours here
    const val WORKING_HOURS = "Mon – Sun · 8:00 AM – 8:00 PM"

    // EDIT: Paste your hosted APK download link (Google Drive, Play Store, or website)
    // Export APK from AI Studio Settings -> Generate APK, upload it, and paste the link here.
    const val APP_DOWNLOAD_URL =
        "https://wa.me/918179516340?text=Hello%20Jakeer%20Paintings%2C%20please%20send%20me%20the%20App%20APK%20download%20link."

    // EDIT: Update full street address or landmark for Maps navigation
    const val FULL_ADDRESS = "Lenin Nagar, Piduguralla, Andhra Pradesh 522413"

    // EDIT: Active members count & team summary displayed in the app
    const val ACTIVE_MEMBERS_COUNT = 35
    const val ACTIVE_MEMBERS_LABEL = "$ACTIVE_MEMBERS_COUNT+ Active Workers"

    // EDIT: Active members roster — update names, roles, specialties, or set isActive = false
    val ACTIVE_MEMBERS: List<TeamMember> = listOf(
        TeamMember(
            name = "Jakeer",
            role = "Founder & Master Painter",
            specialty = "Site Inspection, Quotation & Luxury Finishes",
            experience = "12+ Yrs",
            isActive = true
        ),
        TeamMember(
            name = "Interior & Putty Lead", // EDIT: Replace with member's name
            role = "Senior Wall Finish Specialist",
            specialty = "Birla Putty Leveling, Primer & Royale Emulsions",
            experience = "12+ Yrs",
            isActive = true
        ),
        TeamMember(
            name = "Texture & Stencil Artisan", // EDIT: Replace with member's name
            role = "Decorative Finish Specialist",
            specialty = "Royale Play, Metallic Swirls & Accent Walls",
            experience = "10+ Yrs",
            isActive = true
        ),
        TeamMember(
            name = "Exterior & Damp-Proof Lead", // EDIT: Replace with member's name
            role = "WeatherCoat & Waterproofing Lead",
            specialty = "Apex Ultima, Terrace Coating & Wood Polish",
            experience = "9+ Yrs",
            isActive = true
        )
    )

    val whatsappInternationalNumber: String
        get() = "$WHATSAPP_COUNTRY_CODE$WHATSAPP_NUMBER_LOCAL"
}
