#!/bin/bash

# Configuration
REPO_OWNER="hifii"
REPO_NAME="DexDrop"
JSON_FILE="updates.json"

# List available apps based on Product Flavors in build.gradle
echo "Available Apps to Drop:"
echo "1) DexDrop (Main Hub)"
echo "2) Aurora"
echo "3) Breezy"
read -p "Select app (1-3): " APP_CHOICE

case $APP_CHOICE in
    1) APP_NAME="DexDrop"; FLAVOR="dexdrop" ;;
    2) APP_NAME="Aurora";  FLAVOR="aurora" ;;
    3) APP_NAME="Breezy";  FLAVOR="breezy" ;;
    *) echo "Invalid choice"; exit 1 ;;
esac

echo "--------------------------------------"
echo "Starting Drop for: $APP_NAME"
echo "--------------------------------------"

# 1. Build the specific flavor
echo "Building $FLAVOR Release APK..."
./gradlew "assemble${FLAVOR^}Release"

# Find the APK (Gradle puts them in flavor folders)
APK_PATH=$(find app/build/outputs/apk/$FLAVOR/release -name "*.apk" | head -n 1)

if [ -z "$APK_PATH" ]; then
    echo "Error: APK not found at app/build/outputs/apk/$FLAVOR/release"
    exit 1
fi

# 2. Extract Version Info from build.gradle (manual or automated)
# For simplicity in this script, we'll ask for the version name if it's not the main app
# Or we can grep it from the flavor definition if we're clever
VERSION_CODE=$(date +%s) # Using timestamp as a unique versionCode for simplicity
read -p "Enter Version Name (e.g. 1.2.3): " VERSION_NAME
read -p "Enter Changelog: " CHANGELOG

# 3. Create GitHub Release and Upload
TAG="v${FLAVOR}-${VERSION_NAME}"
echo "Uploading to GitHub Release $TAG..."

if command -v gh &> /dev/null; then
    gh release create "$TAG" "$APK_PATH" --title "$APP_NAME v$VERSION_NAME" --notes "$CHANGELOG"
    APK_URL="https://github.com/$REPO_OWNER/$REPO_NAME/releases/download/$TAG/$(basename $APK_PATH)"
else
    echo "GitHub CLI (gh) not found. Upload manually and provide the URL."
    read -p "Enter APK URL: " APK_URL
fi

# 4. Update updates.json (Atomic update for specific app)
# Using python to handle the JSON array manipulation cleanly
python3 -c "
import json, sys
data = json.load(open('$JSON_FILE'))
found = False
for app in data:
    if app['name'].lower() == '$APP_NAME'.lower():
        app['versionCode'] = $VERSION_CODE
        app['versionName'] = '$VERSION_NAME'
        app['apkUrl'] = '$APK_URL'
        app['changelog'] = '$CHANGELOG'
        found = True
if not found:
    data.append({'name': '$APP_NAME', 'versionCode': $VERSION_CODE, 'versionName': '$VERSION_NAME', 'apkUrl': '$APK_URL', 'changelog': '$CHANGELOG'})
with open('$JSON_FILE', 'w') as f:
    json.dump(data, f, indent=2)
"

# 5. Push Manifest Update
git add "$JSON_FILE"
git commit -m "Drop: $APP_NAME v$VERSION_NAME"
git push origin main

echo "--------------------------------------"
echo "Successfully Dropped $APP_NAME!"
echo "Your friend will receive a notification shortly."
echo "--------------------------------------"
