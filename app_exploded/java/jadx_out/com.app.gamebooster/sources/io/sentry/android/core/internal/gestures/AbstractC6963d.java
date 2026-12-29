package io.sentry.android.core.internal.gestures;

/* renamed from: io.sentry.android.core.internal.gestures.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class AbstractC6963d {

    /* renamed from: a */
    public static final /* synthetic */ int[] f47990a;

    static {
        int[] iArr = new int[EnumC6964e.values().length];
        f47990a = iArr;
        try {
            iArr[EnumC6964e.Click.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f47990a[EnumC6964e.Scroll.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f47990a[EnumC6964e.Swipe.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f47990a[EnumC6964e.Unknown.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
