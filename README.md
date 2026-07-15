# DigimonWorld

![Kotlin](https://img.shields.io/badge/Kotlin-2.x-blue)
![Compose](https://img.shields.io/badge/Jetpack%20Compose-Material3-brightgreen)
![Architecture](https://img.shields.io/badge/Architecture-MVI-orange)

A modern Android application that allows users to explore the world of Digimon through a clean, responsive interface. The app retrieves Digimon information from an online API and presents it using a scalable MVI architecture built with Jetpack Compose.

---

## ✨ Features

- Browse hundreds of Digimon
- View detailed information including image, name and level
- Fast image loading with Coil
- Alphabetical index for quick navigation
- Filter and sort Digimon by level
- Responsive Material 3 user interface
- Loading and error state handling
- Built with MVI architecture

---

## 📱 Screenshots

<p align="center">
  <img src="screenshots/List.jpg" width="280"/>
  <img src="screenshots/Detail.jpg" width="280"/>
</p>

---

## 🏗 Architecture

The app follows the **MVI (Model–View–Intent)** architecture to ensure:

* Unidirectional data flow
* Predictable and centralized state management
* Clear separation of concerns
* Scalable and maintainable code structure

Application state is managed using **ViewModel**, **Kotlin Coroutines**, and **StateFlow**, while the data layer is implemented through the **Repository Pattern**.

---

## 🛠 Tech Stack

* Kotlin
* Jetpack Compose
* Material 3
* MVI Architecture
* ViewModel
* Kotlin Coroutines
* StateFlow
* Retrofit
* Gson Converter
* Coil
* Navigation Compose
* Gradle Kotlin DSL

---


## 🚀 Getting Started

### Clone the repository

```bash
git clone https://github.com/ParsaGhazvinian/DigimonWorld.git
```

### Open the project

Open the project in **Android Studio**.

### Build

Sync Gradle and run the application on an emulator or physical Android device.

---

## 🌐 API

This project uses the public **Digi-API**.

https://digi-api.com/api/v1/digimon

---

## 🎯 Learning Goals

This project was built to practice and demonstrate:

* Modern Android Development
* Clean Architecture principles
* MVI pattern
* REST API integration
* State management
* Dependency separation
* Jetpack Compose UI development
* Asynchronous programming with Coroutines

---

## 📄 License

This project is intended for educational and portfolio purposes.

---

## 👤 Author

Developed by Parsa Ghazvinian.
