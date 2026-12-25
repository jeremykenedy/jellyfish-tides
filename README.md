<p align="center">
  <a href="https://github.com/jeremykenedy/jellyfish-tides#gh-light-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-light.4ab3c8a65317.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-light.84873c2b5def.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-light.382bd56cd01a.svg"><img src="art/banner-light.1d99f6680e20.svg#gh-light-mode-only" alt="Jellyfish Tides" width="800"></picture></a>
  <a href="https://github.com/jeremykenedy/jellyfish-tides#gh-dark-mode-only"><picture><source media="(max-width: 600px) and (prefers-reduced-motion: reduce)" srcset="art/banner-mobile-still-dark.d23da8d784da.svg"><source media="(prefers-reduced-motion: reduce)" srcset="art/banner-still-dark.063e431b9710.svg"><source media="(max-width: 600px)" srcset="art/banner-mobile-dark.324248ebbfc8.svg"><img src="art/banner-dark.3d76cae30559.svg#gh-dark-mode-only" alt="Jellyfish Tides" width="800"></picture></a>
</p>

<p align="center">Jellyfish in motion.</p>

<p align="center"><strong><a href="https://github.com/jeremykenedy/fire-tv-toolkit#desktop-app">Install with Fire TV Toolkit</a></strong><br>Download Toolkit for macOS, Windows or Linux, connect your TV and open <a href="https://github.com/jeremykenedy/fire-tv-toolkit/blob/main/docs/DESKTOP.md#install-all-screensavers">Screensavers</a>.</p>

<p align="center">
  <a href="https://github.com/jeremykenedy/jellyfish-tides/actions/workflows/ci.yml"><img src="https://github.com/jeremykenedy/jellyfish-tides/actions/workflows/ci.yml/badge.svg" alt="Build and coverage"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-Apache_2.0-blue.svg" alt="Apache 2.0"></a>
</p>
<p align="center">
  <a href="https://github.com/jeremykenedy"><img src="https://img.shields.io/github/followers/jeremykenedy?label=Follow" alt="Follow on GitHub"></a>
  <a href="https://github.com/jeremykenedy/jellyfish-tides/stargazers"><img src="https://img.shields.io/github/stars/jeremykenedy/jellyfish-tides?label=Star" alt="Star on GitHub"></a>
  <a href="https://github.com/sponsors/jeremykenedy"><img src="https://img.shields.io/badge/Sponsor-GitHub-pink.svg" alt="Sponsor on GitHub"></a>
</p>

[Download Jellyfish Tides 1.0.0](https://github.com/jeremykenedy/jellyfish-tides/releases/tag/v1.0.0) and choose **Preview animation** to try it on your TV. If you enjoy it, please star this repository on GitHub.

[![Jellyfish in motion on Fire TV](art/screenshots/preview-firetv.png)](docs/CONFIGURATION.md)

## Table of contents

- [Features](#features)
- [Requirements](#requirements)
- [Installation](#installation)
- [Fire TV Toolkit](#fire-tv-toolkit)
- [Documentation](#documentation)
- [License](#license)

## Features

| Feature | What you can do | Guide |
| --- | --- | --- |
| Scenes | Choose the pair, bloom or amber close-up. | [Gallery](docs/CONFIGURATION.md) |
| Playback | Slow down or speed up the pulsing bells. | [Controls](docs/CONFIGURATION.md) |
| Framing | See the full scene or bring the jellyfish closer. | [Framing](docs/CONFIGURATION.md) |
| Water | Set color, edge shade and brightness for your room. | [Lighting](docs/CONFIGURATION.md) |

## Requirements

Android 6.0 (API 23) or newer with OpenGL ES 2.0. The installer needs Python 3 and ADB with an authorized TV connection. See the [device checks](docs/VERIFICATION.md) for measured results.

## Installation

Download [the APK and checksum](https://github.com/jeremykenedy/jellyfish-tides/releases/tag/v1.0.0). From a checkout of this repository, the guided installer can also download and check the latest release.

```sh
python3 install.py --serial YOUR_TV_IP:5555
```

Open **Jellyfish Tides** and choose **Preview animation**. Press Back to return. Use your TV's screensaver picker to make Jellyfish Tides active. Installing it leaves the current screensaver and sleep timer in place.

Repeat the installer command to update without deleting preferences. Select another screensaver before uninstalling with `python3 install.py --serial YOUR_TV_IP:5555 --uninstall`. The installer does not change screensaver selection or TV timers. Uninstalling removes this app's preferences.

## Fire TV Toolkit

[Fire TV Toolkit](https://github.com/jeremykenedy/fire-tv-toolkit) provides guided ADB setup, screensaver installation, launcher choices, TV timers and supported settings protection.

```sh
git clone https://github.com/jeremykenedy/fire-tv-toolkit.git
cd fire-tv-toolkit
node setup.js
```

Use a Toolkit version that lists `jellyfish-tides`. The install command also updates an existing copy. Select a different screensaver before removal.

```sh
firetv-screensavers --install=jellyfish-tides --yes
firetv-set-screensaver --set=jellyfish-tides --yes
firetv-screensavers --uninstall=jellyfish-tides --yes --force
```

Fire TV UI discovers an installed protected DreamService and opens its app-owned settings. If your download catalog omits Jellyfish Tides, use the standalone installer above.

## Documentation

- [Controls and screenshots](docs/CONFIGURATION.md)
- [Device checks](docs/VERIFICATION.md)
- [Build and tests](docs/BUILDING.md)
- [Integration guide](docs/INTEGRATION.md)
- [Release notes](docs/v1.0.0.md)

## License

The code uses the [Apache License 2.0](LICENSE). The footage by FASTILY and its adaptations, including the preview images, use [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/). See [sources and changes](NOTICE).
