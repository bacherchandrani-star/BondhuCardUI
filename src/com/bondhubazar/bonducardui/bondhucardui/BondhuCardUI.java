
package com.bondhubazar.bonducardui;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

import com.google.appinventor.components.annotations.*;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.*;

import java.util.WeakHashMap;

@DesignerComponent(
    version = 1,
    description = "Simple Common Card UI Extension",
    category = ComponentCategory.EXTENSION,
    nonVisible = true,
    iconName = ""
)
@SimpleObject(external = true)

public class BondhuCardUI extends AndroidNonvisibleComponent {

    private final Form form;

    private final WeakHashMap<View, GradientDrawable> cardMap =
        new WeakHashMap<>();

    private int defaultColor = Color.WHITE;
    private int defaultRadius = 12;
    private int defaultElevation = 4;

    public BondhuCardUI(ComponentContainer container) {
        super(container.$form());
        form = container.$form();
    }

    // DP কে Pixel-এ রূপান্তর
    private int dp(float value) {
        return (int) (value *
            form.getResources().getDisplayMetrics().density + 0.5f);
    }

    // Card-এর Drawable তৈরি
    private GradientDrawable createDrawable(
        int color, int radius, int strokeWidth, int strokeColor) {

        GradientDrawable drawable = new GradientDrawable();

        drawable.setShape(GradientDrawable.RECTANGLE);
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radius));

        if (strokeWidth > 0) {
            drawable.setStroke(dp(strokeWidth), strokeColor);
        }

        return drawable;
    }

    // Drawable পাওয়া বা নতুন তৈরি
    private GradientDrawable getDrawable(View view) {

        GradientDrawable drawable = cardMap.get(view);

        if (drawable == null) {
            drawable = createDrawable(
                defaultColor, defaultRadius, 0, Color.TRANSPARENT
            );

            cardMap.put(view, drawable);
        }

        return drawable;
    }

    // 1. VerticalArrangement-কে Card-এর মতো সাজানো
    @SimpleFunction(description =
        "Convert VerticalArrangement to Card UI")
    public void ConvertToCard(AndroidViewComponent arrangement) {

        if (arrangement == null) return;

        View view = arrangement.getView();

        GradientDrawable drawable = createDrawable(
            defaultColor,
            defaultRadius,
            0,
            Color.TRANSPARENT
        );

        cardMap.put(view, drawable);

        view.setBackground(drawable);
        view.setElevation(dp(defaultElevation));
        view.setClipToOutline(true);
    }

    // 2. Card Background Color
    @SimpleFunction(description =
        "Set Card Background Color")
    public void SetCardBackgroundColor(
        AndroidViewComponent arrangement, int color) {

        if (arrangement == null) return;

        View view = arrangement.getView();
        GradientDrawable drawable = getDrawable(view);

        drawable.setColor(color);
        view.invalidate();
    }

    // 3. Corner Radius
    @SimpleFunction(description =
        "Set Card Corner Radius in DP")
    public void SetCornerRadius(
        AndroidViewComponent arrangement, int radius) {

        if (arrangement == null) return;

        View view = arrangement.getView();
        GradientDrawable drawable = getDrawable(view);

        drawable.setCornerRadius(dp(radius));
        view.setClipToOutline(true);
        view.invalidate();
    }

    // 4. Shadow / Elevation
    @SimpleFunction(description =
        "Set Card Elevation in DP")
    public void SetCardElevation(
        AndroidViewComponent arrangement, int elevation) {

        if (arrangement == null) return;

        View view = arrangement.getView();
        view.setElevation(dp(elevation));
    }

    // 5. Border / Stroke
    @SimpleFunction(description =
        "Set Card Border Color and Width")
    public void SetCardStroke(
        AndroidViewComponent arrangement,
        int strokeWidth,
        int strokeColor) {

        if (arrangement == null) return;

        View view = arrangement.getView();
        GradientDrawable drawable = getDrawable(view);

        drawable.setStroke(dp(strokeWidth), strokeColor);
        view.invalidate();
    }

    // 6. Card Padding
    @SimpleFunction(description =
        "Set Card Padding in DP")
    public void SetCardPadding(
        AndroidViewComponent arrangement,
        int left,
        int top,
        int right,
        int bottom) {

        if (arrangement == null) return;

        View view = arrangement.getView();

        view.setPadding(
            dp(left),
            dp(top),
            dp(right),
            dp(bottom)
        );
    }

    // 7. Remove Card Shadow
    @SimpleFunction(description =
        "Remove Card Elevation")
    public void RemoveCardElevation(
        AndroidViewComponent arrangement) {

        if (arrangement == null) return;

        arrangement.getView().setElevation(0);
    }

    // 8. Reset Card Style
    @SimpleFunction(description =
        "Reset Card to Default Style")
    public void ResetCard(AndroidViewComponent arrangement) {

        if (arrangement == null) return;

        View view = arrangement.getView();

        GradientDrawable drawable = createDrawable(
            defaultColor,
            defaultRadius,
            0,
            Color.TRANSPARENT
        );

        cardMap.put(view, drawable);

        view.setBackground(drawable);
        view.setElevation(dp(defaultElevation));
        view.setClipToOutline(true);
    }
}
