package p000;

/* renamed from: wQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8367wQ {

    /* renamed from: a */
    public final String f59720a;

    /* renamed from: b */
    public final boolean f59721b;

    /* renamed from: c */
    public final boolean f59722c;

    public C8367wQ(String str, boolean z, boolean z2) {
        AbstractC10379bz0.m10865q(str, "key");
        this.f59720a = str;
        this.f59721b = z;
        this.f59722c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8367wQ)) {
            return false;
        }
        C8367wQ c8367wQ = (C8367wQ) obj;
        return AbstractC10379bz0.m10859k(this.f59720a, c8367wQ.f59720a) && this.f59721b == c8367wQ.f59721b && this.f59722c == c8367wQ.f59722c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f59722c) + AbstractC13186t92.m34587e(this.f59720a.hashCode() * 31, 31, this.f59721b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeferredFeatureActivation(key=");
        sb.append(this.f59720a);
        sb.append(", desiredEnabled=");
        sb.append(this.f59721b);
        sb.append(", latchedEnabled=");
        return GD0.m2532n(sb, this.f59722c, ')');
    }
}
