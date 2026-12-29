package p000;

/* renamed from: iD0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11400iD0 extends FB1 {

    /* renamed from: f */
    public final String f46995f;

    /* renamed from: g */
    public final String f46996g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11400iD0(String str, String str2) {
        super(17);
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, "desc");
        this.f46995f = str;
        this.f46996g = str2;
    }

    @Override // p000.FB1
    /* renamed from: N */
    public final String mo2184N() {
        return this.f46995f + this.f46996g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11400iD0)) {
            return false;
        }
        C11400iD0 c11400iD0 = (C11400iD0) obj;
        return AbstractC10379bz0.m10859k(this.f46995f, c11400iD0.f46995f) && AbstractC10379bz0.m10859k(this.f46996g, c11400iD0.f46996g);
    }

    public final int hashCode() {
        return this.f46996g.hashCode() + (this.f46995f.hashCode() * 31);
    }
}
