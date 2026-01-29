# Passwordless Authentication App (Email + OTP)

This Android application implements a **passwordless authentication flow** using **Email + OTP**, followed by a **session screen** that tracks login duration.

All logic is implemented **locally** using **Kotlin**, **Jetpack Compose**, and a **state-driven architecture**.

---

## 1. OTP Logic and Expiry Handling

- A **6-digit OTP** is generated locally when the user submits a valid email using Random.nextInt(100000, 1_000000).
- Each OTP:
  - Expires after **60 seconds**
  - Allows **3 validation attempts**
- OTP validation rules:
  - Incorrect OTP → attempts are decremented
  - After 3 failures → OTP is invalidated
  - Expired OTP → user must resend OTP
- Resending OTP:
  - Timer running for 1 minute
  - Resets attempts back to 3
- OTP expiry and countdown are derived using the stored `generatedAt` timestamp and **do not reset on screen rotation**.


data class OtpDto(
    val otp: String,
    val generatedAt: Long,
    var attemptsLeft: Int
)

---

## 2. Data Structures Used and Why

- **`Map<String, OtpDto>`**
  - Stores OTP data per email
  - **Key (`String`)** → user email (unique identifier)
  - **Value (`OtpDto`)** → OTP value, generation timestamp, and remaining attempts
  
- **`OtpDto`**
  - Groups OTP value, generation time, and remaining attempts
  - Makes expiry and validation logic simple and explicit
    
- **`AuthUiState` (sealed class)**
  - Represents UI states (`EmailInput`, `OtpInput`, `LoggedIn`)
  - Prevents invalid states and supports one-way data flow

---

## 3. External SDK Used and Why

- **Timber** is used for logging
- Chosen because:
   - Has **zero setup overhead**
  - Does not require:
    - Firebase project creation
    - Google services configuration
    - Network connectivity
    - API keys or dashboards
    - Provides clean, structured logs suitable for debugging and validation.
      
- Logged events:
  - OTP generation
  - OTP validation success
  - OTP validation failure
  - Resend Otp 
  - User logout

---

## 4. GPT Usage

- GPT was used for:
  - Clarifying Compose best practices
  - ui related components in screens (basic cards, animation effects )
  - Reviewing edge cases (rotation, timers)
  - Writing Readme file


