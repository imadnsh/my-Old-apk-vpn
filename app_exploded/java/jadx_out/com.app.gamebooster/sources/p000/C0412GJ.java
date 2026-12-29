package p000;

/* renamed from: GJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0412GJ {

    /* renamed from: a */
    public long f4877a;

    /* renamed from: b */
    public float f4878b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0412GJ)) {
            return false;
        }
        C0412GJ c0412gj = (C0412GJ) obj;
        return this.f4877a == c0412gj.f4877a && Float.compare(this.f4878b, c0412gj.f4878b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4878b) + (Long.hashCode(this.f4877a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataPointAtTime(time=");
        sb.append(this.f4877a);
        sb.append(", dataPoint=");
        return AbstractC0804Lz.m4596m(sb, this.f4878b, ')');
    }
}
