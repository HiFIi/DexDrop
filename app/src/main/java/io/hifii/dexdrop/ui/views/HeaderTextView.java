package io.hifii.dexdrop.ui.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;

import com.google.android.material.textview.MaterialTextView;

import io.hifii.dexdrop.R;
import io.hifii.dexdrop.utils.MaterialThemeUtils;

public class HeaderTextView extends MaterialTextView {

    public HeaderTextView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init(attrs);
    }

    public HeaderTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        isInEditMode();
        init(attrs);
    }

    public HeaderTextView(Context context) {
        super(context);
        isInEditMode();
        init(null);
    }

    public void setThemeColor(int color) {
        setTextColor(color);
    }

    public void updateHeaderTextColor() {
        TypedValue typedValue = new TypedValue();
        boolean found =
                getContext()
                        .getTheme()
                        .resolveAttribute(
                                MaterialThemeUtils.Attr.COLOR_NEUTRAL_6, // your dynamic theme attribute
                                typedValue,
                                true);

        if (found) {
            int color = typedValue.data;
        }
    }

    /**
     *
     */
    @SuppressLint("CustomViewStyleable")
    private void init(AttributeSet attrs) {
        if (null != attrs) {
            @SuppressWarnings("resource")
            TypedArray a = getContext().obtainStyledAttributes(attrs, R.styleable.MLandTextView);
            String fontName = a.getString(R.styleable.MLandTextView_fontName);
            boolean underline =
                    a.getBoolean(R.styleable.MLandTextView_underline, false); // Get underline attribute
            if (null != fontName) {
                Typeface myTypeface =
                        Typeface.createFromAsset(getContext().getAssets(), "font/" + fontName);
                setTypeface(myTypeface);
            }

            if (underline) {
                // Apply underline to the text if the attribute is true
                setPaintFlags(getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);
            }

            a.recycle();
        }
    }
}
