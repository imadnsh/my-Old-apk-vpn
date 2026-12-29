package p000;

import java.util.List;

/* renamed from: lm2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11973lm2 extends AbstractC11810km2 {

    /* renamed from: a */
    public final String f51808a;

    /* renamed from: b */
    public final List f51809b;

    /* renamed from: c */
    public final int f51810c;

    /* renamed from: d */
    public final AbstractC1191Rq f51811d;

    /* renamed from: e */
    public final float f51812e;

    /* renamed from: f */
    public final AbstractC1191Rq f51813f;

    /* renamed from: g */
    public final float f51814g;

    /* renamed from: h */
    public final float f51815h;

    /* renamed from: i */
    public final int f51816i;

    /* renamed from: j */
    public final int f51817j;

    /* renamed from: k */
    public final float f51818k;

    /* renamed from: l */
    public final float f51819l;

    /* renamed from: m */
    public final float f51820m;

    /* renamed from: n */
    public final float f51821n;

    public C11973lm2(String str, List list, int i, AbstractC1191Rq abstractC1191Rq, float f, AbstractC1191Rq abstractC1191Rq2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        this.f51808a = str;
        this.f51809b = list;
        this.f51810c = i;
        this.f51811d = abstractC1191Rq;
        this.f51812e = f;
        this.f51813f = abstractC1191Rq2;
        this.f51814g = f2;
        this.f51815h = f3;
        this.f51816i = i2;
        this.f51817j = i3;
        this.f51818k = f4;
        this.f51819l = f5;
        this.f51820m = f6;
        this.f51821n = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11973lm2.class == obj.getClass()) {
            C11973lm2 c11973lm2 = (C11973lm2) obj;
            return AbstractC10379bz0.m10859k(this.f51808a, c11973lm2.f51808a) && AbstractC10379bz0.m10859k(this.f51811d, c11973lm2.f51811d) && this.f51812e == c11973lm2.f51812e && AbstractC10379bz0.m10859k(this.f51813f, c11973lm2.f51813f) && this.f51814g == c11973lm2.f51814g && this.f51815h == c11973lm2.f51815h && this.f51816i == c11973lm2.f51816i && this.f51817j == c11973lm2.f51817j && this.f51818k == c11973lm2.f51818k && this.f51819l == c11973lm2.f51819l && this.f51820m == c11973lm2.f51820m && this.f51821n == c11973lm2.f51821n && this.f51810c == c11973lm2.f51810c && AbstractC10379bz0.m10859k(this.f51809b, c11973lm2.f51809b);
        }
        return false;
    }

    public final int hashCode() {
        int m34586d = AbstractC13186t92.m34586d(this.f51808a.hashCode() * 31, 31, this.f51809b);
        AbstractC1191Rq abstractC1191Rq = this.f51811d;
        int m35716b = AbstractC8432xM.m35716b(this.f51812e, (m34586d + (abstractC1191Rq != null ? abstractC1191Rq.hashCode() : 0)) * 31, 31);
        AbstractC1191Rq abstractC1191Rq2 = this.f51813f;
        return Integer.hashCode(this.f51810c) + AbstractC8432xM.m35716b(this.f51821n, AbstractC8432xM.m35716b(this.f51820m, AbstractC8432xM.m35716b(this.f51819l, AbstractC8432xM.m35716b(this.f51818k, GD0.m2519a(this.f51817j, GD0.m2519a(this.f51816i, AbstractC8432xM.m35716b(this.f51815h, AbstractC8432xM.m35716b(this.f51814g, (m35716b + (abstractC1191Rq2 != null ? abstractC1191Rq2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
