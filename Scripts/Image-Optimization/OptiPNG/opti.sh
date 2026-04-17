#!/bin/bash

# Script: OptiPNG Optimization Script

# Function: Check and Install a Command
check_and_install() {
  local command_name="$1"

  if ! command -v "$command_name" >/dev/null 2>&1; then
    echo "$command_name is not installed. Let's install it!"
    echo " "
    echo "Enter your password below to automatically install $command_name"
    echo " "

    if command -v apt-get >/dev/null 2>&1; then
      sudo apt-get update && sudo apt-get install -y "$command_name"
    elif command -v dnf >/dev/null 2>&1; then
      sudo dnf install -y "$command_name"
    elif command -v yum >/dev/null 2>&1; then
      sudo yum install -y "$command_name"
    elif command -v pacman >/dev/null 2>&1; then
      sudo pacman -Sy --noconfirm "$command_name"
    else
      echo >&2 "Could not find a suitable package manager. Please install $command_name manually. Aborting."
      exit 1
    fi

    if ! command -v "$command_name" >/dev/null 2>&1; then
      echo >&2 "Failed to install $command_name. Aborting."
      exit 1
    fi

    clear  # Clear screen after successful installation
  fi
}

# ----------------- Main Script -----------------

clear

# Check for required utilities
check_and_install optipng
check_and_install find
check_and_install du
check_and_install grep
check_and_install awk
check_and_install xargs

# Countdown Before Optimization
echo "Starting OptiPNG... "
echo " "
for i in 3 2 1; do
  echo -n "$i "
  sleep 0.9
done
echo ""
clear
echo "Running OptiPNG! "
sleep 1.2
clear

# Target directory (use $HOME for portability)
TARGET_DIRECTORY="$HOME/Documents/GitHub/WarThunderWiki/app/src/main/res"

# Check if the directory exists
if [[ ! -d "$TARGET_DIRECTORY" ]]; then
  echo >&2 "Error: Target directory $TARGET_DIRECTORY does not exist. Aborting."
  exit 1
fi

# Navigate to the target directory
echo "Navigating to $TARGET_DIRECTORY..."
cd "$TARGET_DIRECTORY" || {
  echo >&2 "Could not navigate to $TARGET_DIRECTORY. Aborting."
  exit 1
}

echo "Running OptiPNG..."

# Get the number of CPU cores for parallel processing
CPU_CORES=$(nproc --all)  # Fetch the total number of CPU cores
THREADS=$((CPU_CORES > 8 ? 8 : CPU_CORES))  # Limit to 8 threads max

# Run OptiPNG Optimization
for d in ./*/ ; do
  # Get total size of .png files before optimization
  total_size_before=$(find "$d" -type f -name "*.png" -print0 | xargs -0 du -ch | grep total$ | awk '{print $1}')

  # Output total size before optimization
  echo "Total size before optimization in $d: $total_size_before"

  # Run optipng optimization (parallelized)
  find "$d" -type f -name "*.png" -print0 | xargs -0 -P"$THREADS" optipng -nc -nb -o7

  # Get total size of .png files after optimization
  total_size_after=$(find "$d" -type f -name "*.png" -print0 | xargs -0 du -ch | grep total$ | awk '{print $1}')

  # Output total size after optimization
  echo "Total size after optimization in $d: $total_size_after"
done

