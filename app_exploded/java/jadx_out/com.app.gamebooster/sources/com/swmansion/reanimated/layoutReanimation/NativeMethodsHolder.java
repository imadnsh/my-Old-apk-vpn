package com.swmansion.reanimated.layoutReanimation;

import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface NativeMethodsHolder {
    void cancelAnimation(int i);

    void checkDuplicateSharedTag(int i, int i2);

    void clearAnimationConfig(int i);

    int findPrecedingViewTagForTransition(int i);

    int[] getSharedGroup(int i);

    boolean hasAnimation(int i, int i2);

    boolean isLayoutAnimationEnabled();

    boolean shouldAnimateExiting(int i, boolean z);

    void startAnimation(int i, int i2, HashMap<String, Object> hashMap);
}
