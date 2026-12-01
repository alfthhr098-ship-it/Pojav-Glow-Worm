package net.kdt.pojavlaunch.firefly.utils;

import android.app.Activity;
import android.os.Build;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;

/**
 * Asks the system to run the window at the highest refresh rate (up to 120 Hz) the panel offers.
 * Android cannot hard-lock a refresh rate; this is the strongest request an app is allowed to make.
 */
public final class FrostDisplay {
    private static final float TARGET_REFRESH_RATE = 120f;

    private FrostDisplay() {
    }

    @SuppressWarnings("deprecation")
    public static void requestHighRefresh(Activity activity) {
        try {
            Window window = activity.getWindow();
            Display display = Build.VERSION.SDK_INT >= Build.VERSION_CODES.R
                    ? activity.getDisplay()
                    : activity.getWindowManager().getDefaultDisplay();
            if (window == null || display == null) return;

            Display.Mode current = display.getMode();
            Display.Mode best = current;
            for (Display.Mode mode : display.getSupportedModes()) {
                boolean sameSize = mode.getPhysicalWidth() == current.getPhysicalWidth()
                        && mode.getPhysicalHeight() == current.getPhysicalHeight();
                if (sameSize
                        && mode.getRefreshRate() <= TARGET_REFRESH_RATE + 0.5f
                        && mode.getRefreshRate() > best.getRefreshRate()) {
                    best = mode;
                }
            }

            WindowManager.LayoutParams params = window.getAttributes();
            params.preferredDisplayModeId = best.getModeId();
            params.preferredRefreshRate = best.getRefreshRate();
            window.setAttributes(params);
        } catch (Throwable ignored) {
            // Never let a display quirk stop the launcher from opening.
        }
    }
}
