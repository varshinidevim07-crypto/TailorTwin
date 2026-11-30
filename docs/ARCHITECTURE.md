# Technical Architecture Documentation – TailorTwin

## 1. System Overview
TailorTwin is an AI-assisted custom tailoring Android application. It utilizes a modular Android architecture designed to decouple the 4 core developer streams:
1. **Varshini**: Android Foundation, Authentication, Navigation, and Tailor Dashboard.
2. **Vaishnavi**: Customer Dashboard, Profile, CameraX guided body capture, and Measurement UI.
3. **Vaidehi**: Python FastAPI backend for AI measurement extraction, 2D pattern drafting, and PDF generation.
4. **Vishnu**: Cloud Firestore database schema, order lifecycle, customer records, and status updates.

---

## 2. Package Architecture (`com.example.tailortwin`)

```
com.example.tailortwin/
├── auth/                       // Authentication & Onboarding
│   ├── LoginActivity.java
│   ├── RegisterActivity.java
│   ├── SplashActivity.java
│   └── ForgotPasswordDialog.java
│
├── dashboard/                  // Core Dashboards
│   ├── CustomerDashboardActivity.java  (Vaishnavi integration point)
│   └── TailorDashboardActivity.java    (Varshini tailor home)
│
├── tailor/                     // Tailor Specific Screens & Adapters
│   ├── OrderListActivity.java
│   ├── CustomerDetailActivity.java
│   └── PatternReviewActivity.java
│
├── customer/                   // Customer Specific Screens (Vaishnavi's module)
│   ├── CameraCaptureActivity.java      (CameraX stub / interface)
│   └── MeasurementResultsActivity.java (Measurement review stub)
│
├── models/                     // Domain Entities & Data Transfer Objects
│   ├── User.java                       (Customer / Tailor profile)
│   ├── Order.java                      (Order lifecycle state)
│   └── Measurement.java                (Anthropometric metrics)
│
├── utils/                      // Shared Helpers & Managers
│   ├── FirebaseAuthManager.java        (Firebase Auth facade)
│   ├── SessionManager.java             (Session state & SharedPreferences)
│   ├── InputValidator.java             (Form validation rules)
│   └── Constants.java                  (Collection names, keys, intent extras)
│
└── common/                     // Shared UI Components & Base Classes
    ├── BaseActivity.java
    └── LoadingDialog.java
```

---

## 3. Screen Navigation Flow

```mermaid
graph TD
    A[SplashActivity] -->|Not Logged In| B[LoginActivity]
    A -->|Logged In as Tailor| C[TailorDashboardActivity]
    A -->|Logged In as Customer| D[CustomerDashboardActivity]
    
    B -->|Click Register| E[RegisterActivity]
    B -->|Click Forgot Password| F[ForgotPasswordDialog]
    
    E -->|Select Tailor & Register Success| C
    E -->|Select Customer & Register Success| D
    
    C -->|Logout| B
    D -->|Logout| B
    
    C -->|View Orders| G[Tailor Order List]
    C -->|Review Patterns| H[Pattern Review]
    
    D -->|Start Measuring| I[CameraX Capture Activity]
    I -->|Submit Photos| J[Measurement Results]
```

---

## 4. Authentication & Session Architecture

### 4.1 Authentication Lifecycle
1. **Registration**:
   - Collects Name, Email, Phone, Password, Role (`customer` | `tailor`).
   - Validates client-side via `InputValidator`.
   - Calls `FirebaseAuth.createUserWithEmailAndPassword()`.
   - On success, writes user metadata to Cloud Firestore under `users/{uid}`.
   - Saves role in `SessionManager` (Encrypted / Private SharedPreferences).
   - Routes user to appropriate dashboard.

2. **Login**:
   - Validates email format and password non-empty.
   - Calls `FirebaseAuth.signInWithEmailAndPassword()`.
   - Queries Firestore document `users/{uid}` to resolve `role`.
   - Caches profile and role in `SessionManager`.
   - Directs to `TailorDashboardActivity` or `CustomerDashboardActivity`.

3. **Auto-Login via Splash**:
   - `SplashActivity` checks `FirebaseAuth.getInstance().getCurrentUser()`.
   - If `null`: routes to `LoginActivity`.
   - If active: queries cached `SessionManager` or loads from Firestore to verify role, then routes with `FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK`.

4. **Sign Out**:
   - Calls `FirebaseAuth.signOut()`.
   - Clears `SessionManager` cache.
   - Directs to `LoginActivity` clearing back stack.

---

## 5. Firebase Data Contracts (Coordination with Vishnu)

### 5.1 Collection: `users`
Document ID: `uid` (from Firebase Authentication)
```json
{
  "uid": "string",
  "fullName": "string",
  "email": "string",
  "phone": "string",
  "role": "customer" | "tailor",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

### 5.2 Collection: `orders` (Vishnu's Module Integration)
```json
{
  "orderId": "string",
  "customerId": "string",
  "customerName": "string",
  "tailorId": "string",
  "garmentType": "Shirt" | "Suit" | "Trousers" | "Dress",
  "fabricRequiredMeters": 2.5,
  "status": "SUBMITTED" | "MEASUREMENTS_VERIFIED" | "IN_PROGRESS" | "COMPLETED",
  "patternUrl": "string (PDF URL)",
  "createdAt": "timestamp"
}
```

---

## 6. Backend Integration Points (Coordination with Vaidehi)
FastAPI Base URL: Configured in `Constants.FASTAPI_BASE_URL`.
- `POST /api/v1/measurements`: Accepts front & side image multipart uploads, returns extracted body measurements JSON.
- `POST /api/v1/patterns/generate`: Accepts body measurements + garment type, returns generated 2D pattern coordinates and fabric consumption.
- `GET /api/v1/patterns/{id}/pdf`: Downloads printable pattern sheet.

---

## 7. CameraX Integration Points (Coordination with Vaishnavi)
- `CameraCaptureActivity` exposes a standard Intent contract:
  - Input: Mode (`FRONT_POSE` or `SIDE_POSE`)
  - Output: URI of captured and validated image file.
- Strict aspect ratio and orientation handling.

---

## 8. Technology Stack & Key Dependencies
- **Build System**: Gradle 9.6 with Android Gradle Plugin (AGP) 9.4.1
- **Language**: Java 11
- **UI Framework**: Android Views with ViewBinding and Material 3 components
- **Auth & Cloud Services**: Firebase Auth, Firebase Firestore, Google Play Services
- **Navigation**: Jetpack Navigation & Explicit Intent-based routing for top-level role activities
