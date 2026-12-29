package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class JG0 {

    /* renamed from: a */
    public final int f6996a;

    /* renamed from: a */
    public static String m3779a(int i) {
        return i == 0 ? "Unspecified" : i == 1 ? "Text" : i == 2 ? "Ascii" : i == 3 ? "Number" : i == 4 ? "Phone" : i == 5 ? "Uri" : i == 6 ? "Email" : i == 7 ? "Password" : i == 8 ? "NumberPassword" : i == 9 ? "Decimal" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof JG0) {
            return this.f6996a == ((JG0) obj).f6996a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6996a);
    }

    public final String toString() {
        return m3779a(this.f6996a);
    }
}
