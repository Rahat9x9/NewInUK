package com.rahatgul.newinuk.domain

import com.rahatgul.newinuk.data.model.*

/**
 * Builds a personalised settlement plan from visa type, city and arrival date.
 * The same generic list fails newcomers: a Student needs university enrolment
 * and term-time work rules; a Graduate needs right-to-work proof and a
 * sponsorship horizon; a family needs school places. So tasks are generated,
 * ordered by deadline, and each links to the official GOV.UK / NHS source.
 */
object SettlementChecklistGenerator {

    fun generate(profile: UserProfile): List<ChecklistTask> {
        val tasks = mutableListOf<ChecklistTask>()
        fun add(t: ChecklistTask) { tasks += t }

        // --- Everyone ---
        add(task("evisa", "Set up your UKVI account and eVisa", "UKVI account aur eVisa banayen",
            "Physical BRPs have been replaced by eVisas. Create a UKVI account, link your passport, and check your status shows correctly before you travel or start work.",
            "BRP khatam ho gaya hai, ab eVisa hai. UKVI account banayen, passport link karen, aur status check karen.",
            TaskCategory.DOCUMENTS, TaskPriority.CRITICAL, -7,
            "https://www.gov.uk/evisa"))
        add(task("sharecode", "Get your right-to-work share code", "Right-to-work share code len",
            "Employers check your right to work online. Generate a share code (valid 90 days) and keep a screenshot with the expiry date.",
            "Employer online check karta hai. Share code banayen (90 din valid) aur screenshot rakh len.",
            TaskCategory.WORK, TaskPriority.CRITICAL, 3,
            "https://www.gov.uk/prove-right-to-work"))
        add(task("sim", "Get a UK SIM and keep the number", "UK SIM len aur number sambhalen",
            "Banks, GP and employers all use your mobile for verification codes. Pick one number and keep it long-term.",
            "Bank, GP aur employer sab mobile par code bhejte hain. Ek number len aur wahi rakhen.",
            TaskCategory.DOCUMENTS, TaskPriority.HIGH, 1))
        add(task("bank", "Open a UK bank account", "UK bank account kholen",
            "App-based banks often accept a passport and UK address first. You need an account for wages, rent and building a credit history.",
            "App wale bank passport aur UK address se account khol dete hain. Tankhwah aur rent ke liye zaroori hai.",
            TaskCategory.MONEY, TaskPriority.CRITICAL, 7))
        add(task("gp", "Register with a GP (doctor)", "GP (doctor) ke paas register karen",
            "You can register with a GP for free, you do not need proof of address or immigration status, and you should do it before you get ill — not after.",
            "GP registration muft hai, address ya visa proof lazmi nahi. Bimar hone se pehle register karen.",
            TaskCategory.HEALTH, TaskPriority.HIGH, 14,
            "https://www.nhs.uk/nhs-services/gps/how-to-register-with-a-gp-surgery/"))
        add(task("ni", "Apply for a National Insurance number", "National Insurance number ke liye apply karen",
            "You need an NI number to work and pay tax correctly. You can start work before it arrives if you have the right to work, but apply straight away.",
            "Kaam aur tax ke liye NI number chahiye. Aane se pehle kaam shuru ho sakta hai, lekin apply foran karen.",
            TaskCategory.WORK, TaskPriority.HIGH, 7,
            "https://www.gov.uk/apply-national-insurance-number"))
        add(task("housing-safe", "Learn the room-rental scam rules", "Room scam se bachna seekhen",
            "Never pay before viewing, never pay by gift card or crypto, always get a written agreement, and check the deposit is protected. Use the in-app scam checker on every listing.",
            "Dekhe baghair paisay na den, gift card/crypto se kabhi nahi, likha agreement len, deposit protection check karen.",
            TaskCategory.HOUSING, TaskPriority.CRITICAL, 0))
        add(task("council", "Understand council tax and bills", "Council tax aur bills samjhen",
            "If you rent a whole property you usually pay council tax; in a shared house the landlord often does. Confirm in writing who pays what before signing.",
            "Poora ghar rent ho to council tax aap ka, shared house mein aksar landlord ka. Sign karne se pehle likha confirm karen.",
            TaskCategory.HOUSING, TaskPriority.NORMAL, 21))
        add(task("transport", "Set up local transport", "Local transport set karen",
            "Get the local bus app and a contactless payment method. Check whether a weekly/monthly pass is cheaper than daily tickets for your route.",
            "Local bus app len, contactless set karen. Weekly/monthly pass sasta hai ya daily ticket, compare karen.",
            TaskCategory.TRANSPORT, TaskPriority.NORMAL, 3))
        add(task("emergency", "Save emergency numbers", "Emergency numbers save karen",
            "999 for police/fire/ambulance emergencies, 111 for urgent medical advice, 101 for non-emergency police. Save them now, not during an emergency.",
            "999 emergency, 111 medical advice, 101 police non-emergency. Abhi save karen.",
            TaskCategory.COMMUNITY, TaskPriority.HIGH, 1))

        if (profile.needsHalalFood) {
            add(task("halal", "Find verified halal food near you", "Apne qareeb verified halal khana dhoonden",
                "Only places with confirmed halal evidence are shown as halal in NewInUK. If a place is marked unverified, ask them directly before eating.",
                "Sirf confirmed halal jagah hi halal dikhti hai. Unverified ho to khane se pehle khud pooch len.",
                TaskCategory.COMMUNITY, TaskPriority.NORMAL, 7))
            add(task("mosque", "Find your nearest mosque", "Qareebi masjid dhoonden",
                "Mosques are also community hubs: they often know about rooms, jobs, English classes and help for new arrivals.",
                "Masjid sirf namaz ki jagah nahi, wahan room, job aur madad ki maloomat bhi milti hai.",
                TaskCategory.COMMUNITY, TaskPriority.NORMAL, 7))
        }

        // --- Visa-specific ---
        when (profile.visaType) {
            VisaType.STUDENT -> {
                add(task("enrol", "Enrol at your university and collect documents", "University enrolment karen",
                    "Enrol in person if required, confirm your term dates, and learn your term-time work hour limit — breaching it can cancel your visa.",
                    "Enrolment karen, term dates confirm karen, aur kaam ke ghanton ki limit samjhen — zyada kaam se visa cancel ho sakta hai.",
                    TaskCategory.DOCUMENTS, TaskPriority.CRITICAL, 7))
                add(task("student-council", "Claim council tax exemption", "Council tax exemption claim karen",
                    "Full-time students are usually exempt from council tax. Get the exemption certificate from your university and send it to the council.",
                    "Full-time student ko council tax maaf hota hai. University se certificate le kar council ko bhejen.",
                    TaskCategory.MONEY, TaskPriority.HIGH, 21))
            }
            VisaType.GRADUATE -> {
                add(task("grad-horizon", "Plan your sponsorship horizon", "Sponsorship ka plan banayen",
                    "Your Graduate visa has a fixed end date and cannot be extended. Put the expiry in the document vault now and work backwards: which employers sponsor in your field?",
                    "Graduate visa ki date fixed hai, extend nahi hota. Expiry vault mein dalen aur pehle se sponsor wali jobs dhoonden.",
                    TaskCategory.WORK, TaskPriority.CRITICAL, 30))
                add(task("grad-cv", "Make a UK-format CV", "UK format ka CV banayen",
                    "UK CVs omit photo, date of birth, religion and marital status. Lead with skills and measurable results, tailored to each job.",
                    "UK CV mein photo, date of birth, mazhab, marital status nahi hota. Skills aur results pehle likhen.",
                    TaskCategory.WORK, TaskPriority.HIGH, 14))
            }
            VisaType.SKILLED_WORKER, VisaType.HEALTH_CARE -> {
                add(task("sponsor-check", "Confirm your sponsor and start date", "Sponsor aur start date confirm karen",
                    "You may only work for your sponsor in the sponsored job. Keep your Certificate of Sponsorship details and contract in the vault.",
                    "Aap sirf apne sponsor ke liye sponsored job kar sakte hain. Contract vault mein rakhen.",
                    TaskCategory.WORK, TaskPriority.CRITICAL, 3))
                add(task("ilr-clock", "Start your settlement (ILR) clock record", "ILR ke liye record shuru karen",
                    "Keep every payslip, contract and address proof. Settlement applications years later are decided on documents you save today.",
                    "Har payslip, contract aur address proof sambhalen. Saalon baad ILR inhi documents par hota hai.",
                    TaskCategory.DOCUMENTS, TaskPriority.NORMAL, 30))
            }
            VisaType.FAMILY, VisaType.DEPENDANT -> {
                add(task("school", "Apply for school places", "Bachon ke school ke liye apply karen",
                    "Apply through your local council. Children must be in education; do not wait for a permanent address if you have a temporary one — ask the council.",
                    "Council ke through apply karen. Permanent address ka intezar na karen, council se pooch len.",
                    TaskCategory.COMMUNITY, TaskPriority.CRITICAL, 14))
                add(task("child-benefit-check", "Check public-funds conditions", "Public funds ki shart check karen",
                    "Many visas say 'no recourse to public funds'. Claiming a benefit you are not entitled to can harm future applications — check before claiming anything.",
                    "Aksar visa par 'no recourse to public funds' hota hai. Ghalat benefit lene se future application kharab ho sakti hai.",
                    TaskCategory.MONEY, TaskPriority.CRITICAL, 14))
            }
            VisaType.ASYLUM -> {
                add(task("legal-advice", "Get regulated immigration advice", "Regulated immigration advice len",
                    "Only OISC/IAA-regulated advisers or solicitors may give immigration advice. Free help exists via charities; never pay an unregulated agent.",
                    "Sirf regulated adviser ya solicitor mashwara de sakta hai. Charity se muft madad milti hai, agent ko paisay na den.",
                    TaskCategory.DOCUMENTS, TaskPriority.CRITICAL, 3))
            }
            VisaType.OTHER -> {}
        }

        if (profile.hasPartnerOrChildrenInUk) {
            add(task("family-gp", "Register the whole family with a GP", "Poori family ko GP par register karen",
                "Register partner and children at the same time, and ask about vaccinations and health visiting for young children.",
                "Partner aur bachon ko bhi register karen, vaccinations ke baray mein pooch len.",
                TaskCategory.HEALTH, TaskPriority.HIGH, 14))
        }

        return tasks.sortedWith(compareBy({ it.dueAfterArrivalDays }, { it.priority.ordinal }))
    }

    private fun task(id: String, en: String, ur: String, dEn: String, dUr: String,
                     cat: TaskCategory, pri: TaskPriority, due: Int, url: String? = null) =
        ChecklistTask(id, en, ur, dEn, dUr, cat, pri, due, url)

    fun progress(tasks: List<ChecklistTask>): Float =
        if (tasks.isEmpty()) 0f else tasks.count { it.done }.toFloat() / tasks.size
}
