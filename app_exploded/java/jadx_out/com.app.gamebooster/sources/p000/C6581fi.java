package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* renamed from: fi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C6581fi {

    /* renamed from: d */
    public final C1309Th f45129d;

    /* renamed from: a */
    public CX1 f45126a = null;

    /* renamed from: b */
    public float f45127b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: c */
    public final ArrayList f45128c = new ArrayList();

    /* renamed from: e */
    public boolean f45130e = false;

    public C6581fi(C0495HS c0495hs) {
        this.f45129d = new C1309Th(this, c0495hs);
    }

    /* renamed from: a */
    public final void m29520a(GO0 go0, int i) {
        this.f45129d.m7064g(go0.m2585j(i), 1.0f);
        this.f45129d.m7064g(go0.m2585j(i), -1.0f);
    }

    /* renamed from: b */
    public final void m29521b(CX1 cx1, CX1 cx12, CX1 cx13, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f45127b = i;
        }
        if (z) {
            this.f45129d.m7064g(cx1, 1.0f);
            this.f45129d.m7064g(cx12, -1.0f);
            this.f45129d.m7064g(cx13, -1.0f);
        } else {
            this.f45129d.m7064g(cx1, -1.0f);
            this.f45129d.m7064g(cx12, 1.0f);
            this.f45129d.m7064g(cx13, 1.0f);
        }
    }

    /* renamed from: c */
    public final void m29522c(CX1 cx1, CX1 cx12, CX1 cx13, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f45127b = i;
        }
        if (z) {
            this.f45129d.m7064g(cx1, 1.0f);
            this.f45129d.m7064g(cx12, -1.0f);
            this.f45129d.m7064g(cx13, 1.0f);
        } else {
            this.f45129d.m7064g(cx1, -1.0f);
            this.f45129d.m7064g(cx12, 1.0f);
            this.f45129d.m7064g(cx13, -1.0f);
        }
    }

    /* renamed from: d */
    public CX1 mo28615d(boolean[] zArr) {
        return m29523f(zArr, null);
    }

    /* renamed from: e */
    public boolean mo28616e() {
        return this.f45126a == null && this.f45127b == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.f45129d.m7061d() == 0;
    }

    /* renamed from: f */
    public final CX1 m29523f(boolean[] zArr, CX1 cx1) {
        int i;
        int m7061d = this.f45129d.m7061d();
        CX1 cx12 = null;
        float f = 0.0f;
        for (int i2 = 0; i2 < m7061d; i2++) {
            float m7063f = this.f45129d.m7063f(i2);
            if (m7063f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                CX1 m7062e = this.f45129d.m7062e(i2);
                if ((zArr == null || !zArr[m7062e.f1985b]) && m7062e != cx1 && (((i = m7062e.f1995l) == 3 || i == 4) && m7063f < f)) {
                    f = m7063f;
                    cx12 = m7062e;
                }
            }
        }
        return cx12;
    }

    /* renamed from: g */
    public final void m29524g(CX1 cx1) {
        CX1 cx12 = this.f45126a;
        if (cx12 != null) {
            this.f45129d.m7064g(cx12, -1.0f);
            this.f45126a.f1986c = -1;
            this.f45126a = null;
        }
        float m7065h = this.f45129d.m7065h(cx1, true) * (-1.0f);
        this.f45126a = cx1;
        if (m7065h == 1.0f) {
            return;
        }
        this.f45127b /= m7065h;
        C1309Th c1309Th = this.f45129d;
        int i = c1309Th.f14915h;
        for (int i2 = 0; i != -1 && i2 < c1309Th.f14908a; i2++) {
            float[] fArr = c1309Th.f14914g;
            fArr[i] = fArr[i] / m7065h;
            i = c1309Th.f14913f[i];
        }
    }

    /* renamed from: h */
    public final void m29525h(GO0 go0, CX1 cx1, boolean z) {
        if (cx1.f1989f) {
            float m7060c = this.f45129d.m7060c(cx1);
            this.f45127b = (cx1.f1988e * m7060c) + this.f45127b;
            this.f45129d.m7065h(cx1, z);
            if (z) {
                cx1.m1231b(this);
            }
            if (this.f45129d.m7061d() == 0) {
                this.f45130e = true;
                go0.f4932b = true;
            }
        }
    }

    /* renamed from: i */
    public void mo28617i(GO0 go0, C6581fi c6581fi, boolean z) {
        C1309Th c1309Th = this.f45129d;
        c1309Th.getClass();
        float m7060c = c1309Th.m7060c(c6581fi.f45126a);
        c1309Th.m7065h(c6581fi.f45126a, z);
        C1309Th c1309Th2 = c6581fi.f45129d;
        int m7061d = c1309Th2.m7061d();
        for (int i = 0; i < m7061d; i++) {
            CX1 m7062e = c1309Th2.m7062e(i);
            c1309Th.m7058a(m7062e, c1309Th2.m7060c(m7062e) * m7060c, z);
        }
        this.f45127b = (c6581fi.f45127b * m7060c) + this.f45127b;
        if (z) {
            c6581fi.f45126a.m1231b(this);
        }
        if (this.f45126a == null || this.f45129d.m7061d() != 0) {
            return;
        }
        this.f45130e = true;
        go0.f4932b = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r10 = this;
            CX1 r0 = r10.f45126a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L17
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            CX1 r1 = r10.f45126a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L17:
            java.lang.String r1 = " = "
            java.lang.String r0 = p000.AbstractC0804Lz.m4593j(r0, r1)
            float r1 = r10.f45127b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L35
            java.lang.StringBuilder r0 = p000.AbstractC8323vk.m35205p(r0)
            float r1 = r10.f45127b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = r4
            goto L36
        L35:
            r1 = r3
        L36:
            Th r5 = r10.f45129d
            int r5 = r5.m7061d()
        L3c:
            if (r3 >= r5) goto L9c
            Th r6 = r10.f45129d
            CX1 r6 = r6.m7062e(r3)
            if (r6 != 0) goto L47
            goto L99
        L47:
            Th r7 = r10.f45129d
            float r7 = r7.m7063f(r3)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L52
            goto L99
        L52:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L66
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L76
            java.lang.String r1 = "- "
            java.lang.String r0 = p000.AbstractC0804Lz.m4593j(r0, r1)
        L64:
            float r7 = r7 * r9
            goto L76
        L66:
            if (r8 <= 0) goto L6f
            java.lang.String r1 = " + "
            java.lang.String r0 = p000.AbstractC0804Lz.m4593j(r0, r1)
            goto L76
        L6f:
            java.lang.String r1 = " - "
            java.lang.String r0 = p000.AbstractC0804Lz.m4593j(r0, r1)
            goto L64
        L76:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L81
            java.lang.String r0 = p000.AbstractC0804Lz.m4593j(r0, r6)
            goto L98
        L81:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L98:
            r1 = r4
        L99:
            int r3 = r3 + 1
            goto L3c
        L9c:
            if (r1 != 0) goto La4
            java.lang.String r1 = "0.0"
            java.lang.String r0 = p000.AbstractC0804Lz.m4593j(r0, r1)
        La4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6581fi.toString():java.lang.String");
    }
}
