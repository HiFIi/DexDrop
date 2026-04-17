#!/bin/bash

# Takes all colors from colors.xml and ensures all hex values are capitalized
# Handles both the standard values and values-v31 (Android 12+) directories

# Ensure a file is provided
if [ -z "$1" ]; then
  echo "Usage: $0 ~/Documents/GitHub/WarThunderWiki2/app/src/main/res/values/colors.xml"
  exit 1
fi

FILE="$1"

# Function to capitalize hex in a file
capitalize_hex() {
  local target="$1"
  if [ -f "$target" ]; then
    sed -E 's/(#[a-f0-9]+)/\U\1/g' "$target" > temp_colors.xml && mv temp_colors.xml "$target"
    echo "✅ Capitalized colors in: $target"
  else
    echo "⚠️  File not found: $target"
  fi
}

# 1. Process the original file provided
capitalize_hex "$FILE"

# 2. Check for the v31 equivalent
# We use 'sed' to swap 'values' for 'values-v31' in the path string
V31_FILE=$(echo "$FILE" | sed 's/\/values\//\/values-v31\//')

if [ "$V31_FILE" != "$FILE" ] && [ -f "$V31_FILE" ]; then
  echo "🔍 Found v31 directory, processing..."
  capitalize_hex "$V31_FILE"
else
  echo "ℹ️  No values-v31/colors.xml found at: $V31_FILE"
fi
