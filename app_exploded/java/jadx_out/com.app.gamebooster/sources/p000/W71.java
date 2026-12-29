package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class W71 {

    /* renamed from: a */
    public final String f16734a;

    /* renamed from: b */
    public final String f16735b;

    /* renamed from: c */
    public final EnumC12693q81 f16736c;

    public W71(EnumC12693q81 enumC12693q81, String str, String str2) {
        AbstractC10379bz0.m10865q(str, "networkType");
        AbstractC10379bz0.m10865q(str2, "rawValue");
        this.f16734a = str;
        this.f16735b = str2;
        this.f16736c = enumC12693q81;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W71)) {
            return false;
        }
        W71 w71 = (W71) obj;
        return AbstractC10379bz0.m10859k(this.f16734a, w71.f16734a) && AbstractC10379bz0.m10859k(this.f16735b, w71.f16735b) && this.f16736c == w71.f16736c;
    }

    public final int hashCode() {
        return this.f16736c.hashCode() + AbstractC13186t92.m34585c(this.f16734a.hashCode() * 31, 31, this.f16735b);
    }

    public final String toString() {
        StringBuilder m34593k = AbstractC13186t92.m34593k("NetworkInfoState(networkType=", this.f16734a, ", rawValue=", this.f16735b, ", status=");
        m34593k.append(this.f16736c);
        m34593k.append(")");
        return m34593k.toString();
    }
}
