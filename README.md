# Offline queue and sync for the shared terminal

Works with no signal at the shared terminal and syncs decision results to your server whenever a connection appears.

- [Setup](#setup)
- [Questions](#questions)
- [Files](#files)

## Setup

- [ ] `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- [ ] Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- [ ] Sync Gradle in Android Studio (JDK 17).
- [ ] Plug in an arm64 phone and run the `app` configuration.
- [ ] Identify a photo with airplane mode on, then turn it off and watch the queue drain.

## Questions

### Can this run on rugged handhelds?

Anything arm64 with a usable front camera and Android 7 or newer. Budget devices with slow cameras need a longer frame gap.

### What if the same row is posted twice?

It can happen. Every row has a stable id, so de-duplicate on the server.

### Does it need internet?

Not for the face check. Recognition and liveness run on the phone through the FaceOnLive SDK. Only the sync step talks to a server.

### Is this production ready?

Still being filled in. The roadmap below is what I intend to do next.

## Files

- `App.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Outbox.kt`
- `Policy.kt`
- `SyncWorker.kt`
- `Ui.kt`

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.
