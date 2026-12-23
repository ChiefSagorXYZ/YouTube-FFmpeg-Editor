# YouTube + FFmpeg Editor — Android starter project

This ZIP is an Android Studio/Gradle project scaffold for the workflow discussed in chat.

## What is included
- Android app shell with Bengali UI.
- Source-video picker and separate loop-video picker.
- URL text field (for a video URL you own or are authorized to download).
- GitHub Actions workflow that builds a debug APK and uploads it as an artifact.

## Important current limitation
This is **not yet the finished video editor**. The Android FFmpeg engine, exact first-stage filter graph, second-stage loop/audio render, real download implementation, render progress, cancellation, and final MP4 export are not implemented in this starter ZIP. The UI currently selects files only. Do not treat the APK from this scaffold as a working editor.

The desktop FFmpeg commands need an Android-compatible FFmpeg runtime and careful input/output handling. The first-stage command uses the same source file twice for the overlay; that overlays streams and does not concatenate the video or double its duration.

## Build APK using GitHub Actions
1. Extract this ZIP.
2. Upload the **contents** of this folder into your GitHub repository `ChiefSagorXYZ/YouTube-FFmpeg-Editor` (keep folder paths).
3. Commit to the `main` branch.
4. Open the repository's **Actions** tab.
5. Select **Android APK Build** and wait for the run to finish.
6. Download the `android-debug-apk` artifact from the successful run and extract the APK.

## Requirements
- JDK 17
- Gradle 8.7
- Android Gradle Plugin 8.6.1
- Android SDK platform 35 (GitHub Actions installs it through the runner environment)

Only download videos you own or are permitted to download, and follow YouTube's terms and applicable law. This project does not implement DRM or access-control circumvention.
