# Fix News Fetching Failure (Mediastack HTTP/HTTPS Issue)

The application shows an error screen when fetching news. Based on the Mediastack API documentation, the free tier only supports **HTTP** requests, not HTTPS. Additionally, Android by default blocks cleartext (HTTP) traffic, which needs to be explicitly enabled.

## Proposed Changes

### [Network Configuration]

#### [MODIFY] [NewsInfoModule.kt](file:///C:/Users/nnamd/AndroidStudioProjects/newsandhistory-master/app/src/main/java/com/example/newsandhistory/di/NewsInfoModule.kt)
- Change the base URL for the news service from `https://api.mediastack.com/` to `http://api.mediastack.com/`.

#### [MODIFY] [AndroidManifest.xml](file:///C:/Users/nnamd/AndroidStudioProjects/newsandhistory-master/app/src/main/AndroidManifest.xml)
- Add `android:usesCleartextTraffic="true"` to the `<application>` tag to allow HTTP requests to Mediastack.

## Verification Plan

### Manual Verification
- Deploy the app and verify if the news list loads successfully.
- Check the error screen again; if it still fails, it should now display a more specific error message (thanks to the previous change in `ErrorMessage.kt`).
