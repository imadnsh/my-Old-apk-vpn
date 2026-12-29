package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class NZ1 implements InterfaceC12136mm2 {

    /* renamed from: a */
    public final InterfaceC12136mm2 f10258a;

    /* renamed from: b */
    public final long f10259b;

    public NZ1(InterfaceC12136mm2 interfaceC12136mm2, long j) {
        this.f10258a = interfaceC12136mm2;
        this.f10259b = j;
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: a */
    public final boolean mo5002a() {
        return this.f10258a.mo5002a();
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: b */
    public final long mo5003b(AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        return this.f10258a.mo5003b(abstractC7902pd, abstractC7902pd2, abstractC7902pd3) + this.f10259b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NZ1)) {
            return false;
        }
        NZ1 nz1 = (NZ1) obj;
        return nz1.f10259b == this.f10259b && AbstractC10379bz0.m10859k(nz1.f10258a, this.f10258a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f10259b) + (this.f10258a.hashCode() * 31);
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: q */
    public final AbstractC7902pd mo251q(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        long j2 = this.f10259b;
        return j < j2 ? abstractC7902pd3 : this.f10258a.mo251q(j - j2, abstractC7902pd, abstractC7902pd2, abstractC7902pd3);
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: t */
    public final AbstractC7902pd mo254t(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        long j2 = this.f10259b;
        return j < j2 ? abstractC7902pd : this.f10258a.mo254t(j - j2, abstractC7902pd, abstractC7902pd2, abstractC7902pd3);
    }
}
