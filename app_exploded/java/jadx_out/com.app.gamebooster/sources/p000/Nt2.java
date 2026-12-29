package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class Nt2 {
    /* renamed from: a */
    public static Integer m5054a(int i) {
        if (((i < 0 || i > 31) ? null : Integer.valueOf(i)) == null) {
            return null;
        }
        return Integer.valueOf((i * 2) - 113);
    }

    /* renamed from: b */
    public static Integer m5055b(int i) {
        if (i < 0 || i > 7) {
            return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: c */
    public static Integer m5056c(int i) {
        if (i < -113 || i > -51) {
            return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: d */
    public static Integer m5057d(int i) {
        if (i < 0 || i > 4) {
            return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: e */
    public static Integer m5058e(int i) {
        if (i < 0 || i > 219) {
            return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: f */
    public static int m5059f(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        if (i == 512) {
            return 9;
        }
        throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "type needs to be >= FIRST and <= LAST, type="));
    }
}
