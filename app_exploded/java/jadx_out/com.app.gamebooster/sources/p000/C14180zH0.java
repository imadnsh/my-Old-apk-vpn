package p000;

/* renamed from: zH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14180zH0 extends AbstractC6490eM {

    /* renamed from: l */
    public final String f61757l;

    public C14180zH0(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        this.f61757l = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C14180zH0) && AbstractC10379bz0.m10859k(this.f61757l, ((C14180zH0) obj).f61757l);
    }

    public final int hashCode() {
        return this.f61757l.hashCode();
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("Class(name="), this.f61757l, ')');
    }
}
