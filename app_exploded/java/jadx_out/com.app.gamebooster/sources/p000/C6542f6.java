package p000;

/* renamed from: f6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6542f6 extends AbstractC0695KQ {

    /* renamed from: c */
    public final /* synthetic */ int f44649c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6542f6(AbstractC7491jm abstractC7491jm, int i) {
        super(abstractC7491jm);
        this.f44649c = i;
    }

    @Override // p000.AbstractC7491jm
    /* renamed from: h */
    public final void mo224h(int i, Object obj) {
        switch (this.f44649c) {
            case 0:
                F00 f00 = (F00) obj;
                AbstractC7491jm abstractC7491jm = this.f7904b;
                if (f00 == null) {
                    abstractC7491jm.m31768g(i, null);
                    return;
                }
                if (!F00.m2047C(f00)) {
                    f00.m2051A();
                }
                abstractC7491jm.m31768g(i, f00);
                return;
            case 1:
                C0025AN c0025an = (C0025AN) obj;
                if (AbstractC7491jm.m31764b(i)) {
                    return;
                }
                this.f7904b.m31768g(i, c0025an);
                return;
            case 2:
                F00 f002 = (F00) obj;
                C0025AN c0025an2 = null;
                try {
                    if (F00.m2048G(f002) && f002 != null) {
                        c0025an2 = C0025AN.m163g(f002.f3893a);
                    }
                    this.f7904b.m31768g(i, c0025an2);
                    return;
                } finally {
                    C0025AN.m164h(c0025an2);
                }
            default:
                if (AbstractC7491jm.m31763a(i)) {
                    this.f7904b.m31768g(i, null);
                    return;
                }
                return;
        }
    }
}
