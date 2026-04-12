# FitHaven – Daily Sport Companion App

An Android fitness app that helps users build and stick to a daily workout 
routine. FitHaven uses built-in phone sensors to automatically track push-ups 
and steps — no wearables needed.

## Features
- Build and schedule a personalized daily workout program
- Push-up counter using the device's orientation sensor (detects up/down movement)
- Step counter using the device's accelerometer (horizontal motion tracking)
- Progress tracking to stay consistent with fitness goals
- Clean and intuitive Android UI

## 📡 Sensor Integration
| Sensor              | Use Case              | Detection Method       |
|---------------------|-----------------------|------------------------|
| Orientation Sensor  | Push-up counter       | Vertical tilt tracking |
| Accelerometer       | Step counter          | Horizontal motion      |

No external hardware required — just your Android phone.

## Tech Stack
| Layer        | Technology           |
|--------------|----------------------|
| Language     | Java                 |
| Build Tool   | Gradle               |
| IDE          | Android Studio       |
| Sensors      | Android Sensor API   |

## Getting Started
1. Clone the repository
2. Open in Android Studio
3. Connect an Android device or start an emulator
4. Run the app (Shift + F10)

## Requirements
- Android SDK 26+
- Physical device recommended for sensor features
