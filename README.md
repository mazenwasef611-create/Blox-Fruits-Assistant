# Blox Fruits Assistant

An Android companion app for organizing progress in Blox Fruits. It is informational only: it does not modify Roblox, automate gameplay, read game memory, or interact with Roblox servers.

## Version 1.3
- Refreshed dark neon dashboard with player profile cards.
- Editable level, sea, and fruit profile saved locally on the device.
- Second Sea training suggestions based on the saved level, with in-game verification reminders.
- Daily session checklist saved locally.
- Settings menu with profile, overlay, and app information shortcuts.
- Movable BF+ floating companion panel with profile and a quick training suggestion.
- Start/stop controls for the floating panel.

## Recommendations
Second Sea suggestions are approximate level-based pointers only. Quest availability, requirements, and the best training route can change as the game updates. Always verify current requirements in the in-game quest interface. First Sea and Third Sea recommendations are not fully mapped in this version.

## Build
GitHub Actions builds a debug APK on pushes to main and manually from Actions. Download the artifact named `Blox-Fruits-Assistant-debug`.

## Install
Download and install the APK artifact, open the app, edit your player profile, then tap the floating assistant control and grant Display over other apps if Android requests it. Android may restrict background services, so the floating control is not guaranteed to remain alive indefinitely on every device.
