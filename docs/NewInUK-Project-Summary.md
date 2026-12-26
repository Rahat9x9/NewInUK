# NewInUK — Project Summary

**Rahat Gul · Android Developer · MSc Information Technology (Merit), UWE Bristol**
Kotlin · Jetpack Compose · Material 3 · MVVM · Firebase · Room · Hilt

## The problem I solved

Arriving in the UK means solving housing, halal food, mosque, bank, GP,
National Insurance and right-to-work proof in the first 90 days — in the
right order, often in a second language, while rental scammers target you
precisely because you are new. Generic checklists fail: a Student, a
Graduate and a spouse need different first steps and different warnings.

## What I built

- **Personalised settlement checklist** generated from visa type, city and
  arrival date, ordered by deadline with overdue flags and official
  GOV.UK/NHS links (e.g. sponsorship-horizon planning for Graduates,
  term-time work limits for Students, public-funds warning for Family).
- **Room scam-risk checker**: weighted 0–100 score per listing with every
  signal explained in English and Roman Urdu (pay-before-viewing, gift-card
  payment, rent far below local median, "landlord abroad", pressure tactics).
- **Verified halal places**: a place is displayed as halal only with
  confirmed evidence; community reports remain clearly "unverified".
  Mosques and calculated prayer times (labelled estimates) included.
- **Document vault** for visa/eVisa, share code, DBS and SIA expiries,
  on-device only, with warnings from 90 days before expiry.
- **Job readiness** (UK CV rules, share code, NI number, honest sponsorship
  position), **cost-of-living calculator** (true monthly total + hourly wage
  needed), **emergency contacts**, full **English / Roman Urdu** toggle.

## How it is built

Single-Activity Compose app, Material 3 with dynamic colour, MVVM with
StateFlow, repositories as single source of truth, Room for on-device data,
Firebase for curated place data, Hilt for DI. All decision logic
(checklist generation, scam scoring, expiry monitoring, cost maths, prayer
times, halal filtering) is pure Kotlin in a domain layer with unit tests —
the UI cannot accidentally break the trust rules.

## Key decisions

1. Trust rules as code: one `displayAsHalal` gate; scam scores always explained.
2. Personalisation over content volume: generated plans, not static lists.
3. Privacy by default: documents never leave the phone.
4. Offline-first: core features work with no SIM or signal in arrival week.
5. Roman Urdu because that is how the target users actually read and message.

## What it demonstrates

Product thinking from lived experience, modern Android architecture,
bilingual UX, safety-critical logic with tests, and honest scoping
(portfolio project; demo data labelled; no users claimed).
