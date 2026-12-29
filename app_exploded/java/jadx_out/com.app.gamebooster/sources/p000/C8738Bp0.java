package p000;

/* renamed from: Bp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8738Bp0 extends Cg2 {

    /* renamed from: g */
    public final int f1308g;

    /* renamed from: h */
    public final int f1309h;

    /* renamed from: i */
    public final long f1310i;

    public C8738Bp0(int i, int i2, long j) {
        this.f1308g = i;
        this.f1309h = i2;
        this.f1310i = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8738Bp0)) {
            return false;
        }
        C8738Bp0 c8738Bp0 = (C8738Bp0) obj;
        return this.f1308g == c8738Bp0.f1308g && this.f1309h == c8738Bp0.f1309h && this.f1310i == c8738Bp0.f1310i;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1310i) + GD0.m2519a(this.f1309h, Integer.hashCode(this.f1308g) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Success(sequenceNumber=");
        sb.append(this.f1308g);
        sb.append(", packetSize=");
        sb.append(this.f1309h);
        sb.append(", ms=");
        return AbstractC8432xM.m35721g(sb, this.f1310i, ')');
    }
}
