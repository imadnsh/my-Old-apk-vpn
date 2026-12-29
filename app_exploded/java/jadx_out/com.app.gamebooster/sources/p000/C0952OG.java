package p000;

/* renamed from: OG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0952OG extends AbstractC7997r0 {

    /* renamed from: b */
    public static final U81 f10768b = new U81(17);

    /* renamed from: a */
    public final String f10769a;

    public C0952OG(String str) {
        super(f10768b);
        this.f10769a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0952OG) && AbstractC10379bz0.m10859k(this.f10769a, ((C0952OG) obj).f10769a);
    }

    public final int hashCode() {
        return this.f10769a.hashCode();
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("CoroutineName("), this.f10769a, ')');
    }
}
