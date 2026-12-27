# openHAB 5.3.0 compatibility

The binding was updated for openHAB 5.3.0 and Jetty 12. Its local device
protocol, Thing and channel IDs, polling behavior, and commands remain unchanged.

## Build validation

The binding was built against the official `openhab-addons` 5.3.0 source tag
(source commit `16cd90833662fcaf8c55d1198b54b520c64801e5`) with Java 21 and Maven
3.9.9. The reactor `spotless:check verify` completed successfully. XML
validation and Karaf feature verification passed. This module has no JUnit
tests; static analysis reported two null-annotation warnings.

The tested release JAR is attached to release 1.0.3. SHA-256:

```text
9de33028cbd1ec00ac6087850b35005b4da8c8a5ecc5089d73e2274a0b591cb4
```

See the [installation guide](openhab-installation.md) to build the binding
yourself or install the release JAR.
