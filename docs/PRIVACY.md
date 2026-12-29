# Sardonix privacy policy

Effective December 29, 2026. This policy covers the Sardonix Android app, including the Google Play edition (`com.pierce403.sardonix`). Sardonix is a fork of Amber. The Sardonix project can be contacted through [GitHub issues](https://github.com/pierce403/sardonix/issues) for privacy questions and deletion requests. Do not include private keys or other sensitive details in a public issue.

## Data on your device

Sardonix creates or imports Nostr private keys and stores account, application, permission, relay, settings, activity and diagnostic data on your device. Account keys are protected with Android Keystore based encryption. The app disables Android cloud backup. You can remove accounts, clear local logs and activity, or uninstall the app to remove its local data. Exported files and copies you make must be deleted separately.

## Network activity you choose

The online edition connects to Nostr relays configured in the app or used by your clients. Relays see your network connection and the events sent through them. Signing requests and replies sent over NIP-46 are encrypted, but relay operators may retain their event metadata and ciphertext. Public Nostr events and your public key may be visible to others and may remain available after you remove local data. Sardonix can fetch profile information and connected app icons from external sources; app icon downloads can be turned off in settings. Built-in Tor is optional and changes which network address a relay sees.

Optional encrypted application backups are published to relays, and optional WebDAV backups go to the server you configure. If you export an account or backup, the chosen destination receives that file. Sardonix does not send your private key to the Sardonix project or to a relay as part of normal signing. A client that you authorize can receive signed events, public keys and encryption or decryption results according to its approved permissions.

## Reports and feedback

Sardonix stores crash details locally. Crash and missing-translation reports are sent only after you review and choose to send them. The current report recipient is the original Amber maintainer, an independent third party, through Nostr direct messages or an external Nostr client. A report may contain technical diagnostics and text you add. Sending from your account exposes its public key to the recipient; the anonymous option uses a temporary key. The Play edition does not show the upstream feedback form. Do not include private keys in reports.

## Retention and sharing

The Sardonix project does not operate an account or analytics server for the app and does not receive your local data automatically. Data sent to relays, your WebDAV provider, connected apps, or the original Amber maintainer is governed by those independent parties and may persist outside the app. Sardonix cannot erase public events or data retained by third parties. To request deletion of data held by the Sardonix project, use the contact link above; the project currently has no app account records to delete.

No advertising SDK is included in the app. Review the current build and these disclosures again before submitting a changed version to Google Play.
