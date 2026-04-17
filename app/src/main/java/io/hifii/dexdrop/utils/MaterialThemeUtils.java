package io.hifii.dexdrop.utils;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;

import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;

import com.google.android.material.color.MaterialColors;

/**
 * Utility class for accessing Material 3 colors via attributes and creating drawables.
 */
public final class MaterialThemeUtils {

    private MaterialThemeUtils() {
        // Private constructor to prevent instantiation
    }

    /**
     * Returns a color integer from a Material attribute.
     * Renamed from 'get' to 'getColor' to fix resolution errors.
     */
    public static int getColor(@NonNull Context context, @AttrRes int attr) {
        return MaterialColors.getColor(context, attr, 0);
    }

    /**
     * Returns a ColorDrawable from a Material attribute.
     */
    public static ColorDrawable drawable(@NonNull Context context, @AttrRes int attr) {
        return new ColorDrawable(getColor(context, attr));
    }

    /**
     * All commonly used Material 3 attributes, including system accents.
     */
    public static final class Attr {

        // -------------------------------
        // NEUTRAL COLORS
        // -------------------------------
        @AttrRes
        public static final int COLOR_NEUTRAL_2 = io.hifii.dexdrop.R.attr.systemNeutral2_900;
        @AttrRes
        public static final int COLOR_NEUTRAL_6 = io.hifii.dexdrop.R.attr.colorNeutral6;
        @AttrRes
        public static final int COLOR_NEUTRAL_10 = io.hifii.dexdrop.R.attr.colorNeutral10;
        @AttrRes
        public static final int COLOR_NEUTRAL_20 = io.hifii.dexdrop.R.attr.colorNeutral20;
        @AttrRes
        public static final int COLOR_NEUTRAL_30 = io.hifii.dexdrop.R.attr.colorNeutral30;
        @AttrRes
        public static final int COLOR_NEUTRAL_40 = io.hifii.dexdrop.R.attr.colorNeutral40;

        @AttrRes
        public static final int COLOR_DYNAMIC_NEUTRAL_VARIANT_6 =
                io.hifii.dexdrop.R.attr.dynamicNeutralVariant6;

        @AttrRes
        public static final int COLOR_SYSTEM_NEUTRAL_900 = io.hifii.dexdrop.R.attr.systemNeutral1_900;

        // -------------------------------
        // PRIMARY
        // -------------------------------
        @AttrRes
        public static final int COLOR_PRIMARY = io.hifii.dexdrop.R.attr.colorPrimary;

        @AttrRes
        public static final int COLOR_PRIMARY_CONTAINER = io.hifii.dexdrop.R.attr.colorPrimaryContainer;

        @AttrRes
        public static final int COLOR_ON_PRIMARY_CONTAINER =
                io.hifii.dexdrop.R.attr.colorOnPrimaryContainer;

        @AttrRes
        public static final int COLOR_PRIMARY_FIXED = io.hifii.dexdrop.R.attr.colorPrimaryFixed;

        @AttrRes
        public static final int COLOR_PRIMARY_FIXED_DIM = io.hifii.dexdrop.R.attr.colorPrimaryFixedDim;

        // -------------------------------
        // SECONDARY
        // -------------------------------
        @AttrRes
        public static final int COLOR_SECONDARY = io.hifii.dexdrop.R.attr.colorSecondary;

        @AttrRes
        public static final int COLOR_SECONDARY_CONTAINER =
                io.hifii.dexdrop.R.attr.colorSecondaryContainer;

        @AttrRes
        public static final int COLOR_ON_SECONDARY_CONTAINER =
                io.hifii.dexdrop.R.attr.colorOnSecondaryContainer;

        @AttrRes
        public static final int COLOR_SECONDARY_FIXED = io.hifii.dexdrop.R.attr.colorSecondaryFixed;

        @AttrRes
        public static final int COLOR_SECONDARY_FIXED_DIM = io.hifii.dexdrop.R.attr.colorSecondaryFixedDim;

        // -------------------------------
        // TERTIARY
        // -------------------------------
        @AttrRes
        public static final int COLOR_TERTIARY = io.hifii.dexdrop.R.attr.colorTertiary;

        @AttrRes
        public static final int COLOR_TERTIARY_CONTAINER = io.hifii.dexdrop.R.attr.colorTertiaryContainer;

        @AttrRes
        public static final int COLOR_ON_TERTIARY_CONTAINER =
                io.hifii.dexdrop.R.attr.colorOnTertiaryContainer;

        @AttrRes
        public static final int COLOR_TERTIARY_FIXED = io.hifii.dexdrop.R.attr.colorTertiaryFixed;

        @AttrRes
        public static final int COLOR_TERTIARY_FIXED_DIM = io.hifii.dexdrop.R.attr.colorTertiaryFixedDim;

        // -------------------------------
        // SURFACE
        // -------------------------------
        @AttrRes
        public static final int COLOR_SURFACE = io.hifii.dexdrop.R.attr.colorSurface;

        @AttrRes
        public static final int COLOR_SURFACE_CONTAINER = io.hifii.dexdrop.R.attr.colorSurfaceContainer;

        @AttrRes
        public static final int COLOR_SURFACE_LOW = io.hifii.dexdrop.R.attr.colorSurfaceContainerLow;

        @AttrRes
        public static final int COLOR_SURFACE_HIGH = io.hifii.dexdrop.R.attr.colorSurfaceContainerHigh;

        @AttrRes
        public static final int COLOR_SURFACE_BRIGHT = io.hifii.dexdrop.R.attr.colorSurfaceBright;
        @AttrRes
        public static final int COLOR_SURFACE_DIM = io.hifii.dexdrop.R.attr.colorSurfaceDim;
        @AttrRes
        public static final int COLOR_BACKGROUND = io.hifii.dexdrop.R.attr.colorBackground;
        // -------------------------------
        // BORDER
        // -------------------------------
        @AttrRes
        public static final int COLOR_OUTLINE = io.hifii.dexdrop.R.attr.colorOutline;

        @AttrRes
        public static final int COLOR_OUTLINE_VARIANT = io.hifii.dexdrop.R.attr.colorOutlineVariant;

        // -------------------------------
        // TEXT
        // -------------------------------
        @AttrRes
        public static final int COLOR_ON_PRIMARY = io.hifii.dexdrop.R.attr.colorOnPrimary;
        @AttrRes
        public static final int COLOR_ON_SECONDARY = io.hifii.dexdrop.R.attr.colorOnSecondary;
        @AttrRes
        public static final int COLOR_ON_TERTIARY = io.hifii.dexdrop.R.attr.colorOnTertiary;
        @AttrRes
        public static final int COLOR_ON_SURFACE = io.hifii.dexdrop.R.attr.colorOnSurface;

        @AttrRes
        public static final int COLOR_ON_SURFACE_VARIANT = io.hifii.dexdrop.R.attr.colorOnSurfaceVariant;

        @AttrRes
        public static final int COLOR_INVERSE_ON_SURFACE = io.hifii.dexdrop.R.attr.colorInverseOnSurface;

        // -------------------------------
        // SYSTEM ACCENTS 1 / 2 / 3 (0-900)
        // -------------------------------
        // Accent1
        @AttrRes
        public static final int ACCENT1_0 = io.hifii.dexdrop.R.attr.system_accent1_0;
        @AttrRes
        public static final int ACCENT1_10 = io.hifii.dexdrop.R.attr.system_accent1_10;
        @AttrRes
        public static final int ACCENT1_50 = io.hifii.dexdrop.R.attr.system_accent1_50;
        @AttrRes
        public static final int ACCENT1_100 = io.hifii.dexdrop.R.attr.system_accent1_100;
        @AttrRes
        public static final int ACCENT1_200 = io.hifii.dexdrop.R.attr.system_accent1_200;
        @AttrRes
        public static final int ACCENT1_300 = io.hifii.dexdrop.R.attr.system_accent1_300;
        @AttrRes
        public static final int ACCENT1_400 = io.hifii.dexdrop.R.attr.system_accent1_400;
        @AttrRes
        public static final int ACCENT1_500 = io.hifii.dexdrop.R.attr.system_accent1_500;
        @AttrRes
        public static final int ACCENT1_600 = io.hifii.dexdrop.R.attr.system_accent1_600;
        @AttrRes
        public static final int ACCENT1_700 = io.hifii.dexdrop.R.attr.system_accent1_700;
        @AttrRes
        public static final int ACCENT1_800 = io.hifii.dexdrop.R.attr.system_accent1_800;
        @AttrRes
        public static final int ACCENT1_900 = io.hifii.dexdrop.R.attr.system_accent1_900;
        // Accent2
        @AttrRes
        public static final int ACCENT2_0 = io.hifii.dexdrop.R.attr.system_accent2_0;
        @AttrRes
        public static final int ACCENT2_10 = io.hifii.dexdrop.R.attr.system_accent2_10;
        @AttrRes
        public static final int ACCENT2_50 = io.hifii.dexdrop.R.attr.system_accent2_50;
        @AttrRes
        public static final int ACCENT2_100 = io.hifii.dexdrop.R.attr.system_accent2_100;
        @AttrRes
        public static final int ACCENT2_200 = io.hifii.dexdrop.R.attr.system_accent2_200;
        @AttrRes
        public static final int ACCENT2_300 = io.hifii.dexdrop.R.attr.system_accent2_300;
        @AttrRes
        public static final int ACCENT2_400 = io.hifii.dexdrop.R.attr.system_accent2_400;
        @AttrRes
        public static final int ACCENT2_500 = io.hifii.dexdrop.R.attr.system_accent2_500;
        @AttrRes
        public static final int ACCENT2_600 = io.hifii.dexdrop.R.attr.system_accent2_600;
        @AttrRes
        public static final int ACCENT2_700 = io.hifii.dexdrop.R.attr.system_accent2_700;
        @AttrRes
        public static final int ACCENT2_800 = io.hifii.dexdrop.R.attr.system_accent2_800;
        @AttrRes
        public static final int ACCENT2_900 = io.hifii.dexdrop.R.attr.system_accent2_900;
        // Accent3
        @AttrRes
        public static final int ACCENT3_0 = io.hifii.dexdrop.R.attr.system_accent3_0;
        @AttrRes
        public static final int ACCENT3_10 = io.hifii.dexdrop.R.attr.system_accent3_10;
        @AttrRes
        public static final int ACCENT3_50 = io.hifii.dexdrop.R.attr.system_accent3_50;
        @AttrRes
        public static final int ACCENT3_100 = io.hifii.dexdrop.R.attr.system_accent3_100;
        @AttrRes
        public static final int ACCENT3_200 = io.hifii.dexdrop.R.attr.system_accent3_200;
        @AttrRes
        public static final int ACCENT3_300 = io.hifii.dexdrop.R.attr.system_accent3_300;
        @AttrRes
        public static final int ACCENT3_400 = io.hifii.dexdrop.R.attr.system_accent3_400;
        @AttrRes
        public static final int ACCENT3_500 = io.hifii.dexdrop.R.attr.system_accent3_500;
        @AttrRes
        public static final int ACCENT3_600 = io.hifii.dexdrop.R.attr.system_accent3_600;
        @AttrRes
        public static final int ACCENT3_700 = io.hifii.dexdrop.R.attr.system_accent3_700;
        @AttrRes
        public static final int ACCENT3_800 = io.hifii.dexdrop.R.attr.system_accent3_800;
        @AttrRes
        public static final int ACCENT3_900 = io.hifii.dexdrop.R.attr.system_accent3_900;

        private Attr() {
        }
    }
}
