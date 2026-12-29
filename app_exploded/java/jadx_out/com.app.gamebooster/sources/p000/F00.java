package p000;

import android.graphics.ColorSpace;
import java.io.Closeable;
import java.io.InputStream;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F00 implements Closeable {

    /* renamed from: a */
    public final C0025AN f3893a;

    /* renamed from: b */
    public C10845er0 f3894b = C10845er0.f44427c;

    /* renamed from: c */
    public int f3895c = -1;

    /* renamed from: d */
    public int f3896d = 0;

    /* renamed from: e */
    public int f3897e = -1;

    /* renamed from: f */
    public int f3898f = -1;

    /* renamed from: g */
    public int f3899g = 1;

    /* renamed from: h */
    public int f3900h = -1;

    /* renamed from: i */
    public C8464xs f3901i;

    /* renamed from: j */
    public ColorSpace f3902j;

    /* renamed from: k */
    public String f3903k;

    public F00(C0025AN c0025an) {
        if (!C0025AN.m160C(c0025an)) {
            throw new IllegalArgumentException();
        }
        this.f3893a = c0025an.clone();
    }

    /* renamed from: C */
    public static boolean m2047C(F00 f00) {
        return f00.f3895c >= 0 && f00.f3897e >= 0 && f00.f3898f >= 0;
    }

    /* renamed from: G */
    public static boolean m2048G(F00 f00) {
        return f00 != null && f00.m2052D();
    }

    /* renamed from: c */
    public static F00 m2049c(F00 f00) {
        F00 f002 = null;
        if (f00 == null) {
            return null;
        }
        C0025AN m163g = C0025AN.m163g(f00.f3893a);
        if (m163g != null) {
            try {
                f002 = new F00(m163g);
            } catch (Throwable th) {
                m163g.close();
                throw th;
            }
        }
        C0025AN.m164h(m163g);
        if (f002 != null) {
            f002.m2054g(f00);
        }
        return f002;
    }

    /* renamed from: e */
    public static void m2050e(F00 f00) {
        if (f00 != null) {
            f00.close();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:147|148|149|(2:151|(1:153)(2:154|(2:156|(2:158|(5:164|165|166|167|(1:169)))(2:173|(1:175)(1:176)))(2:177|(1:179))))|180|181|(0)) */
    /* JADX WARN: Removed duplicated region for block: B:169:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f3 A[Catch: IOException -> 0x022c, TryCatch #8 {IOException -> 0x022c, blocks: (B:29:0x0165, B:33:0x016f, B:106:0x0178, B:108:0x0181, B:59:0x01e2, B:63:0x01e8, B:69:0x021a, B:72:0x0221, B:75:0x0228, B:77:0x01f3, B:78:0x01f9, B:82:0x0201, B:84:0x020c, B:89:0x01b7, B:93:0x01c5, B:96:0x01d0, B:98:0x01d8, B:100:0x01dc, B:46:0x01a0), top: B:28:0x0165 }] */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2051A() {
        /*
            Method dump skipped, instructions count: 641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.F00.m2051A():void");
    }

    /* renamed from: D */
    public final synchronized boolean m2052D() {
        return C0025AN.m160C(this.f3893a);
    }

    /* renamed from: H */
    public final void m2053H() {
        if (this.f3897e < 0 || this.f3898f < 0) {
            m2051A();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C0025AN.m164h(this.f3893a);
    }

    /* renamed from: g */
    public final void m2054g(F00 f00) {
        f00.m2053H();
        this.f3894b = f00.f3894b;
        f00.m2053H();
        this.f3897e = f00.f3897e;
        f00.m2053H();
        this.f3898f = f00.f3898f;
        f00.m2053H();
        this.f3895c = f00.f3895c;
        f00.m2053H();
        this.f3896d = f00.f3896d;
        this.f3899g = f00.f3899g;
        this.f3900h = f00.m2057p();
        this.f3901i = f00.f3901i;
        f00.m2053H();
        this.f3902j = f00.f3902j;
    }

    /* renamed from: h */
    public final String m2055h() {
        C0025AN m163g = C0025AN.m163g(this.f3893a);
        if (m163g == null) {
            return "";
        }
        int min = Math.min(m2057p(), 10);
        byte[] bArr = new byte[min];
        try {
            ((C11607jZ0) m163g.m169p()).m31623i(0, bArr, 0, min);
            m163g.close();
            StringBuilder sb = new StringBuilder(min * 2);
            for (int i = 0; i < min; i++) {
                sb.append(String.format("%02X", Byte.valueOf(bArr[i])));
            }
            return sb.toString();
        } catch (Throwable th) {
            m163g.close();
            throw th;
        }
    }

    /* renamed from: i */
    public final InputStream m2056i() {
        C0025AN m163g = C0025AN.m163g(this.f3893a);
        if (m163g == null) {
            return null;
        }
        try {
            return new C12965rq1((C11607jZ0) m163g.m169p());
        } finally {
            m163g.close();
        }
    }

    /* renamed from: p */
    public final int m2057p() {
        C0025AN c0025an = this.f3893a;
        if (c0025an == null) {
            return this.f3900h;
        }
        c0025an.m169p();
        return ((C11607jZ0) c0025an.m169p()).m31624p();
    }
}
