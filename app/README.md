# Edge Bottom Navigation App

**Edge Bottom Navigation App** is an Android project designed to demonstrate a modern,
**edge-to-edge** user interface. It focuses on the seamless integration of a `AppBar` and
`BottomNavigationView`, allowing content to bleed into the system bars for a truly immersive
experience.

---

## 🛠 Project Overview
This project serves as a technical playground for handling `WindowInsets` and Material 3 components.
While the visual foundation is set, it currently serves as a starting point for solving common UI/UX
challenges in the Android ecosystem.

## ⚠️ Known Issues (Work in Progress)

The following items are identified as priorities for future development:

### 1. Navigation & Logic
* **Fragment Switching:** The `BottomNavigationView` is currently a visual placeholder and does not
yet trigger fragment transactions.
* **Home AppBar UI:** The Home fragment incorrectly displays a "Back" navigation icon in the
`AppBar`. This needs to be updated to show the correct top-level menu or hidden entirely.

### 2. Compatibility & System UI
* **Legacy Inset Issues (SDK 16/19):** On older versions (Jelly Bean/KitKat), the Top and Bottom
bars are partially obscured by the system status and navigation bars.
* **Keyboard & IME Handling (SDK 21+):** There is a known limitation where scrolling to the bottom
of the layout is blocked when the software keyboard is open. This affects Lollipop and potentially
* other versions.