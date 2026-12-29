package p000;

/* renamed from: Np0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9386Np0 implements InterfaceC9494Pp0 {

    /* renamed from: a */
    public final String f10453a;

    /* renamed from: b */
    public final String f10454b;

    public C9386Np0(String str, String str2) {
        AbstractC10379bz0.m10865q(str2, "message");
        this.f10453a = str;
        this.f10454b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9386Np0)) {
            return false;
        }
        C9386Np0 c9386Np0 = (C9386Np0) obj;
        return AbstractC10379bz0.m10859k(this.f10453a, c9386Np0.f10453a) && AbstractC10379bz0.m10859k(this.f10454b, c9386Np0.f10454b);
    }

    public final int hashCode() {
        return this.f10454b.hashCode() + (this.f10453a.hashCode() * 31);
    }

    public final String toString() {
        return AbstractC0804Lz.m4594k("Failed(code=", this.f10453a, ", message=", this.f10454b, ")");
    }
}
