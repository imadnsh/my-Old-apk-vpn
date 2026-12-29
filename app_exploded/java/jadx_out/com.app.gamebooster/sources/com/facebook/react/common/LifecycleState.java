package com.facebook.react.common;

import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class LifecycleState {

    /* renamed from: a */
    public static final LifecycleState f26753a;

    /* renamed from: b */
    public static final LifecycleState f26754b;

    /* renamed from: c */
    public static final LifecycleState f26755c;

    /* renamed from: d */
    public static final /* synthetic */ LifecycleState[] f26756d;

    static {
        LifecycleState lifecycleState = new LifecycleState("BEFORE_CREATE", 0);
        f26753a = lifecycleState;
        LifecycleState lifecycleState2 = new LifecycleState("BEFORE_RESUME", 1);
        f26754b = lifecycleState2;
        LifecycleState lifecycleState3 = new LifecycleState("RESUMED", 2);
        f26755c = lifecycleState3;
        LifecycleState[] lifecycleStateArr = {lifecycleState, lifecycleState2, lifecycleState3};
        f26756d = lifecycleStateArr;
        LV1.m4405s(lifecycleStateArr);
    }

    public static LifecycleState valueOf(String str) {
        return (LifecycleState) Enum.valueOf(LifecycleState.class, str);
    }

    public static LifecycleState[] values() {
        return (LifecycleState[]) f26756d.clone();
    }
}
