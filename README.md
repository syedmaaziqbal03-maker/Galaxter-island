# Galaxter Island

A starter Android Dynamic Island-style overlay project.

## Build the APK using GitHub Actions

1. Create a new GitHub repository.
2. Upload the **contents** of this ZIP into the repository root (do not upload the ZIP as one file).
3. Make sure `.github/workflows/build.yml` is included. On GitHub, enable viewing hidden folders if needed.
4. Open the repository's **Actions** tab.
5. Select **Build Galaxter Island APK**, then choose **Run workflow** (or wait for the first push build).
6. Open the completed workflow run and download the `Galaxter-Island-APK` artifact.
7. Extract the downloaded artifact ZIP; install `app-debug.apk` on your Android tablet.

## Current starter features

- App name and launcher label: Galaxter Island
- Floating top pill overlay
- Live battery percentage and charging indicator
- Enable/disable controls
- GitHub Actions workflow to build a debug APK

This is an initial starter, not a complete Shima feature-for-feature replacement. Notification reading, media controls, gestures, detailed appearance settings, and other advanced features are not implemented yet. Android permissions and device policies may affect overlay behavior.
