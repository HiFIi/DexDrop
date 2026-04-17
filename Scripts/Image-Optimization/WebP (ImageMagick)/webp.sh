#!/usr/bin/env bash
# Script: Aggressive Smart WebP Optimization for Android res folder

check_and_install() {
    local cmd="$1"
    if ! command -v "$cmd" >/dev/null 2>&1; then
        echo "$cmd not found. Installing..."
        if command -v apt-get >/dev/null 2>&1; then
            sudo apt-get update && sudo apt-get install -y webp imagemagick
        elif command -v dnf >/dev/null 2>&1; then
            sudo dnf install -y libwebp-tools ImageMagick
        elif command -v yum >/dev/null 2>&1; then
            sudo yum install -y libwebp-tools ImageMagick
        elif command -v pacman >/dev/null 2>&1; then
            sudo pacman -Sy --noconfirm libwebp imagemagick
        else
            echo >&2 "Cannot install $cmd automatically."
            exit 1
        fi
    fi
}

# ----------------- Main -----------------
clear
echo "Starting Aggressive WebP Optimization..."
for tool in cwebp find du awk xargs identify convert stat; do
    check_and_install "$tool"
done

TARGET_DIRECTORY="$HOME/Desktop/res"
[ ! -d "$TARGET_DIRECTORY" ] && { echo "Target directory not found"; exit 1; }
cd "$TARGET_DIRECTORY" || exit 1

CPU_CORES=$(nproc --all)
THREADS=$(( CPU_CORES * 3 ))
MAX_THREADS=32
THREADS=$(( THREADS > MAX_THREADS ? MAX_THREADS : THREADS ))
echo "Running on $THREADS threads..."

process_image() {
    local input="$1"
    local ext="${input##*.}"
    local base="${input%.*}"
    local temp="${base}.tmp.webp"

    # Detect alpha and coverage
    alpha=$(identify -format "%[channels]" "$input" 2>/dev/null)
    alpha_coverage=$(identify -format "%[alpha]" "$input" 2>/dev/null || echo 1)
    opaque="no"
    [ "$alpha" == *"A"* ] && opaque=$(convert "$input" -format "%[opaque]" info: 2>/dev/null)

    # Aggressive settings
    if [[ "$ext" == "png" || "$ext" == "PNG" ]]; then
        if [[ "$alpha" == *"A"* ]]; then
            # Mostly transparent alpha? Use lossless only if needed
            if (( $(echo "$alpha_coverage > 0.98" | bc -l) )); then
                cwebp -q 80 -m 6 -mt -af -metadata none "$input" -o "$temp" >/dev/null 2>&1
            else
                cwebp -lossless -m 6 -mt -metadata none "$input" -o "$temp" >/dev/null 2>&1
            fi
        elif [[ "$opaque" == "True" ]]; then
            # Flat opaque → more aggressive near-lossless
            cwebp -near_lossless 65 -m 6 -mt -af -metadata none "$input" -o "$temp" >/dev/null 2>&1
        else
            # Opaque photo → slightly lower quality lossy
            cwebp -q 80 -m 6 -mt -af -metadata none "$input" -o "$temp" >/dev/null 2>&1
        fi
    elif [[ "$ext" == "webp" || "$ext" == "WEBP" ]]; then
        # Optimize existing WebP
        if [[ "$alpha" == *"A"* ]]; then
            if (( $(echo "$alpha_coverage > 0.98" | bc -l) )); then
                cwebp -q 80 -m 6 -mt -af -metadata none "$input" -o "$temp" >/dev/null 2>&1
            else
                cwebp -lossless -m 6 -mt -metadata none "$input" -o "$temp" >/dev/null 2>&1
            fi
        elif [[ "$opaque" == "True" ]]; then
            cwebp -near_lossless 65 -m 6 -mt -af -metadata none "$input" -o "$temp" >/dev/null 2>&1
        else
            cwebp -q 80 -m 6 -mt -af -metadata none "$input" -o "$temp" >/dev/null 2>&1
        fi
    else
        return
    fi

    # Replace only if smaller
    [ -f "$temp" ] && {
        old_size=$(stat -c%s "$input")
        new_size=$(stat -c%s "$temp")
        [ "$new_size" -lt "$old_size" ] && mv "$temp" "$base.webp" || rm "$temp"
    }
}

export -f process_image

find . -type f \( -iname "*.png" -o -iname "*.webp" \) -print0 | \
    xargs -0 -P"$THREADS" -I{} bash -c 'process_image "$@"' _ {}

echo "Aggressive WebP optimization complete."
