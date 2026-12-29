package io.sentry.android.core;

import io.sentry.EnumC6853S;

/* renamed from: io.sentry.android.core.z */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class AbstractC7034z {

    /* renamed from: a */
    public static final /* synthetic */ int[] f48289a;

    static {
        int[] iArr = new int[EnumC6853S.values().length];
        f48289a = iArr;
        try {
            iArr[EnumC6853S.CONNECTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f48289a[EnumC6853S.UNKNOWN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f48289a[EnumC6853S.NO_PERMISSION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
