package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class KO0 extends LO0 {

    /* renamed from: a */
    public final String f7889a;

    /* renamed from: b */
    public final C11879l92 f7890b;

    public KO0(String str, C11879l92 c11879l92) {
        this.f7889a = str;
        this.f7890b = c11879l92;
    }

    @Override // p000.LO0
    /* renamed from: a */
    public final MO0 mo3794a() {
        return null;
    }

    @Override // p000.LO0
    /* renamed from: b */
    public final C11879l92 mo3795b() {
        return this.f7890b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KO0)) {
            return false;
        }
        KO0 ko0 = (KO0) obj;
        return this.f7889a.equals(ko0.f7889a) && AbstractC10379bz0.m10859k(this.f7890b, ko0.f7890b);
    }

    public final int hashCode() {
        int hashCode = this.f7889a.hashCode() * 31;
        C11879l92 c11879l92 = this.f7890b;
        return (hashCode + (c11879l92 != null ? c11879l92.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("LinkAnnotation.Url(url="), this.f7889a, ')');
    }
}
