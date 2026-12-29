package p000;

/* renamed from: k12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11692k12 extends IK1 implements VB0 {

    /* renamed from: f */
    public final C0990Op f50545f;

    /* renamed from: g */
    public final AbstractC13190tB0 f50546g;

    /* renamed from: h */
    public final Qv2 f50547h;

    /* renamed from: i */
    public final VB0[] f50548i;

    /* renamed from: j */
    public final C14084yj1 f50549j;

    /* renamed from: k */
    public final EB0 f50550k;

    /* renamed from: l */
    public boolean f50551l;

    /* renamed from: m */
    public String f50552m;

    /* renamed from: n */
    public String f50553n;

    public C11692k12(C0990Op c0990Op, AbstractC13190tB0 abstractC13190tB0, Qv2 qv2, VB0[] vb0Arr) {
        AbstractC10379bz0.m10865q(c0990Op, "composer");
        this.f50545f = c0990Op;
        this.f50546g = abstractC13190tB0;
        this.f50547h = qv2;
        this.f50548i = vb0Arr;
        this.f50549j = abstractC13190tB0.f57602b;
        this.f50550k = abstractC13190tB0.f57601a;
        int ordinal = qv2.ordinal();
        if (vb0Arr != null) {
            VB0 vb0 = vb0Arr[ordinal];
            if (vb0 == null && vb0 == this) {
                return;
            }
            vb0Arr[ordinal] = this;
        }
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: A */
    public final void mo3393A(char c) {
        mo3395E(String.valueOf(c));
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: D */
    public final void mo3394D(int i) {
        if (this.f50551l) {
            mo3395E(String.valueOf(i));
        } else {
            this.f50545f.mo5400o(i);
        }
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: E */
    public final void mo3395E(String str) {
        AbstractC10379bz0.m10865q(str, "value");
        this.f50545f.mo5404s(str);
    }

    @Override // p000.IK1
    /* renamed from: Y */
    public final void mo3506Y(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        int ordinal = this.f50547h.ordinal();
        C0990Op c0990Op = this.f50545f;
        boolean z = true;
        if (ordinal == 1) {
            if (!c0990Op.f11155b) {
                c0990Op.m5399n(',');
            }
            c0990Op.mo5396k();
            return;
        }
        if (ordinal == 2) {
            if (c0990Op.f11155b) {
                this.f50551l = true;
                c0990Op.mo5396k();
                return;
            }
            if (i % 2 == 0) {
                c0990Op.m5399n(',');
                c0990Op.mo5396k();
            } else {
                c0990Op.m5399n(':');
                c0990Op.mo5407w();
                z = false;
            }
            this.f50551l = z;
            return;
        }
        if (ordinal != 3) {
            if (!c0990Op.f11155b) {
                c0990Op.m5399n(',');
            }
            c0990Op.mo5396k();
            LV1.m4358N(this.f50546g, aq1);
            mo3395E(aq1.mo110f(i));
            c0990Op.m5399n(':');
            c0990Op.mo5407w();
            return;
        }
        if (i == 0) {
            this.f50551l = true;
        }
        if (i == 1) {
            c0990Op.m5399n(',');
            c0990Op.mo5407w();
            this.f50551l = false;
        }
    }

    @Override // p000.I00
    /* renamed from: a */
    public final C14084yj1 mo3396a() {
        return this.f50549j;
    }

    @Override // p000.IK1, p000.InterfaceC7592lC
    /* renamed from: b */
    public final void mo3508b(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        C0990Op c0990Op = this.f50545f;
        c0990Op.mo5408y();
        c0990Op.mo5397l();
        c0990Op.m5399n(this.f50547h.f12791b);
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: c */
    public final InterfaceC7592lC mo3397c(AQ1 aq1) {
        VB0 vb0;
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC13190tB0 abstractC13190tB0 = this.f50546g;
        Qv2 m9069d = Zo2.m9069d(abstractC13190tB0, aq1);
        char c = m9069d.f12790a;
        C0990Op c0990Op = this.f50545f;
        c0990Op.m5399n(c);
        c0990Op.mo5392g();
        String str = this.f50552m;
        if (str != null) {
            String str2 = this.f50553n;
            if (str2 == null) {
                str2 = aq1.mo113i();
            }
            c0990Op.mo5396k();
            mo3395E(str);
            c0990Op.m5399n(':');
            c0990Op.mo5407w();
            mo3395E(str2);
            this.f50552m = null;
            this.f50553n = null;
        }
        if (this.f50547h == m9069d) {
            return this;
        }
        VB0[] vb0Arr = this.f50548i;
        return (vb0Arr == null || (vb0 = vb0Arr[m9069d.ordinal()]) == null) ? new C11692k12(c0990Op, abstractC13190tB0, m9069d, vb0Arr) : vb0;
    }

    @Override // p000.VB0
    /* renamed from: d */
    public final AbstractC13190tB0 mo7592d() {
        return this.f50546g;
    }

    @Override // p000.IK1, p000.InterfaceC7592lC
    /* renamed from: e */
    public final boolean mo3509e(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return this.f50550k.f3191a;
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: f */
    public final void mo3398f(double d) {
        boolean z = this.f50551l;
        C0990Op c0990Op = this.f50545f;
        if (z) {
            mo3395E(String.valueOf(d));
        } else {
            ((C6454dm) c0990Op.f11156c).m28898L(String.valueOf(d));
        }
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            throw C10987fk0.m29557c(Double.valueOf(d), ((C6454dm) c0990Op.f11156c).toString());
        }
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: h */
    public final void mo3399h(byte b) {
        if (this.f50551l) {
            mo3395E(String.valueOf((int) b));
        } else {
            this.f50545f.mo5398m(b);
        }
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: i */
    public final I00 mo3400i(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        boolean m32123a = AbstractC11855l12.m32123a(aq1);
        Qv2 qv2 = this.f50547h;
        AbstractC13190tB0 abstractC13190tB0 = this.f50546g;
        C0990Op c0990Op = this.f50545f;
        if (m32123a) {
            if (!(c0990Op instanceof C1736aC)) {
                c0990Op = new C1736aC((C6454dm) c0990Op.f11156c, this.f50551l);
            }
            return new C11692k12(c0990Op, abstractC13190tB0, qv2, null);
        }
        if (aq1.isInline() && aq1.equals(QB0.f12289a)) {
            if (!(c0990Op instanceof C1669ZB)) {
                c0990Op = new C1669ZB((C6454dm) c0990Op.f11156c, this.f50551l);
            }
            return new C11692k12(c0990Op, abstractC13190tB0, qv2, null);
        }
        if (this.f50552m != null) {
            this.f50553n = aq1.mo113i();
        }
        return this;
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: n */
    public final void mo3401n(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "enumDescriptor");
        mo3395E(aq1.mo110f(i));
    }

    @Override // p000.IK1, p000.InterfaceC7592lC
    /* renamed from: q */
    public final void mo3517q(AQ1 aq1, int i, InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "serializer");
        if (obj != null || this.f50550k.f3195e) {
            super.mo3517q(aq1, i, interfaceC14014yF0, obj);
        }
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: r */
    public final void mo3402r(long j) {
        if (this.f50551l) {
            mo3395E(String.valueOf(j));
        } else {
            this.f50545f.mo5401p(j);
        }
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: u */
    public final void mo3404u() {
        this.f50545f.m5402q("null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0040, code lost:
    
        if (p000.AbstractC10379bz0.m10859k(r1, p000.H12.f5434i) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r1.f3199i != p000.EnumC7503jx.f50496a) goto L20;
     */
    @Override // p000.IK1, p000.I00
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo3405v(p000.InterfaceC14014yF0 r6, java.lang.Object r7) {
        /*
            r5 = this;
            java.lang.String r0 = "serializer"
            p000.AbstractC10379bz0.m10865q(r6, r0)
            tB0 r0 = r5.f50546g
            EB0 r1 = r0.f57601a
            boolean r2 = r6 instanceof p000.C11332hq1
            r3 = 0
            if (r2 == 0) goto L15
            jx r1 = r1.f3199i
            jx r4 = p000.EnumC7503jx.f50496a
            if (r1 == r4) goto L4b
            goto L42
        L15:
            jx r1 = r1.f3199i
            int r1 = r1.ordinal()
            if (r1 == 0) goto L4b
            r4 = 1
            if (r1 == r4) goto L2a
            r0 = 2
            if (r1 != r0) goto L24
            goto L4b
        L24:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L2a:
            AQ1 r1 = r6.getDescriptor()
            QF0 r1 = r1.mo106b()
            H12 r4 = p000.H12.f5431f
            boolean r4 = p000.AbstractC10379bz0.m10859k(r1, r4)
            if (r4 != 0) goto L42
            H12 r4 = p000.H12.f5434i
            boolean r1 = p000.AbstractC10379bz0.m10859k(r1, r4)
            if (r1 == 0) goto L4b
        L42:
            AQ1 r1 = r6.getDescriptor()
            java.lang.String r0 = p000.AbstractC13019s81.m34110n(r0, r1)
            goto L4c
        L4b:
            r0 = r3
        L4c:
            if (r2 == 0) goto L77
            hq1 r6 = (p000.C11332hq1) r6
            if (r7 != 0) goto L73
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Value for serializer "
            r7.<init>(r0)
            AQ1 r6 = r6.getDescriptor()
            r7.append(r6)
            java.lang.String r6 = " should always be non-null. Please report issue to the kotlinx.serialization tracker."
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L73:
            p000.R81.m6249z(r6, r5, r7)
            throw r3
        L77:
            if (r0 == 0) goto L85
            AQ1 r1 = r6.getDescriptor()
            java.lang.String r1 = r1.mo113i()
            r5.f50552m = r0
            r5.f50553n = r1
        L85:
            r6.serialize(r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11692k12.mo3405v(yF0, java.lang.Object):void");
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: w */
    public final void mo3406w(short s) {
        if (this.f50551l) {
            mo3395E(String.valueOf((int) s));
        } else {
            this.f50545f.mo5403r(s);
        }
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: x */
    public final void mo3407x(boolean z) {
        if (this.f50551l) {
            mo3395E(String.valueOf(z));
        } else {
            ((C6454dm) this.f50545f.f11156c).m28898L(String.valueOf(z));
        }
    }

    @Override // p000.VB0
    /* renamed from: y */
    public final void mo7593y(OB0 ob0) {
        AbstractC10379bz0.m10865q(ob0, "element");
        if (this.f50552m == null || (ob0 instanceof C10908fC0)) {
            mo3405v(TB0.f14540a, ob0);
        } else {
            AbstractC13019s81.m34101i0(ob0, this.f50553n);
            throw null;
        }
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: z */
    public final void mo3408z(float f) {
        boolean z = this.f50551l;
        C0990Op c0990Op = this.f50545f;
        if (z) {
            mo3395E(String.valueOf(f));
        } else {
            ((C6454dm) c0990Op.f11156c).m28898L(String.valueOf(f));
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            throw C10987fk0.m29557c(Float.valueOf(f), ((C6454dm) c0990Op.f11156c).toString());
        }
    }
}
