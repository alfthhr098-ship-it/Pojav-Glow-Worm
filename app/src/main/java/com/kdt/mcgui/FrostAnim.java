package com.kdt.mcgui;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/**
 * Small animation helpers shared by the FrostLauncher UI.
 * Everything here only touches transform/alpha properties, so it stays on the GPU render thread.
 */
public final class FrostAnim {
    private static final Interpolator STANDARD = new PathInterpolator(0.2f, 0f, 0f, 1f);
    private static final Interpolator EMPHASIZED_DECELERATE = new PathInterpolator(0.05f, 0.7f, 0.1f, 1f);

    private FrostAnim() {
    }

    /** Slight shrink while a control is held down, released with a soft ease. */
    public static void pressScale(View view, boolean pressed) {
        float target = pressed ? 0.965f : 1f;
        view.animate().cancel();
        view.animate()
                .scaleX(target)
                .scaleY(target)
                .setDuration(pressed ? 90 : 200)
                .setInterpolator(STANDARD)
                .start();
    }

    /** Fades views in one after another while sliding them in from the side. */
    public static void staggerIn(float offsetPx, long initialDelay, long step, View... views) {
        long delay = initialDelay;
        for (View view : views) {
            if (view == null) continue;
            view.setAlpha(0f);
            view.setTranslationX(offsetPx);
            view.animate()
                    .alpha(1f)
                    .translationX(0f)
                    .setStartDelay(delay)
                    .setDuration(360)
                    .setInterpolator(EMPHASIZED_DECELERATE)
                    .start();
            delay += step;
        }
    }

    /** Slow drifting light blobs behind the launcher. Pause it whenever the screen is not visible. */
    public static final class Ambient {
        private final ObjectAnimator[] mAnimators;
        private final View[] mViews;

        public Ambient(View... views) {
            mViews = views;
            mAnimators = new ObjectAnimator[views.length];
            for (int i = 0; i < views.length; i++) {
                View view = views[i];
                if (view == null) continue;
                float density = view.getResources().getDisplayMetrics().density;
                float sign = (i % 2 == 0) ? 1f : -1f;
                view.setLayerType(View.LAYER_TYPE_HARDWARE, null);
                ObjectAnimator animator = ObjectAnimator.ofPropertyValuesHolder(view,
                        PropertyValuesHolder.ofFloat(View.TRANSLATION_X, 0f, -sign * 70f * density),
                        PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, 0f, sign * 46f * density));
                animator.setDuration(11000L + i * 3500L);
                animator.setRepeatCount(ObjectAnimator.INFINITE);
                animator.setRepeatMode(ObjectAnimator.REVERSE);
                animator.setInterpolator(new AccelerateDecelerateInterpolator());
                mAnimators[i] = animator;
            }
        }

        public void start() {
            for (ObjectAnimator animator : mAnimators) {
                if (animator == null) continue;
                if (animator.isPaused()) animator.resume();
                else if (!animator.isStarted()) animator.start();
            }
        }

        public void pause() {
            for (ObjectAnimator animator : mAnimators) {
                if (animator != null && animator.isStarted() && !animator.isPaused()) animator.pause();
            }
        }

        public void stop() {
            for (int i = 0; i < mAnimators.length; i++) {
                if (mAnimators[i] != null) mAnimators[i].cancel();
                if (mViews[i] != null) mViews[i].setLayerType(View.LAYER_TYPE_NONE, null);
            }
        }
    }
}
