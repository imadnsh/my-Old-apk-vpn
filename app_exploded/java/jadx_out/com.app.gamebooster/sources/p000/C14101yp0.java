package p000;

/* renamed from: yp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14101yp0 extends AbstractC8684Ap0 {

    /* renamed from: g */
    public final String f61434g;

    public C14101yp0(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        this.f61434g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C14101yp0) && AbstractC10379bz0.m10859k(this.f61434g, ((C14101yp0) obj).f61434g);
    }

    public final int hashCode() {
        return this.f61434g.hashCode();
    }

    @Override // p000.AbstractC8684Ap0
    /* renamed from: t0 */
    public final String mo321t0() {
        return this.f61434g;
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("IO(message="), this.f61434g, ')');
    }
}
