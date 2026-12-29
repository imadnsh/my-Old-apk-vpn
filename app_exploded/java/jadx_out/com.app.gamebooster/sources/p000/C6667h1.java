package p000;

/* renamed from: h1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6667h1 {
    /* renamed from: a */
    public static void m29973a(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder m2533o = GD0.m2533o(i, "startIndex: ", i2, ", endIndex: ", ", size: ");
            m2533o.append(i3);
            throw new IndexOutOfBoundsException(m2533o.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(GD0.m2524f(i, "startIndex: ", i2, " > endIndex: "));
        }
    }

    /* renamed from: b */
    public static void m29974b(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(GD0.m2524f(i, "index: ", i2, ", size: "));
        }
    }

    /* renamed from: c */
    public static void m29975c(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(GD0.m2524f(i, "index: ", i2, ", size: "));
        }
    }

    /* renamed from: d */
    public static void m29976d(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder m2533o = GD0.m2533o(i, "fromIndex: ", i2, ", toIndex: ", ", size: ");
            m2533o.append(i3);
            throw new IndexOutOfBoundsException(m2533o.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(GD0.m2524f(i, "fromIndex: ", i2, " > toIndex: "));
        }
    }

    /* renamed from: e */
    public static int m29977e(int i, int i2) {
        int i3 = i + (i >> 1);
        if (i3 - i2 < 0) {
            i3 = i2;
        }
        return i3 - 2147483639 > 0 ? i2 > 2147483639 ? Integer.MAX_VALUE : 2147483639 : i3;
    }
}
