package p000;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: ME */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0821ME implements InterfaceC7744nX, InterfaceC12298nm1, InterfaceC8258um, YF0 {

    /* renamed from: a */
    public final C6454dm f9240a;

    /* renamed from: b */
    public final RectF f9241b;

    /* renamed from: c */
    public final C12926rd1 f9242c;

    /* renamed from: d */
    public final Matrix f9243d;

    /* renamed from: e */
    public final Path f9244e;

    /* renamed from: f */
    public final RectF f9245f;

    /* renamed from: g */
    public final String f9246g;

    /* renamed from: h */
    public final boolean f9247h;

    /* renamed from: i */
    public final ArrayList f9248i;

    /* renamed from: j */
    public final IU0 f9249j;

    /* renamed from: k */
    public ArrayList f9250k;

    /* renamed from: l */
    public final Fd2 f9251l;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0821ME(p000.IU0 r8, p000.AbstractC8526ym r9, p000.MS1 r10, p000.C13393uU0 r11) {
        /*
            r7 = this;
            java.lang.String r3 = r10.f9361a
            boolean r4 = r10.f9363c
            java.util.List r10 = r10.f9362b
            java.util.ArrayList r5 = new java.util.ArrayList
            int r0 = r10.size()
            r5.<init>(r0)
            r0 = 0
            r1 = r0
        L11:
            int r2 = r10.size()
            if (r1 >= r2) goto L29
            java.lang.Object r2 = r10.get(r1)
            YE r2 = (p000.InterfaceC1604YE) r2
            EE r2 = r2.mo4126a(r8, r11, r9)
            if (r2 == 0) goto L26
            r5.add(r2)
        L26:
            int r1 = r1 + 1
            goto L11
        L29:
            int r11 = r10.size()
            if (r0 >= r11) goto L43
            java.lang.Object r11 = r10.get(r0)
            YE r11 = (p000.InterfaceC1604YE) r11
            boolean r1 = r11 instanceof p000.C1302Tb
            if (r1 == 0) goto L40
            Tb r11 = (p000.C1302Tb) r11
        L3b:
            r0 = r7
            r1 = r8
            r2 = r9
            r6 = r11
            goto L45
        L40:
            int r0 = r0 + 1
            goto L29
        L43:
            r11 = 0
            goto L3b
        L45:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0821ME.<init>(IU0, ym, MS1, uU0):void");
    }

    @Override // p000.InterfaceC8258um
    /* renamed from: a */
    public final void mo1932a() {
        this.f9249j.invalidateSelf();
    }

    @Override // p000.InterfaceC0278EE
    /* renamed from: b */
    public final void mo1844b(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.f9248i;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            InterfaceC0278EE interfaceC0278EE = (InterfaceC0278EE) arrayList.get(size2);
            interfaceC0278EE.mo1844b(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(interfaceC0278EE);
        }
    }

    @Override // p000.YF0
    /* renamed from: c */
    public final void mo2628c(XF0 xf0, int i, ArrayList arrayList, XF0 xf02) {
        String str = this.f9246g;
        if (!xf0.m8173c(i, str) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            XF0 xf03 = new XF0(xf02);
            xf03.f17537a.add(str);
            if (xf0.m8171a(i, str)) {
                XF0 xf04 = new XF0(xf03);
                xf04.f17538b = this;
                arrayList.add(xf04);
            }
            xf02 = xf03;
        }
        if (!xf0.m8174d(i, str)) {
            return;
        }
        int m8172b = xf0.m8172b(i, str) + i;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.f9248i;
            if (i2 >= arrayList2.size()) {
                return;
            }
            InterfaceC0278EE interfaceC0278EE = (InterfaceC0278EE) arrayList2.get(i2);
            if (interfaceC0278EE instanceof YF0) {
                ((YF0) interfaceC0278EE).mo2628c(xf0, m8172b, arrayList, xf02);
            }
            i2++;
        }
    }

    @Override // p000.InterfaceC12298nm1
    /* renamed from: d */
    public final Path mo2629d() {
        Matrix matrix = this.f9243d;
        matrix.reset();
        Fd2 fd2 = this.f9251l;
        if (fd2 != null) {
            matrix.set(fd2.m2323e());
        }
        Path path = this.f9244e;
        path.reset();
        if (!this.f9247h) {
            ArrayList arrayList = this.f9248i;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                InterfaceC0278EE interfaceC0278EE = (InterfaceC0278EE) arrayList.get(size);
                if (interfaceC0278EE instanceof InterfaceC12298nm1) {
                    path.addPath(((InterfaceC12298nm1) interfaceC0278EE).mo2629d(), matrix);
                }
            }
        }
        return path;
    }

    @Override // p000.InterfaceC7744nX
    /* renamed from: e */
    public final void mo664e(RectF rectF, Matrix matrix, boolean z) {
        Matrix matrix2 = this.f9243d;
        matrix2.set(matrix);
        Fd2 fd2 = this.f9251l;
        if (fd2 != null) {
            matrix2.preConcat(fd2.m2323e());
        }
        RectF rectF2 = this.f9245f;
        rectF2.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        ArrayList arrayList = this.f9248i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            InterfaceC0278EE interfaceC0278EE = (InterfaceC0278EE) arrayList.get(size);
            if (interfaceC0278EE instanceof InterfaceC7744nX) {
                ((InterfaceC7744nX) interfaceC0278EE).mo664e(rectF2, matrix2, z);
                rectF.union(rectF2);
            }
        }
    }

    /* renamed from: f */
    public final List m4682f() {
        if (this.f9250k == null) {
            this.f9250k = new ArrayList();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.f9248i;
                if (i >= arrayList.size()) {
                    break;
                }
                InterfaceC0278EE interfaceC0278EE = (InterfaceC0278EE) arrayList.get(i);
                if (interfaceC0278EE instanceof InterfaceC12298nm1) {
                    this.f9250k.add((InterfaceC12298nm1) interfaceC0278EE);
                }
                i++;
            }
        }
        return this.f9250k;
    }

    @Override // p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        Fd2 fd2 = this.f9251l;
        if (fd2 != null) {
            fd2.m2321c(c9076Hw0, obj);
        }
    }

    @Override // p000.InterfaceC0278EE
    public final String getName() {
        throw null;
    }

    @Override // p000.InterfaceC7744nX
    /* renamed from: h */
    public final void mo2476h(Canvas canvas, Matrix matrix, int i, C0500HX c0500hx) {
        if (this.f9247h) {
            return;
        }
        Matrix matrix2 = this.f9243d;
        matrix2.set(matrix);
        Fd2 fd2 = this.f9251l;
        if (fd2 != null) {
            matrix2.preConcat(fd2.m2323e());
            i = (int) (((((fd2.f4423p == null ? 100 : ((Integer) r1.mo1903e()).intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        IU0 iu0 = this.f9249j;
        boolean z = (iu0.f6419u && m4683i() && i != 255) || (c0500hx != null && iu0.f6420v && m4683i());
        int i2 = z ? 255 : i;
        C12926rd1 c12926rd1 = this.f9242c;
        if (z) {
            RectF rectF = this.f9241b;
            rectF.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            mo664e(rectF, matrix, true);
            C6454dm c6454dm = this.f9240a;
            c6454dm.f43601b = i;
            if (c0500hx != null) {
                if (Color.alpha(c0500hx.f5834d) > 0) {
                    c6454dm.f43602c = c0500hx;
                } else {
                    c6454dm.f43602c = null;
                }
                c0500hx = null;
            } else {
                c6454dm.f43602c = null;
            }
            canvas = c12926rd1.m33852e(canvas, rectF, c6454dm);
        } else if (c0500hx != null) {
            C0500HX c0500hx2 = new C0500HX(c0500hx);
            c0500hx2.m3222b(i2);
            c0500hx = c0500hx2;
        }
        ArrayList arrayList = this.f9248i;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof InterfaceC7744nX) {
                ((InterfaceC7744nX) obj).mo2476h(canvas, matrix2, i2, c0500hx);
            }
        }
        if (z) {
            c12926rd1.m33851c();
        }
    }

    /* renamed from: i */
    public final boolean m4683i() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f9248i;
            if (i >= arrayList.size()) {
                return false;
            }
            if ((arrayList.get(i) instanceof InterfaceC7744nX) && (i2 = i2 + 1) >= 2) {
                return true;
            }
            i++;
        }
    }

    public C0821ME(IU0 iu0, AbstractC8526ym abstractC8526ym, String str, boolean z, ArrayList arrayList, C1302Tb c1302Tb) {
        this.f9240a = new C6454dm(13);
        this.f9241b = new RectF();
        this.f9242c = new C12926rd1();
        this.f9243d = new Matrix();
        this.f9244e = new Path();
        this.f9245f = new RectF();
        this.f9246g = str;
        this.f9249j = iu0;
        this.f9247h = z;
        this.f9248i = arrayList;
        if (c1302Tb != null) {
            Fd2 fd2 = new Fd2(c1302Tb);
            this.f9251l = fd2;
            fd2.m2319a(abstractC8526ym);
            fd2.m2320b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            InterfaceC0278EE interfaceC0278EE = (InterfaceC0278EE) arrayList.get(size);
            if (interfaceC0278EE instanceof InterfaceC8778Ci0) {
                arrayList2.add((InterfaceC8778Ci0) interfaceC0278EE);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((InterfaceC8778Ci0) arrayList2.get(size2)).mo1373f(arrayList.listIterator(arrayList.size()));
        }
    }
}
