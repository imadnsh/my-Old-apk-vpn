package p000;

/* renamed from: qm2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12791qm2 {

    /* renamed from: a */
    public final InterfaceC12858r90 f55764a;

    /* renamed from: b */
    public AbstractC7902pd f55765b;

    /* renamed from: c */
    public AbstractC7902pd f55766c;

    /* renamed from: d */
    public AbstractC7902pd f55767d;

    /* renamed from: e */
    public final float f55768e;

    public C12791qm2(InterfaceC12858r90 interfaceC12858r90) {
        this.f55764a = interfaceC12858r90;
        this.f55768e = interfaceC12858r90.mo1243g();
    }

    /* renamed from: a */
    public final AbstractC7902pd m33682a(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2) {
        if (this.f55766c == null) {
            this.f55766c = abstractC7902pd.mo32240c();
        }
        AbstractC7902pd abstractC7902pd3 = this.f55766c;
        if (abstractC7902pd3 == null) {
            AbstractC10379bz0.m10851d0("velocityVector");
            throw null;
        }
        int mo32239b = abstractC7902pd3.mo32239b();
        for (int i = 0; i < mo32239b; i++) {
            AbstractC7902pd abstractC7902pd4 = this.f55766c;
            if (abstractC7902pd4 == null) {
                AbstractC10379bz0.m10851d0("velocityVector");
                throw null;
            }
            abstractC7902pd.getClass();
            abstractC7902pd4.mo32242e(this.f55764a.mo1240d(abstractC7902pd2.mo32238a(i), j), i);
        }
        AbstractC7902pd abstractC7902pd5 = this.f55766c;
        if (abstractC7902pd5 != null) {
            return abstractC7902pd5;
        }
        AbstractC10379bz0.m10851d0("velocityVector");
        throw null;
    }
}
