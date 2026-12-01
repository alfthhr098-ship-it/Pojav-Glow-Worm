package com.kdt.mcgui;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;

import net.kdt.pojavlaunch.firefly.R;

public class MineEditText extends androidx.appcompat.widget.AppCompatEditText {
    public MineEditText(Context ctx) {
        super(ctx);
        init();
    }

    public MineEditText(Context ctx, AttributeSet attrs) {
        super(ctx, attrs);
        init();
    }

    public void init() {
        float density = getResources().getDisplayMetrics().density;
        setBackgroundResource(R.drawable.frost_input_bg);
        setPadding((int) (12 * density), (int) (6 * density), (int) (12 * density), (int) (6 * density));
        setTextColor(Color.WHITE);
        setHintTextColor(0x99C9F6FF);
    }
}
