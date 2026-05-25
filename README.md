# 🏏 Cricket RecyclerView App

> A native Android application built with **Kotlin** that showcases cricket players/teams using Android's `RecyclerView` component — a core concept in Mobile Application Development (MAD).

---

## 📌 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Installation](#installation)
  - [Running the App](#running-the-app)
- [How It Works](#how-it-works)
- [Key Concepts Demonstrated](#key-concepts-demonstrated)
- [Contributing](#contributing)
- [License](#license)

---

## 📖 Overview

**Cricket RecyclerView App** is an Android application developed as part of a **Mobile Application Development (MAD)** course. It demonstrates how to efficiently display a scrollable list of cricket-related data (players, teams, or match stats) using Android's `RecyclerView` — the modern, flexible, and high-performance replacement for `ListView`.

This project serves as a hands-on learning exercise for:
- Implementing `RecyclerView` with a custom `Adapter`
- Creating `ViewHolder` patterns for optimized list rendering
- Binding data to list items via Kotlin data models
- Building clean and maintainable Android UI components

---

## ✨ Features

- 📋 **Scrollable Cricket List** — Displays a dynamic list of cricket players or teams using `RecyclerView`
- 🃏 **Custom Card Layout** — Each list item is rendered with a visually structured card design
- ⚡ **ViewHolder Pattern** — Efficient view recycling for smooth 60fps scrolling performance
- 🧩 **Data Model Binding** — Clean separation of data and UI via Kotlin data classes
- 📱 **Responsive Layout** — Adapts seamlessly to different Android screen sizes

---

## 🛠️ Tech Stack

| Component        | Technology                          |
|-----------------|--------------------------------------|
| Language         | **Kotlin** (100%)                   |
| Platform         | **Android**                         |
| Build System     | **Gradle with Kotlin DSL** (`.kts`) |
| UI Toolkit       | **XML Layouts + RecyclerView**      |
| Min SDK          | Android 5.0+ (Lollipop)             |
| IDE              | Android Studio                      |
| Version Control  | Git                                 |

---

## 📁 Project Structure

```
cricket_recycler_mad/
├── app/
│   └── src/
│       └── main/
│           ├── java/com/example/cricket_recycler_mad/
│           │   ├── MainActivity.kt          # Entry point, sets up RecyclerView
│           │   ├── CricketAdapter.kt        # RecyclerView Adapter
│           │   ├── CricketViewHolder.kt     # ViewHolder for list items
│           │   └── CricketPlayer.kt         # Data model (data class)
│           ├── res/
│           │   ├── layout/
│           │   │   ├── activity_main.xml    # Main layout with RecyclerView
│           │   │   └── item_cricket.xml     # Individual list item layout
│           │   └── values/
│           │       ├── strings.xml
│           │       └── themes.xml
│           └── AndroidManifest.xml
├── build.gradle.kts                         # Root build config
├── settings.gradle.kts                      # Project settings (app name: RecyclerViewExample)
├── gradle.properties
└── gradlew / gradlew.bat
```

---

## 🚀 Getting Started

### Prerequisites

Make sure you have the following installed:

- **Android Studio** (Hedgehog 2023.1.1 or later recommended)
- **JDK 11** or higher
- **Android SDK** (API Level 21+)
- **Git**

### Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/rishijain544/cricket_recycler_mad.git
   cd cricket_recycler_mad
   ```

2. **Open in Android Studio:**
   - Launch Android Studio
   - Select **File → Open**
   - Navigate to the cloned directory and click **OK**

3. **Sync Gradle:**
   - Android Studio will automatically prompt you to sync Gradle
   - Click **"Sync Now"** in the notification bar

### Running the App

**On an emulator:**
- Open **Device Manager** in Android Studio
- Create a virtual device (e.g., Pixel 6, API 33)
- Click the **▶ Run** button or press `Shift + F10`

**On a physical device:**
- Enable **Developer Options** and **USB Debugging** on your device
- Connect via USB
- Select your device from the run targets and click **▶ Run**

---

## ⚙️ How It Works

```
MainActivity
    │
    ├── Creates a List<CricketPlayer> (data source)
    │
    ├── Initializes RecyclerView with LinearLayoutManager
    │
    └── Sets CricketAdapter
            │
            ├── onCreateViewHolder()  → Inflates item_cricket.xml
            │
            ├── onBindViewHolder()    → Binds CricketPlayer data to views
            │
            └── getItemCount()        → Returns list size
```

Each `CricketPlayer` data class holds fields like `name`, `role`, `country`, and `battingAverage`, which are displayed in each recycled card view.

---

## 📚 Key Concepts Demonstrated

| Concept | Description |
|--------|-------------|
| `RecyclerView` | Efficiently displays large scrollable datasets by recycling off-screen views |
| `RecyclerView.Adapter` | Bridges the data source and the UI list items |
| `RecyclerView.ViewHolder` | Caches view references to avoid redundant `findViewById` calls |
| `LinearLayoutManager` | Arranges list items in a vertical scrollable list |
| Kotlin Data Classes | Immutable, concise model objects for cricket player data |
| View Binding / `findViewById` | Connects XML layout views to Kotlin code |
| Gradle KTS | Type-safe, IDE-friendly Kotlin DSL for build configuration |

---

## 🤝 Contributing

Contributions, issues and feature requests are welcome!

1. Fork the project
2. Create your feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m 'Add some feature'`
4. Push to the branch: `git push origin feature/your-feature`
5. Open a Pull Request

---

## 👨‍💻 Author

**Rishi Jain**
- GitHub: [@rishijain544](https://github.com/rishijain544)

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

<p align="center">
  Made with ❤️ for Cricket & Android Development
</p>
