package io.sentry.android.core;

import io.sentry.EnumC6853S;

/* renamed from: io.sentry.android.core.X */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class AbstractC6930X {

    /* renamed from: a */
    public static final /* synthetic */ int[] f47843a;

    static {
        int[] iArr = new int[EnumC6853S.values().length];
        f47843a = iArr;
        try {
            iArr[EnumC6853S.DISCONNECTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f47843a[EnumC6853S.CONNECTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
