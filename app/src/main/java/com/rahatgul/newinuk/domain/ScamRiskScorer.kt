package com.rahatgul.newinuk.domain

import com.rahatgul.newinuk.data.model.*

/**
 * Scores a room listing for rental-scam risk.
 *
 * Newcomers are the prime target for fake-room scams: they need housing fast,
 * may not know local prices, and can be pressured to transfer money before
 * arrival. No single signal proves a scam, so signals are weighted and every
 * point is explained in plain English and Urdu — the user learns the pattern,
 * not just the score.
 */
object ScamRiskScorer {

    fun assess(listing: RoomListing): ScamAssessment {
        val s = listing.signals
        var score = 0
        val en = mutableListOf<String>(); val ur = mutableListOf<String>()
        fun hit(points: Int, e: String, u: String) { score += points; en += e; ur += u }

        if (s.asksPaymentBeforeViewing)
            hit(30, "Asks for payment before any viewing — the classic fake-room pattern.",
                    "Dekhne se pehle paisay mang raha hai — ye classic fake-room scam hai.")
        if (s.asksGiftCardOrCrypto)
            hit(35, "Wants gift cards or crypto. No genuine UK landlord is paid this way.",
                    "Gift card ya crypto mang raha hai. Asal UK landlord aise paisay nahi leta.")
        if (s.rentVsLocalMedianRatio < 0.6)
            hit(20, "Rent is far below the local average — priced to rush you, not to rent.",
                    "Rent local average se bohat kam hai — jaldi karwane ke liye rakha gaya hai.")
        else if (s.rentVsLocalMedianRatio < 0.8)
            hit(10, "Rent is noticeably below the local average. Ask why.",
                    "Rent average se kam hai. Wajah poochhen.")
        if (s.landlordAbroadStory)
            hit(15, "'Landlord is abroad' story used to explain why you cannot view or meet.",
                    "'Landlord bahar hai' wali kahani, taake aap dekh ya mil na saken.")
        if (s.pressureToPayToday)
            hit(15, "Pressure to pay today. Genuine landlords allow time to view and check.",
                    "Aaj hi paisay dene ka pressure. Asal landlord waqt deta hai.")
        if (s.noWrittenContract)
            hit(12, "No written tenancy agreement offered.",
                    "Likha hua agreement nahi de raha.")
        if (s.contactOnlyViaMessagingApp)
            hit(8, "Only contactable via a messaging app, no verifiable identity.",
                    "Sirf messaging app par rabta, pehchan confirm nahi hoti.")
        if (s.stockPhotosSuspected)
            hit(10, "Photos look like stock/hotel images, not a real room.",
                    "Photos asal room ki nahi lagtin, stock/hotel jaisi hain.")
        if (!listing.viewingOffered)
            hit(15, "No viewing offered at all.", "Viewing bilkul nahi de raha.")
        if (listing.landlordVerified) score -= 15
        if (listing.viewingOffered && listing.photosCount >= 5) score -= 5

        score = score.coerceIn(0, 100)
        val level = when {
            score >= 70 -> RiskLevel.VERY_HIGH
            score >= 45 -> RiskLevel.HIGH
            score >= 20 -> RiskLevel.MEDIUM
            else -> RiskLevel.LOW
        }
        val (adviceEn, adviceUr) = when (level) {
            RiskLevel.VERY_HIGH, RiskLevel.HIGH ->
                "Do not send any money. Report the listing and keep looking." to
                "Koi paisay na bhejen. Listing report karen aur doosra room dekhen."
            RiskLevel.MEDIUM ->
                "View in person first, verify ID and ownership, get a written agreement, and pay by bank transfer only after signing." to
                "Pehle khud ja kar dekhen, ID aur malkiat check karen, likha agreement len, sign ke baad bank transfer karen."
            RiskLevel.LOW ->
                "Looks normal, but still view first and get everything in writing before paying." to
                "Theek lagta hai, phir bhi pehle dekhen aur sab likha len, phir paisay den."
        }
        if (en.isEmpty()) {
            en += "No scam signals detected."; ur += "Koi scam signal nahi mila."
        }
        return ScamAssessment(score, level, en, ur, adviceEn, adviceUr)
    }
}
