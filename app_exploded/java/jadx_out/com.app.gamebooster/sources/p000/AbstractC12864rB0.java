package p000;

import java.util.Collections;

/* renamed from: rB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC12864rB0 {

    /* renamed from: a */
    public static final C12481os0 f55997a;

    static {
        C12481os0 c12481os0 = new C12481os0(4);
        Collections.addAll(c12481os0, 2, 7, 4, 5);
        f55997a = c12481os0;
    }

    /* renamed from: a */
    public static final int m33777a(LJ1 lj1, F00 f00) {
        AbstractC10379bz0.m10865q(f00, "encodedImage");
        f00.m2053H();
        Integer valueOf = Integer.valueOf(f00.f3896d);
        C12481os0 c12481os0 = f55997a;
        int indexOf = c12481os0.indexOf(valueOf);
        if (indexOf < 0) {
            throw new IllegalArgumentException("Only accepts inverted exif orientations");
        }
        int i = lj1.f8623a;
        if (i == -1) {
            i = 0;
        } else if (i == -1) {
            throw new IllegalStateException("Rotation is set to use EXIF");
        }
        Object obj = c12481os0.get(((i / 90) + indexOf) % c12481os0.size());
        AbstractC10379bz0.m10864p(obj, "get(...)");
        return ((Number) obj).intValue();
    }

    /* renamed from: b */
    public static final int m33778b(LJ1 lj1, F00 f00) {
        AbstractC10379bz0.m10865q(lj1, "rotationOptions");
        AbstractC10379bz0.m10865q(f00, "encodedImage");
        int i = lj1.f8623a;
        int i2 = 0;
        if (i == -2) {
            return 0;
        }
        f00.m2053H();
        int i3 = f00.f3895c;
        if (i3 == 90 || i3 == 180 || i3 == 270) {
            f00.m2053H();
            i2 = f00.f3895c;
        }
        if (i == -1) {
            return i2;
        }
        if (i != -1) {
            return (i + i2) % 360;
        }
        throw new IllegalStateException("Rotation is set to use EXIF");
    }

    /* renamed from: c */
    public static final int m33779c(LJ1 lj1, FH1 fh1, F00 f00, boolean z) {
        int i;
        int i2;
        AbstractC10379bz0.m10865q(f00, "encodedImage");
        if (z && fh1 != null) {
            int m33778b = m33778b(lj1, f00);
            f00.m2053H();
            int m33777a = f55997a.contains(Integer.valueOf(f00.f3896d)) ? m33777a(lj1, f00) : 0;
            boolean z2 = m33778b == 90 || m33778b == 270 || m33777a == 5 || m33777a == 7;
            if (z2) {
                f00.m2053H();
                i = f00.f3898f;
            } else {
                f00.m2053H();
                i = f00.f3897e;
            }
            if (z2) {
                f00.m2053H();
                i2 = f00.f3897e;
            } else {
                f00.m2053H();
                i2 = f00.f3898f;
            }
            float f = i;
            float f2 = i2;
            float max = Math.max(fh1.f4131a / f, fh1.f4132b / f2);
            if (f * max > 2048.0f) {
                max = 2048.0f / f;
            }
            if (f2 * max > 2048.0f) {
                max = 2048.0f / f2;
            }
            int i3 = (int) ((max * 8) + 0.6666667f);
            if (i3 <= 8) {
                if (i3 < 1) {
                    return 1;
                }
                return i3;
            }
        }
        return 8;
    }
}
