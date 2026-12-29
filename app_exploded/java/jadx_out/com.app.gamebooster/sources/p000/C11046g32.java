package p000;

/* renamed from: g32, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11046g32 {

    /* renamed from: a */
    public final String f45361a;

    /* renamed from: b */
    public final String f45362b;

    public C11046g32(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "label");
        AbstractC10379bz0.m10865q(str2, "value");
        this.f45361a = str;
        this.f45362b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11046g32)) {
            return false;
        }
        C11046g32 c11046g32 = (C11046g32) obj;
        return AbstractC10379bz0.m10859k(this.f45361a, c11046g32.f45361a) && AbstractC10379bz0.m10859k(this.f45362b, c11046g32.f45362b);
    }

    public final int hashCode() {
        return this.f45362b.hashCode() + (this.f45361a.hashCode() * 31);
    }

    public final String toString() {
        return AbstractC0804Lz.m4594k("SummaryMetric(label=", this.f45361a, ", value=", this.f45362b, ")");
    }
}
