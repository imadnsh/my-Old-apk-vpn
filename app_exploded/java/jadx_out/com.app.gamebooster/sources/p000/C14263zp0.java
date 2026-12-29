package p000;

/* renamed from: zp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14263zp0 extends AbstractC8684Ap0 {

    /* renamed from: g */
    public final String f62045g;

    public C14263zp0(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        this.f62045g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C14263zp0) && AbstractC10379bz0.m10859k(this.f62045g, ((C14263zp0) obj).f62045g);
    }

    public final int hashCode() {
        return Long.hashCode(1000L) + (this.f62045g.hashCode() * 31);
    }

    @Override // p000.AbstractC8684Ap0
    /* renamed from: t0 */
    public final String mo321t0() {
        return this.f62045g;
    }

    public final String toString() {
        return AbstractC0804Lz.m4595l(this.f62045g, ", millis=1000)", new StringBuilder("RequestTimeout(message="));
    }
}
