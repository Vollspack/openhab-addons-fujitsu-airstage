# openHAB 5.2.5 compatibility and build verification

This version of the binding targets openHAB 5.2.5. It was built against the
official `openhab-addons` 5.2.5 tag at commit
`d8696510db45f9d9248510b4bc6df278bd1b072e`, using Java 21 and Maven 3.9.9.

The compatibility changes update the Maven parent version, apply the standard
EPL headers, and add the openHAB core feature repository required for Karaf
feature resolution. Device protocol behavior and existing Thing/channel IDs are
unchanged.

## Reproduce the build

Clone the matching upstream tag and add this binding module to its reactor:

```sh
git clone --depth 1 --branch 5.2.5 https://github.com/openhab/openhab-addons.git /tmp/openhab-addons-5.2.5
cp -a bundles/org.openhab.binding.fujitsuairstage /tmp/openhab-addons-5.2.5/bundles/
```

Add the following entry to `bundles/pom.xml` in the upstream checkout:

```xml
<module>org.openhab.binding.fujitsuairstage</module>
```

From the root of that checkout, run:

```sh
mvn -B -pl bundles/org.openhab.binding.fujitsuairstage spotless:apply
mvn -B -pl bundles/org.openhab.binding.fujitsuairstage -am verify
```

The build resolves formatting, static analysis, XML validation, and Karaf feature
requirements. The resulting artifact is
`bundles/org.openhab.binding.fujitsuairstage/target/org.openhab.binding.fujitsuairstage-5.2.5.jar`.

## Runtime validation

The 5.2.5 JAR was checked in an isolated runtime with a synthetic HTTP device:

- Status polling and Celsius decoding for indoor and target temperatures.
- Missing outdoor temperature remains `UNDEF`.
- Power-on command encodes `iu_onoff=1`.
- A 22.5 °C target encodes `iu_set_tmp=225`.
- `GetParam` stays within the 20-parameter device limit.
- HTTP 503 marks the Thing `OFFLINE`; successful polling restores `ONLINE`.

The full Maven verify and runtime checks passed. No dedicated JUnit suite exists
for this binding. No physical-device command test was part of this compatibility
verification.

Release artifact SHA-256:
`ca29c4019b3312b56da48e043339732bdc53e4e10f16c4c13d771b7bde3a1ada`.
