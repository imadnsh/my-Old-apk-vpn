package p000;

/* renamed from: Wf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract /* synthetic */ class AbstractC9853Wf1 {

    /* renamed from: a */
    public static final /* synthetic */ int[] f17096a;

    static {
        int[] iArr = new int[P20.values().length];
        try {
            iArr[P20.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[P20.FAIL_UNAUTHORIZED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[P20.FAIL_NORETRY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[P20.FAIL_CONFLICT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[P20.SUCCESS_STARTING_ONLY.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[P20.FAIL_RETRY.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[P20.FAIL_PAUSE_OPREPO.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f17096a = iArr;
    }
}
