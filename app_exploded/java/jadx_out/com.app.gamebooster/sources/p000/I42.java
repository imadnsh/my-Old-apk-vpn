package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class I42 {

    /* renamed from: a */
    public final String f6177a;

    /* renamed from: b */
    public final int f6178b;

    /* renamed from: c */
    public final int f6179c;

    public I42(String str, int i, int i2) {
        AbstractC10379bz0.m10865q(str, "workSpecId");
        this.f6177a = str;
        this.f6178b = i;
        this.f6179c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I42)) {
            return false;
        }
        I42 i42 = (I42) obj;
        return AbstractC10379bz0.m10859k(this.f6177a, i42.f6177a) && this.f6178b == i42.f6178b && this.f6179c == i42.f6179c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6179c) + GD0.m2519a(this.f6178b, this.f6177a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SystemIdInfo(workSpecId=");
        sb.append(this.f6177a);
        sb.append(", generation=");
        sb.append(this.f6178b);
        sb.append(", systemId=");
        return AbstractC8323vk.m35204o(sb, this.f6179c, ')');
    }
}
