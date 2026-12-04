# GreeceTube for Android 8.0.0-9.0.0
ReVanced Extended fork for YouTube 20.26.46.  
A fork of Kitadai31's [ReVanced Extended](https://github.com/kitadai31/revanced-patches-android6-7) (RVX) Patches.

## How to patch
See [[How to build]](https://github.com/kitadai31/revanced-patches-android6-7/wiki/How-to-build) page in documentations.

Other information is also available on [[documentations]](https://github.com/kitadai31/revanced-patches-android6-7/wiki) (GitHub Wiki).

## About
The last YouTube app that supports Android 8-9 is **20.26.46**. (or 20.07.39)  
However, the latest GreeceTube Patches doesn't support YouTube 20.26.46.

By using this fork, you can patch YouTube 20.26.46, and you can use GreeceTube on Android 8 or 9.

This fork is based on the latest RVX Patches, and I added minimal changes to support 20.26.46.

## Warning: This project is almost dead!

### Current situation

In Feb 2027, Google started to show the force update screen ("Update your app" / "Switch to YouTube.com") to old clients less than 21.02.xx.  

<img src="https://github.com/user-attachments/assets/ad3d5099-9e6a-4915-aa5b-04f1ee22477e" width="200">

This screen can be removed with RVX's "Disable update screen" patch.

After that, in March 2027, Google shut down old clients completely.  
The home tab only shows "Switch to YouTube.com" screen, and all accesses from old clients are blocked with [400] error.

<img src="https://github.com/user-attachments/assets/d5b8e1c7-0825-4530-a0ba-60cc7966713a" width="200">

This usually means the complete death of YouTube 20.26.46.  
"Spoof app version" is not useful because spoofing to 21.xx will break the app.

### However, a workaround exists!

Thankfully, the old server-side layout for 20.26.46 is still being served from YouTube's servers.  
This is our hope.  
"Fetching 20.26.46 layouts -> spoof app version to 21.02.32 -> freezing layout updates" is working as of May 2027.

With our new patches `Spoof app version`, `Freeze layout updates`, and `Add missing resources`, YouTube 20.26.46 can still be available. (but half-broken)  
[See details](https://github.com/kitadai31/revanced-patches-android6-7/releases/tag/v5.6.2) 

We don't know how long this will work.  
If this no longer works, development will be discontinued and the repository will be archived.

## 📋 List of patches in this repository

### [📦 `com.google.android.youtube`](https://play.google.com/store/apps/details?id=com.google.android.youtube)
<details>

| 💊 Patch | 📜 Description | 🏹 Target Version |
|:--------:|:--------------:|:-----------------:|
| `Add missing resources` | Add missing resources to prevent crashes in 20.26.46. Currently, only a few resources are supported. Also, replace missing drawables with a transparent image to prevent crashes. | 20.26.46 |
| `Alternative thumbnails` | Adds options to replace video thumbnails using the DeArrow API or image captures from the video. | 20.26.46 |
| `Bypass URL redirects` | Adds an option to bypass URL redirects and open the original URL directly. | 20.26.46 |
| `Bypass image region restrictions` | Adds an option to use a different host for static images, so that images blocked in some countries can be received. | 20.26.46 |
| `Change form factor` | Adds an option to change the UI appearance to a phone, tablet, or automotive device. | 20.26.46 |
| `Change live ring click action` | Adds an option to open the channel instead of the live stream when clicking on the live ring. | 20.26.46 |
| `Change start page` | Adds an option to set which page the app opens in instead of the homepage. | 20.26.46 |
| `Custom Shorts action buttons` | Changes, at compile time, the icon of the action buttons of the Shorts player. | 20.26.46 |
| `Custom branding icon for YouTube` | Changes the YouTube app icon to the icon specified in patch options. | 20.26.46 |
| `Custom branding name for YouTube` | Changes the YouTube app name to the name specified in patch options. | 20.26.46 |
| `Custom double tap length` | Adds Double-tap to seek values that are specified in patch options. | 20.26.46 |
| `Custom header for YouTube` | Applies a custom header in the top left corner within the app. | 20.26.46 |
| `Description components` | Adds options to hide and disable description components. | 20.26.46 |
| `Disable QUIC protocol` | Adds an option to disable CronetEngine's QUIC protocol. | 20.26.46 |
| `Disable forced auto audio tracks` | Adds an option to disable audio tracks from being automatically enabled. | 20.26.46 |
| `Disable forced auto captions` | Adds an option to disable captions from being automatically enabled. | 20.26.46 |
| `Disable haptic feedback` | Adds options to disable haptic feedback when swiping in the video player. | 20.26.46 |
| `Disable resuming Shorts on startup` | Adds an option to disable the Shorts player from resuming on app startup when Shorts were last being watched. | 20.26.46 |
| `Disable update screen` | Disable the force update screen ("Switch to YouTube.com" or "Update your app") | 20.26.46 |
| `Enable OPUS codec` | Adds an option to enable the OPUS audio codec if the player response includes it. | 20.26.46 |
| `Enable debug logging` | Adds an option to enable debug logging. | 20.26.46 |
| `Force hide player buttons background` | Removes, at compile time, the dark background surrounding the video player controls. | 20.26.46 |
| `Freeze layout updates` | Freeze the current server-side layout. Mandatory for 20.26.46. | 20.26.46 |
| `Fullscreen components` | Adds options to hide or change components related to fullscreen. | 20.26.46 |
| `GmsCore support` | Allows patched Google apps to run without root and under a different package name by using GmsCore instead of Google Play Services. | 20.26.46 |
| `Hide Shorts dimming` | Removes, at compile time, the dimming effect at the top and bottom of Shorts videos. | 20.26.46 |
| `Hide accessibility controls dialog` | Removes, at compile time, accessibility controls dialog 'Turn on accessibility controls for the video player?'. | 20.26.46 |
| `Hide action buttons` | Adds options to hide action buttons under videos. | 20.26.46 |
| `Hide ads` | Adds options to hide ads. | 20.26.46 |
| `Hide comments components` | Adds options to hide components related to comments. | 20.26.46 |
| `Hide feed components` | Adds options to hide components related to feeds. | 20.26.46 |
| `Hide feed flyout menu` | Adds the ability to hide feed flyout menu components using a custom filter. | 20.26.46 |
| `Hide layout components` | Adds options to hide general layout components. | 20.26.46 |
| `Hide player buttons` | Adds options to hide buttons in the video player. | 20.26.46 |
| `Hide player flyout menu` | Adds options to hide player flyout menu components. | 20.26.46 |
| `Hide shortcuts` | Remove, at compile time, the app shortcuts that appears when the app icon is long pressed. | 20.26.46 |
| `Hook YouTube Music actions` | Adds support for opening music in RVX Music using the in-app YouTube Music button. | 20.26.46 |
| `Hook download actions` | Adds support to download videos with an external downloader app using the in-app download button. | 20.26.46 |
| `MaterialYou` | Applies the MaterialYou theme for Android 12+ devices. | 20.26.46 |
| `Miniplayer` | Adds options to change the in-app minimized player, and if patching target 19.16+ adds options to use modern miniplayers. | 20.26.46 |
| `Navigation bar components` | Adds options to hide or change components related to the navigation bar. | 20.26.46 |
| `Open links externally` | Adds an option to always open links in your browser instead of the in-app browser. | 20.26.46 |
| `Overlay buttons` | Adds options to display useful overlay buttons in the video player. | 20.26.46 |
| `Player components` | Adds options to hide or change components related to the video player. | 20.26.46 |
| `Remove background playback restrictions` | Removes restrictions on background playback, including for music and kids videos. | 20.26.46 |
| `Remove viewer discretion dialog` | Adds an option to remove the dialog that appears when opening a video that has been age-restricted by accepting it automatically. This does not bypass the age restriction. | 20.26.46 |
| `Return YouTube Dislike` | Adds an option to show the dislike count of videos using the Return YouTube Dislike API. | 20.26.46 |
| `Return YouTube Username` | Adds an option to replace YouTube handles with usernames in comments using YouTube Data API v3. | 20.26.46 |
| `Sanitize sharing links` | Adds an option to sanitize sharing links by removing tracking query parameters. | 20.26.46 |
| `Seekbar components` | Adds options to hide or change components related to the seekbar. | 20.26.46 |
| `Settings for YouTube` | Applies mandatory patches to implement ReVanced Extended settings into the application. | 20.26.46 |
| `Shorts components` | Adds options to hide or change components related to YouTube Shorts. | 20.26.46 |
| `Shorts seek` | Adds an option to replace toolbar buttons in Shorts player with skip/rewind buttons. | 20.26.46 |
| `Snack bar components` | Adds options to hide or change components related to the snack bar. | 20.26.46 |
| `SponsorBlock` | Adds options to enable and configure SponsorBlock, which can skip undesired video segments, such as sponsored content. | 20.26.46 |
| `Spoof app version` | Adds options to spoof the YouTube client version. This can be used to restore old UI elements and features, or make an older client work agian. | 20.26.46 |
| `Spoof streaming data` | Adds options to spoof the streaming data to allow playback. | 20.26.46 |
| `Swipe controls` | Adds options for controlling volume and brightness with swiping, and whether to enter fullscreen when swiping down below the player. | 20.26.46 |
| `Theme` | Changes the app's themes to the values specified in patch options. | 20.26.46 |
| `Toolbar components` | Adds options to hide or change components located on the toolbar, such as the search bar, header, and toolbar buttons. | 20.26.46 |
| `Translations for YouTube` | Add translations or remove string resources. | 20.26.46 |
| `Video playback` | Adds options to customize settings related to video playback, such as default video quality and playback speed. | 20.26.46 |
| `Visual preferences icons for YouTube` | Adds icons to specific preferences in the settings. | 20.26.46 |
| `Watch history` | Adds an option to change the domain of the watch history or check its status. | 20.26.46 |
</details>
