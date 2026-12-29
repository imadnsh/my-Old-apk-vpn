package p000;

/* renamed from: Si0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C9642Si0 extends IQ1 {

    /* renamed from: a */
    public AbstractC12607pf2 f14081a = null;

    @Override // p000.IQ1
    /* renamed from: a */
    public final AbstractC12607pf2 mo1572a() {
        AbstractC12607pf2 abstractC12607pf2 = this.f14081a;
        if (abstractC12607pf2 != null) {
            return abstractC12607pf2;
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        AbstractC12607pf2 abstractC12607pf2 = this.f14081a;
        if (abstractC12607pf2 != null) {
            return abstractC12607pf2.read(c12541pC0);
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        AbstractC12607pf2 abstractC12607pf2 = this.f14081a;
        if (abstractC12607pf2 == null) {
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
        abstractC12607pf2.write(hc0, obj);
    }
}
