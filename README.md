# NewInUK — Your First Months in the UK, Step by Step

> **Portfolio project by Rahat Gul** (Android Developer, MSc Information
> Technology with Merit, UWE Bristol). Built from lived experience of moving
> to the UK: finding a room without being scammed, finding food that is
> *actually* halal, registering with a GP, opening a bank account, proving
> the right to work. This is a portfolio project — it has no users, no
> revenue, and sample data in the demo build is labelled as examples.

## The problem

Every year hundreds of thousands of people arrive in the UK and face the
same first-90-days maze, in a language that may not be their first:

- **Housing scams** target newcomers specifically: fake rooms, "landlord
  abroad", pay-before-viewing. Losing a deposit can wipe out arrival savings.
- **Halal uncertainty**: a place *looking* halal is not evidence. People
  either eat doubtfully or travel across town to somewhere they trust.
- **Sequencing traps**: you need an address for a bank, a bank for wages,
  a share code for work, an NI number for tax — in the wrong order,
  everything stalls.
- **Silent expiries**: a Graduate visa, DBS or SIA licence expiring
  unnoticed can end a job or a status. Renewal takes weeks.
- **Money maths**: a £550 room is not £550 once bills, council tax, food
  and transport are added — newcomers budget on rent alone and sink.

Generic "moving abroad" checklists fail because a Student, a Graduate, a
Skilled Worker and a spouse need *different* first steps, deadlines and
warnings.

## The solution

NewInUK personalises settlement around **visa type + city + arrival date**,
in **English or Roman Urdu**, with trust rules built into the code:

| Feature | What it does | Why it matters |
|---|---|---|
| 🗂️ Personalised checklist | Generated plan per visa type (Student / Graduate / Skilled Worker / Family / Dependant / Asylum…), ordered by deadline, overdue flags, official GOV.UK/NHS links | Right tasks, right order, nothing critical missed |
| 🏠 Room scam checker | Weighted 0–100 risk score per listing, every point explained in English + Roman Urdu | Teaches the scam pattern, not just a number |
| 🥩 Verified halal places | A place shows as halal **only** with confirmed evidence (certification / owner-confirmed / menu). Community reports stay "unverified — ask before eating" | Never guesses with someone's faith |
| 🕌 Mosque & prayer times | Nearest mosques + calculated prayer times (MWL angles, labelled as estimates vs mosque timetable) | Community hub + daily routine |
| 🔐 Document vault | Visa/eVisa, share code, DBS, SIA, passport expiries on-device, warnings from 90 days out | No silent expiry costing a job |
| 💼 Job readiness | UK CV rules, share code, NI number, references, honest sponsorship position | What employers actually ask for |
| 🧮 Cost-of-living calculator | Real monthly total by city + hourly wage needed to cover it | Budget on the true number |
| 🚨 Emergency & help | 999 / 111 / 101, Citizens Advice, Samaritans, in both languages | Saved before the emergency |
| 🌐 English / Roman Urdu | Full UI + content toggle | Matches how newcomers actually read and message |

## Architecture

```
UI (Jetpack Compose, Material 3, dynamic colour)
  Onboarding · Dashboard · Rooms · Places · Vault · Jobs/Calculator/Emergency
        │  StateFlow UI state
ViewModel (MainViewModel — combines profile + checklist + documents)
        │
Repositories (single source of truth)
        ├── Room (profile, checklist, document vault — on-device)
        └── Firebase (curated places, place reports — never personal documents)
Domain (pure Kotlin, unit-tested)
  SettlementChecklistGenerator · ScamRiskScorer · DocumentExpiryMonitor
  CostOfLivingCalculator · PrayerTimeCalculator · HalalFilter
```

**Key decisions**

1. **Trust rules as code, not copy.** `Place.displayAsHalal` is the single
   gate for the whole UI; a community report can never upgrade a place to
   halal. The scam scorer explains every point bilingually.
2. **Personalisation over content volume.** The checklist is generated from
   visa/city/arrival, with visa-specific critical tasks (term-time work
   limits for Students, sponsorship horizon for Graduates, public-funds
   warning for Family) instead of one generic list.
3. **Privacy by default.** The document vault is on-device only; Firebase
   holds curated public place data and unverified reports for review.
4. **Offline-first core.** Checklist, vault, calculator, prayer times and
   scam scoring all work with no signal — arrival week often means no SIM,
   no Wi-Fi, no data.
5. **Roman Urdu, deliberately.** Many newcomers read Roman Urdu more easily
   than Urdu script; all strings live in one i18n file, no hard-coded UI text.

## Tech stack

Kotlin · Jetpack Compose · Material 3 (dynamic colour) · MVVM · StateFlow ·
Coroutines/Flow · Room · Hilt · Firebase Auth/Firestore · Navigation Compose ·
JUnit (domain logic)

## Project structure

```
app/src/main/java/com/rahatgul/newinuk/
├── MainActivity.kt            # single-Activity, bottom-nav, language toggle
├── NewInUKApp.kt              # Hilt application
├── data/
│   ├── model/                 # Profile, Checklist, Room, Place, Document…
│   ├── local/                 # Room database + DAOs
│   ├── remote/                # Firebase (curated places, reports)
│   ├── repository/            # Profile / Checklist / Document / Place
│   └── SampleData.kt          # clearly-labelled demo data
├── domain/                    # pure, unit-tested business logic
├── di/AppModule.kt
└── ui/
    ├── MainViewModel.kt
    ├── i18n/Strings.kt        # English / Roman Urdu
    ├── theme/Theme.kt         # Material 3
    └── screens/               # Onboarding, Dashboard, Rooms, Places, Vault, More
app/src/test/.../NewInUKDomainTest.kt
docs/                          # one-page summary + build setup
```

## How to run

1. Open in Android Studio (JDK 17, compileSdk 35). Dependencies and manifest
   are in [docs/build-setup.md](docs/build-setup.md).
2. Optional: add your own Firebase project (`google-services.json`) for live
   place data; without it, use `SampleData` demo listings (labelled in-app).
3. Run on a device/emulator (minSdk 26). Complete onboarding as e.g.
   Graduate / Bournemouth to see the generated plan.

## Screenshots to capture

1. Onboarding (visa chips + language toggle)
2. Dashboard with settlement progress + next tasks
3. Room card with high scam-risk score and bilingual reasons
4. Verified vs unverified halal sections + prayer times
5. Document vault with an urgent expiry warning
6. Cost calculator with required hourly wage
7. Same dashboard in Roman Urdu

## What I would build next

- Live listing ingestion with the scam scorer applied before display
- Community halal verification workflow (evidence upload → moderator review)
- Push notifications for expiry and checklist deadlines (WorkManager)
- City packs (Bournemouth, Bristol, London…) with local transport/GP data
- Encrypted vault backup (SQLCipher + user-held key)

## Honesty note

Portfolio project. No users, downloads or revenue are claimed. Sample rooms
and places are illustrative examples, labelled in the app. Prayer times are
calculated estimates; mosque timetables are the authority. Immigration
content links to official GOV.UK/NHS sources and is general information,
not immigration advice.
