package p000;

/* renamed from: Il0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9108Il0 {

    /* renamed from: a */
    public final int f6578a;

    /* renamed from: a */
    public static String m3662a(int i) {
        return i == 1 ? "Hyphens.None" : i == 2 ? "Hyphens.Auto" : i == 0 ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9108Il0) {
            return this.f6578a == ((C9108Il0) obj).f6578a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6578a);
    }

    public final String toString() {
        return m3662a(this.f6578a);
    }
}
