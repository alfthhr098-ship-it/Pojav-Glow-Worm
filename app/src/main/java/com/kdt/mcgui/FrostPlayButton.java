package com.kdt.mcgui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;

import net.kdt.pojavlaunch.firefly.R;

/** The big white "play" button of the launcher home screen. */
public class FrostPlayButton extends MineButton {

    public FrostPlayButton(Context ctx) {
        this(ctx, null);
    }

    public FrostPlayButton(Context ctx, AttributeSet attrs) {
        super(ctx, attrs);
        setBackgroundResource(R.drawable.frost_play_bg);
        setTextColor(ctx.getColor(R.color.frost_ink));
        setLetterSpacing(0.08f);
        setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
    }
}
