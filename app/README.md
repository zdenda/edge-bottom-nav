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

### 1. Performance & UI
* **App isn't responding (ANR)**: When scrolling in the `FirstFragment`'s list, the app may freeze or become unresponsive. This is due to the `RecyclerView` being placed inside a `NestedScrollView` with `wrap_content` height, which disables view recycling for large lists.
* **Missing Scroll Effects**: There is no animation or visual effect (like overscroll) when reaching the top or bottom of the list.
* **Grey Status Bar on SDK 21**: The status bar appears grey instead of transparent on Android 5.0 (API 21), which breaks the edge-to-edge experience on older devices.

## 📚 Sources
* https://developer.android.com/about/versions/15/behavior-changes-15#window-insets
* https://developer.android.com/about/versions/16/behavior-changes-16
* https://developer.android.com/develop/ui/views/layout/edge-to-edge
* https://developer.android.com/design/ui/mobile/guides/layout-and-content/edge-to-edge
* https://medium.com/androiddevelopers/insets-handling-tips-for-android-15s-edge-to-edge-enforcement-872774e8839b
* https://m3.material.io/blog/migrating-material-3
* https://m3.material.io/components/navigation-bar/overview
* https://github.com/material-components/material-components-android/blob/master/docs/components/TopAppBar.md
* https://github.com/material-components/material-components-android/blob/master/docs/components/BottomNavigation.md
* https://github.com/material-components/material-components-android/blob/master/docs/getting-started.md