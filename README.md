Disclaimer: This project is independent and not affiliated with, authorized, or endorsed by Fujitsu. All product and company names are trademarks™ or registered® trademarks of their respective holders. Use of them does not imply any affiliation with or endorsement by them.

Use at your own risk. This project, including source code, binary JAR files, documentation, and installation instructions, is provided "as is" without warranty of any kind. You are solely responsible for verifying that it is suitable and safe for your installation.

# Inoffical Fujitsu Airstage AddOn for OpenHAB

openHAB 5.2.5-compatible binding and API notes for Fujitsu Airstage WLAN modules.

Build and runtime validation for 5.2.5: [upgrade notes](docs/openhab-5.2.5.md).
The earlier 5.1.4-compatible version is available as release `1.0.1`.

## Quick Start

If you only want to install the prebuilt JAR and add your air conditioner through Main UI autodiscovery, start here:

- [Quick JAR installation and autodiscovery guide](docs/quick-jar-installation.md)

## Device Configuration

Configure each Thing with:

- WLAN module host: hostname or IPv4 address.
- Device ID: WLAN module MAC address without colons, uppercase, for example `AABBCCDDEEFF`.

The local API does not require cloud credentials. The `device_id` is the MAC address without colons and must be uppercase.

## Contents

- [docs/api-notes.md](docs/api-notes.md): verified local REST API behavior.
- [docs/quick-jar-installation.md](docs/quick-jar-installation.md): short guide for installing the prebuilt JAR and adding a Thing through autodiscovery.
- [docs/openhab-installation.md](docs/openhab-installation.md): build, installation, and configuration guide for openHAB 5.1.4.
- [bundles/org.openhab.binding.fujitsuairstage](bundles/org.openhab.binding.fujitsuairstage): openHAB binding source.

## Current Binding Scope

The first binding version targets local LAN control:

- Read power, mode, fan speed, setpoint, indoor temperature, vertical airflow, feature flags, and error code.
- Write power, mode, fan speed, setpoint, vertical airflow, economy, powerful, minimum heat, low noise, and fan control.
- Poll the device with one combined `GetParam` request.
- Treat empty or unsupported outdoor temperature as `UNDEF`.
- Discover devices from Main UI by scanning local IPv4 networks and verifying candidates with the local API.

Cloud login, account discovery, and cloud device management are intentionally out of scope.
