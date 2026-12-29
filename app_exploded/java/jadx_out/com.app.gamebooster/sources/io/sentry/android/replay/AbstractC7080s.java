package io.sentry.android.replay;

/* renamed from: io.sentry.android.replay.s */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract /* synthetic */ class AbstractC7080s {

    /* renamed from: a */
    public static final /* synthetic */ int[] f48460a;

    static {
        int[] iArr = new int[EnumC7091t.values().length];
        try {
            iArr[EnumC7091t.INITIAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC7091t.STARTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC7091t.RESUMED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC7091t.PAUSED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC7091t.STOPPED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[EnumC7091t.CLOSED.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f48460a = iArr;
    }
}
