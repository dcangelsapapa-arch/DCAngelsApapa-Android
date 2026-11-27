# DCAngelsApapa Android wrapper

This starter project launches the existing Google Apps Script deployment in an Android Chrome Custom Tab.

## Important behavior
- It does not copy, modify, or replace your Apps Script backend.
- Google authentication takes place in the supported browser context, not inside an embedded WebView.
- Your Apps Script deployment must continue enforcing registered-email authorization on the server.
- Users may need to sign into the appropriate Google account in Chrome first.
- This first version is a lightweight launcher; it is not a fully offline native app and does not embed the website UI.

## Build an APK using GitHub Actions from an Android phone
1. Download and extract this ZIP.
2. In Chrome, open https://github.com and sign in or create an account.
3. Create a new repository named `DCAngelsApapa-Android`. Keep it private if preferred.
4. Upload the extracted project files and folders to the repository root, preserving the folder structure. Include the hidden `.github` folder.
5. Commit the files to the `main` branch.
6. Open the repository's **Actions** tab and select **Build DCAngelsApapa APK**.
7. Tap **Run workflow** if it has not started automatically.
8. When the workflow completes successfully, open the run and download the `DCAngelsApapa-debug-APK` artifact.
9. Extract the downloaded artifact ZIP and install `app-debug.apk` on your Android phone. Android may ask you to allow installation from that browser/file manager.

## Limitations and next steps
- This first build opens the site in a Chrome Custom Tab. The browser owns the web session and navigation.
- It requires a compatible browser and internet connection.
- It does not bypass Google sign-in or the Apps Script registered-email check.
- Before wider distribution, test with an authorized account and an unregistered account.
- For Google Play distribution, create a properly signed release build and complete Play Console requirements.
