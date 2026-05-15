# Firebase Setup Guide

## Realtime Database

Expected shape:

```text
adminProfiles/{uid}
  approved: true
  schoolId: demo-school
  role: Headmaster

schools/{schoolId}/meals/{yyyy-mm-dd}
schools/{schoolId}/gallery/{itemId}
schools/{schoolId}/achievements/{itemId}
schools/{schoolId}/feedback/{feedbackId}
```

Meal IDs should be the date string, which enforces one upload per day.

## Phone Auth

Enable Phone Authentication in Firebase Console. Production builds must configure SHA-256 fingerprints for App Check and Phone Auth reliability.

## Storage

Use paths:

```text
schools/{schoolId}/meals/{date}.jpg
schools/{schoolId}/gallery/{itemId}.jpg
schools/{schoolId}/achievements/{itemId}.jpg
```

Images are restricted to 5 MB in Storage Rules. Client image compression and cropping should be connected in the upload UI before production release.

## Admin Claims

Set custom claims from a trusted backend or Firebase Admin SDK. Do not let the mobile app approve admins.
