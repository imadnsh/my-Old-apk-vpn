package p000;

/* renamed from: lz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7646lz {

    /* renamed from: a */
    public final Class f51990a;

    /* renamed from: b */
    public final String f51991b;

    public C7646lz(Class cls, String str) {
        this.f51990a = cls;
        this.f51991b = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7646lz)) {
            return false;
        }
        C7646lz c7646lz = (C7646lz) obj;
        return this.f51990a == c7646lz.f51990a && this.f51991b.equals(c7646lz.f51991b);
    }

    public final int hashCode() {
        return this.f51991b.hashCode() + (this.f51990a.hashCode() * 31);
    }
}
