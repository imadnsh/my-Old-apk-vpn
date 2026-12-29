package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U40 {

    /* renamed from: a */
    public final Object f15166a;

    /* renamed from: b */
    public final int f15167b;

    public U40(Object obj, int i) {
        this.f15166a = obj;
        this.f15167b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof U40)) {
            return false;
        }
        U40 u40 = (U40) obj;
        return this.f15166a == u40.f15166a && this.f15167b == u40.f15167b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f15166a) * 65535) + this.f15167b;
    }
}
