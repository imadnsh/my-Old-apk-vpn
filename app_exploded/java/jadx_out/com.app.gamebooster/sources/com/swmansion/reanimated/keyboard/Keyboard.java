package com.swmansion.reanimated.keyboard;

import p000.AbstractC13263th0;
import p000.Qt2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Keyboard {
    private static final int CONTENT_TYPE_MASK = 8;
    private static final int SYSTEM_BAR_TYPE_MASK = 519;
    private KeyboardState mState = KeyboardState.UNKNOWN;
    private int mHeight = 0;
    private int mActiveTransitionCounter = 0;

    public int getHeight() {
        return this.mHeight;
    }

    public KeyboardState getState() {
        return this.mState;
    }

    public void onAnimationEnd() {
        int i = this.mActiveTransitionCounter - 1;
        this.mActiveTransitionCounter = i;
        if (i == 0) {
            this.mState = this.mHeight <= 0 ? KeyboardState.CLOSED : KeyboardState.OPEN;
        }
    }

    public void onAnimationStart() {
        int i = this.mActiveTransitionCounter;
        if (i > 0) {
            KeyboardState keyboardState = this.mState;
            KeyboardState keyboardState2 = KeyboardState.OPENING;
            if (keyboardState == keyboardState2) {
                keyboardState2 = KeyboardState.CLOSING;
            }
            this.mState = keyboardState2;
        } else {
            this.mState = this.mHeight <= 0 ? KeyboardState.OPENING : KeyboardState.CLOSING;
        }
        this.mActiveTransitionCounter = i + 1;
    }

    public void updateHeight(Qt2 qt2, boolean z) {
        int i;
        int i2 = qt2.f12764a.mo2445g(CONTENT_TYPE_MASK).f14255d;
        if (z) {
            i = 0;
        } else {
            i = qt2.f12764a.mo2445g(SYSTEM_BAR_TYPE_MASK).f14255d;
        }
        int m34702W = (int) AbstractC13263th0.m34702W(Math.max(0, i2 - i));
        if (m34702W > 0 || this.mState != KeyboardState.OPEN) {
            this.mHeight = m34702W;
        }
    }
}
