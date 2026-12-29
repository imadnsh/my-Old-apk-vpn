package p000;

/* renamed from: Nk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0918Nk {

    /* renamed from: f */
    public static final C0918Nk f10409f = new C0918Nk(200, 10000, 10485760, 604800000, 81920);

    /* renamed from: a */
    public final long f10410a;

    /* renamed from: b */
    public final int f10411b;

    /* renamed from: c */
    public final int f10412c;

    /* renamed from: d */
    public final long f10413d;

    /* renamed from: e */
    public final int f10414e;

    public C0918Nk(int i, int i2, long j, long j2, int i3) {
        this.f10410a = j;
        this.f10411b = i;
        this.f10412c = i2;
        this.f10413d = j2;
        this.f10414e = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0918Nk) {
            C0918Nk c0918Nk = (C0918Nk) obj;
            if (this.f10410a == c0918Nk.f10410a && this.f10411b == c0918Nk.f10411b && this.f10412c == c0918Nk.f10412c && this.f10413d == c0918Nk.f10413d && this.f10414e == c0918Nk.f10414e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f10410a;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f10411b) * 1000003) ^ this.f10412c) * 1000003;
        long j2 = this.f10413d;
        return ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f10414e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb.append(this.f10410a);
        sb.append(", loadBatchSize=");
        sb.append(this.f10411b);
        sb.append(", criticalSectionEnterTimeoutMs=");
        sb.append(this.f10412c);
        sb.append(", eventCleanUpAge=");
        sb.append(this.f10413d);
        sb.append(", maxBlobByteSizePerRow=");
        return AbstractC0804Lz.m4590g(this.f10414e, "}", sb);
    }
}
