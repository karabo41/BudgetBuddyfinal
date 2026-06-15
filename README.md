BudgetBuddy
BudgetBuddy is a mobile Budget Tracker App built in Android Studio Panda using Kotlin.
It allows users to log expenses, upload proof of payment photos, set spending goals, and view dashboards with charts and gamification rewards.

Features
Prototype (Part 2)
Login system with username and password entry screen

Categories to create and manage expense types such as Food, Transport, Rent

Expense entry with date, time, description, category, amount, and optional photo upload as proof of payment

Goals to set minimum and maximum monthly spending limits

Expense list to view all expenses for a selected period

Category totals to calculate total spending per category

RoomDB persistence to store all data locally in SQLite

Final App (Part 3)
Graphs showing spending per category using MPAndroidChart

Dashboard with overview of total spend, progress toward goals, and quick access to categories and expenses

Gamification with badges and rewards for staying under budget and logging expenses consistently

Custom features including CSV export of expenses and a dark mode toggle

App icon and image assets for a polished user interface

Tech Stack
Kotlin as the programming language

RoomDB for local database storage

MPAndroidChart for graphs and charts

Coroutines for background database operations

Material Design components for modern UI

project structure
app/
 └── java/com/example/budgetbuddy/
      ├── MainActivity.kt        Login screen
      ├── DashboardActivity.kt   Dashboard with charts
      ├── ExpenseActivity.kt     Add expenses with photo upload
      ├── CategoryActivity.kt    Manage categories
      ├── Expense.kt             Expense entity
      ├── Category.kt            Category entity
      ├── ExpenseDao.kt          Expense queries
      ├── CategoryDao.kt         Category queries
      └── AppDatabase.kt         RoomDB setup
 └── res/layout/
      ├── activity_main.xml      Login UI
      ├── activity_dashboard.xml Dashboard UI
      └── activity_expense.xml   Expense entry UI

      Demonstration Video
Recording of the app running on a mobile phone, not an emulator.
Use OBS Studio to add voice narration.
Compress the video before uploading to Arc.

Version Control
The repository is initialized with README.md.
Regular commits are pushed to GitHub.
Final submission includes all source code and documentation.
