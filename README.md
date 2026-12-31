<div align="center">

<picture>
  <source media="(prefers-color-scheme: light)" srcset="docs/hero-light.svg"/>
  <img src="docs/hero-dark.svg" alt="devZ — Ask. Answer. Grow." width="100%"/>
</picture>

<a href="#-tech-stack"><img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-2.3.21-17677D?style=flat-square&logo=kotlin&logoColor=white&labelColor=12181E"></a>
<a href="#-tech-stack"><img alt="Jetpack Compose" src="https://img.shields.io/badge/Compose-2026.05-17677D?style=flat-square&logo=jetpackcompose&logoColor=white&labelColor=12181E"></a>
<a href="#-architecture"><img alt="Clean Architecture" src="https://img.shields.io/badge/Architecture-Clean_%2B_MVI-17677D?style=flat-square&logo=android&logoColor=white&labelColor=12181E"></a>
<a href="#-tech-stack"><img alt="Supabase" src="https://img.shields.io/badge/Supabase-3.6.0-17677D?style=flat-square&logo=supabase&logoColor=white&labelColor=12181E"></a>
<a href="#-getting-started"><img alt="Min SDK" src="https://img.shields.io/badge/Min_SDK-26-8A5C24?style=flat-square&logo=android&logoColor=white&labelColor=12181E"></a>
<a href="#-screenshots"><img alt="English and Arabic" src="https://img.shields.io/badge/UI-English_%C2%B7_Arabic-8A5C24?style=flat-square&logo=googletranslate&logoColor=white&labelColor=12181E"></a>

<p>
<b>devZ</b> is a mobile Q&amp;A platform with a built-in job board — ask coding<br/>
questions, earn reputation, follow great developers, hire and get hired.
</p>

<p>
🌐 <b>English</b> &amp; <b>العربية</b> &nbsp;•&nbsp; 🌗 <b>Dark</b> &amp; <b>Light</b> &nbsp;•&nbsp; 📱 Material&nbsp;3 · Compose
</p>

<a href="#-screenshots">Screenshots</a> ·
<a href="#-features">Features</a> ·
<a href="#-design--motion">Design&nbsp;&amp;&nbsp;Motion</a> ·
<a href="#-architecture">Architecture</a> ·
<a href="#-tech-stack">Tech&nbsp;Stack</a> ·
<a href="#-getting-started">Setup</a>

<br/><br/>

<img src="docs/showcase/tour.webp" width="100%" alt="Five devZ screens switching between the dark and light themes: notifications, question, feed, profile and jobs"/>

</div>

---

## ⚡ At a glance

| 🖼️ Screens | 🧩 Kotlin files | 🗄️ Tables | 🧭 Routes | 🛠️ Migrations | 🧪 Test suites |
|:---:|:---:|:---:|:---:|:---:|:---:|
| **32** | **264** | **10** | **22** | **5** | **29** |

> Every screenshot in this README is rendered straight from the real Compose UI by an
> automated **Robolectric + Roborazzi** test — **32 screens × dark & light = 64 images**,
> all shown in [Screenshots](#-screenshots). See [`docs/screenshots/`](docs/screenshots/README.md).

---

## 🎯 What is devZ?

A full-featured developer community app, built as a single-module Android project on
**Clean Architecture + MVI**. It ships three connected products in one:

- 🧠 **A Q&A knowledge base** — post questions with syntax-highlighted code, answer, vote, accept, bookmark, and climb a reputation ladder.
- 💼 **A job board** — companies post roles, developers apply with a cover letter; every posting is admin-approved.
- 🛡️ **A moderation suite** — admins manage users, content, announcements, jobs, companies, and content reports, with real-time push alerts.

---

## ✨ Features

<table>
<tr>
<td width="50%" valign="top">

**🧠 Q&A**
- Two feeds — **For You** & **Following** — with pinned questions on top
- Debounced search across title, body, code & tags
- Infinite scroll + pull-to-refresh
- Custom **syntax highlighting** (Kotlin, JS, Python, generic) + one-tap code copy
- Likes, upvotes, **accept best answer**, bookmarks
- **Gamification** — points for every meaningful interaction

**👤 Profiles & Social**
- Skill chips, tech stack, social links, live stats
- Tabbed question / answer history
- Follow / unfollow with follower & following dialogs
- **Pro badges** — ad-free feed for `is_pro` users

</td>
<td width="50%" valign="top">

**💼 Jobs & Companies**
- Browse & filter approved jobs, apply with a cover letter
- **Company accounts** with a dedicated dashboard
- Post jobs, review applicants, approve proposals
- Company approval workflow (pending → approved)

**🛡️ Admin & Moderation**
- Dashboard with live stat cards
- Manage users · questions · answers · announcements · jobs · companies · reports
- Report questions, answers, jobs or users; duplicates blocked in the app and by a unique index
- Each report pings **every admin** (DB notification + FCM push)
- Dismiss · delete content · ban user

**🔔 Platform**
- Real-time **FCM** push (answers, likes, votes, follows, announcements)
- **Deep links** straight to the relevant screen
- Mark-all-read, system announcements, type-aware icons

</td>
</tr>
</table>

---

## 🎨 Design & Motion

<table>
<tr>
<td width="300" align="center" valign="top">
<img src="docs/motion/splash-to-login.webp" width="260" alt="The logo is typed as a terminal prompt, becomes the letter Z and flies into the login screen"/>
<br/><sub>Splash → login, frame by frame from the real UI</sub>
</td>
<td valign="top">

**The mark** — a terminal prompt `>_` that turns into the **Z** of devZ; its cursor is the base
of the letter. One vector ([`DevzLogo`](app/src/main/java/com/mohamed/devz/ui/components/DevzLogo.kt))
drives the header, the loader, the splash scene, the themed launcher icon and the
notification icon.

**One visual system**
- Quiet surfaces, ink or paper, with **one glacier cyan** for what matters and **one warm sand** for distinction: Pro, pinned, levels and the logo cursor
- The language of a terminal: search is a prompt, code has line numbers and highlighting in the feed itself, tags read `#compose`, empty states are a command that found nothing
- JetBrains Mono for code, tags and figures next to Space Grotesk and Inter
- Shared building blocks in `ui/components/`: cards, buttons, tabs, avatars, chips, skeletons, empty and error states
- Text contrast of the theme and the primary actions is held at WCAG AA (4.5:1) by a unit test

**Motion with a meaning**
- Details slide in sideways and **mirror in Arabic**; forms rise from the bottom; app states cross-fade
- The logo **travels** from splash to login, and doubles as the loading indicator
- Floating bottom bar that steps aside while reading, tabs with a gliding underline, rolling counters, a small burst on like
- Lists arrive in sequence once, never again on scroll or on the way back
- Durations and easings live in one place, `DevzMotion`, and follow the system animation setting

</td>
</tr>
</table>

---

## 📱 Screenshots

<div align="center">

**32 screens, every one drawn by the real app.** The boards follow your GitHub theme: switch it to see the other one.

</div>

### 🚀 First launch

The logo types itself, then three short scenes drawn from the real interface.

<picture>
  <source media="(prefers-color-scheme: light)" srcset="docs/showcase/01-first-launch-light.webp"/>
  <img src="docs/showcase/01-first-launch-dark.webp" width="100%" alt="First launch: splash, ask freely, learn from answers, earn reputation"/>
</picture>

### 🔐 Account

One form for developers and companies, a theme picker with live previews, and a clear page when access is lost.

<picture>
  <source media="(prefers-color-scheme: light)" srcset="docs/showcase/02-account-light.webp"/>
  <img src="docs/showcase/02-account-dark.webp" width="100%" alt="Account: login, sign up, settings, suspended"/>
</picture>

### 💬 Questions & answers

Search is a prompt, code is highlighted before you open the question, and the accepted answer leads.

<picture>
  <source media="(prefers-color-scheme: light)" srcset="docs/showcase/03-community-light.webp"/>
  <img src="docs/showcase/03-community-dark.webp" width="100%" alt="Questions & answers: feed, question, ask, notifications"/>
</picture>

### 👤 Profile & reputation

Reputation is a ring around the avatar. The same screen adapts to your profile, someone else's, or an admin's.

<picture>
  <source media="(prefers-color-scheme: light)" srcset="docs/showcase/04-profile-light.webp"/>
  <img src="docs/showcase/04-profile-dark.webp" width="100%" alt="Profile & reputation: your profile, another developer, edit profile, admin profile"/>
</picture>

### 💼 Jobs

From browsing a role to approving an applicant, on both sides of the job board.

<picture>
  <source media="(prefers-color-scheme: light)" srcset="docs/showcase/05-jobs-light.webp"/>
  <img src="docs/showcase/05-jobs-dark.webp" width="100%" alt="Jobs: job board, job details, post a job, applicants"/>
</picture>

### 🏢 Company

Companies get a dashboard instead of the tabbed home, once an admin approves them.

<picture>
  <source media="(prefers-color-scheme: light)" srcset="docs/showcase/06-company-light.webp"/>
  <img src="docs/showcase/06-company-dark.webp" width="100%" alt="Company: dashboard, company profile, edit company, pending approval"/>
</picture>

### 🛠️ Admin

Numbers first, then every user, question and answer within reach.

<picture>
  <source media="(prefers-color-scheme: light)" srcset="docs/showcase/07-admin-light.webp"/>
  <img src="docs/showcase/07-admin-dark.webp" width="100%" alt="Admin: dashboard, users, questions, answers"/>
</picture>

### 🛡️ Moderation

Reports, job posts, company accounts and announcements, each with its own queue.

<picture>
  <source media="(prefers-color-scheme: light)" srcset="docs/showcase/08-moderation-light.webp"/>
  <img src="docs/showcase/08-moderation-dark.webp" width="100%" alt="Moderation: reports, job approvals, companies, announcements"/>
</picture>

### 🌐 العربية

The whole layout mirrors for Arabic, while code, tags and handles keep reading left to right.

<picture>
  <source media="(prefers-color-scheme: light)" srcset="docs/showcase/09-arabic-light.webp"/>
  <img src="docs/showcase/09-arabic-dark.webp" width="100%" alt="devZ in Arabic: feed, question, profile and jobs"/>
</picture>

<details>
<summary><b>Full-size images</b> · 32 screens × dark and light</summary>
<br/>

| Screen | Dark | Light |
|:---|:---:|:---:|
| **Splash**<br/><sub>First launch</sub> | <a href="docs/screenshots/splash-content-dark.png"><img src="docs/screenshots/splash-content-dark.png" width="150" alt="Splash, dark"/></a> | <a href="docs/screenshots/splash-content-light.png"><img src="docs/screenshots/splash-content-light.png" width="150" alt="Splash, light"/></a> |
| **Ask freely**<br/><sub>First launch</sub> | <a href="docs/screenshots/onboarding-content-dark.png"><img src="docs/screenshots/onboarding-content-dark.png" width="150" alt="Ask freely, dark"/></a> | <a href="docs/screenshots/onboarding-content-light.png"><img src="docs/screenshots/onboarding-content-light.png" width="150" alt="Ask freely, light"/></a> |
| **Learn from answers**<br/><sub>First launch</sub> | <a href="docs/screenshots/onboarding-review-content-dark.png"><img src="docs/screenshots/onboarding-review-content-dark.png" width="150" alt="Learn from answers, dark"/></a> | <a href="docs/screenshots/onboarding-review-content-light.png"><img src="docs/screenshots/onboarding-review-content-light.png" width="150" alt="Learn from answers, light"/></a> |
| **Earn reputation**<br/><sub>First launch</sub> | <a href="docs/screenshots/onboarding-reputation-content-dark.png"><img src="docs/screenshots/onboarding-reputation-content-dark.png" width="150" alt="Earn reputation, dark"/></a> | <a href="docs/screenshots/onboarding-reputation-content-light.png"><img src="docs/screenshots/onboarding-reputation-content-light.png" width="150" alt="Earn reputation, light"/></a> |
| **Login**<br/><sub>Account</sub> | <a href="docs/screenshots/login-content-dark.png"><img src="docs/screenshots/login-content-dark.png" width="150" alt="Login, dark"/></a> | <a href="docs/screenshots/login-content-light.png"><img src="docs/screenshots/login-content-light.png" width="150" alt="Login, light"/></a> |
| **Sign up**<br/><sub>Account</sub> | <a href="docs/screenshots/signup-content-dark.png"><img src="docs/screenshots/signup-content-dark.png" width="150" alt="Sign up, dark"/></a> | <a href="docs/screenshots/signup-content-light.png"><img src="docs/screenshots/signup-content-light.png" width="150" alt="Sign up, light"/></a> |
| **Settings**<br/><sub>Account</sub> | <a href="docs/screenshots/settings-content-dark.png"><img src="docs/screenshots/settings-content-dark.png" width="150" alt="Settings, dark"/></a> | <a href="docs/screenshots/settings-content-light.png"><img src="docs/screenshots/settings-content-light.png" width="150" alt="Settings, light"/></a> |
| **Suspended**<br/><sub>Account</sub> | <a href="docs/screenshots/banned-content-dark.png"><img src="docs/screenshots/banned-content-dark.png" width="150" alt="Suspended, dark"/></a> | <a href="docs/screenshots/banned-content-light.png"><img src="docs/screenshots/banned-content-light.png" width="150" alt="Suspended, light"/></a> |
| **Feed**<br/><sub>Questions & answers</sub> | <a href="docs/screenshots/feed-content-dark.png"><img src="docs/screenshots/feed-content-dark.png" width="150" alt="Feed, dark"/></a> | <a href="docs/screenshots/feed-content-light.png"><img src="docs/screenshots/feed-content-light.png" width="150" alt="Feed, light"/></a> |
| **Question**<br/><sub>Questions & answers</sub> | <a href="docs/screenshots/question-details-content-dark.png"><img src="docs/screenshots/question-details-content-dark.png" width="150" alt="Question, dark"/></a> | <a href="docs/screenshots/question-details-content-light.png"><img src="docs/screenshots/question-details-content-light.png" width="150" alt="Question, light"/></a> |
| **Ask**<br/><sub>Questions & answers</sub> | <a href="docs/screenshots/add-edit-question-content-dark.png"><img src="docs/screenshots/add-edit-question-content-dark.png" width="150" alt="Ask, dark"/></a> | <a href="docs/screenshots/add-edit-question-content-light.png"><img src="docs/screenshots/add-edit-question-content-light.png" width="150" alt="Ask, light"/></a> |
| **Notifications**<br/><sub>Questions & answers</sub> | <a href="docs/screenshots/notifications-content-dark.png"><img src="docs/screenshots/notifications-content-dark.png" width="150" alt="Notifications, dark"/></a> | <a href="docs/screenshots/notifications-content-light.png"><img src="docs/screenshots/notifications-content-light.png" width="150" alt="Notifications, light"/></a> |
| **Your profile**<br/><sub>Profile & reputation</sub> | <a href="docs/screenshots/profile-content-dark.png"><img src="docs/screenshots/profile-content-dark.png" width="150" alt="Your profile, dark"/></a> | <a href="docs/screenshots/profile-content-light.png"><img src="docs/screenshots/profile-content-light.png" width="150" alt="Your profile, light"/></a> |
| **Another developer**<br/><sub>Profile & reputation</sub> | <a href="docs/screenshots/developer-profile-content-dark.png"><img src="docs/screenshots/developer-profile-content-dark.png" width="150" alt="Another developer, dark"/></a> | <a href="docs/screenshots/developer-profile-content-light.png"><img src="docs/screenshots/developer-profile-content-light.png" width="150" alt="Another developer, light"/></a> |
| **Edit profile**<br/><sub>Profile & reputation</sub> | <a href="docs/screenshots/edit-profile-content-dark.png"><img src="docs/screenshots/edit-profile-content-dark.png" width="150" alt="Edit profile, dark"/></a> | <a href="docs/screenshots/edit-profile-content-light.png"><img src="docs/screenshots/edit-profile-content-light.png" width="150" alt="Edit profile, light"/></a> |
| **Admin profile**<br/><sub>Profile & reputation</sub> | <a href="docs/screenshots/admin-profile-content-dark.png"><img src="docs/screenshots/admin-profile-content-dark.png" width="150" alt="Admin profile, dark"/></a> | <a href="docs/screenshots/admin-profile-content-light.png"><img src="docs/screenshots/admin-profile-content-light.png" width="150" alt="Admin profile, light"/></a> |
| **Job board**<br/><sub>Jobs</sub> | <a href="docs/screenshots/jobs-content-dark.png"><img src="docs/screenshots/jobs-content-dark.png" width="150" alt="Job board, dark"/></a> | <a href="docs/screenshots/jobs-content-light.png"><img src="docs/screenshots/jobs-content-light.png" width="150" alt="Job board, light"/></a> |
| **Job details**<br/><sub>Jobs</sub> | <a href="docs/screenshots/job-detail-content-dark.png"><img src="docs/screenshots/job-detail-content-dark.png" width="150" alt="Job details, dark"/></a> | <a href="docs/screenshots/job-detail-content-light.png"><img src="docs/screenshots/job-detail-content-light.png" width="150" alt="Job details, light"/></a> |
| **Post a job**<br/><sub>Jobs</sub> | <a href="docs/screenshots/post-job-content-dark.png"><img src="docs/screenshots/post-job-content-dark.png" width="150" alt="Post a job, dark"/></a> | <a href="docs/screenshots/post-job-content-light.png"><img src="docs/screenshots/post-job-content-light.png" width="150" alt="Post a job, light"/></a> |
| **Applicants**<br/><sub>Jobs</sub> | <a href="docs/screenshots/company-job-detail-content-dark.png"><img src="docs/screenshots/company-job-detail-content-dark.png" width="150" alt="Applicants, dark"/></a> | <a href="docs/screenshots/company-job-detail-content-light.png"><img src="docs/screenshots/company-job-detail-content-light.png" width="150" alt="Applicants, light"/></a> |
| **Dashboard**<br/><sub>Company</sub> | <a href="docs/screenshots/company-dashboard-content-dark.png"><img src="docs/screenshots/company-dashboard-content-dark.png" width="150" alt="Dashboard, dark"/></a> | <a href="docs/screenshots/company-dashboard-content-light.png"><img src="docs/screenshots/company-dashboard-content-light.png" width="150" alt="Dashboard, light"/></a> |
| **Company profile**<br/><sub>Company</sub> | <a href="docs/screenshots/company-profile-content-dark.png"><img src="docs/screenshots/company-profile-content-dark.png" width="150" alt="Company profile, dark"/></a> | <a href="docs/screenshots/company-profile-content-light.png"><img src="docs/screenshots/company-profile-content-light.png" width="150" alt="Company profile, light"/></a> |
| **Edit company**<br/><sub>Company</sub> | <a href="docs/screenshots/edit-company-profile-content-dark.png"><img src="docs/screenshots/edit-company-profile-content-dark.png" width="150" alt="Edit company, dark"/></a> | <a href="docs/screenshots/edit-company-profile-content-light.png"><img src="docs/screenshots/edit-company-profile-content-light.png" width="150" alt="Edit company, light"/></a> |
| **Pending approval**<br/><sub>Company</sub> | <a href="docs/screenshots/pending-approval-content-dark.png"><img src="docs/screenshots/pending-approval-content-dark.png" width="150" alt="Pending approval, dark"/></a> | <a href="docs/screenshots/pending-approval-content-light.png"><img src="docs/screenshots/pending-approval-content-light.png" width="150" alt="Pending approval, light"/></a> |
| **Dashboard**<br/><sub>Admin</sub> | <a href="docs/screenshots/admin-dashboard-content-dark.png"><img src="docs/screenshots/admin-dashboard-content-dark.png" width="150" alt="Dashboard, dark"/></a> | <a href="docs/screenshots/admin-dashboard-content-light.png"><img src="docs/screenshots/admin-dashboard-content-light.png" width="150" alt="Dashboard, light"/></a> |
| **Users**<br/><sub>Admin</sub> | <a href="docs/screenshots/manage-users-content-dark.png"><img src="docs/screenshots/manage-users-content-dark.png" width="150" alt="Users, dark"/></a> | <a href="docs/screenshots/manage-users-content-light.png"><img src="docs/screenshots/manage-users-content-light.png" width="150" alt="Users, light"/></a> |
| **Questions**<br/><sub>Admin</sub> | <a href="docs/screenshots/manage-questions-content-dark.png"><img src="docs/screenshots/manage-questions-content-dark.png" width="150" alt="Questions, dark"/></a> | <a href="docs/screenshots/manage-questions-content-light.png"><img src="docs/screenshots/manage-questions-content-light.png" width="150" alt="Questions, light"/></a> |
| **Answers**<br/><sub>Admin</sub> | <a href="docs/screenshots/manage-answers-content-dark.png"><img src="docs/screenshots/manage-answers-content-dark.png" width="150" alt="Answers, dark"/></a> | <a href="docs/screenshots/manage-answers-content-light.png"><img src="docs/screenshots/manage-answers-content-light.png" width="150" alt="Answers, light"/></a> |
| **Reports**<br/><sub>Moderation</sub> | <a href="docs/screenshots/manage-reports-content-dark.png"><img src="docs/screenshots/manage-reports-content-dark.png" width="150" alt="Reports, dark"/></a> | <a href="docs/screenshots/manage-reports-content-light.png"><img src="docs/screenshots/manage-reports-content-light.png" width="150" alt="Reports, light"/></a> |
| **Job approvals**<br/><sub>Moderation</sub> | <a href="docs/screenshots/manage-jobs-content-dark.png"><img src="docs/screenshots/manage-jobs-content-dark.png" width="150" alt="Job approvals, dark"/></a> | <a href="docs/screenshots/manage-jobs-content-light.png"><img src="docs/screenshots/manage-jobs-content-light.png" width="150" alt="Job approvals, light"/></a> |
| **Companies**<br/><sub>Moderation</sub> | <a href="docs/screenshots/manage-companies-content-dark.png"><img src="docs/screenshots/manage-companies-content-dark.png" width="150" alt="Companies, dark"/></a> | <a href="docs/screenshots/manage-companies-content-light.png"><img src="docs/screenshots/manage-companies-content-light.png" width="150" alt="Companies, light"/></a> |
| **Announcements**<br/><sub>Moderation</sub> | <a href="docs/screenshots/manage-announcements-content-dark.png"><img src="docs/screenshots/manage-announcements-content-dark.png" width="150" alt="Announcements, dark"/></a> | <a href="docs/screenshots/manage-announcements-content-light.png"><img src="docs/screenshots/manage-announcements-content-light.png" width="150" alt="Announcements, light"/></a> |

</details>

---

## 🏗️ Architecture

devZ is a **single-module Clean Architecture** app with a **uniform MVI contract** in every feature.

```mermaid
flowchart TB
    subgraph P["🧩 Presentation"]
        direction LR
        Screen["Composable Screen"] --> VM["ViewModel · onAction()"] --> State["StateFlow · UiState"]
    end
    subgraph D["🧠 Domain"]
        direction LR
        Repo["Repository interfaces"] --- Model["Domain models"] --- RE["Result · Error"]
    end
    subgraph DT["🗄️ Data"]
        direction LR
        Impl["RepositoryImpl"] --> RDS["RemoteDataSource · Supabase PostgREST"]
        Impl --> Pref["DataStore Preferences"]
        Map["Mappers · toDomain / toData"] -.-> Impl
    end
    VM --> Repo
    Repo -. implemented by .-> Impl
```

Each feature follows the same four-file shape:

| File | Role |
|------|------|
| `XxxAction.kt` | Sealed interface — user intents (`data object` / `data class`) |
| `XxxState.kt` | Data class — `isLoading`, `error: UiText?`, exposed as `StateFlow` |
| `XxxViewModel.kt` | Single `onAction()` dispatcher → repository calls |
| `XxxScreen.kt` | Composable — collects state, fires actions |

<details>
<summary><b>More architecture notes</b></summary>

<br/>

- **Result & Error** — repositories return `Result<D, E : Error>`; errors map to user text via `Error.toUIText()` so ViewModels never hardcode copy.
- **Repository catch pattern** — `PostgrestRestException` → status routing (NotFound / Conflict / Unauthorized), `IOException` → Network, generic `Exception` → Unknown.
- **One-shot events** — a `SharedFlow` (used by Splash) collected in `LaunchedEffect`.
- **DI** — Dagger Hilt (KSP, no kapt); a single `CoreModule` provides Supabase, Postgrest, Storage, the 10 repositories, `UserPreferences`, and `FcmPushSender`.
- **Stateless content composables** — every screen splits a `hiltViewModel()` wrapper from a pure `*Content(state, callbacks)` composable, which is what makes the automated screenshot gallery possible.
- **Design system** — `ui/theme` holds the tokens (colour, type, spacing, motion), `ui/components` the shared composables and `ui/motion` the animations; feature screens only combine them.
- **Preferences** — DataStore (`is_first_time`, `is_logged_in`, `current_account_id`) + a separate FCM-token store.

</details>

---

## 🛠️ Tech Stack

<div align="center">

<img src="https://skillicons.dev/icons?i=kotlin,androidstudio,gradle,firebase,supabase,ktor,git,github,githubactions" alt="Tech stack"/>

</div>

| Category | Technology |
|----------|-----------|
| Language | **Kotlin 2.3.21** (KSP 2.3.7) |
| UI | **Jetpack Compose** (BOM 2026.05.01) + **Material 3** 1.4.0 |
| Architecture | **Clean Architecture + MVI** (single module) |
| DI | **Dagger Hilt 2.59** (KSP) |
| Backend | **Supabase** (PostgREST + Storage) via supabase-kt 3.6.0 |
| Networking | **Ktor Client** 3.5.0 |
| Push | **Firebase Cloud Messaging** 25.1.0 (+ server-side sends via Ktor) |
| Images | Coil 3.4.0 (Compose + OkHttp) |
| Local storage | DataStore Preferences 1.2.1 |
| Serialization | kotlinx.serialization 1.11.0 |
| Navigation | Compose Navigation — type-safe `@Serializable` routes |
| Screenshot testing | Roborazzi 1.76 + Robolectric 4.17 |
| Build | AGP 9.0.1 · Gradle 9.1.0 · JDK 21 |
| Min / Target SDK | **26 / 36** |

---

## 🗄️ Data Model

```mermaid
erDiagram
    ACCOUNT ||--o{ QUESTION : asks
    ACCOUNT ||--o{ ANSWER : writes
    ACCOUNT ||--o{ NOTIFICATION : receives
    ACCOUNT ||--o{ JOB_POSTING : posts
    ACCOUNT ||--o{ COMPANY_PROFILE : owns
    ACCOUNT ||--o{ REPORT : files
    QUESTION ||--o{ ANSWER : has
    LANGUAGE_TYPE ||--o{ QUESTION : classifies
    NOTIFICATION_TYPE ||--o{ NOTIFICATION : classifies
    JOB_POSTING ||--o{ JOB_APPLICATION : receives
```

| Table | Key fields |
|-------|-----------|
| `Account` | id, username, fullName, email, imageUrl, bio, techStack, points, fcmToken, followerIds, followingIds, isBanned, isAdmin, isPro, accountType, phoneNumber |
| `Question` | id, title, description, code, tags, likesCount, answersCount, langTypeId, accountId, createdAt, updatedAt, likedAccountIds, isHidden, pinnedUntil |
| `Answer` | id, description, accepted, votedIds, questionId, accountId, createdAt, code |
| `LanguageType` | id, type |
| `Notification` | id, typeId, **userId**, actorId, questionId, answerId, message, isRead, senderType, isGlobal |
| `NotificationType` | id, type |
| `JobPosting` | id, companyName, title, description, salaryRange, jobType, status, createdAt, accountId |
| `JobApplication` | id, jobId, applicantId, coverLetter, status, createdAt, email, whatsapp |
| `CompanyProfile` | id, userId, companyName, logoUrl, website, description, subscriptionStatus, isVerified, location, industry |
| `Report` | id, reporterId, reportedType, reportedId, reason, details, status, createdAt |

**Migrations** — apply in order from the Supabase SQL editor:

| # | File | Purpose |
|---|------|---------|
| 001 | `sql/001_company_profile_fields.sql` | Company profile fields on `Account` |
| 002 | `sql/002_question_updated_at.sql` | `updated_at` column + trigger on `Question` |
| 003 | `sql/003_unique_job_application.sql` | One application per user per job |
| 004 | `sql/004_report.sql` | `Report` table — content reporting + admin alerts |
| 005 | `sql/005_report_unique_index.sql` | Removes duplicate reports, then allows one report per user and target |

---

## 🎮 Points System

| Trigger | Points |
|---------|:------:|
| Someone likes your question | **+1** |
| Someone unlikes your question | **−1** |
| Someone upvotes your answer | **+1** |
| Someone removes their upvote | **−1** |
| Someone answers your question | **+1** |
| Your answer is accepted | **+3** |
| Your answer is un-accepted | **−3** |
| Someone follows you | **+1** |
| Someone unfollows you | **−1** |

---

<details>
<summary><b>🏢 Company workflow</b></summary>

<br/>

1. A user signs up and selects **Company** as their account type.
2. They land on a **Pending Approval** screen until an admin reviews them.
3. An admin approves them via **Manage Companies**.
4. Once approved, the company sees a **Company Dashboard** instead of the tabbed home — their posted jobs and received applications.
5. Posting a job creates a `pending` posting that needs a **separate admin approval** before it appears in the Jobs feed.

</details>

<details>
<summary><b>📢 Content reporting</b></summary>

<br/>

- Report a **question**, **answer**, **job**, or **user** from a bottom sheet with reasons (Spam, Harassment, Inappropriate, Other).
- Duplicate reports from the same reporter for the same target are blocked in the app and by a unique index (migration 005).
- Each report inserts a `Report` row and fires a **notification + FCM push** to **every admin**.
- Admins triage in **Manage Reports** (filter chips: All / Pending / Reviewed / Dismissed) and can **dismiss**, **delete content**, or **ban the user**.

</details>

---

## 🧭 Navigation

```mermaid
flowchart TD
    Splash -->|first launch| Onboarding --> Auth
    Splash -->|returning / logged out| Auth
    Splash -->|logged in| Home
    Splash -->|banned| Banned
    Auth --> Home
    Home --> Feed --> QuestionDetails
    QuestionDetails --> Profile
    Home --> Add --> AddEditQuestion
    Home --> Notifications
    Home --> Jobs --> JobDetail
    Home --> ProfileTab["Profile"] --> EditProfile
    Auth -->|company| PendingApproval --> CompanyDashboard --> CompanyJobDetail
    ProfileTab --> AdminDashboard --> Manage
```

FCM notifications deep-link to **QuestionDetails**, **Profile**, **JobDetail**, or **ManageReports**.

---

## 🚀 Getting Started

<details open>
<summary><b>Prerequisites</b></summary>

<br/>

- An Android Studio release that supports **AGP 9.0**
- **JDK 21** (e.g. Android Studio's bundled JBR)
- A **Supabase** project (schema above)
- A **Firebase** project with FCM enabled

</details>

<details open>
<summary><b>Setup</b></summary>

<br/>

**1. Clone**
```bash
git clone https://github.com/Dev-MohammedAmen/devz.git
cd devz
```

**2. Add Supabase credentials** — supply `SUPABASE_URL` and `SUPABASE_ANON_KEY`
from the **same source**. Sources are checked in this order of precedence:

1. Gradle properties (`-PSUPABASE_URL=... -PSUPABASE_ANON_KEY=...`, or `gradle.properties`)
2. `local.properties` (copy from `local.properties.example`)
3. Environment variables (`SUPABASE_URL=... SUPABASE_ANON_KEY=...`)

```bash
# highest precedence
./gradlew assembleDebug -PSUPABASE_URL=... -PSUPABASE_ANON_KEY=...

# recommended for local development
cp local.properties.example local.properties   # then fill in both values
./gradlew assembleDebug

# CI / clean checkout, used only when the sources above provide neither key
SUPABASE_URL=... SUPABASE_ANON_KEY=... ./gradlew assembleDebug
```

> The first source that provides either key must provide both. Mixing sources —
> for example a URL from the environment and a key from `local.properties` —
> fails configuration with a message naming which source has which key. A single
> Gradle lifecycle line reports the source used without printing the values.
> Missing values fail configuration with a message naming the keys and sources.
> Values are exposed as `BuildConfig.SUPABASE_URL` / `BuildConfig.SUPABASE_ANON_KEY`.

**3. Add Firebase config (optional for local builds)** — drop your
`google-services.json` into `app/` to enable FCM. The plugin is applied only when
that file exists, so a checkout without it still builds (push will not initialize).

**4. Add the FCM service account (runtime only)** — `FcmPushSender` reads
`app/src/main/res/raw/fcm_service_account.json` when present in a local build, or
`fcm_service_account.json` from the app's files directory on a device. Neither
file is committed.

**5. Apply migrations** — run `sql/001…005` in order in the Supabase SQL editor.
`005_report_unique_index.sql` removes existing duplicate reports before adding the
unique index.

**6. Build & run**
```bash
./gradlew assembleDebug
```

</details>

---

## 🧪 Testing

```bash
./gradlew test                    # unit tests (JVM)
./gradlew connectedAndroidTest    # instrumented tests (device/emulator)
./gradlew lint                    # lint
```

Unit tests (**JUnit 4 + MockK + kotlinx-coroutines-test + Robolectric**) cover Splash / Login / SignUp,
the feed, question details (like / vote / accept / points), add-edit question, profile & edit
profile (follow / points), jobs, reports, settings, notifications, data mappers, and domain
utilities — plus the design system: screen transitions (including right-to-left), the logo
animation and colour contrast.

### 📸 Regenerating the screenshots

```bash
./gradlew :app:testDebugUnitTest --tests "*ScreenshotGalleryTest*"
```

Renders all **32 screens in dark & light** straight from the real Compose UI via
**Robolectric + Roborazzi** and writes them to [`docs/screenshots/`](docs/screenshots/README.md).
On first run Robolectric downloads its Android runtime jar (a few minutes). Details and the
full table live in [`docs/screenshots/README.md`](docs/screenshots/README.md).

---

## 📁 Project Structure

<details>
<summary><b>Expand the tree</b></summary>

<br/>

```
app/src/main/java/com/mohamed/devz/
├── DevZApp.kt                    # @HiltAndroidApp + notification channel
├── MainActivity.kt               # @AndroidEntryPoint + FCM deep links
├── navigation/
│   ├── Route.kt                  # 22 type-safe @Serializable routes
│   ├── DevzNavHost.kt            # NavHost wiring
│   ├── NavTransitions.kt         # how each route enters and leaves
│   └── components/home/          # HomeScreen (4 tabs) · HomeBottomBar · HomeViewModel
├── ui/
│   ├── theme/                    # colour · type · spacing · shape · DevzMotion
│   ├── components/               # DevzLogo · cards · buttons · tabs · avatars · skeletons
│   └── motion/                   # transitions · list entrance · feedback · ambient effects
└── feature/
    ├── splash/ · onboarding/
    ├── authentication/           # Login · SignUp · Banned
    ├── core/
    │   ├── domain/               # 10 models · 10 repository interfaces · Result/Error
    │   ├── data/                 # RemoteDataSource · DataStore · Mappers · FcmPushSender
    │   ├── presentation/         # DevzBrandHeader · ProBadge · UiText
    │   └── di/                   # CoreModule (Supabase client + repositories)
    ├── question/                 # view_questions · question_details · add_edit_question
    ├── profile/                  # view_profile · edit_profile
    ├── notification/ · report/
    ├── job/                      # jobs_screen · job_detail · post_job
    ├── company/                  # dashboard · profile · job_detail · edit · pending_approval
    └── admin/                    # dashboard · manage users/questions/answers/announcements/jobs/companies/reports
```

</details>

---

## 👥 Team

| Name | Student ID |
|------|-----------|
| Mohammed Amen Ghazal | 120211235 |
| Saleem Kamel Abu Aser | 120212488 |
| Tareq Mohammed Almasry | 120210875 |

**Supervised by:** Dr. Rabhi Baraka
**Faculty of Information Technology — Islamic University of Gaza**

---

## 📄 License

Released under the **MIT License** — see [`LICENSE`](LICENSE).

---

<div align="center">

<sub>Built with Kotlin, Compose &amp; ☕</sub>

**Made with ❤️ in Gaza 🇵🇸**

</div>
