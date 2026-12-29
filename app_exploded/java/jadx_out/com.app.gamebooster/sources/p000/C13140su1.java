package p000;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Collections;
import java.util.List;

/* renamed from: su1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13140su1 extends AbstractC9420Of0 {

    /* renamed from: C */
    public static final C13140su1 f57331C;

    /* renamed from: D */
    public static final C13196tD0 f57332D = new C13196tD0(18);

    /* renamed from: A */
    public byte f57333A;

    /* renamed from: B */
    public int f57334B;

    /* renamed from: b */
    public final AbstractC8331vs f57335b;

    /* renamed from: c */
    public int f57336c;

    /* renamed from: d */
    public int f57337d;

    /* renamed from: e */
    public int f57338e;

    /* renamed from: f */
    public int f57339f;

    /* renamed from: g */
    public C8803Cu1 f57340g;

    /* renamed from: h */
    public int f57341h;

    /* renamed from: i */
    public List f57342i;

    /* renamed from: j */
    public C8803Cu1 f57343j;

    /* renamed from: k */
    public int f57344k;

    /* renamed from: l */
    public List f57345l;

    /* renamed from: m */
    public List f57346m;

    /* renamed from: n */
    public int f57347n;

    /* renamed from: o */
    public List f57348o;

    /* renamed from: p */
    public C9235Ku1 f57349p;

    /* renamed from: q */
    public int f57350q;

    /* renamed from: r */
    public int f57351r;

    /* renamed from: s */
    public List f57352s;

    /* renamed from: t */
    public List f57353t;

    /* renamed from: u */
    public List f57354u;

    /* renamed from: v */
    public List f57355v;

    /* renamed from: w */
    public List f57356w;

    /* renamed from: x */
    public List f57357x;

    /* renamed from: y */
    public List f57358y;

    /* renamed from: z */
    public List f57359z;

    static {
        C13140su1 c13140su1 = new C13140su1();
        f57331C = c13140su1;
        c13140su1.m34466n();
    }

    public C13140su1(C12977ru1 c12977ru1) {
        super(c12977ru1);
        this.f57347n = -1;
        this.f57333A = (byte) -1;
        this.f57334B = -1;
        this.f57335b = c12977ru1.f6518a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f57334B;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f57336c & 2) == 2 ? C1774aj.m9315f(1, this.f57338e) : 0;
        if ((this.f57336c & 4) == 4) {
            m9315f += C1774aj.m9315f(2, this.f57339f);
        }
        if ((this.f57336c & 8) == 8) {
            m9315f += C1774aj.m9317h(3, this.f57340g);
        }
        for (int i2 = 0; i2 < this.f57342i.size(); i2++) {
            m9315f += C1774aj.m9317h(4, (AbstractC0200D1) this.f57342i.get(i2));
        }
        if ((this.f57336c & 32) == 32) {
            m9315f += C1774aj.m9317h(5, this.f57343j);
        }
        if ((this.f57336c & 128) == 128) {
            m9315f += C1774aj.m9317h(6, this.f57349p);
        }
        if ((this.f57336c & 256) == 256) {
            m9315f += C1774aj.m9315f(7, this.f57350q);
        }
        if ((this.f57336c & 512) == 512) {
            m9315f += C1774aj.m9315f(8, this.f57351r);
        }
        if ((this.f57336c & 16) == 16) {
            m9315f += C1774aj.m9315f(9, this.f57341h);
        }
        if ((this.f57336c & 64) == 64) {
            m9315f += C1774aj.m9315f(10, this.f57344k);
        }
        if ((this.f57336c & 1) == 1) {
            m9315f += C1774aj.m9315f(11, this.f57337d);
        }
        for (int i3 = 0; i3 < this.f57345l.size(); i3++) {
            m9315f += C1774aj.m9317h(12, (AbstractC0200D1) this.f57345l.get(i3));
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.f57346m.size(); i5++) {
            i4 += C1774aj.m9316g(((Integer) this.f57346m.get(i5)).intValue());
        }
        int i6 = m9315f + i4;
        if (!this.f57346m.isEmpty()) {
            i6 = i6 + 1 + C1774aj.m9316g(i4);
        }
        this.f57347n = i4;
        for (int i7 = 0; i7 < this.f57354u.size(); i7++) {
            i6 += C1774aj.m9317h(14, (AbstractC0200D1) this.f57354u.get(i7));
        }
        for (int i8 = 0; i8 < this.f57355v.size(); i8++) {
            i6 += C1774aj.m9317h(15, (AbstractC0200D1) this.f57355v.get(i8));
        }
        for (int i9 = 0; i9 < this.f57356w.size(); i9++) {
            i6 += C1774aj.m9317h(16, (AbstractC0200D1) this.f57356w.get(i9));
        }
        for (int i10 = 0; i10 < this.f57348o.size(); i10++) {
            i6 += C1774aj.m9317h(17, (AbstractC0200D1) this.f57348o.get(i10));
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f57352s.size(); i12++) {
            i11 += C1774aj.m9316g(((Integer) this.f57352s.get(i12)).intValue());
        }
        int size = (this.f57352s.size() * 2) + i6 + i11;
        for (int i13 = 0; i13 < this.f57353t.size(); i13++) {
            size += C1774aj.m9317h(32, (AbstractC0200D1) this.f57353t.get(i13));
        }
        for (int i14 = 0; i14 < this.f57357x.size(); i14++) {
            size += C1774aj.m9317h(33, (AbstractC0200D1) this.f57357x.get(i14));
        }
        for (int i15 = 0; i15 < this.f57358y.size(); i15++) {
            size += C1774aj.m9317h(34, (AbstractC0200D1) this.f57358y.get(i15));
        }
        for (int i16 = 0; i16 < this.f57359z.size(); i16++) {
            size += C1774aj.m9317h(35, (AbstractC0200D1) this.f57359z.get(i16));
        }
        int size2 = this.f57335b.size() + m5307h() + size;
        this.f57334B = size2;
        return size2;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C12977ru1.m33991f();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C12977ru1 m33991f = C12977ru1.m33991f();
        m33991f.m33993g(this);
        return m33991f;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        C11197gz2 c11197gz2 = new C11197gz2(this);
        if ((this.f57336c & 2) == 2) {
            c1774aj.m9323A(1, this.f57338e);
        }
        if ((this.f57336c & 4) == 4) {
            c1774aj.m9323A(2, this.f57339f);
        }
        if ((this.f57336c & 8) == 8) {
            c1774aj.m9325C(3, this.f57340g);
        }
        for (int i = 0; i < this.f57342i.size(); i++) {
            c1774aj.m9325C(4, (AbstractC0200D1) this.f57342i.get(i));
        }
        if ((this.f57336c & 32) == 32) {
            c1774aj.m9325C(5, this.f57343j);
        }
        if ((this.f57336c & 128) == 128) {
            c1774aj.m9325C(6, this.f57349p);
        }
        if ((this.f57336c & 256) == 256) {
            c1774aj.m9323A(7, this.f57350q);
        }
        if ((this.f57336c & 512) == 512) {
            c1774aj.m9323A(8, this.f57351r);
        }
        if ((this.f57336c & 16) == 16) {
            c1774aj.m9323A(9, this.f57341h);
        }
        if ((this.f57336c & 64) == 64) {
            c1774aj.m9323A(10, this.f57344k);
        }
        if ((this.f57336c & 1) == 1) {
            c1774aj.m9323A(11, this.f57337d);
        }
        for (int i2 = 0; i2 < this.f57345l.size(); i2++) {
            c1774aj.m9325C(12, (AbstractC0200D1) this.f57345l.get(i2));
        }
        if (this.f57346m.size() > 0) {
            c1774aj.m9332J(Sdk.SDKError.Reason.INVALID_REQUEST_BUILDER_ERROR_VALUE);
            c1774aj.m9332J(this.f57347n);
        }
        for (int i3 = 0; i3 < this.f57346m.size(); i3++) {
            c1774aj.m9324B(((Integer) this.f57346m.get(i3)).intValue());
        }
        for (int i4 = 0; i4 < this.f57354u.size(); i4++) {
            c1774aj.m9325C(14, (AbstractC0200D1) this.f57354u.get(i4));
        }
        for (int i5 = 0; i5 < this.f57355v.size(); i5++) {
            c1774aj.m9325C(15, (AbstractC0200D1) this.f57355v.get(i5));
        }
        for (int i6 = 0; i6 < this.f57356w.size(); i6++) {
            c1774aj.m9325C(16, (AbstractC0200D1) this.f57356w.get(i6));
        }
        for (int i7 = 0; i7 < this.f57348o.size(); i7++) {
            c1774aj.m9325C(17, (AbstractC0200D1) this.f57348o.get(i7));
        }
        for (int i8 = 0; i8 < this.f57352s.size(); i8++) {
            c1774aj.m9323A(31, ((Integer) this.f57352s.get(i8)).intValue());
        }
        for (int i9 = 0; i9 < this.f57353t.size(); i9++) {
            c1774aj.m9325C(32, (AbstractC0200D1) this.f57353t.get(i9));
        }
        for (int i10 = 0; i10 < this.f57357x.size(); i10++) {
            c1774aj.m9325C(33, (AbstractC0200D1) this.f57357x.get(i10));
        }
        for (int i11 = 0; i11 < this.f57358y.size(); i11++) {
            c1774aj.m9325C(34, (AbstractC0200D1) this.f57358y.get(i11));
        }
        for (int i12 = 0; i12 < this.f57359z.size(); i12++) {
            c1774aj.m9325C(35, (AbstractC0200D1) this.f57359z.get(i12));
        }
        c11197gz2.m29972w(19000, c1774aj);
        c1774aj.m9328F(this.f57335b);
    }

    @Override // p000.InterfaceC10057a01
    public final AbstractC0200D1 getDefaultInstanceForType() {
        return f57331C;
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f57333A;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.f57336c;
        if ((i & 4) != 4) {
            this.f57333A = (byte) 0;
            return false;
        }
        if ((i & 8) == 8 && !this.f57340g.isInitialized()) {
            this.f57333A = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.f57342i.size(); i2++) {
            if (!((C9073Hu1) this.f57342i.get(i2)).isInitialized()) {
                this.f57333A = (byte) 0;
                return false;
            }
        }
        if ((this.f57336c & 32) == 32 && !this.f57343j.isInitialized()) {
            this.f57333A = (byte) 0;
            return false;
        }
        for (int i3 = 0; i3 < this.f57345l.size(); i3++) {
            if (!((C8803Cu1) this.f57345l.get(i3)).isInitialized()) {
                this.f57333A = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.f57348o.size(); i4++) {
            if (!((C9235Ku1) this.f57348o.get(i4)).isInitialized()) {
                this.f57333A = (byte) 0;
                return false;
            }
        }
        if ((this.f57336c & 128) == 128 && !this.f57349p.isInitialized()) {
            this.f57333A = (byte) 0;
            return false;
        }
        for (int i5 = 0; i5 < this.f57353t.size(); i5++) {
            if (!((C9827Vt1) this.f57353t.get(i5)).isInitialized()) {
                this.f57333A = (byte) 0;
                return false;
            }
        }
        for (int i6 = 0; i6 < this.f57354u.size(); i6++) {
            if (!((C9611Rt1) this.f57354u.get(i6)).isInitialized()) {
                this.f57333A = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.f57355v.size(); i7++) {
            if (!((C9611Rt1) this.f57355v.get(i7)).isInitialized()) {
                this.f57333A = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.f57356w.size(); i8++) {
            if (!((C9611Rt1) this.f57356w.get(i8)).isInitialized()) {
                this.f57333A = (byte) 0;
                return false;
            }
        }
        for (int i9 = 0; i9 < this.f57357x.size(); i9++) {
            if (!((C9611Rt1) this.f57357x.get(i9)).isInitialized()) {
                this.f57333A = (byte) 0;
                return false;
            }
        }
        for (int i10 = 0; i10 < this.f57358y.size(); i10++) {
            if (!((C9611Rt1) this.f57358y.get(i10)).isInitialized()) {
                this.f57333A = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f57359z.size(); i11++) {
            if (!((C9611Rt1) this.f57359z.get(i11)).isInitialized()) {
                this.f57333A = (byte) 0;
                return false;
            }
        }
        if (m5306g()) {
            this.f57333A = (byte) 1;
            return true;
        }
        this.f57333A = (byte) 0;
        return false;
    }

    /* renamed from: n */
    public final void m34466n() {
        this.f57337d = 518;
        this.f57338e = 2054;
        this.f57339f = 0;
        C8803Cu1 c8803Cu1 = C8803Cu1.f2269t;
        this.f57340g = c8803Cu1;
        this.f57341h = 0;
        List list = Collections.EMPTY_LIST;
        this.f57342i = list;
        this.f57343j = c8803Cu1;
        this.f57344k = 0;
        this.f57345l = list;
        this.f57346m = list;
        this.f57348o = list;
        this.f57349p = C9235Ku1.f8261n;
        this.f57350q = 0;
        this.f57351r = 0;
        this.f57352s = list;
        this.f57353t = list;
        this.f57354u = list;
        this.f57355v = list;
        this.f57356w = list;
        this.f57357x = list;
        this.f57358y = list;
        this.f57359z = list;
    }

    public C13140su1() {
        this.f57347n = -1;
        this.f57333A = (byte) -1;
        this.f57334B = -1;
        this.f57335b = AbstractC8331vs.f59375a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0413  */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C13140su1(p000.C6534ez r23, p000.X40 r24) {
        /*
            Method dump skipped, instructions count: 1354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13140su1.<init>(ez, X40):void");
    }
}
