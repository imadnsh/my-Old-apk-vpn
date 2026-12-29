package p000;

/* renamed from: hD0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11237hD0 extends FB1 {

    /* renamed from: f */
    public final String f46169f;

    /* renamed from: g */
    public final String f46170g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11237hD0(String str, String str2) {
        super(17);
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, "desc");
        this.f46169f = str;
        this.f46170g = str2;
    }

    @Override // p000.FB1
    /* renamed from: N */
    public final String mo2184N() {
        return this.f46169f + ':' + this.f46170g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11237hD0)) {
            return false;
        }
        C11237hD0 c11237hD0 = (C11237hD0) obj;
        return AbstractC10379bz0.m10859k(this.f46169f, c11237hD0.f46169f) && AbstractC10379bz0.m10859k(this.f46170g, c11237hD0.f46170g);
    }

    public final int hashCode() {
        return this.f46170g.hashCode() + (this.f46169f.hashCode() * 31);
    }
}
