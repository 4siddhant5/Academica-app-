# 🎓 AcaDex

**AcaDex** is an Android-based student productivity and academic management application designed to bring essential student tools into one centralized platform.

Students can organize their academic schedules, manage assignments and notes, create reminders, track their timetable, calculate their CGPA, explore career tips, and use a focus timer to improve their study productivity.

---

## ✨ Features

### 👤 Student

* 🔐 User registration and login
* 🏠 Personalized dashboard
* 📒 Create and manage notes
* 📝 Add and track assignments
* ⏰ Create study reminders
* 📅 Manage personal timetable
* 📊 Calculate CGPA
* 💼 Explore career tips
* ⏱️ Focus timer for productive study sessions
* 👤 Profile management
* 🔓 Secure logout

---

## 📚 Academic Management

### 📒 Notes

Students can create and manage personal academic notes directly within the application.

The Notes module allows users to:

* Create notes
* View saved notes
* Organize academic information
* Delete notes

---

### 📝 Assignments

The Assignment module helps students keep track of their academic work.

Users can:

* Add assignments
* Set assignment dates
* View assignment lists
* Track assignment progress
* Manage existing assignments

---

### ⏰ Reminders

Students can create reminders with specific dates and times to avoid missing important academic activities.

```text
Reminder
   │
   ├── Title
   ├── Date
   └── Time
```

---

### 📅 Timetable

AcaDex provides a dedicated timetable module for organizing weekly academic schedules.

Students can add timetable entries containing:

* Subject
* Day
* Start time
* End time
* Schedule information

The timetable can then be viewed in an organized list.

---

## 📊 CGPA Calculator

The built-in CGPA calculator allows students to calculate their academic performance based on subject-wise academic information.

```text
Subject / Semester Data
          ↓
     Grade / Credits
          ↓
     CGPA Calculation
          ↓
       CGPA Result
```

This makes it easy for students to quickly estimate and track their academic performance.

---

## 💼 Career Tips

The Career Tips module provides students with useful career-oriented information and resources.

Students can explore different career tips and access additional resources where available.

---

## ⏱️ Focus Timer

AcaDex includes a dedicated **Focus Timer** to help students maintain focused study sessions.

The timer provides a simple productivity-focused experience that students can use while studying or completing assignments.

---

## 🏠 Dashboard

The dashboard acts as the central navigation point of the application.

From the dashboard, users can quickly access:

```text
                    ┌───────────────┐
                    │    AcaDex     │
                    │   Dashboard   │
                    └───────┬───────┘
                            │
       ┌─────────┬──────────┼──────────┬─────────┐
       ▼         ▼          ▼          ▼         ▼
     Notes   Assignments  Reminders  Timetable  CGPA
       │         │          │          │         │
       └─────────┴──────────┼──────────┴─────────┘
                            │
                   ┌────────┴────────┐
                   ▼                 ▼
              Career Tips       Focus Timer
```

---

## 🔐 Authentication

AcaDex uses **Firebase Authentication** for user account management.

The authentication flow includes:

* User registration
* User login
* Authentication state checking
* Logout
* Profile management

---

## ☁️ Firebase Integration

AcaDex uses **Firebase Cloud Firestore** to store and manage application data.

Firebase is used for:

* 👤 User accounts
* 📒 Notes
* 📝 Assignments
* ⏰ Reminders
* 📅 Timetable data
* ☁️ Cloud data synchronization

This allows users' academic information to be stored and accessed across application sessions.

---

## 🛠️ Tech Stack

| Technology                   | Usage                           |
| ---------------------------- | ------------------------------- |
| **Java**                     | Android application development |
| **Android SDK**              | Mobile application framework    |
| **XML**                      | UI layouts                      |
| **Firebase Authentication**  | User authentication             |
| **Firebase Cloud Firestore** | Cloud database                  |
| **AndroidX**                 | Modern Android components       |
| **Material Components**      | UI components                   |
| **RecyclerView**             | Dynamic lists                   |
| **CountDownTimer**           | Focus timer                     |
| **DatePickerDialog**         | Date selection                  |
| **TimePickerDialog**         | Time selection                  |

---

## 🏗️ Application Architecture

The application is organized into separate feature modules and Activities.

```text
AcaDex
│
├── Authentication
│   ├── Login
│   └── Registration
│
├── Dashboard
│   └── Student Dashboard
│
├── Academic Tools
│   ├── Notes
│   ├── Assignments
│   ├── Reminders
│   └── Timetable
│
├── Productivity
│   └── Focus Timer
│
├── Academic Performance
│   └── CGPA Calculator
│
├── Career
│   └── Career Tips
│
└── Profile
    └── User Profile
```

---

## 📂 Project Structure

```text
AcaDex/
│
├── java/
│   └── com/siddhant/acadex/
│       ├── AddAssignmentActivity.java
│       ├── AddNoteActivity.java
│       ├── AddReminderActivity.java
│       ├── AddTimetableActivity.java
│       ├── AddTimetableEntryActivity.java
│       │
│       ├── Assignment.java
│       ├── AssignmentActivity.java
│       ├── AssignmentAdapter.java
│       ├── AssignmentTrackerActivity.java
│       │
│       ├── CareerTip.java
│       ├── CareerTipsActivity.java
│       ├── CareerTipsAdapter.java
│       │
│       ├── CGPACalculatorActivity.java
│       ├── DashboardActivity.java
│       ├── FocusTimerActivity.java
│       │
│       ├── LoginActivity.java
│       ├── RegisterActivity.java
│       ├── ProfileActivity.java
│       ├── SplashActivity.java
│       │
│       ├── Note.java
│       ├── NoteAdapter.java
│       ├── NotesActivity.java
│       │
│       ├── Reminder.java
│       ├── ReminderAdapter.java
│       ├── RemindersActivity.java
│       │
│       ├── TimetableActivity.java
│       ├── TimetableAdapter.java
│       └── TimetableEntry.java
│
├── res/
│   ├── drawable/
│   ├── layout/
│   ├── mipmap/
│   ├── values/
│   └── xml/
│
└── AndroidManifest.xml
```

---

## 🚀 Getting Started

### Prerequisites

Make sure you have:

* Android Studio
* Android SDK
* JDK
* Firebase account/project
* Android device or emulator

### Installation

1. Clone the repository:

```bash
git clone https://github.com/YOUR-USERNAME/AcaDex.git
```

2. Open the project in **Android Studio**.

3. Connect the application to your Firebase project.

4. Add your Firebase configuration file:

```text
app/google-services.json
```

5. Sync the Gradle files.

6. Build the project.

7. Run the application on an Android device or emulator.

---

## 🔥 Firebase Setup

AcaDex requires Firebase for authentication and cloud data storage.

### Firebase Authentication

Enable the required authentication method in your Firebase project.

### Cloud Firestore

Create a Firestore database for storing application data.

The application uses Firestore for information related to:

* Users
* Notes
* Assignments
* Reminders
* Timetable entries

> **Security Note:** Do not commit private credentials or sensitive Firebase configuration to a public repository.

---

## 🎯 Project Highlights

* 🎓 Student-focused productivity platform
* 🔐 Firebase authentication
* ☁️ Cloud-based academic data
* 📒 Personal notes management
* 📝 Assignment tracking
* ⏰ Reminder management
* 📅 Weekly timetable management
* 📊 Built-in CGPA calculator
* 💼 Career guidance resources
* ⏱️ Study focus timer
* 👤 Student profile
* 📱 Native Android implementation
* 🎨 Custom Android UI with reusable components

---

## 🔮 Future Improvements

Potential enhancements include:

* 🔔 Automated local notifications for reminders
* 📊 Academic performance analytics
* 📈 Semester-wise CGPA tracking
* ☁️ Automatic cloud backup
* 📚 Subject-wise note organization
* 📆 Calendar integration
* 🎯 Personalized study goals
* 🤖 AI-powered study recommendations
* 📝 Assignment deadline notifications
* 🌙 Dark mode
* 🔄 Better offline support

---

## 👨‍💻 Developer

**Siddhant**

AcaDex was developed as an Android student productivity application demonstrating native Android development, Firebase integration, cloud data management, authentication, academic planning, and productivity-focused features.

---

## ⭐ Support

If you find this project useful or interesting, consider giving the repository a ⭐ on GitHub.
