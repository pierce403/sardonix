# Sardonix: Nostr event signer for Android

Sardonix is a Nostr event signer for Android, forked from [Amber](https://github.com/greenart7c3/Amber). It allows users to keep their nsec segregated in a single, dedicated app. The goal of Sardonix is to have your smartphone act as a NIP-46 signing device without any need for servers or additional hardware. "Private keys should be exposed to as few systems as possible as each system adds to the attack surface," as the rationale of said NIP states. In addition to native apps, Sardonix aims to support all current nostr web applications without requiring any extensions or web servers.

<div align="center">

[![CI](https://img.shields.io/github/actions/workflow/status/pierce403/sardonix/build.yml?labelColor=27303D)](https://github.com/pierce403/sardonix/actions/workflows/build.yml)
[![Coverage](https://img.shields.io/endpoint?url=https%3A%2F%2Fraw.githubusercontent.com%2Fpierce403%2Fsardonix%2Fcoverage-badges%2Ftotal.json&labelColor=27303D)](#test-coverage)
[![License: MIT](https://img.shields.io/github/license/pierce403/sardonix?labelColor=27303D&color=0877d2)](/LICENSE)

</div>

# Desktop

The inherited Amber desktop app runs on Windows, macOS and Linux as a NIP-46 signer built with Compose for Desktop. It supports the same accounts, permissions and bunker connections as the Android app (minus NIP-55, which is Android-only IPC). See [desktop/README.md](desktop/README.md#install) for install, build and usage instructions.

# CLI

The inherited Amber CLI (`amber`) is a command-line NIP-46 client for Linux, macOS and Windows that lets scripts, apps and agents request signatures and encryption from Amber (desktop or phone) without holding any private keys itself. See [cli/README.md](cli/README.md#install) for install and usage instructions.

# Current Features

- [x] Offline
- [x] Use nip-46 or make an addendum in nip-46
- [x] Improve the UI (currently it's showing a text with the raw JSON of the event)
- [x] Check if we can use Amber to sign the events of web applications
- [x] Change the sign button to just copy the signature of the event
- [x] Use content provider to sign events in background when you checked the remember my choice option on android
- [x] Support for multiple accounts

## Privacy

Read the [Sardonix privacy policy](docs/PRIVACY.md) and [Google Play preparation notes](docs/PLAY_PUBLICATION.md). The Android app has a new application ID and does not replace upstream Amber.

## Builds and distribution

Sardonix has not published a signed release yet. The Android upload candidate is built with `./gradlew :app:bundlePlayRelease`; see the [Play preparation guide](docs/PLAY_PUBLICATION.md). The inherited [desktop](desktop/README.md) and [CLI](cli/README.md) modules can be built from source, but their installers and command names still use Amber branding.

# Contributing

Please read [CONTRIBUTING.md](CONTRIBUTING.md) before opening a pull request. If an AI coding assistant wrote a large part of your change, also read [CONTRIBUTING-WITH-AI.md](CONTRIBUTING-WITH-AI.md).

Issues for Sardonix can be filed in [this repository](https://github.com/pierce403/sardonix/issues).

[GitHub issues](https://github.com/pierce403/sardonix/issues) and [pull requests](https://github.com/pierce403/sardonix/pulls) here are also welcome. Translations can be provided by editing the `strings.xml` files under `commonsui/src/commonMain/composeResources/values-<locale>/` (shared by the Android and desktop apps) and opening a pull request.

You can also send patches through Nostr using [GitStr](https://github.com/fiatjaf/gitstr) to [this nostr address](https://patch34.pages.dev/naddr1qvzqqqrhnypzqateqake4lc2fn77lflzq30jfpk8uhvtccalc66989er8cdmljceqqz5zmtzv4eqsrpqjs)

By contributing to this repository, you agree to license your work under the MIT license. Any work contributed where you are not the original author must contain its license header with the original author(s) and source.

## Test coverage

Line coverage measured with [Kover](https://github.com/Kotlin/kotlinx-kover) on every push to `master` (generated code excluded):

| Module                    | Line coverage |
| ------------------------- | ------------- |
| `:app` (Android)          | [![app coverage](https://img.shields.io/endpoint?url=https%3A%2F%2Fraw.githubusercontent.com%2Fpierce403%2Fsardonix%2Fcoverage-badges%2Fapp.json)](https://github.com/pierce403/sardonix/actions/workflows/build.yml?query=branch%3Amaster) |
| `:desktop`                | [![desktop coverage](https://img.shields.io/endpoint?url=https%3A%2F%2Fraw.githubusercontent.com%2Fpierce403%2Fsardonix%2Fcoverage-badges%2Fdesktop.json)](https://github.com/pierce403/sardonix/actions/workflows/build.yml?query=branch%3Amaster) |
| `:cli`                    | [![cli coverage](https://img.shields.io/endpoint?url=https%3A%2F%2Fraw.githubusercontent.com%2Fpierce403%2Fsardonix%2Fcoverage-badges%2Fcli.json)](https://github.com/pierce403/sardonix/actions/workflows/build.yml?query=branch%3Amaster) |
| `:common`                 | [![common coverage](https://img.shields.io/endpoint?url=https%3A%2F%2Fraw.githubusercontent.com%2Fpierce403%2Fsardonix%2Fcoverage-badges%2Fcommon.json)](https://github.com/pierce403/sardonix/actions/workflows/build.yml?query=branch%3Amaster) |
| `:commonsui`              | [![commonsui coverage](https://img.shields.io/endpoint?url=https%3A%2F%2Fraw.githubusercontent.com%2Fpierce403%2Fsardonix%2Fcoverage-badges%2Fcommonsui.json)](https://github.com/pierce403/sardonix/actions/workflows/build.yml?query=branch%3Amaster) |
| **Total (merged report)** | [![coverage](https://img.shields.io/endpoint?url=https%3A%2F%2Fraw.githubusercontent.com%2Fpierce403%2Fsardonix%2Fcoverage-badges%2Ftotal.json)](https://github.com/pierce403/sardonix/actions/workflows/build.yml?query=branch%3Amaster) |

Every [CI run](https://github.com/pierce403/sardonix/actions/workflows/build.yml) checks the per-module minimums with `koverVerify` and attaches the full HTML report as the **Coverage report** artifact. To generate it locally, run `./gradlew koverXmlReport koverHtmlReport` and open `build/reports/kover/html/index.html`.


# Security and Verification

The original Amber release-verification guide and GPG key belong to the upstream project and do not verify Sardonix builds. Sardonix release signing and verification instructions must be published with its first signed release. The [upstream guide](VERIFY_RELEASES.md) remains in this fork for historical reference.

# Verifying Reproducibility of Amber

To confirm that the Amber build is reproducible, follow these steps:

1. Run the following command to build the image with no cache and specified version:

``` bash
docker build -t amber-repro --progress=plain --no-cache --build-arg VERSION=v4.0.2 --build-arg APK_TYPE=free-arm64-v8a .
```

2. After the image is built, run the container:

``` bash
docker run --rm amber-repro
```

3. You should see the following message indicating success:

``` bash
APKs match!
```

# Verifying Reproducibility of Amber Desktop

Every desktop download can be rebuilt from its tag and compared with the published file using [`desktopdiff.py`](desktopdiff.py). It compares what is inside: every path, file, symlink and executable bit must match, along with the installer's own scripts and tables (`.deb` maintainer scripts, `.rpm` scriptlets and dependencies, MSI custom actions, registry keys and shortcuts). Timestamps, owners and the installers' build dates are not compared, since they depend on when and where the files were packed. Packages are unpacked, never installed or run.

The app ships the Java runtime of the JDK it was built with, so a rebuild must use the same [Temurin](https://adoptium.net/temurin/releases/) release. Print it from the download you are checking (`--jdk` takes any of the files below):

``` bash
python3 desktopdiff.py --jdk Amber-X.Y.Z-linux-x86_64.tar.xz
```

`21.0.12.1+1-LTS` means Temurin `jdk-21.0.12.1+1`. Use the `.tar.gz` / `.zip` archive of that release, not its installer, which is packaged differently.

## Linux (.tar.xz, AppImage, .deb, .rpm)

1. Build the image with no cache, the release tag and that JDK as a Docker tag (drop `-LTS`, `+` becomes `_`). If it is wrong, the build stops and names the right one:

``` bash
docker build -f Dockerfile.desktop -t amber-desktop-repro --progress=plain --no-cache --build-arg VERSION=vX.Y.Z --build-arg JDK=21.0.12.1_1 .
```

2. Run the container:

``` bash
docker run --rm amber-desktop-repro
```

3. You should see `Builds match!` four times: for the tarball, the AppImage, the `.deb` and the `.rpm`. A `Note:` about the `.deb`'s `Depends` or the `.rpm`'s `Requires` doesn't fail the check: jpackage lists the distro packages that provide the app's libraries on the build machine, which change with the distro's updates.

## Windows (.msi, .exe)

jpackage only builds for the OS it runs on, so rebuild on Windows x64:

1. Unzip the Temurin `.zip` and point `JAVA_HOME` at it.
2. Build the release:

``` powershell
git clone https://github.com/pierce403/sardonix.git
cd sardonix
git checkout vX.Y.Z
New-Item keystore.properties
.\gradlew.bat :desktop:packageMsi :desktop:packageExe
```

3. Compare in WSL or on any Linux machine with `msitools` installed (`apt install msitools`). `desktopdiff.py` reads the MSI with msitools rather than `msiexec`, which would run the package's own actions:

``` bash
python3 desktopdiff.py Amber-X.Y.Z-windows-x64.msi desktop/build/compose/binaries/main/msi/Amber-X.Y.Z.msi
python3 desktopdiff.py Amber-X.Y.Z-windows-x64.exe desktop/build/compose/binaries/main/exe/Amber-X.Y.Z.exe
```

## macOS (.dmg)

Rebuild on a Mac of the same architecture as the download (`arm64` for Apple silicon, `x64` for Intel):

1. Unpack the Temurin `.tar.gz` and `export JAVA_HOME=<unpacked folder>/Contents/Home`.
2. Build and compare:

``` bash
git clone https://github.com/pierce403/sardonix.git
cd sardonix
git checkout vX.Y.Z
touch keystore.properties
./gradlew :desktop:packageDmg
python3 desktopdiff.py ~/Downloads/Amber-X.Y.Z-macos-arm64.dmg desktop/build/compose/binaries/main/dmg/Amber-X.Y.Z.dmg
```

# Certificate fingerprint for AppVerifier

``` bash
com.pierce403.sardonix
E8:AB:8C:69:33:3B:68:63:6D:D4:6C:E2:42:40:8C:79:55:3A:7F:D9:05:5D:05:4D:61:DA:AB:AB:AD:A5:3B:BF
```

## fdroid

``` bash
com.pierce403.sardonix
56:DC:63:19:96:A5:5C:22:84:79:04:48:C7:DC:9F:1D:D0:5D:F5:96:B2:CE:48:82:31:36:33:F5:60:2E:5F:E4
```

# Usage

Check [NIP 55](https://github.com/nostr-protocol/nips/blob/master/55.md) and [NIP 46](https://github.com/nostr-protocol/nips/blob/master/46.md) for more information.

# Contributors

<a href="https://github.com/greenart7c3/amber/graphs/contributors">
  <img src="https://contrib.rocks/image?repo=greenart7c3/amber" alt="Contributors" />
</a>
