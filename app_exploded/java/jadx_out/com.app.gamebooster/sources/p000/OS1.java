package p000;

import android.graphics.Path;
import android.graphics.PointF;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OS1 extends AbstractC8458xm {

    /* renamed from: i */
    public final HS1 f10901i;

    /* renamed from: j */
    public final Path f10902j;

    /* renamed from: k */
    public Path f10903k;

    /* renamed from: l */
    public Path f10904l;

    /* renamed from: m */
    public ArrayList f10905m;

    public OS1(List list) {
        super(list);
        this.f10901i = new HS1();
        this.f10902j = new Path();
    }

    @Override // p000.AbstractC8458xm
    /* renamed from: f */
    public final Object mo1904f(RG0 rg0, float f) {
        HS1 hs1;
        HS1 hs12;
        int i;
        int i2;
        ArrayList arrayList;
        PointF pointF;
        HS1 hs13;
        HS1 hs14;
        HS1 hs15;
        HS1 hs16;
        HS1 hs17 = (HS1) rg0.f12990b;
        HS1 hs18 = (HS1) rg0.f12991c;
        HS1 hs19 = hs18 == null ? hs17 : hs18;
        HS1 hs110 = this.f10901i;
        ArrayList arrayList2 = hs110.f5797a;
        if (hs110.f5798b == null) {
            hs110.f5798b = new PointF();
        }
        boolean z = hs17.f5799c;
        ArrayList arrayList3 = hs17.f5797a;
        boolean z2 = true;
        hs110.f5799c = z || hs19.f5799c;
        int size = arrayList3.size();
        ArrayList arrayList4 = hs19.f5797a;
        if (size != arrayList4.size()) {
            AS0.m177b("Curves must have the same number of control points. Shape 1: " + arrayList3.size() + "\tShape 2: " + arrayList4.size());
        }
        int min = Math.min(arrayList3.size(), arrayList4.size());
        if (arrayList2.size() < min) {
            for (int size2 = arrayList2.size(); size2 < min; size2++) {
                arrayList2.add(new C1219SH());
            }
        } else if (arrayList2.size() > min) {
            for (int size3 = arrayList2.size() - 1; size3 >= min; size3--) {
                arrayList2.remove(arrayList2.size() - 1);
            }
        }
        PointF pointF2 = hs17.f5798b;
        PointF pointF3 = hs19.f5798b;
        hs110.m3194a(AbstractC14135z01.m36263f(pointF2.x, pointF3.x, f), AbstractC14135z01.m36263f(pointF2.y, pointF3.y, f));
        int size4 = arrayList2.size() - 1;
        while (size4 >= 0) {
            C1219SH c1219sh = (C1219SH) arrayList3.get(size4);
            C1219SH c1219sh2 = (C1219SH) arrayList4.get(size4);
            PointF pointF4 = c1219sh.f13765a;
            PointF pointF5 = c1219sh.f13766b;
            PointF pointF6 = c1219sh.f13767c;
            boolean z3 = z2;
            PointF pointF7 = c1219sh2.f13765a;
            PointF pointF8 = c1219sh2.f13766b;
            PointF pointF9 = c1219sh2.f13767c;
            ((C1219SH) arrayList2.get(size4)).f13765a.set(AbstractC14135z01.m36263f(pointF4.x, pointF7.x, f), AbstractC14135z01.m36263f(pointF4.y, pointF7.y, f));
            ((C1219SH) arrayList2.get(size4)).f13766b.set(AbstractC14135z01.m36263f(pointF5.x, pointF8.x, f), AbstractC14135z01.m36263f(pointF5.y, pointF8.y, f));
            ((C1219SH) arrayList2.get(size4)).f13767c.set(AbstractC14135z01.m36263f(pointF6.x, pointF9.x, f), AbstractC14135z01.m36263f(pointF6.y, pointF9.y, f));
            size4--;
            z2 = z3;
            arrayList3 = arrayList3;
            hs110 = hs110;
            arrayList4 = arrayList4;
        }
        HS1 hs111 = hs110;
        boolean z4 = z2;
        ArrayList arrayList5 = this.f10905m;
        if (arrayList5 != null) {
            int size5 = arrayList5.size() - 1;
            hs1 = hs111;
            while (true) {
                ArrayList arrayList6 = hs1.f5797a;
                if (size5 < 0) {
                    break;
                }
                WJ1 wj1 = (WJ1) this.f10905m.get(size5);
                wj1.getClass();
                if (arrayList6.size() > 2) {
                    float floatValue = ((Float) wj1.f16847b.mo1903e()).floatValue();
                    if (floatValue != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        boolean z5 = hs1.f5799c;
                        int size6 = arrayList6.size() - 1;
                        int i3 = 0;
                        while (size6 >= 0) {
                            C1219SH c1219sh3 = (C1219SH) arrayList6.get(size6);
                            C1219SH c1219sh4 = (C1219SH) arrayList6.get(WJ1.m7903c(size6 - 1, arrayList6.size()));
                            PointF pointF10 = (size6 != 0 || z5) ? c1219sh4.f13767c : hs1.f5798b;
                            int i4 = size5;
                            i3 = (((size6 != 0 || z5) ? c1219sh4.f13766b : pointF10).equals(pointF10) && c1219sh3.f13765a.equals(pointF10) && !((hs1.f5799c || (size6 != 0 && size6 != arrayList6.size() + (-1))) ? false : z4)) ? i3 + 2 : i3 + 1;
                            size6--;
                            size5 = i4;
                        }
                        i = size5;
                        HS1 hs112 = wj1.f16848c;
                        if (hs112 == null || hs112.f5797a.size() != i3) {
                            ArrayList arrayList7 = new ArrayList(i3);
                            for (int i5 = 0; i5 < i3; i5++) {
                                arrayList7.add(new C1219SH());
                            }
                            i2 = 0;
                            wj1.f16848c = new HS1(new PointF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), false, arrayList7);
                        } else {
                            i2 = 0;
                        }
                        HS1 hs113 = wj1.f16848c;
                        hs113.f5799c = z5;
                        PointF pointF11 = hs1.f5798b;
                        hs113.m3194a(pointF11.x, pointF11.y);
                        ArrayList arrayList8 = hs113.f5797a;
                        boolean z6 = hs1.f5799c;
                        int i6 = i2;
                        int i7 = i6;
                        while (i6 < arrayList6.size()) {
                            C1219SH c1219sh5 = (C1219SH) arrayList6.get(i6);
                            C1219SH c1219sh6 = (C1219SH) arrayList6.get(WJ1.m7903c(i6 - 1, arrayList6.size()));
                            C1219SH c1219sh7 = (C1219SH) arrayList6.get(WJ1.m7903c(i6 - 2, arrayList6.size()));
                            PointF pointF12 = (i6 != 0 || z6) ? c1219sh6.f13767c : hs1.f5798b;
                            if (i6 != 0 || z6) {
                                arrayList = arrayList6;
                                pointF = c1219sh6.f13766b;
                            } else {
                                arrayList = arrayList6;
                                pointF = pointF12;
                            }
                            float f2 = floatValue;
                            PointF pointF13 = c1219sh5.f13765a;
                            PointF pointF14 = c1219sh7.f13767c;
                            boolean z7 = z6;
                            PointF pointF15 = c1219sh5.f13767c;
                            boolean z8 = (hs1.f5799c || !(i6 == 0 || i6 == arrayList.size() + (-1))) ? false : z4;
                            if (pointF.equals(pointF12) && pointF13.equals(pointF12) && !z8) {
                                float f3 = pointF12.x;
                                float f4 = f3 - pointF14.x;
                                float f5 = pointF12.y;
                                float f6 = f5 - pointF14.y;
                                float f7 = pointF15.x - f3;
                                float f8 = pointF15.y - f5;
                                hs13 = hs17;
                                hs14 = hs18;
                                double d = f4;
                                HS1 hs114 = hs113;
                                HS1 hs115 = hs1;
                                float hypot = (float) Math.hypot(d, f6);
                                float hypot2 = (float) Math.hypot(f7, f8);
                                float min2 = Math.min(f2 / hypot, 0.5f);
                                float min3 = Math.min(f2 / hypot2, 0.5f);
                                float f9 = pointF12.x;
                                float m4586c = AbstractC0804Lz.m4586c(pointF14.x, f9, min2, f9);
                                float f10 = pointF12.y;
                                float m4586c2 = AbstractC0804Lz.m4586c(pointF14.y, f10, min2, f10);
                                float m4586c3 = AbstractC0804Lz.m4586c(pointF15.x, f9, min3, f9);
                                float m4586c4 = AbstractC0804Lz.m4586c(pointF15.y, f10, min3, f10);
                                float f11 = m4586c - ((m4586c - f9) * 0.5519f);
                                float f12 = m4586c2 - ((m4586c2 - f10) * 0.5519f);
                                float f13 = m4586c3 - ((m4586c3 - f9) * 0.5519f);
                                float f14 = m4586c4 - ((m4586c4 - f10) * 0.5519f);
                                C1219SH c1219sh8 = (C1219SH) arrayList8.get(WJ1.m7903c(i7 - 1, arrayList8.size()));
                                C1219SH c1219sh9 = (C1219SH) arrayList8.get(i7);
                                hs16 = hs115;
                                c1219sh8.f13766b.set(m4586c, m4586c2);
                                c1219sh8.f13767c.set(m4586c, m4586c2);
                                hs15 = hs114;
                                if (i6 == 0) {
                                    hs15.m3194a(m4586c, m4586c2);
                                }
                                c1219sh9.f13765a.set(f11, f12);
                                C1219SH c1219sh10 = (C1219SH) arrayList8.get(i7 + 1);
                                c1219sh9.f13766b.set(f13, f14);
                                c1219sh9.f13767c.set(m4586c3, m4586c4);
                                c1219sh10.f13765a.set(m4586c3, m4586c4);
                                i7 += 2;
                            } else {
                                hs13 = hs17;
                                hs14 = hs18;
                                hs15 = hs113;
                                hs16 = hs1;
                                C1219SH c1219sh11 = (C1219SH) arrayList8.get(WJ1.m7903c(i7 - 1, arrayList8.size()));
                                C1219SH c1219sh12 = (C1219SH) arrayList8.get(i7);
                                PointF pointF16 = c1219sh6.f13766b;
                                c1219sh11.f13766b.set(pointF16.x, pointF16.y);
                                PointF pointF17 = c1219sh6.f13767c;
                                c1219sh11.f13767c.set(pointF17.x, pointF17.y);
                                PointF pointF18 = c1219sh5.f13765a;
                                c1219sh12.f13765a.set(pointF18.x, pointF18.y);
                                i7++;
                            }
                            i6++;
                            hs113 = hs15;
                            hs17 = hs13;
                            arrayList6 = arrayList;
                            floatValue = f2;
                            z6 = z7;
                            hs18 = hs14;
                            hs1 = hs16;
                        }
                        hs1 = hs113;
                        size5 = i - 1;
                        hs17 = hs17;
                        hs18 = hs18;
                    }
                }
                i = size5;
                size5 = i - 1;
                hs17 = hs17;
                hs18 = hs18;
            }
        } else {
            hs1 = hs111;
        }
        HS1 hs116 = hs17;
        HS1 hs117 = hs18;
        Path path = this.f10902j;
        AbstractC14135z01.m36262e(hs1, path);
        if (this.f60589e == null) {
            return path;
        }
        if (this.f10903k == null) {
            this.f10903k = new Path();
            this.f10904l = new Path();
        }
        AbstractC14135z01.m36262e(hs116, this.f10903k);
        if (hs117 != null) {
            hs12 = hs117;
            AbstractC14135z01.m36262e(hs12, this.f10904l);
        } else {
            hs12 = hs117;
        }
        C9076Hw0 c9076Hw0 = this.f60589e;
        float f15 = rg0.f12995g;
        float floatValue2 = rg0.f12996h.floatValue();
        HS1 hs118 = hs12;
        Path path2 = this.f10903k;
        return (Path) c9076Hw0.m3341G(f15, floatValue2, path2, hs118 == null ? path2 : this.f10904l, f, m35839d(), this.f60588d);
    }

    @Override // p000.AbstractC8458xm
    /* renamed from: k */
    public final boolean mo5206k() {
        ArrayList arrayList = this.f10905m;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }
}
