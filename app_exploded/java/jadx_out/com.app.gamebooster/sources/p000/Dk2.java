package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Dk2 implements InterfaceC8113sd {

    /* renamed from: a */
    public final String f2876a;

    public Dk2(String str) {
        this.f2876a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Dk2) {
            return AbstractC10379bz0.m10859k(this.f2876a, ((Dk2) obj).f2876a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2876a.hashCode();
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("UrlAnnotation(url="), this.f2876a, ')');
    }
}
