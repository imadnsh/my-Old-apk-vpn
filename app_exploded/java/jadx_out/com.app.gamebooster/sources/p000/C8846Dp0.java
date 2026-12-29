package p000;

/* renamed from: Dp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8846Dp0 {

    /* renamed from: a */
    public final String f2945a;

    public C8846Dp0(String str) {
        AbstractC10379bz0.m10865q(str, "host");
        this.f2945a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8846Dp0) && AbstractC10379bz0.m10859k(this.f2945a, ((C8846Dp0) obj).f2945a);
    }

    public final int hashCode() {
        return this.f2945a.hashCode();
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("Hostname(host="), this.f2945a, ')');
    }
}
