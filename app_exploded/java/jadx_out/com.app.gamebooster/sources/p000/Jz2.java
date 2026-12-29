package p000;

import com.speedchecker.android.sdk.Models.DebugCounters;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract /* synthetic */ class Jz2 {

    /* renamed from: a */
    public static final /* synthetic */ int[] f7547a;

    static {
        int[] iArr = new int[DebugCounters.Counter.values().length];
        f7547a = iArr;
        try {
            iArr[DebugCounters.Counter.DB_LOG_S.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7547a[DebugCounters.Counter.DB_LOG_PM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7547a[DebugCounters.Counter.DB_LOG_C.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7547a[DebugCounters.Counter.SENT_LOG_S.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f7547a[DebugCounters.Counter.SENT_LOG_PM.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f7547a[DebugCounters.Counter.SENT_LOG_C.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f7547a[DebugCounters.Counter.DB_CLEAR_LOG_S.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f7547a[DebugCounters.Counter.DB_CLEAR_LOG_C.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f7547a[DebugCounters.Counter.DB_CLEAR_LOG_PM.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
    }
}
