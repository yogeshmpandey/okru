# okru 
Live at : [okru.app](https://okru.app)

This is a ***Measure What Matters*** meets ***Elephant In The Brain*** meets ***Atomic Habits*** effort to use personal OKRs that track System Metrics and positively decieve our silly brains. You can set your quarterly OKRs, pre-commit metrics, estimate possible failure modes and follow your friends.

Checkout the issues and the kanban for this project!

## What is this?
- Checkout the motivation behind okru : https://medium.com/@nuwandavek/okru-part-1-of-goals-friends-and-our-silly-brains-df2aac57a567
- Checkout the features of okru : https://medium.com/@nuwandavek/okru-part-2-features-dreams-and-promises-ef0ae394375a
```
For any feedback, comments or discussion, you can reach out to me at vivekaithal44[at]gmail[dot]com
```

## How to Develop Locally
- Pull repo; `npm install`
- `yarn start` to develop
- `yarn build` to build
- push to master; Github Actions will push to gh-pages

---

## Android Application

This repository also contains the source code for a native Android application that mirrors the functionality of the web app. The code is located in the `app/` directory.

### How to Build the Android App

1.  **Prerequisites:**
    *   [Android Studio](https://developer.android.com/studio) (latest version recommended).
    *   A connected Android device or a configured Android Emulator.

2.  **Firebase Setup:**
    *   This project uses Firebase for its backend (Authentication and Realtime Database). Before you can build the app, you must connect it to your own Firebase project.
    *   Go to the [Firebase Console](https://console.firebase.google.com/) and select your project (the same one used for the web app, e.g., `okru-4036a`).
    *   In the project overview, click the Android icon to add a new Android app (if you haven't already).
    *   Use `com.okru.app` as the "Android package name".
    *   Follow the steps to register the app and download the `google-services.json` file.
    *   **Place the downloaded `google-services.json` file into the `app/` directory of this project.** This step is mandatory.

3.  **Build and Run:**
    *   Open the root directory of this repository in Android Studio.
    *   Android Studio should automatically detect the Gradle project. Allow it to sync and download the necessary dependencies.
    *   Once the sync is complete, you can build and run the app on your selected device or emulator by clicking the "Run" button (green play icon) in the toolbar.
