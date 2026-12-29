# Privacy and data flows

This is an unofficial local-LAN openHAB binding. It does not intentionally add
advertising or analytics telemetry, cloud login, account discovery or hosted
storage.

- openHAB sends local configuration and control requests to the configured
  Fujitsu Airstage WLAN module.
- Discovery scans the local IPv4 networks configured for the openHAB instance
  and probes candidates with the local API.
- Device identifiers, host addresses, state values and command results remain
  in the configured openHAB instance and its logs according to the operator's
  retention settings.
- The binding does not guarantee deletion of data already written by openHAB,
  backups or logs. Review those retention settings before using real device
  information.

For privacy questions, use the repository's issue tracker without including
personal or device data; security-sensitive reports belong in `SECURITY.md`.
