# Account Management

An Android app for managing user accounts, built with Kotlin and Jetpack Compose.

> **Status:** work in progress. This is a learning project, and the features below
> are being built step by step.

## Current features

- Browse a list of sample users and open a detail screen for each one
- Follow / unfollow users, with the choice saved on the device (DataStore)
- Local database layer (Room) set up with a `User` entity and DAO

## Planned features

- Sign in with tokens from an existing Node.js / Express + MongoDB backend
- Admin and customer roles
    - Admin: view the user list, edit some user fields, grant admin rights
    - Customer: register, verify the account with a code, edit own profile
- Show cached data from Room when the network is unavailable

## Tech stack

- Kotlin
- Jetpack Compose and Material 3
- Navigation Compose
- DataStore (Preferences)
- Room, with KSP

## Project structure

- `data/` - the `User` model, the Room database and DAO, and DataStore storage
- `ui/` - screens and reusable UI components
- `ui/theme/` - colors, typography and the app theme

## Getting started

1. Clone the repository.
2. Open it in Android Studio and let Gradle sync.
3. Run the `app` configuration on an emulator or a device.

## License

No license has been chosen yet.