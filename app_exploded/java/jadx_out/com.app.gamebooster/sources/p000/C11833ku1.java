package p000;

import java.util.Collections;
import java.util.List;

/* renamed from: ku1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11833ku1 extends AbstractC9420Of0 {

    /* renamed from: y */
    public static final C11833ku1 f51205y;

    /* renamed from: z */
    public static final C13196tD0 f51206z = new C13196tD0(15);

    /* renamed from: b */
    public final AbstractC8331vs f51207b;

    /* renamed from: c */
    public int f51208c;

    /* renamed from: d */
    public int f51209d;

    /* renamed from: e */
    public int f51210e;

    /* renamed from: f */
    public int f51211f;

    /* renamed from: g */
    public C8803Cu1 f51212g;

    /* renamed from: h */
    public int f51213h;

    /* renamed from: i */
    public List f51214i;

    /* renamed from: j */
    public C8803Cu1 f51215j;

    /* renamed from: k */
    public int f51216k;

    /* renamed from: l */
    public List f51217l;

    /* renamed from: m */
    public List f51218m;

    /* renamed from: n */
    public int f51219n;

    /* renamed from: o */
    public List f51220o;

    /* renamed from: p */
    public List f51221p;

    /* renamed from: q */
    public C9127Iu1 f51222q;

    /* renamed from: r */
    public List f51223r;

    /* renamed from: s */
    public C10043Zt1 f51224s;

    /* renamed from: t */
    public List f51225t;

    /* renamed from: u */
    public List f51226u;

    /* renamed from: v */
    public List f51227v;

    /* renamed from: w */
    public byte f51228w;

    /* renamed from: x */
    public int f51229x;

    static {
        C11833ku1 c11833ku1 = new C11833ku1();
        f51205y = c11833ku1;
        c11833ku1.m32090n();
    }

    public C11833ku1(C11670ju1 c11670ju1) {
        super(c11670ju1);
        this.f51219n = -1;
        this.f51228w = (byte) -1;
        this.f51229x = -1;
        this.f51207b = c11670ju1.f6518a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f51229x;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f51208c & 2) == 2 ? C1774aj.m9315f(1, this.f51210e) : 0;
        if ((this.f51208c & 4) == 4) {
            m9315f += C1774aj.m9315f(2, this.f51211f);
        }
        if ((this.f51208c & 8) == 8) {
            m9315f += C1774aj.m9317h(3, this.f51212g);
        }
        for (int i2 = 0; i2 < this.f51214i.size(); i2++) {
            m9315f += C1774aj.m9317h(4, (AbstractC0200D1) this.f51214i.get(i2));
        }
        if ((this.f51208c & 32) == 32) {
            m9315f += C1774aj.m9317h(5, this.f51215j);
        }
        for (int i3 = 0; i3 < this.f51221p.size(); i3++) {
            m9315f += C1774aj.m9317h(6, (AbstractC0200D1) this.f51221p.get(i3));
        }
        if ((this.f51208c & 16) == 16) {
            m9315f += C1774aj.m9315f(7, this.f51213h);
        }
        if ((this.f51208c & 64) == 64) {
            m9315f += C1774aj.m9315f(8, this.f51216k);
        }
        if ((this.f51208c & 1) == 1) {
            m9315f += C1774aj.m9315f(9, this.f51209d);
        }
        for (int i4 = 0; i4 < this.f51217l.size(); i4++) {
            m9315f += C1774aj.m9317h(10, (AbstractC0200D1) this.f51217l.get(i4));
        }
        int i5 = 0;
        for (int i6 = 0; i6 < this.f51218m.size(); i6++) {
            i5 += C1774aj.m9316g(((Integer) this.f51218m.get(i6)).intValue());
        }
        int i7 = m9315f + i5;
        if (!this.f51218m.isEmpty()) {
            i7 = i7 + 1 + C1774aj.m9316g(i5);
        }
        this.f51219n = i5;
        for (int i8 = 0; i8 < this.f51226u.size(); i8++) {
            i7 += C1774aj.m9317h(12, (AbstractC0200D1) this.f51226u.get(i8));
        }
        for (int i9 = 0; i9 < this.f51220o.size(); i9++) {
            i7 += C1774aj.m9317h(13, (AbstractC0200D1) this.f51220o.get(i9));
        }
        if ((this.f51208c & 128) == 128) {
            i7 += C1774aj.m9317h(30, this.f51222q);
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f51223r.size(); i11++) {
            i10 += C1774aj.m9316g(((Integer) this.f51223r.get(i11)).intValue());
        }
        int size = (this.f51223r.size() * 2) + i7 + i10;
        if ((this.f51208c & 256) == 256) {
            size += C1774aj.m9317h(32, this.f51224s);
        }
        for (int i12 = 0; i12 < this.f51225t.size(); i12++) {
            size += C1774aj.m9317h(33, (AbstractC0200D1) this.f51225t.get(i12));
        }
        for (int i13 = 0; i13 < this.f51227v.size(); i13++) {
            size += C1774aj.m9317h(34, (AbstractC0200D1) this.f51227v.get(i13));
        }
        int size2 = this.f51207b.size() + m5307h() + size;
        this.f51229x = size2;
        return size2;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C11670ju1.m31815f();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C11670ju1 m31815f = C11670ju1.m31815f();
        m31815f.m31817g(this);
        return m31815f;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        C11197gz2 c11197gz2 = new C11197gz2(this);
        if ((this.f51208c & 2) == 2) {
            c1774aj.m9323A(1, this.f51210e);
        }
        if ((this.f51208c & 4) == 4) {
            c1774aj.m9323A(2, this.f51211f);
        }
        if ((this.f51208c & 8) == 8) {
            c1774aj.m9325C(3, this.f51212g);
        }
        for (int i = 0; i < this.f51214i.size(); i++) {
            c1774aj.m9325C(4, (AbstractC0200D1) this.f51214i.get(i));
        }
        if ((this.f51208c & 32) == 32) {
            c1774aj.m9325C(5, this.f51215j);
        }
        for (int i2 = 0; i2 < this.f51221p.size(); i2++) {
            c1774aj.m9325C(6, (AbstractC0200D1) this.f51221p.get(i2));
        }
        if ((this.f51208c & 16) == 16) {
            c1774aj.m9323A(7, this.f51213h);
        }
        if ((this.f51208c & 64) == 64) {
            c1774aj.m9323A(8, this.f51216k);
        }
        if ((this.f51208c & 1) == 1) {
            c1774aj.m9323A(9, this.f51209d);
        }
        for (int i3 = 0; i3 < this.f51217l.size(); i3++) {
            c1774aj.m9325C(10, (AbstractC0200D1) this.f51217l.get(i3));
        }
        if (this.f51218m.size() > 0) {
            c1774aj.m9332J(90);
            c1774aj.m9332J(this.f51219n);
        }
        for (int i4 = 0; i4 < this.f51218m.size(); i4++) {
            c1774aj.m9324B(((Integer) this.f51218m.get(i4)).intValue());
        }
        for (int i5 = 0; i5 < this.f51226u.size(); i5++) {
            c1774aj.m9325C(12, (AbstractC0200D1) this.f51226u.get(i5));
        }
        for (int i6 = 0; i6 < this.f51220o.size(); i6++) {
            c1774aj.m9325C(13, (AbstractC0200D1) this.f51220o.get(i6));
        }
        if ((this.f51208c & 128) == 128) {
            c1774aj.m9325C(30, this.f51222q);
        }
        for (int i7 = 0; i7 < this.f51223r.size(); i7++) {
            c1774aj.m9323A(31, ((Integer) this.f51223r.get(i7)).intValue());
        }
        if ((this.f51208c & 256) == 256) {
            c1774aj.m9325C(32, this.f51224s);
        }
        for (int i8 = 0; i8 < this.f51225t.size(); i8++) {
            c1774aj.m9325C(33, (AbstractC0200D1) this.f51225t.get(i8));
        }
        for (int i9 = 0; i9 < this.f51227v.size(); i9++) {
            c1774aj.m9325C(34, (AbstractC0200D1) this.f51227v.get(i9));
        }
        c11197gz2.m29972w(19000, c1774aj);
        c1774aj.m9328F(this.f51207b);
    }

    @Override // p000.InterfaceC10057a01
    public final AbstractC0200D1 getDefaultInstanceForType() {
        return f51205y;
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f51228w;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        int i = this.f51208c;
        if ((i & 4) != 4) {
            this.f51228w = (byte) 0;
            return false;
        }
        if ((i & 8) == 8 && !this.f51212g.isInitialized()) {
            this.f51228w = (byte) 0;
            return false;
        }
        for (int i2 = 0; i2 < this.f51214i.size(); i2++) {
            if (!((C9073Hu1) this.f51214i.get(i2)).isInitialized()) {
                this.f51228w = (byte) 0;
                return false;
            }
        }
        if ((this.f51208c & 32) == 32 && !this.f51215j.isInitialized()) {
            this.f51228w = (byte) 0;
            return false;
        }
        for (int i3 = 0; i3 < this.f51217l.size(); i3++) {
            if (!((C8803Cu1) this.f51217l.get(i3)).isInitialized()) {
                this.f51228w = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.f51220o.size(); i4++) {
            if (!((C9235Ku1) this.f51220o.get(i4)).isInitialized()) {
                this.f51228w = (byte) 0;
                return false;
            }
        }
        for (int i5 = 0; i5 < this.f51221p.size(); i5++) {
            if (!((C9235Ku1) this.f51221p.get(i5)).isInitialized()) {
                this.f51228w = (byte) 0;
                return false;
            }
        }
        if ((this.f51208c & 128) == 128 && !this.f51222q.isInitialized()) {
            this.f51228w = (byte) 0;
            return false;
        }
        if ((this.f51208c & 256) == 256 && !this.f51224s.isInitialized()) {
            this.f51228w = (byte) 0;
            return false;
        }
        for (int i6 = 0; i6 < this.f51225t.size(); i6++) {
            if (!((C9827Vt1) this.f51225t.get(i6)).isInitialized()) {
                this.f51228w = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.f51226u.size(); i7++) {
            if (!((C9611Rt1) this.f51226u.get(i7)).isInitialized()) {
                this.f51228w = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.f51227v.size(); i8++) {
            if (!((C9611Rt1) this.f51227v.get(i8)).isInitialized()) {
                this.f51228w = (byte) 0;
                return false;
            }
        }
        if (m5306g()) {
            this.f51228w = (byte) 1;
            return true;
        }
        this.f51228w = (byte) 0;
        return false;
    }

    /* renamed from: n */
    public final void m32090n() {
        this.f51209d = 6;
        this.f51210e = 6;
        this.f51211f = 0;
        C8803Cu1 c8803Cu1 = C8803Cu1.f2269t;
        this.f51212g = c8803Cu1;
        this.f51213h = 0;
        List list = Collections.EMPTY_LIST;
        this.f51214i = list;
        this.f51215j = c8803Cu1;
        this.f51216k = 0;
        this.f51217l = list;
        this.f51218m = list;
        this.f51220o = list;
        this.f51221p = list;
        this.f51222q = C9127Iu1.f6678g;
        this.f51223r = list;
        this.f51224s = C10043Zt1.f19664e;
        this.f51225t = list;
        this.f51226u = list;
        this.f51227v = list;
    }

    public C11833ku1() {
        this.f51219n = -1;
        this.f51228w = (byte) -1;
        this.f51229x = -1;
        this.f51207b = AbstractC8331vs.f59375a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x039a  */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C11833ku1(p000.C6534ez r22, p000.X40 r23) {
        /*
            Method dump skipped, instructions count: 1176
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11833ku1.<init>(ez, X40):void");
    }
}
