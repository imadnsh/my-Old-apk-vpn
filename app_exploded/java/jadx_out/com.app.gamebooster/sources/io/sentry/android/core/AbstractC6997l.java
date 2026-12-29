package io.sentry.android.core;

import io.sentry.EnumC7361t2;

/* renamed from: io.sentry.android.core.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class AbstractC6997l {

    /* renamed from: a */
    public static final /* synthetic */ int[] f48128a;

    static {
        int[] iArr = new int[EnumC7361t2.values().length];
        f48128a = iArr;
        try {
            iArr[EnumC7361t2.INFO.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f48128a[EnumC7361t2.WARNING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f48128a[EnumC7361t2.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f48128a[EnumC7361t2.FATAL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f48128a[EnumC7361t2.DEBUG.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
