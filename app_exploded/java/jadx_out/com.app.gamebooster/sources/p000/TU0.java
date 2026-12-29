package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TU0 implements InterfaceC12639pq1 {

    /* renamed from: a */
    public final UU0 f14733a;

    /* renamed from: b */
    public int f14734b;

    /* renamed from: c */
    public Class f14735c;

    public TU0(UU0 uu0) {
        this.f14733a = uu0;
    }

    @Override // p000.InterfaceC12639pq1
    /* renamed from: a */
    public final void mo7005a() {
        this.f14733a.m7E0(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TU0) {
            TU0 tu0 = (TU0) obj;
            if (this.f14734b == tu0.f14734b && this.f14735c == tu0.f14735c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f14734b * 31;
        Class cls = this.f14735c;
        return i + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.f14734b + "array=" + this.f14735c + '}';
    }
}
