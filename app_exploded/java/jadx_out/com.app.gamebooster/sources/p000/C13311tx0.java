package p000;

/* renamed from: tx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13311tx0 {

    /* renamed from: a */
    public final long f58090a;

    public /* synthetic */ C13311tx0(long j) {
        this.f58090a = j;
    }

    /* renamed from: a */
    public static long m34771a(int i, int i2) {
        return (i2 & 4294967295L) | (i << 32);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C13311tx0) {
            return this.f58090a == ((C13311tx0) obj).f58090a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f58090a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        long j = this.f58090a;
        sb.append((int) (j >> 32));
        sb.append(", ");
        return AbstractC8323vk.m35204o(sb, (int) (j & 4294967295L), ')');
    }
}
