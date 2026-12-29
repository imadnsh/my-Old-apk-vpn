package p000;

/* renamed from: An */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0053An implements InterfaceC7869p7 {

    /* renamed from: a */
    public final float f513a;

    /* renamed from: b */
    public final float f514b;

    public C0053An(float f, float f2) {
        this.f513a = f;
        this.f514b = f2;
    }

    @Override // p000.InterfaceC7869p7
    /* renamed from: a */
    public final long mo312a(long j, long j2, EnumC10270bJ0 enumC10270bJ0) {
        long j3 = ((((int) (j2 >> 32)) - ((int) (j >> 32))) << 32) | ((((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) & 4294967295L);
        float f = 1;
        float f2 = (this.f513a + f) * (((int) (j3 >> 32)) / 2.0f);
        float f3 = (f + this.f514b) * (((int) (j3 & 4294967295L)) / 2.0f);
        return (Math.round(f3) & 4294967295L) | (Math.round(f2) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0053An)) {
            return false;
        }
        C0053An c0053An = (C0053An) obj;
        return Float.compare(this.f513a, c0053An.f513a) == 0 && Float.compare(this.f514b, c0053An.f514b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f514b) + (Float.hashCode(this.f513a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAbsoluteAlignment(horizontalBias=");
        sb.append(this.f513a);
        sb.append(", verticalBias=");
        return AbstractC0804Lz.m4596m(sb, this.f514b, ')');
    }
}
