package p000;

import java.util.HashMap;

/* renamed from: Vk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1441Vk {

    /* renamed from: a */
    public final InterfaceC0128By f16456a;

    /* renamed from: b */
    public final HashMap f16457b;

    public C1441Vk(InterfaceC0128By interfaceC0128By, HashMap hashMap) {
        this.f16456a = interfaceC0128By;
        this.f16457b = hashMap;
    }

    /* renamed from: a */
    public final long m7742a(EnumC10196as1 enumC10196as1, long j, int i) {
        long mo943b = j - this.f16456a.mo943b();
        C1508Wk c1508Wk = (C1508Wk) this.f16457b.get(enumC10196as1);
        long j2 = c1508Wk.f17157a;
        return Math.min(Math.max((long) (Math.pow(3.0d, i - 1) * j2 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j2 > 1 ? j2 : 2L) * r12))), mo943b), c1508Wk.f17158b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1441Vk)) {
            return false;
        }
        C1441Vk c1441Vk = (C1441Vk) obj;
        return this.f16456a.equals(c1441Vk.f16456a) && this.f16457b.equals(c1441Vk.f16457b);
    }

    public final int hashCode() {
        return ((this.f16456a.hashCode() ^ 1000003) * 1000003) ^ this.f16457b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f16456a + ", values=" + this.f16457b + "}";
    }
}
