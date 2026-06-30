# ExpenseTracker Android App

A modern Android expense tracking application scaffolded with Kotlin, XML UI, Firebase, Room, MVVM, Repository Pattern, Material Design 3, realtime sync, offline caching, analytics-ready data models, exports, reminders, and smart spending insight hooks.

## Architecture

```
app/src/main/java/com/example/expensetracker/
├── data/
│   ├── local/        # Room database, DAO, converters
│   ├── model/        # Transaction, Budget, UserProfile, SharedGroup
│   └── repository/   # Firebase + Room source of truth orchestration
├── ui/
│   ├── auth/         # Login, signup, reset, email verification ViewModel
│   ├── dashboard/    # Balance, income, expense, savings summaries
│   ├── expense/      # Add/edit/delete/search transaction flow
│   ├── income/       # Recurring and one-time income module placeholder
│   ├── analytics/    # Pie/bar chart module placeholder
│   ├── group/        # Shared expenses/split module placeholder
│   └── profile/      # Editable user profile placeholder
├── util/             # CSV/PDF/Excel/currency helper layer
└── worker/           # Daily expense reminder worker
```

## Firebase / Firestore Schema

```
users/{uid}
  name, email, currency, photoUrl
  transactions/{transactionId}
    userId, type, amount, note, category, paymentMethod, date, receiptUrl, recurringMonthly, groupId
  budgets/{yyyy-MM}
    userId, monthKey, limit
  groups/{groupId}
    name, memberIds[]
```

Receipts are stored in Firebase Storage under `receipts/{uid}/{transactionId}.jpg`. Firestore local persistence is enabled for offline sync, while Room acts as the app's local cache and query layer.

## UI Direction

- Material Design 3 DayNight theme with a purple/teal Gen Z finance palette.
- Dashboard hero card for total balance, compact KPI cards for income/expenses/savings, recent transaction feed, and bottom navigation.
- MPAndroidChart dependency is included for pie charts by category and bar charts by month.
- Vector app icon placeholder is included and ready to replace with a final brand asset.

## Setup

1. Open in Android Studio.
2. Create a Firebase project with Authentication, Firestore, Storage, and Analytics enabled.
3. Download `google-services.json` into `app/`.
4. Apply the Google Services plugin in `app/build.gradle` after adding the JSON if your build pipeline requires generated Firebase resources.
5. Run the app on an Android 7.0+ device/emulator.

## Future Scope

- Replace heuristic smart insights with a secure backend AI service.
- Add biometric app lock and encrypted local storage.
- Add OCR receipt scanning, UPI SMS parsing with explicit user consent, and bank aggregation integrations.
- Add widgets, wearables support, multi-currency portfolios, and subscription detection.
