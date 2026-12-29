package p000;

/* renamed from: qi2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12779qi2 implements Comparable {

    /* renamed from: a */
    public final short f55725a;

    /* renamed from: a */
    public static String m33670a(short s) {
        return String.valueOf(s & 65535);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return AbstractC10379bz0.m10869u(this.f55725a & 65535, ((C12779qi2) obj).f55725a & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12779qi2) {
            return this.f55725a == ((C12779qi2) obj).f55725a;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f55725a);
    }

    public final String toString() {
        return m33670a(this.f55725a);
    }
}
