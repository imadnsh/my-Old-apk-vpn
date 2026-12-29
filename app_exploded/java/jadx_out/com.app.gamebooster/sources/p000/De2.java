package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class De2 extends IQ1 {

    /* renamed from: a */
    public final InterfaceC13030sC0 f2798a;

    /* renamed from: b */
    public final MB0 f2799b;

    /* renamed from: c */
    public final C9696Ti0 f2800c;

    /* renamed from: d */
    public final Rg2 f2801d;

    /* renamed from: e */
    public final InterfaceC12770qf2 f2802e;

    /* renamed from: f */
    public final GU1 f2803f = new GU1(this);

    /* renamed from: g */
    public final boolean f2804g;

    /* renamed from: h */
    public volatile AbstractC12607pf2 f2805h;

    public De2(InterfaceC13030sC0 interfaceC13030sC0, MB0 mb0, C9696Ti0 c9696Ti0, Rg2 rg2, InterfaceC12770qf2 interfaceC12770qf2, boolean z) {
        this.f2798a = interfaceC13030sC0;
        this.f2799b = mb0;
        this.f2800c = c9696Ti0;
        this.f2801d = rg2;
        this.f2802e = interfaceC12770qf2;
        this.f2804g = z;
    }

    @Override // p000.IQ1
    /* renamed from: a */
    public final AbstractC12607pf2 mo1572a() {
        if (this.f2798a != null) {
            return this;
        }
        AbstractC12607pf2 abstractC12607pf2 = this.f2805h;
        if (abstractC12607pf2 != null) {
            return abstractC12607pf2;
        }
        AbstractC12607pf2 m7078h = this.f2800c.m7078h(this.f2802e, this.f2801d);
        this.f2805h = m7078h;
        return m7078h;
    }

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        MB0 mb0 = this.f2799b;
        if (mb0 == null) {
            AbstractC12607pf2 abstractC12607pf2 = this.f2805h;
            if (abstractC12607pf2 == null) {
                abstractC12607pf2 = this.f2800c.m7078h(this.f2802e, this.f2801d);
                this.f2805h = abstractC12607pf2;
            }
            return abstractC12607pf2.read(c12541pC0);
        }
        PB0 m2687b0 = AbstractC8978Ga2.m2687b0(c12541pC0);
        if (this.f2804g) {
            m2687b0.getClass();
            if (m2687b0 instanceof C10418cC0) {
                return null;
            }
        }
        return mb0.deserialize(m2687b0, this.f2801d.getType(), this.f2803f);
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        InterfaceC13030sC0 interfaceC13030sC0 = this.f2798a;
        if (interfaceC13030sC0 == null) {
            AbstractC12607pf2 abstractC12607pf2 = this.f2805h;
            if (abstractC12607pf2 == null) {
                abstractC12607pf2 = this.f2800c.m7078h(this.f2802e, this.f2801d);
                this.f2805h = abstractC12607pf2;
            }
            abstractC12607pf2.write(hc0, obj);
            return;
        }
        if (this.f2804g && obj == null) {
            hc0.mo1836i();
            return;
        }
        PB0 serialize = interfaceC13030sC0.serialize(obj, this.f2801d.getType(), this.f2803f);
        Xf2.f17865z.getClass();
        Kf2.m4159b(hc0, serialize);
    }
}
