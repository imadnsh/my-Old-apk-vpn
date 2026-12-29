package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class J62 {

    /* renamed from: a */
    public final int f6844a;

    /* renamed from: a */
    public static String m3742a(int i) {
        return i == 1 ? "Left" : i == 2 ? "Right" : i == 3 ? "Center" : i == 4 ? "Justify" : i == 5 ? "Start" : i == 6 ? "End" : i == 0 ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof J62) {
            return this.f6844a == ((J62) obj).f6844a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6844a);
    }

    public final String toString() {
        return m3742a(this.f6844a);
    }
}
