# Blox Fruits Assistant

A standalone Android companion app for planning progress in Blox Fruits. It does not modify Roblox, automate gameplay, read game memory, or interact with Roblox servers.

## Current features
- Dark companion dashboard with player profile cards.
- Editable player level and sea, saved locally on the device.
- Smart Grinding suggestions for the Second Sea level ranges included in the app.
- Floating movable BF+ panel showing the saved profile and current recommendation.
- Overlay permission flow and start/stop controls.

## Recommendations
The app currently includes Second Sea suggestions for Raiders (700–724), Mercenary (725–774), Swan Pirates (775–874), and Factory Staff (875+). Game progression and quest availability can change; verify the current quest requirements in-game.

## Build
GitHub Actions builds a debug APK on pushes to main and manually from Actions. Download the artifact named `Blox-Fruits-Assistant-debug`.

## Install
Download and install the APK artifact, open the app, edit your player profile, then tap تشغيل اللوحة العائمة and grant Display over other apps if Android requests it. Android may restrict background services, so the floating control is not guaranteed to remain alive indefinitely on every device.
