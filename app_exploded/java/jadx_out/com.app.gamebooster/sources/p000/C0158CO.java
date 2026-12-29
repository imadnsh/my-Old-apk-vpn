package p000;

/* renamed from: CO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0158CO {

    /* renamed from: b */
    public static final byte[] f1827b = {-1, -40, -1};

    /* renamed from: c */
    public static final int f1828c = 3;

    /* renamed from: d */
    public static final byte[] f1829d = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* renamed from: e */
    public static final int f1830e = 8;

    /* renamed from: f */
    public static final byte[] f1831f = AbstractC1676ZI.m8928g("GIF87a");

    /* renamed from: g */
    public static final byte[] f1832g = AbstractC1676ZI.m8928g("GIF89a");

    /* renamed from: h */
    public static final byte[] f1833h;

    /* renamed from: i */
    public static final int f1834i;

    /* renamed from: j */
    public static final byte[] f1835j;

    /* renamed from: k */
    public static final int f1836k;

    /* renamed from: l */
    public static final byte[] f1837l;

    /* renamed from: m */
    public static final byte[][] f1838m;

    /* renamed from: n */
    public static final byte[] f1839n;

    /* renamed from: o */
    public static final byte[] f1840o;

    /* renamed from: p */
    public static final int f1841p;

    /* renamed from: q */
    public static final byte[] f1842q;

    /* renamed from: r */
    public static final byte[] f1843r;

    /* renamed from: s */
    public static final byte[] f1844s;

    /* renamed from: a */
    public final int f1845a;

    static {
        byte[] m8928g = AbstractC1676ZI.m8928g("BM");
        f1833h = m8928g;
        f1834i = m8928g.length;
        f1835j = new byte[]{0, 0, 1, 0};
        f1836k = 4;
        f1837l = AbstractC1676ZI.m8928g("ftyp");
        f1838m = new byte[][]{AbstractC1676ZI.m8928g("heic"), AbstractC1676ZI.m8928g("heix"), AbstractC1676ZI.m8928g("hevc"), AbstractC1676ZI.m8928g("hevx"), AbstractC1676ZI.m8928g("mif1"), AbstractC1676ZI.m8928g("msf1")};
        f1839n = new byte[]{73, 73, 42, 0};
        f1840o = new byte[]{77, 77, 0, 42};
        f1841p = 4;
        f1842q = new byte[]{3, 0, 8, 0};
        f1843r = AbstractC1676ZI.m8928g("ftyp");
        f1844s = AbstractC1676ZI.m8928g("avif");
    }

    public C0158CO() {
        Integer num;
        Integer[] numArr = {21, 20, Integer.valueOf(f1828c), Integer.valueOf(f1830e), 6, Integer.valueOf(f1834i), Integer.valueOf(f1836k), 12, 4, 12};
        if (numArr.length == 0) {
            num = null;
        } else {
            Integer num2 = numArr[0];
            int i = 1;
            int length = numArr.length - 1;
            if (1 <= length) {
                while (true) {
                    Integer num3 = numArr[i];
                    num2 = num2.compareTo(num3) < 0 ? num3 : num2;
                    if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            num = num2;
        }
        if (num == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f1845a = num.intValue();
    }
}
