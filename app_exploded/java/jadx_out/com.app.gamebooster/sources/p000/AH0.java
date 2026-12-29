package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AH0 extends AbstractC6490eM {

    /* renamed from: l */
    public final String f137l;

    public AH0(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        this.f137l = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AH0) && AbstractC10379bz0.m10859k(this.f137l, ((AH0) obj).f137l);
    }

    public final int hashCode() {
        return this.f137l.hashCode();
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("TypeAlias(name="), this.f137l, ')');
    }
}
