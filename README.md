# Oazis

<p align="center">
  <img src="docs/images/logo.png" alt="Oazis logo" width="160" />
</p>

Oazis is a Jetpack Compose project focused on building a futuristic space-station
monitoring interface. The app explores custom UI components, animated visuals, and
dashboard-style data presentation for robots and station modules.

## What this app includes

- Login screen with a custom neon-style dark theme
- Dashboard with module cards, status summaries, and progress bars
- Robots tab with robot list, detail cards, and health/battery indicators
- Reusable Compose components and a small design system

## Tech stack

- Kotlin
- Jetpack Compose (Material 3)
- Navigation Compose (type-safe routes)
- ViewModel + StateFlow
- Koin for dependency injection
- Local mock/demo data (no backend required)

## Run locally

1. Open the project in Android Studio (Ladybug or newer).
2. Let Gradle sync.
3. Choose an Android emulator or device.
4. Press **Run** (`Ctrl + R` / `^ + R`).

## Demo login

The current app uses demo credentials in the login screen:

- Username: `1admin`
- Password: `1admin`

If you change auth logic later, update this section.

## Screenshots

### App screens

![Login Screen](docs/images/login.png)
![Dashboard](docs/images/dashboard.png)
![Robot Detail](docs/images/robot-detail.png)
![Robots List](docs/images/robots-list.png)

## Project status

This is an active learning/pet project, so UI, architecture, and feature set can
change as iteration continues.
