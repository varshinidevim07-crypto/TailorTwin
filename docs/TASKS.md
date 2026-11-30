# TailorTwin – Development Task Tracker (TASKS.md)

This tracker outlines every phase and atomic task for Varshini's assigned module (Android Foundation, Authentication, Navigation, and Tailor Dashboard), along with explicit integration points for Vaishnavi (Camera & Customer Interface), Vaidehi (FastAPI & Patterns), and Vishnu (Firestore & Orders).

---

## Phase 1: Project Foundation & Baseline Build
| Task ID | Task Description | Priority | Status | Dependencies | Expected Result | Testing Requirements |
|---|---|---|---|---|---|---|
| **T-1.1** | Inspect existing Android project, Gradle configuration, Android SDK, and dependencies | HIGH | COMPLETED | None | Complete understanding of project baseline and files | Verify versions of AGP, Gradle, Java, compileSdk |
| **T-1.2** | Verify baseline Gradle compilation (`assembleDebug`) | HIGH | COMPLETED | T-1.1 | Successful clean build of starter template | Gradle command exit code 0 |
| **T-1.3** | Establish package structure (`auth`, `dashboard`, `customer`, `tailor`, `common`, `models`, `utils`) | HIGH | COMPLETED | T-1.2 | Standardized package layout matching PRD | Package structure exists under `com.example.tailortwin` |
| **T-1.4** | Configure brand typography, color palette, strings, dimensions, and Material 3 theme | MEDIUM | COMPLETED | T-1.3 | Reusable UI styles and color tokens in `res/values` | Visual review of styles in XML preview |
| **T-1.5** | Add necessary UI and core model classes (`User.java`, `Constants.java`, `InputValidator.java`) | HIGH | COMPLETED | T-1.2 | Reusable architecture components ready | Gradle sync and assembleDebug pass |

---

## Phase 2: Splash Screen
| Task ID | Task Description | Priority | Status | Dependencies | Expected Result | Testing Requirements |
|---|---|---|---|---|---|---|
| **T-2.1** | Design `activity_splash.xml` with TailorTwin logo, app slogan, gradient styling | HIGH | COMPLETED | T-1.4 | Modern, branded splash layout | Render layout in preview without errors |
| **T-2.2** | Implement `SplashActivity.java` with auth state check & role routing | HIGH | COMPLETED | T-2.1, T-8.1 | Auto-routes logged-in users to Tailor or Customer dashboard; new users to Login | Verify auth vs unauth redirection paths |
| **T-2.3** | Update `AndroidManifest.xml` to set `SplashActivity` as MAIN/LAUNCHER | HIGH | COMPLETED | T-2.2 | App boots directly into `SplashActivity` | Cold start test |

---

## Phase 3: Login Screen
| Task ID | Task Description | Priority | Status | Dependencies | Expected Result | Testing Requirements |
|---|---|---|---|---|---|---|
| **T-3.1** | Design `activity_login.xml` with email, password (show/hide), remember me, buttons | HIGH | COMPLETED | T-1.4 | Responsive, clean login UI with Material TextFields | Layout renders cleanly on varied screen sizes |
| **T-3.2** | Implement input validation in `LoginActivity.java` (RFC email regex, password non-empty) | HIGH | COMPLETED | T-3.1 | Invalid inputs display inline error messages | Unit test with valid/invalid emails and blank passwords |
| **T-3.3** | Integrate Authentication in `LoginActivity.java` | HIGH | COMPLETED | T-3.2, T-8.1 | Authenticates user credentials via `FirebaseAuthManager` | Test valid login, incorrect password, user-not-found |
| **T-3.4** | Implement "Forgot Password" dialog and reset email trigger | MEDIUM | COMPLETED | T-3.3 | Triggers `sendPasswordReset` dialog and alerts user | Test with valid email address |

---

## Phase 4: Registration Screen
| Task ID | Task Description | Priority | Status | Dependencies | Expected Result | Testing Requirements |
|---|---|---|---|---|---|---|
| **T-4.1** | Design `activity_register.xml` (Full name, Email, Phone, Password, Confirm Password, Role) | HIGH | COMPLETED | T-1.4 | Complete registration layout with clear form sections | Visual validation of all fields and controls |
| **T-4.2** | Implement form validation logic in `RegisterActivity.java` | HIGH | COMPLETED | T-4.1 | Enforces name, valid email, 10-digit phone, password match, 6+ chars | Test empty, short, and mismatched inputs |
| **T-4.3** | Integrate Auth user creation via `FirebaseAuthManager` | HIGH | COMPLETED | T-4.2, T-8.1 | Creates new user account | Verify new user creation without duplicates |
| **T-4.4** | Store user profile and selected role in session & Firestore model (`users/{uid}`) | HIGH | COMPLETED | T-4.3, T-8.2 | Document model created with role, name, phone, email, timestamp | Verify document creation and data structure |

---

## Phase 5: Role Selection Mechanism
| Task ID | Task Description | Priority | Status | Dependencies | Expected Result | Testing Requirements |
|---|---|---|---|---|---|---|
| **T-5.1** | Create role selector component (Customer vs Tailor cards with active states) | HIGH | COMPLETED | T-4.1 | Clear, distinct UI selection between roles with descriptions | Verify selection toggles role state |
| **T-5.2** | Implement role retrieval utility (`SessionManager` / `UserManager`) | HIGH | COMPLETED | T-4.4 | Centralized helper to fetch and cache user role | Test caching and fallback handling |
| **T-5.3** | Implement role-based router directing users to Customer or Tailor dashboard | HIGH | COMPLETED | T-5.2 | Users strictly navigate to their designated role dashboard | Test with both Customer and Tailor user accounts |

---

## Phase 6: Tailor Dashboard (Varshini's Core Feature)
| Task ID | Task Description | Priority | Status | Dependencies | Expected Result | Testing Requirements |
|---|---|---|---|---|---|---|
| **T-6.1** | Design `activity_tailor_dashboard.xml` with metric cards, quick actions, order pipeline | HIGH | COMPLETED | T-1.4 | Tailor management overview with stats & quick actions | Layout test across phone form factors |
| **T-6.2** | Implement `TailorDashboardActivity.java` with action listeners and greetings | HIGH | COMPLETED | T-6.1 | Dynamic header with tailor name, navigation handlers | Test button clicks, logout action, back stack |
| **T-6.3** | Create dedicated screens for Customer Management, Pattern Review, Order List | MEDIUM | COMPLETED | T-6.2 | Dedicated activities with clean integration hooks | Test navigation and back stack behavior |

---

## Phase 7: Customer Dashboard Integration (Vaishnavi Coordination)
| Task ID | Task Description | Priority | Status | Dependencies | Expected Result | Testing Requirements |
|---|---|---|---|---|---|---|
| **T-7.1** | Design `activity_customer_dashboard.xml` with CameraX body scan highlight | HIGH | COMPLETED | T-1.4 | Clean customer dashboard framework ready for Vaishnavi | Layout test |
| **T-7.2** | Implement `CustomerDashboardActivity.java` with integration interfaces for CameraX | HIGH | COMPLETED | T-7.1 | Interface contracts for CameraX photo capture & measurements | Verify routing and role permissions |

---

## Phase 8: Firebase Authentication & Session Management
| Task ID | Task Description | Priority | Status | Dependencies | Expected Result | Testing Requirements |
|---|---|---|---|---|---|---|
| **T-8.1** | Configure Auth architecture & facade pattern | HIGH | COMPLETED | T-1.5 | `FirebaseAuthManager.java` facade with live Firebase & dev fallback | Project builds without classpath errors |
| **T-8.2** | Implement `FirebaseAuthManager.java` wrapper for auth operations | HIGH | COMPLETED | T-8.1 | Centralized auth service (login, register, logout, reset) | Unit test auth methods |
| **T-8.3** | Implement secure session handling and role caching in `SessionManager.java` | HIGH | COMPLETED | T-8.2 | Handles SharedPreferences session caching & Firestore sync | Test app restart session retention |

---

## Phase 9: Navigation & Inter-Module Integration
| Task ID | Task Description | Priority | Status | Dependencies | Expected Result | Testing Requirements |
|---|---|---|---|---|---|---|
| **T-9.1** | Wire complete navigation flow (Splash -> Login/Register -> Dashboard -> Logout) | HIGH | COMPLETED | T-2.2, T-3.3, T-4.4, T-6.2, T-7.2 | Smooth transitions without memory leaks or back loops | Complete user flow traversal |
| **T-9.2** | Define integration data models (`User`, `Constants`) | HIGH | COMPLETED | T-1.3 | Shared models in `com.example.tailortwin.models` | Coordinate schema with Vaishnavi, Vaidehi, Vishnu |

---

## Phase 10: Testing & Verification
| Task ID | Task Description | Priority | Status | Dependencies | Expected Result | Testing Requirements |
|---|---|---|---|---|---|---|
| **T-10.1** | Unit test input validation logic (email regex, password rules, phone format) | HIGH | COMPLETED | T-3.2, T-4.2 | 100% pass rate on validator test suite (`6/6 passed`) | Run `testDebugUnitTest` |
| **T-10.2** | Full project build verification (`./gradlew assembleDebug`) | HIGH | COMPLETED | All | APK successfully generated (`app-debug.apk`, 7.1 MB) | Exit code 0, no compile or manifest errors |
| **T-10.3** | Runtime flow verification and edge-case testing | MEDIUM | COMPLETED | T-10.2 | Documented results for auth states, role routing, and back stack | Documented in `PROGRESS.md` |

---

## Phase 11 & 12: Final Integration & Handover Delivery
| Task ID | Task Description | Priority | Status | Dependencies | Expected Result | Testing Requirements |
|---|---|---|---|---|---|---|
| **T-11.1** | Document API contracts for Vaidehi (FastAPI) and Vishnu (Firestore) | HIGH | COMPLETED | T-9.2 | Clear contract specifications in `ARCHITECTURE.md` | Team review ready |
| **T-12.1** | Compile final handover log in `PROGRESS.md` and next agent prompt in `NEXT_AGENT_PROMPT.md` | HIGH | COMPLETED | All | Seamless continuation for any subsequent agent | Verify all fields and status accuracy |
