# ARES Android Prototype 0.3.0

This is a clean Android Studio source project for the first ARES phone test.

## What this prototype does
- Displays a simple ARES screen.
- Starts and stops a visible foreground status notification.
- Requests notification permission on Android 13+.
- Includes a GitHub Actions workflow that builds a debug APK.

## What it does NOT do yet
- It does not listen to the microphone.
- It does not detect the wake word "ARES".
- It does not perform speech recognition, text-to-speech, or AI conversations.
- It has not been tested on a HONOR device.

## Build APK with GitHub
1. Upload the contents of this project to the root of a GitHub repository.
2. Open the **Actions** tab.
3. Select **Build ARES debug APK**.
4. Run the workflow, or push to the `main` branch.
5. When the run finishes, download **ARES-debug-APK** from Artifacts.

The output is a debug APK for testing, not a Play Store release.
