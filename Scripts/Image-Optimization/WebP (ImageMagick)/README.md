# Aggressive Smart WebP Optimization for Android `res` Folder

This Bash script aggressively optimizes `PNG` and `WebP` images in your Android `res` folder to reduce APK size while preserving visual quality.

---

## Features

- Automatically installs required tools (`cwebp`, `ImageMagick`) if missing.
- Detects alpha channels and image opacity for optimal compression.
- Applies lossy, near-lossless, or lossless WebP encoding depending on image type.
- Optimizes existing WebP images as well.
- Multi-threaded processing using all CPU cores (up to 32 threads).
- Replaces images only if the optimized version is smaller.

---

## Requirements

- Linux or macOS
- Bash shell
- One of the following package managers if installation is required:
  - `apt-get` (Debian/Ubuntu)
  - `dnf` (Fedora)
  - `yum` (RHEL/CentOS)
  - `pacman` (Arch)
- `cwebp` (WebP encoder)
- `ImageMagick` (for alpha and opacity detection)

---

## Usage

1. Place the script anywhere on your system.
2. Modify the target directory if needed (default is `~/Desktop/res`):

```bash
TARGET_DIRECTORY="$HOME/Desktop/res"
