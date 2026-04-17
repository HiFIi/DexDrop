package io.hifii.dexdrop.ui.animation.fluidgradient;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.Random;

import io.hifii.dexdrop.utils.FluidGradientThemes;


/**
 * @noinspection ALL, StatementWithEmptyBody , StatementWithEmptyBody
 */
public class CustomizableFluidGradient extends View {
    // enable selecting a random color pair in Fragments that use the FluidGradient
    public static final int[][][] gradientPairs = {
            // --- Black / Dark / Midnight / Night ---
            {FluidGradientThemes.acidicGlowA, FluidGradientThemes.acidicGlowB},
            {FluidGradientThemes.ashenFlameA, FluidGradientThemes.ashenFlameB},
            {FluidGradientThemes.blackCrystalA, FluidGradientThemes.blackCrystalB},
            {FluidGradientThemes.blacklightGlareA, FluidGradientThemes.blacklightGlareB},
            {FluidGradientThemes.blackoutAuraA, FluidGradientThemes.blackoutAuraB},
            {FluidGradientThemes.blackoutDreamA, FluidGradientThemes.blackoutDreamB},
            {FluidGradientThemes.blackoutGlowA, FluidGradientThemes.blackoutGlowB},
            {FluidGradientThemes.blackoutSurgeA, FluidGradientThemes.blackoutSurgeB},
            {FluidGradientThemes.darkCherryA, FluidGradientThemes.darkCherryB},
            {FluidGradientThemes.darkMirageA, FluidGradientThemes.darkMirageB},
            {FluidGradientThemes.midnightAuroraA, FluidGradientThemes.midnightAuroraB},
            {FluidGradientThemes.midnightPulseA, FluidGradientThemes.midnightPulseB},
            {FluidGradientThemes.midnightSurgeA, FluidGradientThemes.midnightSurgeB},
            {FluidGradientThemes.midnightVoltageA, FluidGradientThemes.midnightVoltageB},
            {FluidGradientThemes.nightfallGlowA, FluidGradientThemes.nightfallGlowB},
            {FluidGradientThemes.nightfallHorizonA, FluidGradientThemes.nightfallHorizonB},
            {FluidGradientThemes.nightwavePulseA, FluidGradientThemes.nightwavePulseB},
            {FluidGradientThemes.obsidianDawnA, FluidGradientThemes.obsidianDawnB},
            {FluidGradientThemes.obsidianGlowA, FluidGradientThemes.obsidianGlowB},
            {FluidGradientThemes.radiantDarkA, FluidGradientThemes.radiantDarkB},
            {FluidGradientThemes.shadowBlazeA, FluidGradientThemes.shadowBlazeB},
            {FluidGradientThemes.shadowEmberA, FluidGradientThemes.shadowEmberB},
            {FluidGradientThemes.shadowNeonA, FluidGradientThemes.shadowNeonB},
            {FluidGradientThemes.shadowPulseA, FluidGradientThemes.shadowPulseB},
            {FluidGradientThemes.sapphireBlazeA, FluidGradientThemes.sapphireBlazeB},
            {FluidGradientThemes.searingNightA, FluidGradientThemes.searingNightB},
            {FluidGradientThemes.stormHorizonA, FluidGradientThemes.stormHorizonB},
            {FluidGradientThemes.starlightSplashA, FluidGradientThemes.starlightSplashB},

            // --- Cosmic / Electric / Neon ---
            {FluidGradientThemes.cosmicBlazeA, FluidGradientThemes.cosmicBlazeB},
            {FluidGradientThemes.cosmicEmberA, FluidGradientThemes.cosmicEmberB},
            {FluidGradientThemes.cosmicGlimmerA, FluidGradientThemes.cosmicGlimmerB},
            {FluidGradientThemes.cosmicShockwaveA, FluidGradientThemes.cosmicShockwaveB},
            {FluidGradientThemes.cyberSunsetA, FluidGradientThemes.cyberSunsetB},
            {FluidGradientThemes.cyberwaveA, FluidGradientThemes.cyberwaveB},
            {FluidGradientThemes.cyberneticPulseA, FluidGradientThemes.cyberneticPulseB},
            {FluidGradientThemes.electricAbyssA, FluidGradientThemes.electricAbyssB},
            {FluidGradientThemes.electricAuroraA, FluidGradientThemes.electricAuroraB},
            {FluidGradientThemes.electricEmberA, FluidGradientThemes.electricEmberB},
            {FluidGradientThemes.electricFireflyA, FluidGradientThemes.electricFireflyB},
            {FluidGradientThemes.electricOrangeA, FluidGradientThemes.electricOrangeB},
            {FluidGradientThemes.electricPassionA, FluidGradientThemes.electricPassionB},
            {FluidGradientThemes.electricPrismA, FluidGradientThemes.electricPrismB},
            {FluidGradientThemes.electricRebirthA, FluidGradientThemes.electricRebirthB},
            {FluidGradientThemes.electricRushA, FluidGradientThemes.electricRushB},
            {FluidGradientThemes.electricTealA, FluidGradientThemes.electricTealB},
            {FluidGradientThemes.electricTwilightA, FluidGradientThemes.electricTwilightB},
            {FluidGradientThemes.electricVortexA, FluidGradientThemes.electricVortexB},
            {FluidGradientThemes.glowingAbyssA, FluidGradientThemes.glowingAbyssB},
            {FluidGradientThemes.glowingVoidA, FluidGradientThemes.glowingVoidB},
            {FluidGradientThemes.infernoMistA, FluidGradientThemes.infernoMistB},
            {FluidGradientThemes.midnightPulseA, FluidGradientThemes.midnightPulseB},
            {FluidGradientThemes.neonAquaA, FluidGradientThemes.neonAquaB},
            {FluidGradientThemes.neonBlueA, FluidGradientThemes.neonBlueB},
            {FluidGradientThemes.neonCoralA, FluidGradientThemes.neonCoralB},
            {FluidGradientThemes.neonEclipseA, FluidGradientThemes.neonEclipseB},
            {FluidGradientThemes.neonGreenA, FluidGradientThemes.neonGreenB},
            {FluidGradientThemes.neonInfernoA, FluidGradientThemes.neonInfernoB},
            {FluidGradientThemes.neonLavenderA, FluidGradientThemes.neonLavenderB},
            {FluidGradientThemes.neonNightfallA, FluidGradientThemes.neonNightfallB},
            {FluidGradientThemes.neonObsidianA, FluidGradientThemes.neonObsidianB},
            {FluidGradientThemes.neonPhantomA, FluidGradientThemes.neonPhantomB},
            {FluidGradientThemes.neonPinkA, FluidGradientThemes.neonPinkB},
            {FluidGradientThemes.neonPulseA, FluidGradientThemes.neonPulseB},
            {FluidGradientThemes.neonRedA, FluidGradientThemes.neonRedB},
            {FluidGradientThemes.neonRiftA, FluidGradientThemes.neonRiftB},
            {FluidGradientThemes.neonRushA, FluidGradientThemes.neonRushB},
            {FluidGradientThemes.neonVoidA, FluidGradientThemes.neonVoidB},
            {FluidGradientThemes.plasmaNightA, FluidGradientThemes.plasmaNightB},
            {FluidGradientThemes.purpleFizzA, FluidGradientThemes.purpleFizzB},
            {FluidGradientThemes.shadowPulseA, FluidGradientThemes.shadowPulseB},
            {FluidGradientThemes.tropicalMirageA, FluidGradientThemes.tropicalMirageB},
            {FluidGradientThemes.vividPhantomA, FluidGradientThemes.vividPhantomB},

            // --- Fiery / Ember / Flame ---
            {FluidGradientThemes.emberTwilightA, FluidGradientThemes.emberTwilightB},
            {FluidGradientThemes.cherryBlissA, FluidGradientThemes.cherryBlissB},
            {FluidGradientThemes.crimsonNightA, FluidGradientThemes.crimsonNightB},
            {FluidGradientThemes.crimsonSkyA, FluidGradientThemes.crimsonSkyB},
            {FluidGradientThemes.crimsonSurgeA, FluidGradientThemes.crimsonSurgeB},
            {FluidGradientThemes.electricEmberA, FluidGradientThemes.electricEmberB},
            {FluidGradientThemes.fieryGlimmerA, FluidGradientThemes.fieryGlimmerB},
            {FluidGradientThemes.hotPinkA, FluidGradientThemes.hotPinkB},
            {FluidGradientThemes.royalEmberA, FluidGradientThemes.royalEmberB},
            {FluidGradientThemes.twilightBlazeA, FluidGradientThemes.twilightBlazeB},
            {FluidGradientThemes.twilightEmberA, FluidGradientThemes.twilightEmberB},

            // --- Cool / Ocean / Aqua / Blue ---
            {FluidGradientThemes.aquaBlissA, FluidGradientThemes.aquaBlissB},
            {FluidGradientThemes.blueRaptureA, FluidGradientThemes.blueRaptureB},
            {FluidGradientThemes.cobaltVeilA, FluidGradientThemes.cobaltVeilB},
            {FluidGradientThemes.frozenFlameA, FluidGradientThemes.frozenFlameB},
            {FluidGradientThemes.limeGreenA, FluidGradientThemes.limeGreenB},
            {FluidGradientThemes.lunarGlareA, FluidGradientThemes.lunarGlareB},
            {FluidGradientThemes.lunarShockA, FluidGradientThemes.lunarShockB},
            {FluidGradientThemes.magentaA, FluidGradientThemes.magentaB},
            {FluidGradientThemes.midnightAuroraA, FluidGradientThemes.midnightAuroraB},
            {FluidGradientThemes.neonAbyssA, FluidGradientThemes.neonAbyssB},
            {FluidGradientThemes.oceanShadowsA, FluidGradientThemes.oceanShadowsB},
            {FluidGradientThemes.oceanTwilightA, FluidGradientThemes.oceanTwilightB},
            {FluidGradientThemes.purpleA, FluidGradientThemes.purpleB},
            {FluidGradientThemes.tangerineDreamA, FluidGradientThemes.tangerineDreamB},
            {FluidGradientThemes.turquoiseA, FluidGradientThemes.turquoiseB},

            // --- Other Colors / Misc ---
            {FluidGradientThemes.brightYellowA, FluidGradientThemes.brightYellowB},
            {FluidGradientThemes.limeGreenA, FluidGradientThemes.limeGreenB},
            {FluidGradientThemes.purpleFizzA, FluidGradientThemes.purpleFizzB},
            {FluidGradientThemes.purpleA, FluidGradientThemes.purpleB},
            {FluidGradientThemes.magentaA, FluidGradientThemes.magentaB},
            {FluidGradientThemes.hotPinkA, FluidGradientThemes.hotPinkB},
            {FluidGradientThemes.tangerineDreamA, FluidGradientThemes.tangerineDreamB},
            {FluidGradientThemes.vividPhantomA, FluidGradientThemes.vividPhantomB},
    };
    private static final String TAG = "FluidGradientView";
    private static final long ROTATION_DURATION = 2000;
    private static final int STAR_COUNT = 2000;
    private static final Random RANDOM = new Random();
    // Gradient colors
    private static int[] colorsA = {0xFF020202, 0xFF050505, 0xFF000000};
    private static int[] colorsB = {0xFF6200EE, 0xFF070707, 0xFF3700B3};
    // Define positions for color stops (0 to 1)
    private final float[] positionsA = {0.0f, 0.20f, 1.0f};
    private final float[] positionsB = {0.0f, 0.65f, 1.0f};
    private final Choreographer.FrameCallback frameCallback =
            new Choreographer.FrameCallback() {
                @Override
                public void doFrame(long frameTimeNanos) {
                    invalidate();
                    Choreographer.getInstance().postFrameCallback(this);
                }
            };
    private final int[][] colorPalettes = {
            // 1. Cosmic Dust (Deep space purples, pinks, and nebulae highlights)
            {
                    Color.rgb(10, 5, 30), Color.rgb(190, 46, 219), Color.rgb(77, 255, 255)
            }, // Near Black Blue, Vivid Magenta/Orchid, Bright Aqua/Cyan

            // 2. Deep Sea Glow (Dark ocean blues with bioluminescent greens/teals)
            {
                    Color.rgb(1, 23, 47), Color.rgb(0, 255, 170), Color.rgb(64, 224, 208)
            }, // Deep Ocean Blue, Aquamarine Glow, Turquoise

            // 3. Synthwave Sunset (Retro 80s vibe with dark purple, hot pink, and gold/yellow)
            {
                    Color.rgb(26, 17, 60), Color.rgb(255, 0, 160), Color.rgb(255, 215, 0)
            }, // Deep Indigo/Purple, Hot Pink, Gold/Yellow

            // 4. Crystal Energy (Dark base with sharp, vibrant crystalline blues and purples)
            {
                    Color.rgb(18, 18, 28), Color.rgb(127, 0, 255), Color.rgb(0, 242, 255)
            }, // Very Dark Blue/Grey, Vibrant Violet, Electric Blue/Cyan

            // 5. Molten Gold (Dark, almost burnt base with flowing gold and yellow)
            {
                    Color.rgb(28, 5, 5), Color.rgb(255, 179, 0), Color.rgb(255, 238, 88)
            }, // Near Black Red, Amber/Gold, Bright Yellow

            // 6. Emerald Forest (Deep forest greens with a vibrant emerald and teal highlight)
            {
                    Color.rgb(5, 29, 17), Color.rgb(0, 200, 83), Color.rgb(100, 255, 218)
            }, // Deep Forest Green, Vivid Emerald, Teal Accent

            // 7. Plasma Storm (Energetic deep purple with shocking pink and electric cyan)
            {
                    Color.rgb(36, 0, 70), Color.rgb(255, 0, 228), Color.rgb(15, 240, 252)
            }, // Deep Void Purple, Shocking Pink, Electric Cyan

            // 8. Phoenix Fire (Dark embers with intense fiery orange and bright yellow)
            {
                    Color.rgb(42, 8, 0), Color.rgb(255, 72, 0), Color.rgb(255, 235, 59)
            }, // Dark Embers, Fiery Orange, Bright Yellow Flame

            // 9. Arctic Haze (Cool, muted dark blues and greys with a pale highlight)
            {
                    Color.rgb(30, 43, 58), Color.rgb(96, 125, 139), Color.rgb(207, 216, 220)
            }, // Dark Slate Blue, Blue Grey, Pale Grey/White

            // 10. Cyberpunk Night (Very dark blue base with neon teal and pink accents)
            {
                    Color.rgb(11, 19, 43), Color.rgb(62, 235, 245), Color.rgb(247, 37, 133)
            } // Very Dark Blue, Neon Teal, Bright Neon Pink
    };
    /**
     * @noinspection MismatchedReadAndWriteOfArray
     */
    private final long[] particleStartTime = new long[100]; // Array to hold start times for particles
    private final Paint paintParticle = new Paint(); // Paint object for particles
    private final Paint sparklePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mistPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final float[] starX = new float[STAR_COUNT];
    private final float[] starY = new float[STAR_COUNT];
    private final float[] starSize = new float[STAR_COUNT];
    private final float[] starAlpha = new float[STAR_COUNT];
    private final Paint starPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final float[] starDepths = {0.2f, 0.5f, 1.0f};
    // ===== Wave motion =====
    public float waveFrequency = 0.055f;
    public float waveAmplitude = 38f;
    public float amplitudePulseStrength = 20f;
    public float amplitudePulseSpeed = 0.002f;
    // ===== Liquid sweep =====
    public float sweepSpeed = 0.0005f;
    public float liquidWidthBase = 0.30f;   // % of screen width
    public float liquidWidthPulse = 0.10f;  // % variation
    public float liquidPulseSpeed = 0.004f;
    // ===== Sparkles =====
    public float sparkleChance = 0.005f;
    public float sparkleSize = 3f;
    public int sparkleAlpha = 80;
    // ===== Color transition =====
    public long paletteTransitionDuration = 5000; // ms
    // ===== Ink flow =====
    public float flowSpeedA = 0.25f;
    public float flowSpeedB = 0.35f;
    public float rippleMultiplier = 1.2f;
    public float rippleStrength = 0.5f;
    // ===== Darkness =====
    public int liquidAlpha = 120;
    // ===== Black ink whoosh =====
    public float blackFloodInterval = 12000f; // ms between floods
    public float blackFloodDuration = 2500f;  // how long it stays black
    public int blackFloodMaxAlpha = 220;
    // ===== Sparkle motion =====
    public float sparkleDriftSpeed = 0.15f;   // lower = slower
    public float sparkleDensity = 2.5f;       // >1 = more sparkles
    private Bitmap accumulationBitmap;
    private Canvas accumulationCanvas;
    private Paint fadePaint = new Paint();
    private Paint blackLiquidPaint = new Paint();
    // Customizable rotation speeds (degrees per frame)
    private float rotationSpeedA = 0.30f;
    private float rotationSpeedB = 0.08f;
    private float rotationSpeedMask = 0.06f;
    // Animation type
    private AnimationType currentAnimationType = AnimationType.ROTATION;
    // Dimensions of the view
    private int width;
    private int height;
    // Paint objects for drawing
    private Paint paintA = new Paint();
    private Paint paintB;
    private Paint paintMask;
    // Shaders for gradients
    private Shader shaderA;
    private LinearGradient shaderB;
    private LinearGradient shaderMask;
    // Matrices for gradient transformations
    private Matrix matrixA = new Matrix();
    private Matrix matrixB;
    private Matrix matrixMask;
    // Animation parameters
    private float time = 0.0f; // Time variable for wave animation
    private float darkeningFactor = 0.0f; // Controls darkening effect
    // Angles for gradient rotation
    private float angleA = 0;
    private float angleB = 0;
    private float angleMask = 0;
    private long transitionStartTime = System.currentTimeMillis();
    private int currentPaletteIndex = 0;
    private int windowBgColor;
    // Class field to store animation start
    private long animationStartTime = -1;
    private BitmapShader noiseShader;
    private boolean enableTrailingEffect = true;
    private boolean enableSparkles = true;
    private boolean enableChromaticShift = true;
    private boolean enableMistOverlay = true;
    private boolean enableStars = true;
    private String animationType;
    private float sparkleSpeedFactor = 1.0f;
    private long lastSpeedChangeTime = 0;
    private float targetSpeedFactor = 1.0f;
    private int sparkleCount = 200;
    private float pulseBase = 1.2f;
    private float pulseAmplitude = 0.55f;
    private float colorGlow = 1.05f;
    private float colorTintMax = 20f;
    private long lastBlackFloodTime = 0;


    // Constructor for creating the view programmatically
    public CustomizableFluidGradient(Context context) {
        super(context);
        init();
    }

    // Constructor for creating the view from XML
    public CustomizableFluidGradient(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        windowBgColor = resolveAttrColor(context);
        init();
    }

    public static int[][] getRandomGradientPair() {
        // Generate a random index
        int randomIndex = RANDOM.nextInt(gradientPairs.length);

        // Return the selected gradient pair
        return gradientPairs[randomIndex];
    }

    @NonNull
    private static ColorMatrix getColorMatrix(float noiseFactor) {
        ColorMatrix noiseMatrix =
                new ColorMatrix(
                        new float[]{
                                1 + noiseFactor,
                                0,
                                0,
                                0,
                                0,
                                0,
                                1 + noiseFactor,
                                0,
                                0,
                                0,
                                0,
                                0,
                                1 + noiseFactor,
                                0,
                                0,
                                0,
                                0,
                                0,
                                1,
                                0
                        });

        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.postConcat(noiseMatrix);
        return colorMatrix;
    }

    public void setSparkleCount(int count) {
        sparkleCount = count;
    }

    public void setPulseBase(float base) {
        pulseBase = base;
    }

    public void setPulseAmplitude(float amp) {
        pulseAmplitude = amp;
    }

    public void setColorGlow(float glow) {
        colorGlow = glow;
    }

    public void setColorTintMax(float tint) {
        colorTintMax = tint;
    }

    public void setWindowBgColor(int color) {
        windowBgColor = color;
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Choreographer.getInstance().postFrameCallback(frameCallback);
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Choreographer.getInstance().removeFrameCallback(frameCallback);
    }

    // Initialize the view
    private void init() {
        // Log.d(TAG, "Initializing FluidGradientView");

        // Start the animation loop
        Choreographer.getInstance().postFrameCallback(frameCallback);

        // Initialize paint objects
        paintA = new Paint();
        paintB = new Paint();
        paintMask = new Paint();

        // Initialize transformation matrices
        matrixA = new Matrix();
        matrixB = new Matrix();
        matrixMask = new Matrix();

        // Customize paint properties for the gradient mask
        // Set blend modes for newer Android versions (API 29 and above)
        // Set blend modes for the mask paint using PorterDuff modes for API 28 and lower
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            paintMask.setBlendMode(BlendMode.DST_OUT);
            // Log.d(TAG, "BlendMode set for paintMask: DST_OUT");
        } else {
            paintMask.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            // Log.d(TAG, "Xfermode set for paintMask: DST_OUT (using PorterDuff)");
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            paintB.setBlendMode(BlendMode.DST_ATOP);
            // Log.d(TAG, "BlendMode set for paintB: DST_ATOP");
        } else {
            paintB.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
            // Log.d(TAG, "Xfermode set for paintB: DST_ATOP (using PorterDuff)");
        }
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        // Update the width and height of the view
        width = w;
        height = h;

        generateMistNoise(w, h);
        initializeStars(w, h);

        // Log.d(TAG, "View size changed: width = " + width + ", height = " + height);

        // Define the shaders for the gradients using the current view dimensions
        shaderA =
                new LinearGradient(2.0f, 2.0f, width, height, colorsA, positionsA, Shader.TileMode.CLAMP);

        shaderB =
                new LinearGradient(2.0f, 0.0f, width, height, colorsB, positionsB, Shader.TileMode.CLAMP);

        shaderMask =
                new LinearGradient(
                        width / 2.0f,
                        0.0f,
                        width / 2.0f,
                        height,
                        0xFF838383, // Start color (White)
                        0x00FFFFFF, // End color (Transparent)
                        Shader.TileMode.CLAMP); // Tile mode

        // Set the shaders to the corresponding paints
        paintA.setShader(shaderA);
        paintB.setShader(shaderB);
        paintMask.setShader(shaderMask);
    }

    private void generateMistNoise(int width, int height) {
        // Mist noise
        Bitmap noiseBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(noiseBitmap);
        Paint p = new Paint();
        Random rand = new Random(1337); // consistent

        for (int y = 0; y < height; y += 2) {
            for (int x = 0; x < width; x += 2) {
                int base = 180 + rand.nextInt(40);
                int alpha = 20 + rand.nextInt(30);
                p.setColor(Color.argb(alpha, base, base, base));
                canvas.drawRect(x, y, x + 2, y + 2, p);
            }
        }

        noiseShader = new BitmapShader(noiseBitmap, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
        mistPaint.setShader(noiseShader);
        mistPaint.setAlpha(35); // soft mist
    }

    private void initializeStars(int width, int height) {
        Random random = new Random(4242);
        for (int i = 0; i < STAR_COUNT; i++) {
            starX[i] = random.nextFloat() * width;
            starY[i] = random.nextFloat() * height;
            starSize[i] = 0.5f + random.nextFloat() * 1.5f;
            starAlpha[i] = 100 + random.nextFloat() * 155;
        }
    }

    private void updateShaders() {
        shaderA =
                new LinearGradient(
                        0,
                        0,
                        width,
                        height,
                        colorsA,
                        generatePositions(colorsA.length), // Generate positions dynamically
                        Shader.TileMode.CLAMP);
        shaderB = new LinearGradient(0, 0, width, height, colorsB, positionsB, Shader.TileMode.CLAMP);
        shaderMask =
                new LinearGradient(
                        width / 2.0f, 0, width / 2.0f, height, 0xFF404040, 0x00FFFFFF, Shader.TileMode.CLAMP);

        paintA.setShader(shaderA);
        paintB.setShader(shaderB);
        paintMask.setShader(shaderMask);

        invalidate();
    }

    public void startAnimation() {
        //noinspection StatementWithEmptyBody
        if (currentAnimationType == null) {
            // Default or no animation set
        }
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        // Get the width and height of the view
        width = getWidth();
        height = getHeight();
        // Switch case to handle different animation types
        switch (currentAnimationType) {
            case ROTATION:
                applyRotation(canvas);
                break;
            case ZOOM_ROTATION:
                applyZoomRotation(canvas);
                break;
            case SKEW:
                applySkew(canvas);
                break;
            case COLOR_CHANGE:
                applyColorChange(canvas);
                break;
            case COLOR_PULSE:
                applyColorPulseEffect(canvas);
                break;
            case SPLASH_COLOR_PULSE:
                applySplashScreenColorPulseEffect(canvas);
                break;
            case CHANGELOG_COLOR_PULSE:
                applyChangelogColorPulseEffect(canvas);
                break;
            case SPARKLING_GRADIENT:
                applySparklingGradientEffect(canvas);
                break;
            case FAST_DYNAMIC_FLUID:
                applyFastDynamicFluidGradient(canvas);
                break;
            case RIPPLE:
                applyRipple(canvas);
                break;
            case LIQUID_RIPPLE:
                applyLiquidRipple(canvas);
                break;
            case RADAR_FLUID:
                applyRadarFluid(canvas);
                break;
            case SINE_WAVE:
                applySineWave(canvas);
                break;
            case PULSING_WAVE_WITH_PARTICLES:
                applyPulsingWaveWithParticles(canvas);
                break;
            case SHIMMERING_PIXELATED_WAVE:
                applyShimmeringPixelatedWave(canvas);
                break;
      /* case EXPERIMENTAL:
      applyExperimentalRipple(canvas);
      break; */
            case WAVE_DISTORTION:
                applyWaveDistortion(canvas);
                break;
            case ADVANCED_WAVE_DISTORTION:
                applyAdvancedWaveDistortion(canvas);
                break;
            case ADVANCED_WAVE_DISTORTION_WIP:
                applyAdvancedWaveDistortionWIP(canvas);
                break;
            case BUBBLE_GRADIENT:
                applyBubbleGradientEffect(canvas);
                break;
        }
    }

    // Animates three colored layers with independent rotation and increased color saturation.
    // Aims for a deep, neon-like visual effect. Rotation speeds are customizable.
    private void applyRotation(Canvas canvas) {
        Handler handler = new Handler(Looper.getMainLooper());
        // Rotation matrix
        matrixA.setRotate(angleA, width / 2.0f, height / 2.0f);
        matrixB.setRotate(angleB, width / 2.0f, height / 2.0f);
        matrixMask.setRotate(angleMask, width / 2.0f, height / 2.0f);

        // Apply rotation transformation to shaders
        shaderA.setLocalMatrix(matrixA);
        shaderB.setLocalMatrix(matrixB);
        shaderMask.setLocalMatrix(matrixMask);

        // Color Transform: Modify the Paint objects with ColorMatrix
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.7f); // Increase saturation further
        colorMatrix.setScale(0.9f, 0.7f, 0.7f, 1.0f); // Slightly tweak the colors for a deeper effect

        colorMatrix.setScale(
                1.7f, 0.5f, 0.5f, 1.0f); // Amplify red even more for a stronger neon effect
        colorMatrix.setSaturation(1.8f); // Boost the saturation further for more vivid colors

        // Apply color matrix to all paints
        paintA.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        paintB.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        paintMask.setColorFilter(new ColorMatrixColorFilter(colorMatrix));

        // Draw the rectangles with shaders and color filters (with hue shift applied)
        canvas.drawRect(0, 0, width, height, paintA);
        canvas.drawRect(0, 0, width, height, paintMask);
        canvas.drawRect(0, 0, width, height, paintB);

        // Increment angles using customizable speeds
        angleA += rotationSpeedA;
        angleB += rotationSpeedB;
        angleMask += rotationSpeedMask;

        // Reset angles when they complete a full rotation
        if (angleA >= 360) angleA = 0;
        if (angleB >= 360) angleB = 0;
        if (angleMask >= 360) angleMask = 0;
    }

    // Combines dynamic rotation with a pulsating zoom effect, creating a "breathing" visual.
    // Also applies time-based color shifts and a vignette effect for depth.
    private void applyZoomRotation(Canvas canvas) {
        // Dynamically calculate scaling based on time
        float scaleFactor = 2 + 1.85f * (float) StrictMath.sin(System.currentTimeMillis() / 1000.0f);

        // Apply rotation to matrices using customizable speeds
        matrixA.setRotate(angleA, width / 2.0f, height / 2.0f);
        matrixB.setRotate(angleB, width / 2.0f, height / 2.0f);
        matrixMask.setRotate(angleMask, width / 2.0f, height / 1.5f);

        // Apply scaling to create a fluid "zoom" effect
        matrixA.postScale(scaleFactor, scaleFactor, width * 2.0f, height / 2.0f);
        matrixB.postScale(scaleFactor, scaleFactor, width * 2.0f, height / 2.0f);
        matrixMask.postScale(scaleFactor, scaleFactor, width * 4 / 1.5f, height * 2.0f);

        // Update shader matrices
        shaderA.setLocalMatrix(matrixA);
        shaderB.setLocalMatrix(matrixB);
        shaderMask.setLocalMatrix(matrixMask);

        // Color Transform: Modify the Paint objects with ColorMatrix
        ColorMatrix colorMatrix = new ColorMatrix();

        // Apply time-based shift (towards blue and green)
        float timeFactor = (float) (StrictMath.sin(System.currentTimeMillis() / 800.0f) * 0.5f + 0.5f);
        colorMatrix.setScale(1.0f, timeFactor * 2, timeFactor, 1.0f);

        // Apply a Vignette Effect to the ColorMatrix
        float[] vignetteArray = {
                1.3f,
                0,
                0,
                0,
                0, // Red Channel
                0,
                1.4f,
                0,
                0,
                0, // Green Channel
                0,
                0,
                1.5f,
                0,
                0, // Blue Channel
                0,
                0,
                0,
                1.0f,
                0 // Alpha Channel
        };
        ColorMatrix vignetteMatrix = new ColorMatrix(vignetteArray);

        // Combine the existing colorMatrix with vignetteMatrix
        colorMatrix.postConcat(vignetteMatrix);

        // Apply the combined color matrix to all paints
        paintA.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        paintB.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        paintMask.setColorFilter(new ColorMatrixColorFilter(colorMatrix));

        // Draw layers with updated matrices and scaling
        canvas.drawRect(0, 0, width, height, paintA);
        canvas.drawRect(0, 0, width, height, paintMask);
        canvas.drawRect(0, 0, width, height, paintB);

        // Update angles using predefined rotation speeds
        angleA += rotationSpeedA; // Customizable speed for gradient A
        angleB += rotationSpeedB; // Customizable speed for gradient B
        angleMask += rotationSpeedMask; // Customizable speed for the mask

        // Reset angles if they exceed a full rotation
        if (angleA >= 360) angleA -= 360;
        if (angleB >= 360) angleB -= 360;
        if (angleMask >= 360) angleMask -= 360;
    }

    // Simulates a liquid ripple effect with dynamic expansion and skew distortion.
    // The ripple originates from the bottom-right and flows towards the center.
    private void applySkew(Canvas canvas) {
        long currentTime = System.currentTimeMillis();

        // Ripple parameters
        float frequency = 0.0015f; // Controls the speed of the ripple
        float maxAmplitude = Math.max(width, height) * 1.8f; // Maximum size for ripple expansion
        float rippleFactor =
                (float) (StrictMath.sin(currentTime * frequency) + 1) * 0.7f * maxAmplitude;

        // Skew parameters
        float skewX = 0.5f * (float) StrictMath.sin(currentTime / 600.0); // Faster oscillation
        float skewY = 0.5f * (float) StrictMath.cos(currentTime / 800.0);

        // Ripple center - starts from bottom-right and moves towards the center
        float rippleX = width - rippleFactor / 2.75f;
        float rippleY = height - rippleFactor / 2.0f;

        // Skew matrices for dynamic liquid flow
        matrixA.setSkew(skewX, skewY, rippleX, rippleY);
        matrixB.setSkew(-skewX, -skewY, rippleX, rippleY);
        matrixMask.setSkew(skewX / 2, skewY / 2, rippleX, rippleY);

        // Update shaders with skew transformations
        shaderA.setLocalMatrix(matrixA);
        shaderB.setLocalMatrix(matrixB);
        shaderMask.setLocalMatrix(matrixMask);

        // Create radial gradient shader for ripple effect
        shaderA =
                new RadialGradient(
                        rippleX,
                        rippleY,
                        rippleFactor,
                        new int[]{Color.parseColor("#02110E"), Color.TRANSPARENT},
                        null,
                        Shader.TileMode.CLAMP);
        paintA.setShader(shaderA);

        // Set alpha for transparency
        paintA.setAlpha(192); // 75% opacity (255 * 0.75)

        // Draw the dynamic ripple with skewed flow
        canvas.drawRect(0, 0, width, height, paintA);
        canvas.drawRect(0, 0, width, height, paintMask);
        canvas.drawRect(0, 0, width, height, paintB);
    }

    // Animates two linear gradients by dynamically changing their colors over time using sine and
    // cosine.
    private void applyColorChange(Canvas canvas) {
        long currentTime = System.currentTimeMillis();

        // Use a Path for clipping to create organic, blob-like shapes
        Path pathA = new Path();
        Path pathB = new Path();

        // Number of "goo" blobs. More blobs = more gooeyness.
        int numBlobs = 3;

        for (int i = 0; i < numBlobs; i++) {
            // Dynamic center for the radial gradient
            float centerX =
                    width / 2.0f
                            + (float) StrictMath.sin(currentTime / (1200.0 + i * 300)) * width * 0.4f
                            + (float) StrictMath.cos(currentTime / (800.0 + i * 200)) * width * 0.2f;
            float centerY =
                    height / 2.0f
                            + (float) StrictMath.cos(currentTime / (1000.0 + i * 250)) * height * 0.3f
                            + (float) StrictMath.sin(currentTime / (700.0 + i * 150)) * height * 0.1f;

            // Dynamic radius for the blob, pulsating
            float baseRadius = Math.min(width, height) * 0.3f;
            float pulsatingRadius =
                    baseRadius + (float) StrictMath.sin(currentTime / (1500.0 + i * 400)) * baseRadius * 0.2f;
            float radius = Math.max(50.0f, pulsatingRadius); // Ensure a minimum radius

            // Generate colors for the blobs
            int red = (int) ((StrictMath.sin(currentTime / (2500.0 + i * 500)) + 1) * 127);
            int green = (int) ((StrictMath.cos(currentTime / (2000.0 + i * 400)) + 1) * 127);
            int blue = (int) ((StrictMath.sin(currentTime / (3000.0 + i * 600) + Math.PI / 2) + 1) * 127);

            int startColor = Color.argb(180, red, green, blue); // Semi-transparent
            int endColor = Color.TRANSPARENT; // Fades to transparent

            // Create a RadialGradient for each blob
            RadialGradient radialGradient =
                    new RadialGradient(centerX, centerY, radius, startColor, endColor, Shader.TileMode.CLAMP);

            Paint blobPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            blobPaint.setShader(radialGradient);

            // Set blend mode to achieve gooey effect (SRC_OVER is often good for layering)
            // For older APIs, use PorterDuff.Mode.SRC_OVER
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                blobPaint.setBlendMode(BlendMode.SRC_OVER);
            } else {
                blobPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
            }

            // Draw the blob
            canvas.drawCircle(centerX, centerY, radius, blobPaint);
        }

        // You can optionally add a subtle background gradient that also shifts color
        for (int i = 0; i < colorsA.length; i++) {
            int red = (int) ((StrictMath.sin(currentTime / 5000.0 + i) + 1) * 60);
            int green = (int) ((StrictMath.cos(currentTime / 4000.0 + i) + 1) * 60);
            int blue = (int) ((StrictMath.sin(currentTime / 6000.0 + i) + 1) * 60);
            colorsA[i] = Color.rgb(red, green, blue);
            colorsB[i] = Color.rgb(255 - red, 255 - green, 255 - blue); // Complementary background
        }

        shaderA = new LinearGradient(0, 0, width, height, colorsA, null, Shader.TileMode.MIRROR);
        shaderB = new LinearGradient(0, 0, width, height, colorsB, null, Shader.TileMode.MIRROR);

        paintA.setShader(shaderA);
        paintB.setShader(shaderB);

        // Draw the background gradients underneath the blobs
        canvas.drawRect(0, 0, width, height, paintA);
        canvas.drawRect(0, 0, width, height, paintB);
    }

    // Draws a simple, pulsating ripple effect originating from the center of the screen.
    // The ripple expands and shrinks smoothly over time.
    private void applyRipple(Canvas canvas) {
        long currentTime = System.currentTimeMillis();

        // Calculate the ripple radius, ensuring it fills the screen and slows down the pulse effect
        float radius =
                Math.max(width, height)
                        * 1.5f
                        * (float)
                        StrictMath.sin(currentTime / 2.0 / 400.0); // Slower pulse effect, longer duration
        radius = Math.max(100, radius); // Ensure radius starts from a reasonable size

        // Removing the background colors by using a single color for the ripple
        shaderA =
                new RadialGradient(
                        width / 2.0f,
                        height / 2.0f,
                        radius,
                        new int[]{Color.BLACK, Color.TRANSPARENT},
                        null,
                        Shader.TileMode.CLAMP);

        paintA.setShader(shaderA);

        // Draw the ripple effect across the entire canvas
        canvas.drawRect(0, 0, width, height, paintA);
    }

    // Creates a "pixelated" color pulse effect by combining reduced saturation,
    // simulated noise on colors, and oscillating gradient colors.
    private void applyColorPulseEffect(Canvas canvas) {
        // Pulse effect calculation (pulses between 1.0 and 2.0)
        float pulse = (float) (StrictMath.sin(System.currentTimeMillis() / 1500.0) * 0.8 + 1.1);

        // Create a ColorMatrix and adjust the saturation based on the pulse value
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(
                0.65f, 0.90f, 0.55f, 15.0f); // Lower RGB saturation for a more pixelated look
        paintB.setColorFilter(new ColorMatrixColorFilter(colorMatrix));

        // Apply a noise effect on the ColorMatrix (simulating with slight random alterations)
        float time = SystemClock.uptimeMillis() / 1000.0f;

        float rOsc = (float) StrictMath.sin(time * 1.5) * 0.3f;
        float gOsc = (float) StrictMath.cos(time * 1.2) * 0.3f;
        float bOsc = (float) StrictMath.sin(time * 1.8 + 2) * 0.3f;

        // Smooth shifting hues
        colorMatrix.postConcat(
                new ColorMatrix(
                        new float[]{
                                1.0f + rOsc,
                                0.1f,
                                0.05f,
                                0.0f,
                                6.0f, // Red influenced by R+G
                                0.05f,
                                1.0f + gOsc,
                                0.1f,
                                0.0f,
                                4.0f, // Green influenced by G+B
                                0.0f,
                                0.05f,
                                1.0f + bOsc,
                                0.0f,
                                2.0f, // Blue influenced by R+B
                                0.0f,
                                0.0f,
                                0.0f,
                                1.0f,
                                0.0f // Alpha unchanged
                        }));

        // Update the gradient colors with the sine-based oscillating colors
        for (int i = 0; i < colorsA.length; i++) {
            // Set red to be low, focus on green for a dominant green effect
            int red = (int) ((StrictMath.cos(System.currentTimeMillis() / 2400.0 + i) + 1) * 60);
            // Use a dynamic green value that oscillates based on time
            int green = (int) ((StrictMath.cos(System.currentTimeMillis() / 1800.0 + i) + 1) * 120);
            // Set blue to a very low value to keep it closer to black
            int blue = (int) ((StrictMath.cos(System.currentTimeMillis() / 1200.0 + i) + 1) * 90);

            // Make sure the colors are predominantly green and black
            colorsA[i] = Color.rgb(red, green, blue);
            colorsB[i] = Color.rgb(red, green, blue);
        }

        // Apply the updated colors to the shaders
        shaderA = new LinearGradient(0, 0, width, height, colorsA, null, Shader.TileMode.MIRROR);
        shaderB = new LinearGradient(0, 0, width, height, colorsB, null, Shader.TileMode.CLAMP);

        // Set shaders for the paints
        paintA.setShader(shaderA);
        paintB.setShader(shaderB);

        // Apply the noise-enhanced color filter to the second paint
        paintB.setColorFilter(new ColorMatrixColorFilter(colorMatrix));

        // Draw the gradient with the dynamic saturation and noise effect
        canvas.drawRect(0, 0, width, height, paintA);
        canvas.drawRect(0, 0, width, height, paintB);
    }

    private void applyBubbleGradientEffect(Canvas canvas) {

        if (animationStartTime == -1) {
            animationStartTime = SystemClock.uptimeMillis();
        }

        final long ANIMATION_LOOP_MS = 40000;
        long fullElapsed = SystemClock.uptimeMillis() - animationStartTime;
        long elapsedTime = fullElapsed % ANIMATION_LOOP_MS;
        boolean alternateMode = (fullElapsed / ANIMATION_LOOP_MS) % 2 == 1;

        int width = getWidth();
        int height = getHeight();

        /* ================= STARFIELD ================= */
        if (enableStars) {
            for (int i = 0; i < STAR_COUNT; i++) {
                float scrollSpeed = 0.045f + (starSize[i] * 0.0475f);
                starY[i] += scrollSpeed;
                if (starY[i] > height) starY[i] = 0;
                float twinkle = (float) (0.5f + 0.75f * StrictMath.sin((elapsedTime + i * 100) / 2000.0));
                int alpha = (int) (starAlpha[i] * twinkle);
                starPaint.setColor(Color.WHITE);
                starPaint.setAlpha(alpha);
                canvas.drawCircle(starX[i], starY[i], starSize[i], starPaint);
            }
        }

        if (enableTrailingEffect) {
            Paint trailPaint = new Paint();
            trailPaint.setColor(Color.BLACK);
            trailPaint.setAlpha(70);
            canvas.drawRect(0, 0, width, height, trailPaint);
        }

        /* ================= COLOR ================= */
        float pulse = (float) (StrictMath.sin(elapsedTime / 3000.0) * 0.5 + 1.0);
        ColorMatrix colorMatrix = new ColorMatrix();

        if (alternateMode) {
            colorMatrix.setScale(0.6f, 0.55f, 0.65f, 1.0f);
        } else {
            colorMatrix.setScale(0.5f, 0.7f, 0.6f, 1.0f);
        }

        float noiseFactor = (float) StrictMath.sin(elapsedTime / 5000.0) * 0.3f + 1.0f;
        colorMatrix.postConcat(new ColorMatrix(new float[]{
                1.0f + 0.05f * noiseFactor, 0, 0, 0, 0,
                0, 1.0f + 0.05f * noiseFactor, 0, 0, 0,
                0, 0, 1.0f + 0.05f * noiseFactor, 0, 0,
                0, 0, 0, 1.0f, 0
        }));

        for (int i = 0; i < colorsA.length; i++) {
            int red = (int) ((StrictMath.cos(elapsedTime / 4000.0 + i) + 1) * 40);
            int green = (int) ((StrictMath.cos(elapsedTime / 3500.0 + i) + 1) * 80);
            int blue = (int) ((StrictMath.cos(elapsedTime / 3000.0 + i) + 1) * 60);
            colorsA[i] = Color.rgb(red, green, blue);
            colorsB[i] = Color.rgb(red, green, blue);
        }

        if (enableChromaticShift) {
            shaderA = new LinearGradient(4, 0, width, height, colorsA, null, Shader.TileMode.MIRROR);
            shaderB = new LinearGradient(-4, 0, width, height, colorsB, null, Shader.TileMode.CLAMP);
        } else {
            shaderA = new LinearGradient(0, 0, width, height, colorsA, null, Shader.TileMode.MIRROR);
            shaderB = new LinearGradient(0, 0, width, height, colorsB, null, Shader.TileMode.CLAMP);
        }

        Matrix flow = new Matrix();
        flow.setTranslate(
                (float) StrictMath.sin(elapsedTime / 3000.0) * width * 0.1f,
                (float) StrictMath.cos(elapsedTime / 4200.0) * height * 0.1f
        );
        shaderA.setLocalMatrix(flow);
        shaderB.setLocalMatrix(flow);

        paintA.setShader(shaderA);
        paintB.setShader(shaderB);
        paintB.setColorFilter(new ColorMatrixColorFilter(colorMatrix));

        /* ================= GOO ================= */

        Paint gooPaint = new Paint();
        gooPaint.setColor(Color.WHITE);
        gooPaint.setMaskFilter(new BlurMaskFilter(80f, BlurMaskFilter.Blur.NORMAL));

        ColorMatrix threshold = new ColorMatrix(new float[]{
                1, 0, 0, 0, 0,
                0, 1, 0, 0, 0,
                0, 0, 1, 0, 0,
                0, 0, 0, 42f, -18f * 255f
        });

        Paint thresholdPaint = new Paint();
        thresholdPaint.setColorFilter(new ColorMatrixColorFilter(threshold));

        Paint maskPaint = new Paint();
        maskPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));

        float fluidOffsetX = (float) StrictMath.sin(elapsedTime / 5000.0) * width * 0.22f;
        float leak = elapsedTime / (float) ANIMATION_LOOP_MS;
        float gravity = (alternateMode ? 1f - leak : leak);
        gravity *= gravity;

        float mainX = width / 2f + fluidOffsetX;
        float mainY = height * 0.25f + gravity * height * 0.8f;

        float baseRadius = (float) StrictMath.hypot(width, height) * 0.18f;

        int save = canvas.saveLayer(0, 0, width, height, thresholdPaint);

        int blobCount = 6;
        for (int i = 0; i < blobCount; i++) {
            float t = elapsedTime * 0.00025f;

            float wobbleX = (float) StrictMath.sin(t * 3.1f + i * 7.3f);
            float wobbleY = (float) StrictMath.sin(t * 2.7f + i * 5.1f);

            float driftX = (float) StrictMath.sin(t + i) * baseRadius * 0.5f;
            float driftY = (float) StrictMath.cos(t * 0.8f + i * 1.3f) * baseRadius * 0.4f;

            float x = mainX + driftX + wobbleX * baseRadius * 0.4f;
            float y = mainY + driftY + wobbleY * baseRadius * 0.5f + gravity * baseRadius * 1.6f;

            float size = baseRadius * (0.7f + 0.35f * (float) StrictMath.sin(elapsedTime / 3000.0 + i));

            canvas.drawCircle(x, y, size, gooPaint);
        }

        canvas.saveLayer(0, 0, width, height, maskPaint);
        canvas.drawRect(0, 0, width, height, paintA);
        canvas.drawRect(0, 0, width, height, paintB);
        canvas.restore();

        canvas.restoreToCount(save);
    }

    private void applyFastDynamicFluidGradient(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();

        long time = System.currentTimeMillis();

        // Subtle pulse oscillation between 0.8 and 1.2
        float pulse = (float) (Math.sin(time / 2500.0) * 0.5 + 1.5);

        // Prepare a darker, slightly desaturated color filter
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(0.5f, 0.6f, 0.75f, 1.0f);

        // Slight random noise for more organic look
        float noise = (float) (RANDOM.nextDouble() * 2.35);
        ColorMatrix noiseMatrix =
                new ColorMatrix(
                        new float[]{
                                1f + noise * 2,
                                0,
                                0,
                                0,
                                0,
                                0,
                                1f + noise * 2,
                                0,
                                0,
                                0,
                                0,
                                0,
                                1f + noise * 2,
                                0,
                                0,
                                0,
                                0,
                                0,
                                1f,
                                0
                        });
        colorMatrix.postConcat(noiseMatrix);
        paintB.setColorFilter(new ColorMatrixColorFilter(colorMatrix));

        // Animate gradient colors
        for (int i = 0; i < colorsA.length; i++) {
            float progress = (float) i / (colorsA.length - 1);

            // Smooth, darker oscillations for RGB channels
            int r = clamp((int) ((Math.cos(time / 3500.0 + i) + 1) * 150));
            int g = clamp((int) ((Math.sin(time / 3000.0 + i) + 1) * 64));
            int b = clamp((int) ((Math.cos(time / 1500.0 + i) + 1) * 150));

            int animatedColor = Color.rgb(r, g, b);

            // Blend with background for softer transition
            colorsA[i] = blendColors(windowBgColor, animatedColor, pulse * progress * 0.5f);
            colorsB[i] = colorsA[i]; // Mirror shader colors for smooth layering
        }

        // Create shaders with optimized tile modes
        shaderA = new LinearGradient(0, 0, width, height, colorsA, null, Shader.TileMode.MIRROR);
        shaderB = new LinearGradient(0, 0, width, height, colorsB, null, Shader.TileMode.CLAMP);

        paintA.setShader(shaderA);
        paintB.setShader(shaderB);

        // Draw layered gradients
        canvas.drawRect(0, 0, width, height, paintA);
        canvas.drawRect(0, 0, width, height, paintB);
    }

    // Designed for splash screens: applies a smooth hue sweep, controlled saturation/lightness,
    // a "painted" texture effect, and animated noise for a visually appealing intro.
    private void applySplashScreenColorPulseEffect(Canvas canvas) {
        long time = System.currentTimeMillis();

        // Dynamic pulse
        float pulse =
                (float) (1.2 + 0.3 * StrictMath.sin(time / 900.0) + 0.15 * StrictMath.cos(time / 500.0));

        // Subtle painted color filter
       // paintB.setColorFilter(ColorMatrixUtils.getPaintedEffectFilter());

        // Animated noise
        float noiseFactor = (float) (0.04f + 0.03f * StrictMath.sin(time / 400.0));
        ColorMatrix colorMatrix = getColorMatrix(noiseFactor);

        // Faster hue sweep (every 6s)
        float hueShift = (time % 6000L) / 6000.0f * 360.0f;

        for (int i = 0; i < colorsA.length; i++) {
            float hue = (hueShift + i * 90) % 360;

            // ==== SATURATION PRESETS ====
            // Low saturation: softer, more muted look
            // float saturation = 0.3f + 0.1f * (float) StrictMath.sin((time + i * 300) / 300.0);

            // Medium saturation: balanced, elegant
            float saturation = 0.6f + 0.2f * (float) StrictMath.sin((time + i * 300) / 300.0);

            // High saturation: vibrant, punchy (use only if brightness is lowered more)
            // float saturation = 0.8f + 0.25f * (float) StrictMath.sin((time + i * 300) / 300.0);

            // Lightness controls perceived brightness — keep it low to avoid neon effect
            float lightness = 0.25f + 0.15f * (float) StrictMath.cos((time + i * 500) / 700.0);

            colorsA[i] = hslToRgb(hue, saturation, lightness);
            colorsB[i] = hslToRgb((hue + 60) % 360, saturation, lightness);
        }

        shaderA = new LinearGradient(0, 0, width, height, colorsA, null, Shader.TileMode.CLAMP);
        shaderB = new LinearGradient(0, 0, width, height, colorsB, null, Shader.TileMode.MIRROR);

        paintA.setShader(shaderA);
        paintB.setShader(shaderB);

        // Optional: adds texture/grit through animated color noise
        paintB.setColorFilter(new ColorMatrixColorFilter(colorMatrix));

        canvas.drawRect(0, 0, width, height, paintA);
        canvas.drawRect(0, 0, width, height, paintB);
    }

    // Draws an animated sine wave with a gradual darkening effect.
    // A sawtooth distortion is overlaid on the wave for a more dynamic, complex pattern.
    private void applySineWave(Canvas canvas) {
        // Get the current width and height of the canvas
        float width = getWidth();
        float height = getHeight();

        // Animate the wave movement using sine function
        time += 0.12f; // Adjust time for smooth animation

        // Generate sine wave offsets for the wave animation
        float[] waveOffsets = new float[(int) width];

        // double the wave precision by enhancing calculation
        for (int i = 0; i < width; i++) {
            waveOffsets[i] = (float) (StrictMath.sin(i * waveFrequency * 2 + time) * waveAmplitude * 2);
        }

        // Gradual darkening effect
        darkeningFactor += 0.3f;
        if (darkeningFactor > 1) darkeningFactor = 1; // Cap the darkening factor at 1

        // Interpolate colors for smooth transitions
        int startColor = interpolateColor(colorsA[0], colorsA[1], darkeningFactor);
        int endColor = interpolateColor(colorsB[0], colorsB[1], darkeningFactor);

        // Create a dynamic linear gradient with the interpolated colors
        shaderA = new LinearGradient(0, 0, width, height, startColor, endColor, Shader.TileMode.REPEAT);
        paintA.setShader(shaderA);

        // Add a sawtooth effect on top of the sine wave
        float[] sawtoothOffsets = new float[(int) width];
        for (int i = 0; i < width; i++) {
            sawtoothOffsets[i] =
                    (float) (StrictMath.sin(i * 0.1 + time) * StrictMath.cos(i * 0.2 + time) * 15);
        }

        // Draw the wave pattern with combined effects
        for (int i = 0; i < width; i++) {
            float startY = waveOffsets[i] + height / 2.0f; // Base sine wave position
            float endY = startY + sawtoothOffsets[i]; // Add sawtooth effect

            // Draw the dynamic line on the canvas
            canvas.drawLine(i, startY, i, endY, paintA);
        }
    }

    // A color pulse effect for changelogs, featuring a subtle pulse, a "painted" texture,
    // gentle noise, and oscillating gradient colors.
    private void applyChangelogColorPulseEffect(Canvas canvas) {
        // Create a pulsing effect (1.0 to 1.5) based on time
        float pulse = (float) (StrictMath.sin(System.currentTimeMillis() / 1500.0) * 0.475 + 1.175f);

        // Apply a stylized painted color filter for textured effect
        //paintB.setColorFilter(ColorMatrixUtils.getPaintedEffectFilter());

        // Introduce a bit of analog-style randomness (noise)
        float noiseFactor = (float) Math.random() * 0.05f;
        ColorMatrix noiseMatrix =
                new ColorMatrix(
                        new float[]{
                                1 + noiseFactor,
                                0,
                                0,
                                0,
                                0,
                                0,
                                1 + noiseFactor,
                                0,
                                0,
                                0,
                                0,
                                0,
                                1 + noiseFactor,
                                0,
                                0,
                                0,
                                0,
                                0,
                                1,
                                0
                        });

        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.postConcat(noiseMatrix);

        // Animate gradient colors with cosine waves for RGB
        for (int i = 0; i < colorsA.length; i++) {
            int red = (int) ((StrictMath.cos(System.currentTimeMillis() / 800.0 + i) + 1) * 90);
            int green = (int) ((StrictMath.cos(System.currentTimeMillis() / 400.0 + i) + 1) * 60);
            int blue = (int) ((StrictMath.cos(System.currentTimeMillis() / 1200.0 + i) + 1) * 120);

            colorsA[i] = Color.rgb(red, green, blue);
            colorsB[i] = Color.rgb(red, green, blue);
        }

        // Create animated gradient shaders
        shaderA = new LinearGradient(0, 0, width, height, colorsA, null, Shader.TileMode.CLAMP);
        shaderB = new LinearGradient(0, 0, width, height, colorsB, null, Shader.TileMode.MIRROR);

        paintA.setShader(shaderA);
        paintB.setShader(shaderB);

        // Optionally apply the noise color matrix
        // paintB.setColorFilter(new ColorMatrixColorFilter(colorMatrix)); // Disabled for now

        // Draw both layers with pulsing and shifting gradient
        canvas.drawRect(0, 0, width, height, paintA);
        canvas.drawRect(0, 0, width, height, paintB);
    }

    // Simulates a liquid ripple effect originating from the bottom-right corner.
    // The ripple expands outwards and shrinks back with a smooth, non-linear motion and color
    // transition.
    private void applyLiquidRipple(Canvas canvas) {
        long currentTime = System.currentTimeMillis();
        float elapsedTime = (currentTime % 5000) / 5000.0f; // Slow down the pulse cycle to 8 seconds

        // Adjust elapsedTime to reverse the ripple after it reaches the peak
        if (elapsedTime > 0.5f) {
            elapsedTime = 1.0f - elapsedTime; // Reverse the animation after halfway
        }

        // Calculate the ripple radius, starting from a small size and expanding outwards, then
        // shrinking
        float startRadius = 0.0f; // Start from 0 to make the pulse grow
        float maxRadius = Math.max(width, height) * 4.0f; // Maximum radius to cover more area

        // Smooth pulse with a slightly slower expansion, and prevent it from being 0 by adding a
        // minimum value
        float rippleFactor =
                startRadius + (maxRadius - startRadius) * (float) StrictMath.pow(elapsedTime, 0.6);
        rippleFactor =
                Math.max(
                        1.0f,
                        rippleFactor); // Ensure the ripple radius is at least 1f to prevent zero radius (causes
        // force close)

        // Set the ripple's origin at the bottom-right corner
        float rippleX = width; // Bottom-right corner for the ripple center
        float rippleY = height; // Bottom-right corner for the ripple center

        // Define colors for the ripple with smooth color transition
        int startColor = Color.parseColor("#FFBF4DFF"); // Dark color for the center
        int endColor = Color.parseColor("#CC13D9F3"); // Lighter color for the outer part
        int transparentColor = Color.parseColor("#FF13131C");

        // Interpolate colors based on elapsed time to create a smooth transition
        int currentCenterColor = interpolateColorsForLiquidRipple(startColor, endColor, elapsedTime);
        int currentOuterColor =
                interpolateColorsForLiquidRipple(endColor, transparentColor, (float) (elapsedTime * 1.5));

        // Create a radial gradient with smooth transition
        RadialGradient radialGradient =
                new RadialGradient(
                        rippleX,
                        rippleY,
                        rippleFactor,
                        new int[]{currentCenterColor, currentOuterColor, transparentColor},
                        new float[]{0.3f, 0.7f, 1.0f}, // Gradient stops for a smooth transition
                        Shader.TileMode.CLAMP);

        // Apply the gradient shader to the paint
        paintA.setShader(radialGradient);

        // Adjust the opacity for a stronger pulse effect (keep it opaque during expansion)
        paintA.setAlpha(180); // Full opacity for strong pulse

        // Draw the ripple effect across the entire canvas
        canvas.drawRect(0, 0, width, height, paintA);
    }

    // Helper method to interpolate between two colors based on a time factor
    private int interpolateColorsForLiquidRipple(int startColor, int endColor, float factor) {
        int startAlpha = Color.alpha(startColor);
        int startRed = Color.red(startColor);
        int startGreen = Color.green(startColor);
        int startBlue = Color.blue(startColor);

        int endAlpha = Color.alpha(endColor);
        int endRed = Color.red(endColor);
        int endGreen = Color.green(endColor);
        int endBlue = Color.blue(endColor);

        // Interpolate each color channel
        int alpha = (int) (startAlpha + (endAlpha - startAlpha) * factor);
        int red = (int) (startRed + (endRed - startRed) * factor);
        int green = (int) (startGreen + (endGreen - startGreen) * factor);
        int blue = (int) (startBlue + (endBlue - startBlue) * factor);

        return Color.argb(alpha, red, green, blue);
    }

    // Method to set the current animation type
    public void setCurrentAnimationType(AnimationType animationType) {
        this.currentAnimationType = animationType;
    }

    // Creates a radar-like visual effect with desaturated greens and blacks.
    // Uses sinusoidal functions to animate colors and shaders for a fluid motion.
    private void applyRadarFluid(Canvas canvas) {
        long currentTime = System.currentTimeMillis();

        // === ColorMatrix for radar-style desaturation with green emphasis ===
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0); // Remove most colors
        colorMatrix.setScale(0.3f, 0.7f, 0.2f, 1.0f); // Emphasize dark greens and blacks
        paintB.setColorFilter(new ColorMatrixColorFilter(colorMatrix));

        // === Gradient colors setup ===
        int[] colorsA = new int[width];
        int[] colorsB = new int[width];

        for (int i = 0; i < width; i++) {
            // Use sinusoidal functions for smooth fluctuation
            float phase = i * 0.02f; // small offset per pixel
            float t1 = (float) StrictMath.sin((currentTime / 2000.0) + phase); // for greenA
            float t2 = (float) StrictMath.cos((currentTime / 1500.0) + phase); // for colorA and B

            // Clamp and normalize values between 0–255
            int greenA = (int) (100 + 80 * t1); // ~[20..180]
            int colorA = (int) (50 + 40 * t2); // ~[10..90]
            int colorB = (int) (30 + 30 * t2); // ~[0..60]

            // Ensure RGB values stay within valid range
            greenA = Math.min(255, Math.max(0, greenA));
            colorA = Math.min(255, Math.max(0, colorA));
            colorB = Math.min(255, Math.max(0, colorB));

            colorsA[i] = Color.rgb(0, greenA, colorA); // richer radar green
            colorsB[i] = Color.rgb(0, greenA, colorB); // deeper contrast
        }

        // === Apply shaders ===
        shaderA = new LinearGradient(0, 0, width, height, colorsA, null, Shader.TileMode.MIRROR);
        shaderB = new LinearGradient(0, 0, width, height, colorsB, null, Shader.TileMode.CLAMP);

        paintA.setShader(shaderA);
        paintB.setShader(shaderB);

        // === Draw the layered result ===
        canvas.drawRect(0, 0, width, height, paintA); // base layer
        canvas.drawRect(0, 0, width, height, paintB); // filtered layer
    }

    // An advanced ripple effect featuring semi-transparent colors, smooth color transitions,
    // and a motion blur effect created by drawing multiple offset ripple layers.
    private void applyExperimentalRipple(Canvas canvas) {
        long currentTime = System.currentTimeMillis();
        float elapsedTime = (currentTime % 8000) / 8000.0f; // Slow down the pulse cycle to 8 seconds

        // Adjust elapsedTime to reverse the ripple after it reaches the peak
        if (elapsedTime > 0.5f) {
            elapsedTime = 1.0f - elapsedTime; // Reverse the animation after halfway
        }

        // Calculate the ripple radius, starting from a small size and expanding outwards, then
        // shrinking
        float startRadius = 50.0f; // Start from 0 to make the pulse grow
        float maxRadius = Math.max(width, height) * 2.85f; // Maximum radius to cover more area
        float rippleFactor =
                startRadius
                        + (maxRadius - startRadius)
                        * (float)
                        StrictMath.pow(elapsedTime, 0.55); // Smooth pulse, slightly slower expansion

        // Set the ripple's origin at the bottom-right corner
        float rippleX = width; // Bottom-right corner for the ripple center
        float rippleY = height; // Bottom-right corner for the ripple center

        // Define colors for the ripple with smooth color transition
        int startColor = Color.parseColor("#3300B3E6"); // Light blue for the center
        int endColor = Color.parseColor("#A300FF"); // Purple color for the outer part
        int transparentColor = Color.parseColor("#060606");

        // Interpolate colors based on elapsed time to create a smooth transition
        int middleColor = interpolateColorsForLiquidRipple(startColor, endColor, elapsedTime);

        // Apply dynamic alpha transparency for semi-transparency
        int semiTransparentAlpha = 85;

        // Apply semi-transparency to the colors
        int centerColorWithAlpha = (startColor & 0xFFFFFF) | (semiTransparentAlpha << 10);
        int outerColorWithAlpha = (endColor & 0xFFFFFF) | (semiTransparentAlpha / 2 << 16);
        int transparentColorWithAlpha = (transparentColor & 0xFFFFFF) | (semiTransparentAlpha << 24);

        // Create dynamic gradient stops for smoother control over ripple spread
        float stop1 = Math.max(0.2f, rippleFactor / maxRadius);
        float stop2 = Math.min(0.8f, rippleFactor / (maxRadius * 1.75f));

        // Create the radial gradient with the dynamic stops and semi-transparent colors
        RadialGradient radialGradient =
                new RadialGradient(
                        rippleX,
                        rippleY,
                        rippleFactor,
                        new int[]{
                                centerColorWithAlpha, middleColor, outerColorWithAlpha, transparentColorWithAlpha
                        },
                        new float[]{stop1, 0.5f, stop2 * 3, 0.8f}, // Gradient stops for a smooth transition
                        Shader.TileMode.CLAMP); // CLAMP ensures smooth edges

        // Apply the gradient shader to the paint
        paintA.setShader(radialGradient);

        // Set full opacity to keep the animation strong during expansion
        paintA.setAlpha(255); // Full opacity for the pulse

        // Apply motion blur by drawing several layers of the ripple with slight variations in position
        // and opacity
        int blurCount = 5; // Number of blurred layers
        float blurOffset = 10.0f; // The amount of offset for each blur layer

        // Draw the ripple multiple times with varying opacity and offset to create the blur effect
        for (int i = 0; i < blurCount; i++) {
            // Calculate the offset for each layer (simulate motion blur)
            float offsetX = rippleX + (i - (float) blurCount / 2) * blurOffset;
            float offsetY = rippleY + (i - (float) blurCount / 2) * blurOffset;

            // Reduce opacity for each subsequent layer to simulate motion blur
            int alpha = Math.max(0, 255 - (i * 30)); // Gradually decrease opacity

            paintA.setAlpha(alpha); // Apply the decreasing opacity for each layer

            // Draw the ripple at each offset with varying opacity
            canvas.drawRect(0, 0, width, height, paintA);
        }
    }

    // Draws complex, distorted waves with smooth color transitions between palettes.
    // Features pulsing amplitude, glitchy offsets, and optional blackout effects.
    private void applyWaveDistortion(Canvas canvas) {
        long currentTime = System.currentTimeMillis();
        float frequency = 0.055f;
        float amplitude = 40.0f;

        int centerX = width * 4 / 2;
        int centerY = height / 2;

        // **Smooth Color Transition Logic**
        float transitionProgress =
                Math.min(1.0f, (currentTime - transitionStartTime) / 5000.0f); // 5s transition
        transitionProgress = (float) StrictMath.sin(transitionProgress * Math.PI * 0.5); // Ease-in-out

        // Get the current and next palettes
        int[] currentPalette = colorPalettes[currentPaletteIndex];
        int[] nextPalette = colorPalettes[(currentPaletteIndex + 1) % colorPalettes.length];

        // Blend between colors
        int colorA = blendColors(currentPalette[0], nextPalette[0], transitionProgress);
        int colorB = blendColors(currentPalette[1], nextPalette[1], transitionProgress);
        int colorC = blendColors(currentPalette[2], nextPalette[2], transitionProgress);

        // **Occasional Pitch-Black Effect**
    /*
    if ((currentTime / 14000) % 5 == 0) { // Every ~40 sec, stay black for a moment
      colorA = Color.WHITE;
      colorB = Color.WHITE;
      colorC = Color.WHITE;
    } */

        // **Gradient Shader for Waves**
        shaderA =
                new LinearGradient(
                        0,
                        0,
                        width,
                        height,
                        new int[]{colorA, colorB, colorC},
                        new float[]{0.3f, 0.6f, 1.0f},
                        Shader.TileMode.MIRROR);
        shaderB =
                new LinearGradient(
                        0,
                        0,
                        width,
                        height,
                        new int[]{colorB, colorC, colorA},
                        new float[]{0.2f, 0.5f, 0.9f},
                        Shader.TileMode.REPEAT);
        shaderMask =
                new LinearGradient(
                        0,
                        0,
                        width,
                        height,
                        new int[]{Color.WHITE, Color.TRANSPARENT},
                        null,
                        Shader.TileMode.CLAMP);

        paintA.setShader(shaderA);
        paintB.setShader(shaderB);
        paintMask.setShader(shaderMask);

        for (int y = 0; y < height; y += 10) {
            float waveOffset = (float) StrictMath.sin((y + currentTime * 0.25) * frequency) * amplitude;
            float offsetX = waveOffset + (float) StrictMath.cos(currentTime * 0.21) * 5;
            float offsetY = waveOffset / 2;

            matrixA.setTranslate(offsetX, offsetY);
            matrixB.setTranslate(-offsetX, -offsetY);
            matrixMask.setTranslate(offsetX / 2, offsetY / 2);

            shaderA.setLocalMatrix(matrixA);
            shaderB.setLocalMatrix(matrixB);
            shaderMask.setLocalMatrix(matrixMask);

            canvas.drawRect(0, y, width, y + 40, paintA);
            canvas.drawRect(0, y, width, y + 10, paintB);
            canvas.drawRect(0, y, width, y + 30, paintMask);
        }

        // **Update to next palette after transition is complete**
        if (transitionProgress >= 1.0f) {
            transitionStartTime = currentTime;
            currentPaletteIndex = (currentPaletteIndex + 1) % colorPalettes.length;
        }
    }

    // Combines animated, pulsing waves with a particle system where particles ripple outwards
    // and fade out, creating a dynamic and lively visual.
    private void applyPulsingWaveWithParticles(Canvas canvas) {
        long currentTime = System.currentTimeMillis();
        float baseFrequency = 0.04f;
        float baseAmplitude = 40.0f;
        int centerX = width / 2;
        int centerY = height / 2;

        // Time-based pulse for smooth color blending
        float pulse = (float) ((StrictMath.sin(currentTime * 0.001f) + 1) / 2.0f);

        // Generate dynamic "beautiful" random colors
        int colorA = Color.HSVToColor(new float[]{(currentTime % 3600) / 10f, 0.8f, 1f});
        int colorB = Color.HSVToColor(new float[]{((currentTime + 1200) % 3600) / 10f, 0.7f, 1f});
        int colorC = Color.HSVToColor(new float[]{((currentTime + 2400) % 3600) / 10f, 0.6f, 1f});

        // Blend colors for extra smooth pulsing effect
        int blendedA = blendColors(colorA, colorB, pulse);
        int blendedB = blendColors(colorB, colorC, pulse);
        int blendedC = blendColors(colorC, colorA, pulse);

        // Apply gradient shaders
        shaderA = new LinearGradient(
                0, 0, width, height,
                new int[]{blendedA, blendedB, blendedC},
                new float[]{0.2f, 0.5f, 0.8f},
                Shader.TileMode.MIRROR
        );

        shaderB = new LinearGradient(
                0, 0, width, height,
                new int[]{blendedB, blendedC, blendedA},
                new float[]{0.1f, 0.4f, 0.9f},
                Shader.TileMode.REPEAT
        );

        paintA.setShader(shaderA);
        paintB.setShader(shaderB);

        // Particle ripple effect with random motion and size
        for (int i = 0; i < particleStartTime.length; i++) {
            float angle = (float) ((currentTime * 0.001f + i) % (2 * Math.PI));
            float radius = baseAmplitude + (float) (Math.sin(currentTime * 0.0008f + i) * 20);
            float particleX = centerX + (float) Math.cos(angle) * radius + randomOffset(i);
            float particleY = centerY + (float) Math.sin(angle) * radius + randomOffset(i);
            float alpha = Math.max(0, 1 - (currentTime - particleStartTime[i]) / 90f);
            float size = 3.0f + RANDOM.nextFloat() * 5.0f;
            paintParticle.setAlpha((int) (alpha * 255));
            canvas.drawCircle(particleX, particleY, size, paintParticle);
        }

        // Wave distortion with slight random offsets for more “liquid” feel
        for (int y = 0; y < height; y += 8) {
            float waveOffset = (float) (StrictMath.sin((y + currentTime * 0.3) * baseFrequency) * baseAmplitude);
            float offsetX = waveOffset + (float) Math.cos(currentTime * 0.2) * 7 + randomOffset(y);
            float offsetY = waveOffset / 2 + randomOffset(y / 2);

            matrixA.setTranslate(offsetX, offsetY);
            matrixB.setTranslate(-offsetX, -offsetY);
            shaderA.setLocalMatrix(matrixA);
            shaderB.setLocalMatrix(matrixB);

            canvas.drawRect(0, y, width, y + 30, paintA);
            canvas.drawRect(0, y, width, y + 10, paintB);
        }

        // Reset transition timer smoothly
        float transitionProgress = Math.min(1.0f, (currentTime - transitionStartTime) / 5000.0f);
        transitionProgress = (float) StrictMath.sin(transitionProgress * Math.PI * 0.5); // ease-in-out
        if (transitionProgress >= 1.0f) {
            transitionStartTime = currentTime;
        }
    }

    // Small helper for subtle random offsets
    private float randomOffset(int seed) {
        return (float) (Math.sin(seed * 0.13 + System.currentTimeMillis() * 0.0009) * 6);
    }


    // Creates an intense "glitchy" effect by combining rapid hue shifts, color inversion,
    // pulsing scale, skewing, and random translations applied to distorted waves.
    // Creates an intense "glitchy" effect by combining rapid hue shifts, color inversion,
    // pulsing scale, skewing, and random translations applied to distorted waves.

    private void initAccumulation() {
        if (accumulationBitmap == null) {
            accumulationBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            accumulationCanvas = new Canvas(accumulationBitmap);

            fadePaint.setColor(Color.BLACK);
            fadePaint.setAlpha(5); // slow fade to simulate leaking

            blackLiquidPaint.setColor(Color.BLACK);
            blackLiquidPaint.setAlpha(160); // strong liquid sweep
        }
    }

    private void applyAdvancedWaveDistortionWIP(Canvas canvas) {
        initAccumulation();

        long currentTime = System.currentTimeMillis();
        float baseFrequency = 0.045f;
        float baseAmplitude = 42.0f;

        int centerX = width / 2;
        int centerY = height / 2;

        // Pulsing amplitude (like breathing)
        float amplitude = (float) (baseAmplitude + Math.sin(currentTime * 0.00275) * 20);

        // Smooth color transition
        float transitionProgress = Math.min(1.0f, (currentTime - transitionStartTime) / 5000.0f);
        transitionProgress = (float) Math.sin(transitionProgress * Math.PI * 0.5);

        int[] currentPalette = colorPalettes[currentPaletteIndex];
        int[] nextPalette = colorPalettes[(currentPaletteIndex + 1) % colorPalettes.length];

        int colorA = blendColors(currentPalette[0], nextPalette[0], transitionProgress);
        int colorB = blendColors(currentPalette[1], nextPalette[1], transitionProgress);
        int colorC = blendColors(currentPalette[2], nextPalette[2], transitionProgress);

        // Radial shader background (plasma glow)
        Shader radialShader = new RadialGradient(
                centerX, centerY, width,
                new int[]{colorA, colorB, colorC},
                new float[]{0.4f, 0.65f, 1.0f},
                Shader.TileMode.DECAL
        );

        Paint glowPaint = new Paint();
        glowPaint.setShader(radialShader);

        // Draw background glow first
        canvas.drawRect(0, 0, width, height, glowPaint);

        // Fade accumulation slightly to simulate leaking
        accumulationCanvas.drawRect(0, 0, width, height * 3, fadePaint);

        // Sweep: moves from -width -> width
        float sweepSpeed = 0.0005f;
        float sweepProgress = (currentTime * sweepSpeed) % 25.0f;
        float sweepPosition = (sweepProgress - 1.0f) * width * 4;

        // Liquify width (dynamic)
        float liquidWidth = (float) (width * 0.3f + Math.sin(currentTime * 0.004) * width * 0.1f);

        for (int y = 0; y < height; y += 10) {
            // Wave offsets for distortion (optional, keeps fluid motion)
            float waveOffset = (float) Math.sin((y + currentTime * 0.25) * baseFrequency) * amplitude * 2;
            float rippleOffset = (float) Math.sin((y + currentTime * 0.35) * (baseFrequency * 1.2f)) * (amplitude * 0.5f);
            float totalOffset = waveOffset + rippleOffset;
            float offsetY = totalOffset / 2;

            // Draw black liquid onto accumulation canvas
            float left = sweepPosition - liquidWidth / 2 + (float) (Math.random() * 20 - 5); // jitter X
            float right = sweepPosition + liquidWidth / 2 + (float) (Math.random() * 10 - 5);

            accumulationCanvas.drawRect(left, y + offsetY, right, y + offsetY + 40, blackLiquidPaint);

            // Optional: random sparkles
            if (Math.random() < 0.7) {
                float sparkleX = (float) (Math.random() * width);
                float sparkleY = y + (float) (Math.random() * 50);
                Paint sparklePaint = new Paint();
                sparklePaint.setColor(Color.WHITE);
                sparklePaint.setAlpha(180);
                accumulationCanvas.drawCircle(sparkleX, sparkleY, 3, sparklePaint);
            }
        }

        // Finally, draw the accumulated ink onto the main canvas
        canvas.drawBitmap(accumulationBitmap, 0, 0, null);

        // Handle palette transitions
        if (transitionProgress >= 1.0f) {
            transitionStartTime = currentTime;
            currentPaletteIndex = (currentPaletteIndex + 1) % colorPalettes.length;
        }
    }

    // Advanced wave distortion with a plasma-like background glow, a moving "liquid sweep" effect,
    // random sparkles, and sophisticated color transitions between palettes.
    private void applyAdvancedWaveDistortion(Canvas canvas) {

        // Current time in milliseconds
        long currentTime = System.currentTimeMillis();

        // Center point used for radial glow
        // X is pushed far right to bias the glow direction
        int centerX = width / 2 * 4;
        int centerY = height / 2;

        /* ---------------------------------------------------
         * BREATHING AMPLITUDE
         * ---------------------------------------------------
         * This controls how strong the waves are.
         * A sine pulse is added so the distortion "breathes"
         * instead of staying static.
         */
        float amplitude =
                (float) (waveAmplitude +
                        StrictMath.sin(currentTime * amplitudePulseSpeed)
                                * amplitudePulseStrength);

        /* ---------------------------------------------------
         * PALETTE TRANSITION PROGRESS
         * ---------------------------------------------------
         * Moves smoothly from 0 → 1 over time.
         * The sine easing prevents harsh color changes.
         */
        float transitionProgress =
                Math.min(
                        1.0f,
                        (currentTime - transitionStartTime)
                                / (float) paletteTransitionDuration
                );

        // Ease-out curve (slow start, smooth finish)
        transitionProgress =
                (float) StrictMath.sin(transitionProgress * Math.PI * 0.5);

        // Current and next color palettes
        int[] currentPalette = colorPalettes[currentPaletteIndex];
        int[] nextPalette =
                colorPalettes[(currentPaletteIndex + 1) % colorPalettes.length];

        // Blend each color channel between palettes
        int colorA = blendColors(currentPalette[0], nextPalette[0], transitionProgress);
        int colorB = blendColors(currentPalette[1], nextPalette[1], transitionProgress);
        int colorC = blendColors(currentPalette[2], nextPalette[2], transitionProgress);

        /* ---------------------------------------------------
         * RADIAL PLASMA GLOW
         * ---------------------------------------------------
         * A large radial gradient that sits underneath
         * everything, giving the “energy core” feel.
         */
        Shader radialShader = new RadialGradient(
                centerX,
                centerY,
                width,
                new int[]{colorA, colorB, colorC},
                new float[]{0.35f, 0.5f, 1.0f},
                Shader.TileMode.MIRROR
        );

        /* ---------------------------------------------------
         * MAIN GRADIENT LAYERS
         * ---------------------------------------------------
         * Two moving linear gradients offset in opposite
         * directions to simulate fluid depth.
         */
        shaderA = new LinearGradient(
                0, 0, width, height,
                new int[]{colorA, colorB, colorC},
                new float[]{0.4f, 0.6f, 1.0f},
                Shader.TileMode.MIRROR
        );

        shaderB = new LinearGradient(
                0, 0, width, height,
                new int[]{colorB, colorC, colorA},
                new float[]{0.4f, 0.6f, 0.9f},
                Shader.TileMode.REPEAT
        );

        /* ---------------------------------------------------
         * MASK GRADIENT
         * ---------------------------------------------------
         * Used to soften transitions and add subtle fading
         * between layers.
         */
        shaderMask = new LinearGradient(
                0, 0, width, height,
                new int[]{Color.WHITE, Color.TRANSPARENT},
                null,
                Shader.TileMode.CLAMP
        );

        paintA.setShader(shaderA);
        paintB.setShader(shaderB);
        paintMask.setShader(shaderMask);

        // Draw the background plasma glow first
        Paint glowPaint = new Paint();
        glowPaint.setShader(radialShader);
        canvas.drawRect(0, 0, width, height, glowPaint);

        /* ---------------------------------------------------
         * HORIZONTAL SWEEP (BLACK LIQUID)
         * ---------------------------------------------------
         * A moving dark band that cuts through the color
         * layers, creating contrast and motion.
         */
        float sweepProgress = (currentTime * sweepSpeed) % 2.0f;
        float sweepPosition = (sweepProgress - 1.0f) * width;

        // Width pulses slightly to feel organic
        float liquidWidth =
                (float) (width * liquidWidthBase +
                        StrictMath.sin(currentTime * liquidPulseSpeed)
                                * width * liquidWidthPulse);

        Paint blackLiquidPaint = new Paint();
        blackLiquidPaint.setColor(Color.BLACK);
        blackLiquidPaint.setAlpha(liquidAlpha);

        Paint sparklePaint = new Paint();
        sparklePaint.setColor(Color.WHITE);
        sparklePaint.setAlpha(sparkleAlpha);

        /* ---------------------------------------------------
         * VERTICAL SLICE RENDERING
         * ---------------------------------------------------
         * The screen is rendered in horizontal bands.
         * Each band gets its own wave offset.
         */
        for (int y = 0; y < height; y += 30) {

            // Primary wave motion (slow, smooth)
            float waveOffset =
                    (float) StrictMath.sin(
                            (y + currentTime * flowSpeedA) * waveFrequency
                    ) * amplitude;

            // Secondary ripple motion (faster, finer detail)
            float rippleOffset =
                    (float) StrictMath.sin(
                            (y + currentTime * flowSpeedB)
                                    * (waveFrequency * rippleMultiplier)
                    ) * (amplitude * rippleStrength);

            // Combined distortion
            float totalOffset = waveOffset + rippleOffset;

            // Reduced Y offset to prevent excessive vertical drift
            float offsetY = totalOffset * 0.5f;

            // Apply opposing motion to gradients for depth illusion
            matrixA.setTranslate(totalOffset, offsetY);
            matrixB.setTranslate(-totalOffset, -offsetY);
            matrixMask.setTranslate(totalOffset * 0.5f, offsetY * 0.5f);

            shaderA.setLocalMatrix(matrixA);
            shaderB.setLocalMatrix(matrixB);
            shaderMask.setLocalMatrix(matrixMask);

            // Draw layered liquid bands
            canvas.drawRect(0, y, width, y + 40, paintA);
            canvas.drawRect(0, y, width, y + 10, paintB);
            canvas.drawRect(0, y, width, y + 30, paintMask);

            // Draw the sweeping black liquid cut
            float left = sweepPosition - liquidWidth / 2;
            float right = sweepPosition + liquidWidth / 2;
            canvas.drawRect(left, y, right, y + 40, blackLiquidPaint);

            /* -----------------------------------------------
             * SPARKLES
             * -----------------------------------------------
             * Random highlights that add energy and depth.
             * Sparse and unpredictable on purpose.
             */
            if (StrictMath.random() < sparkleChance) {
                float sx = (float) (RANDOM.nextDouble() * width);
                float sy = y + (float) (RANDOM.nextDouble() * 10);
                float size =
                        sparkleSize * (0.2f + RANDOM.nextFloat() * 1.2f);

                canvas.drawCircle(sx, sy, size, sparklePaint);
            }
        }

        /* ---------------------------------------------------
         * PALETTE ADVANCE
         * ---------------------------------------------------
         * Once the transition completes, lock in the new
         * palette and prepare the next cycle.
         */
        if (transitionProgress >= 1.0f) {
            transitionStartTime = currentTime;
            currentPaletteIndex =
                    (currentPaletteIndex + 1) % colorPalettes.length;
        }
    }

    private void applySparklingGradientEffect(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();

        // === Time at the very start ===
        long time = System.currentTimeMillis();

        // Smooth pulse for blending
        float pulse = 1.2f + 0.55f * (float) Math.sin(time / 2750.0); // 1.2 → 1.45

        // === ColorMatrix shimmer effect ===
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(0.30f, 0.20f, 0.35f, 1.0f); // base scale

        float noise = (float) (Math.sin(time * 0.0013 + 7.3) * 0.5f + 0.5f); // smooth 0→1
        float glow = 1.05f + noise * 0.25f; // safe multiplier
        float tint = noise * 20f; // subtle shimmer

        // Correct 4x5 ColorMatrix
        colorMatrix.postConcat(
                new ColorMatrix(
                        new float[]{
                                glow,
                                0,
                                0,
                                0,
                                tint, // Red
                                0,
                                glow,
                                0,
                                0,
                                tint, // Green
                                0,
                                0,
                                glow,
                                0,
                                tint, // Blue
                                0,
                                0,
                                0,
                                1,
                                0 // Alpha
                        }));

        paintB.setColorFilter(new ColorMatrixColorFilter(colorMatrix));

        // Sparkle timing
        long sparkleTime = time / 25;

        // === Animate gradient colors faster ===
        for (int i = 0; i < colorsA.length; i++) {
            float progress = (float) i / (colorsA.length - 1);

            int r = clamp((int) (128 + 60 * Math.cos(time / 1600.0 + i))); // faster, larger range
            int g = clamp((int) (128 + 50 * Math.sin(time / 1400.0 + i)));
            int b = clamp((int) (128 + 45 * Math.cos(time / 1200.0 + i)));

            int animatedColor = Color.rgb(r, g, b);

            float blendFactor = Math.min(pulse * progress * 0.6f, 1f);
            colorsA[i] = blendColors(windowBgColor, animatedColor, blendFactor);
            colorsB[i] = colorsA[i];
        }

        // === Shaders ===
        shaderA = new LinearGradient(0, 0, width, height, colorsA, null, Shader.TileMode.MIRROR);
        shaderB = new LinearGradient(0, 0, width, height, colorsB, null, Shader.TileMode.CLAMP);

        paintA.setShader(shaderA);
        paintB.setShader(shaderB);

        // === Draw gradient layers ===
        canvas.drawRect(0, 0, width, height, paintA);
        canvas.drawRect(0, 0, width, height, paintB);

        // === Sparkle overlay ===
        int sparkleCount = 200;
        for (int i = 0; i < sparkleCount; i++) {
            float x = (float) ((sparkleTime + i * 27) % width);
            float y = (float) ((sparkleTime / 2 + i * 53) % height);

            int alpha = 30 + (int) ((sparkleTime + i * 91) % 155);
            float radius = 0.45f + ((sparkleTime + i * 170) % 125) / 100f;

            sparklePaint.setColor(Color.argb(alpha, 255, 255, 255));
            canvas.drawCircle(x, y, radius, sparklePaint);
        }
    }

    // Draws shimmering, pixelated waves using random colors, shader translation for shimmer,
    // and offset pixel distortion for a retro, glitchy look.
    private void applyShimmeringPixelatedWave(Canvas canvas) {
        long currentTime = System.currentTimeMillis();

        if (shaderA == null) {
            int colorA = 0xFF000000 | (int) (Math.random() * 0xFFFFFF);
            int colorB = 0xFF000000 | (int) (Math.random() * 0xFFFFFF);
            int colorC = 0xFF000000 | (int) (Math.random() * 0xFFFFFF);

            shaderA = new LinearGradient(
                    0, 0, width, height,
                    new int[]{colorA, colorB, colorC},
                    new float[]{0f, 0.5f, 1f},
                    Shader.TileMode.REPEAT
            );
            paintA.setShader(shaderA);
        }

        // Shimmer translation
        float shimmerOffset = (float) Math.sin(currentTime * 0.002) * 20f;
        matrixA.setTranslate(shimmerOffset, 0);
        shaderA.setLocalMatrix(matrixA);

        int blockSize = 20; // Pixel block size
        int amplitude = 10; // Small pixel offset

        for (int y = 0; y < height; y += blockSize) {
            for (int x = 0; x < width; x += blockSize) {
                float offsetX = (float) Math.sin(currentTime * 0.001 + y * 0.05) * amplitude;
                float offsetY = (float) Math.cos(currentTime * 0.001 + x * 0.05) * amplitude;
                canvas.drawRect(
                        x + offsetX,
                        y + offsetY,
                        x + blockSize + offsetX,
                        y + blockSize + offsetY,
                        paintA
                );
            }
        }
    }

    private float[] generatePositions(int colorCount) {
        float[] positions = new float[colorCount];
        for (int i = 0; i < colorCount; i++) {
            positions[i] = (float) i / (colorCount - 1);
        }
        return positions;
    }

    /**
     * Interpolates between two colors based on a factor.
     *
     * @param colorStart The starting color.
     * @param colorEnd   The ending color.
     * @param factor     A value between 0 and 1 indicating the interpolation progress.
     * @return The interpolated color.
     */
    private int interpolateColor(int colorStart, int colorEnd, float factor) {
        int startA = (colorStart >> 24) & 0xFF;
        int startR = (colorStart >> 16) & 0xFF;
        int startG = (colorStart >> 8) & 0xFF;
        int startB = colorStart & 0xFF;

        int endA = (colorEnd >> 24) & 0xFF;
        int endR = (colorEnd >> 16) & 0xFF;
        int endG = (colorEnd >> 8) & 0xFF;
        int endB = colorEnd & 0xFF;

        int a = (int) (startA + (endA - startA) * factor);
        int r = (int) (startR + (endR - startR) * factor);
        int g = (int) (startG + (endG - startG) * factor);
        int b = (int) (startB + (endB - startB) * factor);

        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    // HSL to RGB converter for smooth color transitions
    private int hslToRgb(float h, float s, float l) {
        h = h % 360.0f;
        float c = (1 - Math.abs(2 * l - 1)) * s;
        float x = c * (1 - Math.abs((h / 60.0f) % 2 - 1));
        float m = l - c / 2;
        float r = 0, g = 0, b = 0;

        if (h < 60) {
            r = c;
            g = x;
        } else if (h < 120) {
            r = x;
            g = c;
        } else if (h < 180) {
            g = c;
            b = x;
        } else if (h < 240) {
            g = x;
            b = c;
        } else if (h < 300) {
            r = x;
            b = c;
        } else {
            r = c;
            b = x;
        }

        return Color.rgb(
                Math.round((r + m) * 255), Math.round((g + m) * 255), Math.round((b + m) * 255));
    }

    /**
     * Smoothly blends two colors based on progress (0.0 - 1.0)
     */
    private int blendColors(int color1, int color2, float progress) {
        int r = (int) (Color.red(color1) * (1 - progress) + Color.red(color2) * progress);
        int g = (int) (Color.green(color1) * (1 - progress) + Color.green(color2) * progress);
        int b = (int) (Color.blue(color1) * (1 - progress) + Color.blue(color2) * progress);
        return Color.rgb(r, g, b);
    }

    // Public method to set colors for Gradient A
    public void setColorsA(int[] colors) {
        colorsA = colors;
        updateShaders();
    }

    // Public method to set colors for Gradient B
    public void setColorsB(int[] colors) {
        colorsB = colors;
        updateShaders();
    }

    public void setColors(int[] newColorsA, int[] newColorsB) {
        colorsA = newColorsA;
        colorsB = newColorsB;
        invalidate(); // Redraw the view
    }

    private int clamp(int value) {
        return Math.max(0, Math.min(255, value));
    }

    private int resolveAttrColor(Context context) {
        TypedValue value = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.windowBackground, value, true);
        return value.data;
    }

    // Methods to customize rotation speeds
    public void setRotationSpeedA(float speed) {
        this.rotationSpeedA = speed;
    }

    public void setRotationSpeedB(float speed) {
        this.rotationSpeedB = speed;
    }

    public void setRotationSpeedMask(float speed) {
        this.rotationSpeedMask = speed;
    }

    public void setEnableSparkles(boolean enabled) {
        this.enableSparkles = enabled;
    }

    public void setEnableMistOverlay(boolean enabled) {
        this.enableMistOverlay = enabled;
    }

    public void setEnableTrailingEffect(boolean enabled) {
        this.enableTrailingEffect = enabled;
    }

    public void setEnableChromaticShift(boolean enabled) {
        this.enableChromaticShift = enabled;
    }

    public void setEnableStars(boolean enabled) {
        this.enableStars = enabled;
    }

    public String getAnimationType() {
        return animationType;
    }

    public void setAnimationType(AnimationType animationType) {
        if (this.currentAnimationType != animationType) {
            this.currentAnimationType = animationType;
            // Log.d(TAG, "Animation type changed to: " + animationType);
            // Reset some animation states if necessary for the new animation type
            // For example, reset time or angles.
            time = 0.0f;
            angleA = 0;
            angleB = 0;
            angleMask = 0;
            transitionStartTime = System.currentTimeMillis(); // Reset transition for color changes
            currentPaletteIndex = 0;

            // Re-initialize shaders as the new animation might require different ones
            invalidate(); // Request a redraw to show the new animation
        }
    }

    // *** NEW: Public method to set animation type from an integer ordinal ***
    public void setAnimationType(int animationTypeOrdinal) {
        if (animationTypeOrdinal >= 0 && animationTypeOrdinal < AnimationType.values().length) {
            setAnimationType(AnimationType.values()[animationTypeOrdinal]);
        } else {
            // Log.e(TAG,"Invalid animation type ordinal: " + animationTypeOrdinal + ". Must be between 0
            // and " + (AnimationType.values().length - 1));
            // Optionally set a default or throw an exception
            setAnimationType(AnimationType.ROTATION); // Default to ROTATION
        }
    }

    public enum AnimationType {
        ROTATION(0),
        ZOOM_ROTATION(1),
        SKEW(2),
        COLOR_CHANGE(3),
        COLOR_PULSE(4),
        SPLASH_COLOR_PULSE(5),
        CHANGELOG_COLOR_PULSE(6),
        RIPPLE(7),
        LIQUID_RIPPLE(8),
        RADAR_FLUID(9),
        SINE_WAVE(10),
        EXPERIMENTAL(11),
        PULSING_WAVE_WITH_PARTICLES(12),
        SHIMMERING_PIXELATED_WAVE(13),
        WAVE_DISTORTION(14),
        BUBBLE_GRADIENT(15),
        ADVANCED_WAVE_DISTORTION(16),
        ADVANCED_WAVE_DISTORTION_WIP(17),
        GLITCHY_WAVE_DISTORTION(18),
        FAST_DYNAMIC_FLUID(19),
        SPARKLING_GRADIENT(20);

        private final int ordinalValue;

        AnimationType(int ordinalValue) {
            this.ordinalValue = ordinalValue;
        }

        public int getOrdinalValue() {
            return ordinalValue;
        }
    }
}
