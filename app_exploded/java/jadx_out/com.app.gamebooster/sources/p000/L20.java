package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class L20 extends AbstractC12607pf2 {

    /* renamed from: a */
    public volatile AbstractC12607pf2 f8381a;

    /* renamed from: b */
    public final /* synthetic */ boolean f8382b;

    /* renamed from: c */
    public final /* synthetic */ boolean f8383c;

    /* renamed from: d */
    public final /* synthetic */ C9696Ti0 f8384d;

    /* renamed from: e */
    public final /* synthetic */ Rg2 f8385e;

    /* renamed from: f */
    public final /* synthetic */ M20 f8386f;

    public L20(M20 m20, boolean z, boolean z2, C9696Ti0 c9696Ti0, Rg2 rg2) {
        this.f8386f = m20;
        this.f8382b = z;
        this.f8383c = z2;
        this.f8384d = c9696Ti0;
        this.f8385e = rg2;
    }

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        if (this.f8382b) {
            c12541pC0.skipValue();
            return null;
        }
        AbstractC12607pf2 abstractC12607pf2 = this.f8381a;
        if (abstractC12607pf2 == null) {
            abstractC12607pf2 = this.f8384d.m7078h(this.f8386f, this.f8385e);
            this.f8381a = abstractC12607pf2;
        }
        return abstractC12607pf2.read(c12541pC0);
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        if (this.f8383c) {
            hc0.mo1836i();
            return;
        }
        AbstractC12607pf2 abstractC12607pf2 = this.f8381a;
        if (abstractC12607pf2 == null) {
            abstractC12607pf2 = this.f8384d.m7078h(this.f8386f, this.f8385e);
            this.f8381a = abstractC12607pf2;
        }
        abstractC12607pf2.write(hc0, obj);
    }
}
