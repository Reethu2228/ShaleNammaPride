# Release Checklist

- Add real `google-services.json`.
- Uncomment Firebase Gradle plugins in `app/build.gradle.kts`.
- Configure Firebase App Check Play Integrity.
- Configure SHA-1 and SHA-256 fingerprints.
- Replace placeholder launcher icon with final school-brand asset.
- Finish Firebase Phone Auth callback wiring in `feature/auth`.
- Add camera/gallery picker, compression, and upload progress screens.
- Add admin management screens for approvals, deactivation, and multi-admin roles.
- Add unit tests for repositories and ViewModels.
- Add Compose UI tests for navigation, feedback, and offline empty states.
- Add privacy policy covering anonymous feedback and zero-PII handling.
- Generate signed AAB and test on low-end Android devices.
