# OptiPNG Image Optimization Script for Android Projects

## Description

This Bash script is designed to recursively optimize PNG images within your Android project's resource directories, specifically targeting `app/src/main/res`. It leverages `optipng`, a powerful PNG optimizer, to significantly reduce the file size of your PNG assets without compromising image quality. By optimizing your PNGs, you can decrease your app's size, leading to faster download times, reduced storage usage on user devices, and potentially improved app performance.

The script automatically checks for and installs `optipng` and other necessary utilities if they are not already present on your system, making the setup process seamless. It then navigates to your project's resource directory, iterates through each subdirectory, and optimizes all `.png` files it finds.  Before and after optimization sizes are reported for each directory, allowing you to easily track the space savings achieved. The script also utilizes parallel processing to speed up the optimization process on multi-core systems.

## Features

*   **Recursive Optimization:** Optimizes PNG images in all subdirectories under the specified target directory (`app/src/main/res`).
*   **Automatic Dependency Installation:** Checks for and automatically installs `optipng`, `find`, `du`, `grep`, `awk`, and `xargs` using `sudo` if they are missing. Supports `apt-get`, `dnf`, `yum`, and `pacman` package managers.
*   **Size Reporting:** Displays the total size of PNG files before and after optimization for each directory, providing clear feedback on the script's effectiveness.
*   **Parallel Processing:** Utilizes `xargs` to run `optipng` in parallel, significantly reducing optimization time on multi-core processors. Limits parallel processes to a maximum of 8 to balance performance and system load.
*   **Non-destructive Optimization:** `optipng` optimizes images in place without altering image quality visually.
*   **Clear Output:** Provides informative messages during the script execution, including installation status, directory navigation, optimization progress, and size reduction results.

## Usage

1.  **Clone or Download the Script:** Place the `opti.sh` script in a convenient location, ideally within your Android project's root directory or a `Scripts/Image-Optimization/OptiPNG/` subdirectory.

2.  **Navigate to the Script Directory:** Open your terminal and navigate to the directory where you saved `opti.sh`.

    ```bash
    cd /path/to/your/android/project/Scripts/Image-Optimization/OptiPNG/
    ```

3.  **Make the Script Executable:** Ensure the script has execute permissions. If not, run:

    ```bash
    chmod +x opti.sh
    ```

4.  **Run the Script:** Execute the script from your terminal. You might be prompted for your `sudo` password if `optipng` or other utilities need to be installed.

    ```bash
    ./opti.sh
    ```

    The script will automatically:
    *   Check for and install required tools if necessary.
    *   Navigate to your `app/src/main/res` directory (assuming it's in the standard Android project structure relative to where you run the script, or if you adjust `TARGET_DIRECTORY`).
    *   Optimize all `.png` images within the subdirectories.
    *   Display size statistics before and after optimization.

## Requirements

*   **Bash:**  The script is a Bash shell script and requires a Bash interpreter to run. This is standard on most Linux distributions and macOS.
*   **`optipng`:**  The core image optimization tool. The script will attempt to install it if not found.
*   **Standard Unix Utilities:**  The script relies on common command-line utilities:
    *   `find`: For locating PNG files recursively.
    *   `du`: For calculating file sizes.
    *   `grep`: For filtering text output.
    *   `awk`: For text processing and data extraction.
    *   `xargs`: For building and executing command lines from input, enabling parallel processing.
    *   `nproc`: To determine the number of CPU cores for optimized parallel processing.
    *   `sudo`: Required for automatic installation of missing utilities.

    These utilities are typically pre-installed on Linux and macOS systems.

## Customization

*   **Target Directory:**  The `TARGET_DIRECTORY` variable in the script is set to `"$HOME/Documents/GitHub/WarThunderWiki/app/src/main/res"`. **You must modify this variable** to point to the correct `res` directory in your Android project if your project structure differs or if you are not running the script from your project root.
*   **Optimization Level:**  The `optipng` command uses the `-o7` option, representing the highest optimization level (slowest but best compression). You can change this to a lower level (e.g., `-o3` or `-o5`) for faster optimization at the cost of slightly less compression. Edit the `optipng -nc -nb -o7` command within the script.
*   **Parallel Processing Threads:** The script automatically determines CPU cores and defaults to a maximum of 8 parallel `optipng` processes (`-P8` in `xargs`). You can adjust this number in the `xargs` command if you want to use more or fewer threads.  Using too many threads might not always improve performance and could increase system load.

## Troubleshooting

*   **"command not found" errors:** If you encounter errors indicating that commands like `optipng`, `find`, `du`, etc., are not found, ensure they are installed on your system and that they are in your system's `PATH`. The script attempts to install `optipng` automatically, but installation might fail due to permission issues or unsupported package managers.
*   **`sudo` password prompts:** The script uses `sudo` to install missing utilities. You will be prompted to enter your password if installations are necessary.
*   **Script not working:** Double-check that you have correctly set the `TARGET_DIRECTORY` variable and that you are running the script from a directory where it can correctly locate your Android project's `res` directory.
*   **No size reduction:** In some cases, PNG images might already be optimally compressed, and `optipng` might not achieve significant further reduction. This is normal.
*   **Errors during `optipng` execution:**  Examine the output for any error messages from `optipng`. Some PNG files might be corrupted or have issues that `optipng` cannot handle.

## Important Notes

*   **Backup:** Although `optipng` optimizes images in place without visually altering them, it's always recommended to **back up your project** before running any automated optimization scripts. This ensures you can revert to the original images if something unexpected occurs.
*   **Optimization Time:** The script's execution time depends on the number and size of PNG images in your project and the chosen `optipng` optimization level. Optimizing a large number of images, especially at higher optimization levels, can take a considerable amount of time.
*   **First Run Installation:** The first time you run the script on a new system, it might take longer if `optipng` and other utilities need to be installed. Subsequent runs will be faster if the dependencies are already installed.
*   **Quality vs. Size:** `optipng` is lossless, meaning it reduces file size without affecting image quality. However, very aggressively optimized PNGs might sometimes exhibit minor compatibility issues with older software or viewers, though this is rare.

---

This script provides a convenient way to automate PNG optimization in your Android projects, helping you reduce app size and improve efficiency. Remember to always back up your project and adjust the script's settings to match your specific needs.
