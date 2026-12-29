package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class IA0 {

    /* renamed from: a */
    public final C7576kx f6219a;

    /* renamed from: b */
    public final C7576kx f6220b;

    /* renamed from: c */
    public final C7576kx f6221c;

    public IA0(C7576kx c7576kx, C7576kx c7576kx2, C7576kx c7576kx3) {
        this.f6219a = c7576kx;
        this.f6220b = c7576kx2;
        this.f6221c = c7576kx3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IA0)) {
            return false;
        }
        IA0 ia0 = (IA0) obj;
        return AbstractC10379bz0.m10859k(this.f6219a, ia0.f6219a) && AbstractC10379bz0.m10859k(this.f6220b, ia0.f6220b) && AbstractC10379bz0.m10859k(this.f6221c, ia0.f6221c);
    }

    public final int hashCode() {
        return this.f6221c.hashCode() + ((this.f6220b.hashCode() + (this.f6219a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformMutabilityMapping(javaClass=" + this.f6219a + ", kotlinReadOnly=" + this.f6220b + ", kotlinMutable=" + this.f6221c + ')';
    }
}
