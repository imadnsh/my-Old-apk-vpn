package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class MZ1 implements InterfaceC6771id {

    /* renamed from: a */
    public final InterfaceC6771id f9398a;

    /* renamed from: b */
    public final long f9399b;

    public MZ1(InterfaceC10896f80 interfaceC10896f80, long j) {
        this.f9398a = interfaceC10896f80;
        this.f9399b = j;
    }

    @Override // p000.InterfaceC6771id
    /* renamed from: a */
    public final InterfaceC12136mm2 mo4748a(InterfaceC12115mf2 interfaceC12115mf2) {
        return new NZ1(this.f9398a.mo4748a(interfaceC12115mf2), this.f9399b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof MZ1)) {
            return false;
        }
        MZ1 mz1 = (MZ1) obj;
        return mz1.f9399b == this.f9399b && AbstractC10379bz0.m10859k(mz1.f9398a, this.f9398a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f9399b) + (this.f9398a.hashCode() * 31);
    }
}
