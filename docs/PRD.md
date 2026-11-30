# Product Requirements Document (PRD) – TailorTwin

## 1. Project Introduction
**TailorTwin** is an AI-powered custom tailoring mobile application designed for Android. It bridges the gap between clients looking for perfectly fitted custom garments and professional tailors. By integrating modern Android UX, computer vision/CameraX for contactless body measurements, automated pattern generation via a Python FastAPI microservice, and robust order and measurement management through Google Firebase (Authentication & Cloud Firestore), TailorTwin streamlines custom garment design, sizing, and order tracking.

---

## 2. Problem Statement
Traditional custom tailoring involves multiple in-person visits for manual measurements, leading to human measurement inconsistencies, lengthy turnaround times, scheduling overhead, and manual paper-based order management. There is a lack of unified digital platforms that seamlessly connect customers' exact body metrics to tailors' pattern making and order tracking workflows.

---

## 3. Project Objectives
1. **Seamless Authentication & Role Distinction**: Provide a secure, reliable authentication gateway for two core user types: **Customers** and **Tailors**.
2. **Automated & Accurate Measurement Capture**: Enable customers to capture body profile photos using CameraX and obtain AI-driven contactless measurements.
3. **Automated Pattern Generation**: Feed measurement metrics into a specialized Python FastAPI backend for geometric 2D pattern calculation and fabric estimation.
4. **End-to-End Order & Lifecycle Tracking**: Empower tailors and customers to track custom tailoring requests from draft/measurement stage through fabrication, status updates, and delivery.
5. **Robust Modular Architecture**: Maintain clean separation of concerns among the 4 development modules (Varshini, Vaishnavi, Vaidehi, Vishnu) to enable parallel development and flawless integration.

---

## 4. Target Users & User Roles

### 4.1 Customer Role (Vaishnavi's & Vishnu's Modules)
- **Profile & Preferences**: Create personal profile, specify fit preferences and garment styles.
- **AI Body Measurement**: Follow guided photo capture guidelines (CameraX) to capture front and side profile images for measurement extraction.
- **Measurement Review**: View extracted body dimensions (chest, waist, hip, inseam, shoulder width, etc.) with manual review/override capabilities.
- **Order Placement & Tracking**: Select garment types, review estimated fabric requirements, place custom tailoring orders, and track order progress.

### 4.2 Tailor Role (Varshini's & Vishnu's Modules)
- **Tailor Dashboard**: Central hub displaying active orders, pending measurement verifications, customer communications, and delivery timelines.
- **Customer & Measurement Management**: Access customer measurements, verify AI-generated measurements, and inspect generated pattern previews.
- **Pattern & Fabric Workflow**: Review pattern files (PDFs from Vaidehi's backend) and fabric yardage requirements.
- **Order Status Management**: Update stages: *Submitted*, *Measurement Confirmed*, *Cutting & Patterning*, *Sewing*, *Quality Check*, *Ready for Delivery*, *Completed*.

---

## 5. Team Module Responsibilities & System Boundaries

| Member | Primary Modules & Responsibilities | Key Deliverables & Integration Contracts |
|---|---|---|
| **Varshini (Current Module)** | **Android Foundation, Auth, Navigation & Tailor Dashboard** | App structure, Splash screen, Login, Registration, Role selection, Tailor Dashboard, Firebase Auth, Session Manager, Global Navigation, Integration Coordination |
| **Vaishnavi** | **Customer Interface & Camera** | Customer Dashboard, Customer Profile, CameraX guided photo capture, Measurement result display UI |
| **Vaidehi** | **Backend & Pattern Generation** | Python FastAPI backend, Computer vision measurement endpoints, 2D pattern generation algorithms, Fabric calculation, PDF pattern delivery |
| **Vishnu** | **Database & Order Management** | Cloud Firestore database schemas, Customer records, Order lifecycle collections, Order status updates, Delivery data management |

---

## 6. Functional Requirements

### 6.1 Authentication & Authorization (Varshini)
- **FR-AUTH-01**: User registration with Full Name, Email, Phone Number, Password, Confirm Password, and Role (Customer / Tailor).
- **FR-AUTH-02**: Client-side input validation (RFC 5322 email regex, minimum 6 characters for password, phone number formatting, matching passwords).
- **FR-AUTH-03**: Secure registration and login via Firebase Authentication (email/password).
- **FR-AUTH-04**: Role storage in Cloud Firestore (`users/{uid}`) storing `role`, `fullName`, `email`, `phone`, and `createdAt`.
- **FR-AUTH-05**: Persistent session management; auto-login of authenticated users on launch.
- **FR-AUTH-06**: Password reset functionality via email link.
- **FR-AUTH-07**: Secure logout clearing navigation history to prevent back-button re-entry.

### 6.2 Splash & Onboarding (Varshini)
- **FR-SPLASH-01**: Display TailorTwin branding, tagline, and animated progress indicator.
- **FR-SPLASH-02**: Check authentication state on startup; route logged-in users directly to their respective role dashboard (Customer or Tailor).
- **FR-SPLASH-03**: Route unauthenticated users to the Login screen.

### 6.3 Tailor Dashboard (Varshini)
- **FR-TDASH-01**: Dashboard home presenting metric summary cards (Total Orders, In Progress, Completed, Pending Reviews).
- **FR-TDASH-02**: Quick actions: Customer Orders, Pattern Review, Measurement Approvals, Profile.
- **FR-TDASH-03**: Clean placeholder entry points and contract listeners for Vishnu's order data and Vaidehi's pattern generator.

### 6.4 Customer Dashboard & Camera (Vaishnavi Integration)
- **FR-CDASH-01**: Customer home dashboard displaying measurement status and active orders.
- **FR-CDASH-02**: CameraX entry point for guided dual-photo capture (Front & Side view).

### 6.5 AI Measurements & Pattern APIs (Vaidehi Integration)
- **FR-API-01**: REST API client integration point for FastAPI (`/api/v1/measurements`, `/api/v1/patterns/generate`).
- **FR-API-02**: Receive measurement outputs and downloadable PDF pattern files.

### 6.6 Database & Order Management (Vishnu Integration)
- **FR-DB-01**: Firestore collections: `users`, `customers`, `orders`, `measurements`.
- **FR-DB-02**: Order schema with timestamps, status tags, garment specifications, and tailor/customer IDs.

---

## 7. Non-Functional Requirements
- **Performance**: Splash transition < 2 seconds; activity load times < 300ms.
- **Security**: No plaintext credentials in logs or version control; TLS 1.3 for all network calls; Firestore security rules based on authenticated `request.auth.uid`.
- **Compatibility**: Minimum SDK 24 (Android 7.0 Nougat), Target SDK 34/35/37 (Android 14+), Java 11/17.
- **Maintainability**: Clean MVVM/modular package structure, strict separation of concerns, descriptive naming, view binding throughout.
- **Reliability**: Graceful offline handling, intuitive error messages for invalid network/auth states.

---

## 8. Application Workflow & Screen Navigation Flow

```
                     [ SplashActivity ]
                             │
               ┌─────────────┴─────────────┐
        (Authenticated)             (Unauthenticated)
               │                           │
       [ Fetch User Role ]           [ LoginActivity ]
               │                       │         │
        ┌──────┴──────┐         (New User)   (Forgot Password)
   (Tailor)      (Customer)            │         │
        │             │         [ RegisterActivity ] [ ForgotPasswordDialog ]
        ▼             ▼                │
 [ TailorActivity ] [ CustomerActivity ]   (Role Assigned)
                             ▲                │
                             └────────────────┘
```

---

## 9. Screen Descriptions
1. **Splash Screen (`SplashActivity`)**: TailorTwin logo, brand slogan, background gradient, loading indicator, auth-routing logic.
2. **Login Screen (`LoginActivity`)**: Email, password input with show/hide toggle, Login button, Remember Me, Register link, Forgot Password trigger.
3. **Registration Screen (`RegisterActivity`)**: Full name, email, phone number, password, confirm password, role selection selector (Customer vs. Tailor), Register button, terms acceptance.
4. **Tailor Dashboard Screen (`TailorDashboardActivity`)**: Welcome header, status summary chips, recent orders list placeholder, quick action grid (Customer List, Pattern Review, Order Pipeline, Settings).
5. **Customer Dashboard Screen (`CustomerDashboardActivity`)**: Integrated placeholder providing clean entry to Vaishnavi's CameraX and Measurement screens.

---

## 10. Security Requirements
- All user authentication must be verified by Firebase Authentication.
- User role must be verified from Firestore (`users/{uid}/role`) on login and splash to prevent client-side role spoofing.
- Passwords must be at least 6 characters and validated client-side before sending over the network.
- No secret keys, Firebase service account keys, or sensitive backend tokens stored in Git repository.

---

## 11. Acceptance Criteria
- [x] Android Studio project structure verified and builds cleanly with Gradle.
- [x] Documentation suite (`PRD.md`, `TASKS.md`, `PROGRESS.md`, `ARCHITECTURE.md`, `NEXT_AGENT_PROMPT.md`) created in `docs/`.
- [ ] Splash screen displays branding and handles session-based redirection.
- [ ] User can register as a Tailor or Customer with full field validation.
- [ ] User can log in with email/password and is routed to the correct role dashboard.
- [ ] Tailor Dashboard is functional with modular placeholders for team members.
- [ ] Clean integration endpoints for Vaishnavi, Vaidehi, and Vishnu.
- [ ] Firebase Auth and Firestore user profile synchronization working reliably.
