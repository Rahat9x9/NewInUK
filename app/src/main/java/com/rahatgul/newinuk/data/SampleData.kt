package com.rahatgul.newinuk.data

import com.rahatgul.newinuk.data.model.*

/**
 * DEMO DATA ONLY — clearly labelled in the UI as examples so the portfolio
 * build can be explored without a backend. Names are illustrative; halal
 * examples show the confirmed/unverified distinction, they are not claims
 * about real businesses.
 */
object SampleData {
    val rooms = listOf(
        RoomListing("r1", "Double room, bills included", "Boscombe", "Bournemouth", 550, true, 550,
            landlordVerified = true, viewingOffered = true, photosCount = 8,
            description = "Example listing: shared house, Asian household, near bus route.",
            signals = ScamSignals(0.95, false, false, false, false, false, false, false)),
        RoomListing("r2", "Luxury studio £300 all bills", "Town Centre", "Bournemouth", 300, true, 300,
            landlordVerified = false, viewingOffered = false, photosCount = 3,
            description = "Example scam-pattern listing for demonstrating the checker.",
            signals = ScamSignals(0.45, true, false, true, true, true, true, true)),
        RoomListing("r3", "Single room near university", "Winton", "Bournemouth", 475, true, 475,
            landlordVerified = false, viewingOffered = true, photosCount = 6,
            description = "Example listing: student area, written agreement offered.",
            signals = ScamSignals(0.85, false, false, false, false, false, true, false)),
    )

    val places = listOf(
        Place("p1", "Example Halal Butcher", PlaceType.BUTCHER, "Boscombe", "Bournemouth",
            50.727, -1.845, HalalStatus.CONFIRMED, HalalEvidence.CERTIFICATION_BODY),
        Place("p2", "Example Grill House", PlaceType.RESTAURANT, "Town Centre", "Bournemouth",
            50.720, -1.879, HalalStatus.UNVERIFIED, HalalEvidence.COMMUNITY_REPORT),
        Place("p3", "Example Central Mosque", PlaceType.MOSQUE, "Lansdowne", "Bournemouth",
            50.722, -1.868, HalalStatus.NOT_HALAL, HalalEvidence.NONE),
    )

    val emergency = listOf(
        EmergencyContact("Emergency (police, fire, ambulance)", "Emergency (police, fire, ambulance)",
            "999", "Life-threatening emergency only.", "Sirf jaan ke khatre wali emergency mein."),
        EmergencyContact("NHS urgent medical advice", "NHS medical mashwara", "111",
            "Urgent but not life-threatening health problems, 24/7.", "Urgent lekin jaan ka khatra na ho, 24/7."),
        EmergencyContact("Police non-emergency", "Police non-emergency", "101",
            "Report crime that is not happening now.", "Jo jurm abhi nahi ho raha, us ki report."),
        EmergencyContact("Citizens Advice", "Citizens Advice", "0800 144 8848",
            "Free advice on housing, money, work and rights.", "Housing, paisay, kaam aur rights par muft mashwara."),
        EmergencyContact("Samaritans (mental health)", "Samaritans (zehni sehat)", "116 123",
            "Free, confidential, 24/7 if you are struggling.", "Muft, khufia, 24/7 — mushkil waqt mein call karen."),
    )

    val jobReadiness = listOf(
        JobReadinessItem("cv", "UK-format CV ready", "UK format CV tayyar",
            "No photo/DOB/religion/marital status. Skills and results first, tailored per job.",
            "Photo/DOB/mazhab/marital status nahi. Skills aur results pehle."),
        JobReadinessItem("share", "Right-to-work share code", "Right-to-work share code",
            "Generate on GOV.UK, valid 90 days. Employers check it online.",
            "GOV.UK se banayen, 90 din valid. Employer online check karta hai."),
        JobReadinessItem("ni", "National Insurance number", "National Insurance number",
            "Apply on GOV.UK as soon as you have the right to work.",
            "Right to work milte hi GOV.UK par apply karen."),
        JobReadinessItem("bank", "Bank account for wages", "Tankhwah ke liye bank account",
            "Employers pay by bank transfer. Keep account details ready for payroll.",
            "Employer bank transfer karta hai. Details tayyar rakhen."),
        JobReadinessItem("refs", "References ready", "References tayyar",
            "Two referees who agreed in advance, with email and phone.",
            "Do referees jin se pehle pooch liya ho, email aur phone ke saath."),
        JobReadinessItem("sponsor", "Know your sponsorship position", "Apni sponsorship position samjhen",
            "Be honest: visa type, expiry date, and whether you will need sponsorship later.",
            "Sach batayen: visa type, expiry, aur aage sponsorship chahiye ya nahi."),
    )
}
