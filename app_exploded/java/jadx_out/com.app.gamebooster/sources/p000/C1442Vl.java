package p000;

/* renamed from: Vl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1442Vl {

    /* renamed from: a */
    public final String f16465a;

    /* renamed from: b */
    public final String f16466b;

    public C1442Vl(String str, String str2) {
        this.f16465a = str;
        this.f16466b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1442Vl)) {
            return false;
        }
        C1442Vl c1442Vl = (C1442Vl) obj;
        return AbstractC10379bz0.m10859k(this.f16465a, c1442Vl.f16465a) && AbstractC10379bz0.m10859k(this.f16466b, c1442Vl.f16466b);
    }

    public final int hashCode() {
        return this.f16466b.hashCode() + (this.f16465a.hashCode() * 31);
    }

    public final String toString() {
        return AbstractC0804Lz.m4594k("[instanceId: '", this.f16465a, "', adId: '", this.f16466b, "']");
    }
}
