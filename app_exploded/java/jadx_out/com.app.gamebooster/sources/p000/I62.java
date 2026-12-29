package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class I62 {

    /* renamed from: a */
    public final int f6196a;

    /* renamed from: a */
    public static String m3431a(int i) {
        return i == 1 ? "Left" : i == 2 ? "Right" : i == 3 ? "Center" : i == 4 ? "Start" : i == 5 ? "End" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof I62) {
            return this.f6196a == ((I62) obj).f6196a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6196a);
    }

    public final String toString() {
        return m3431a(this.f6196a);
    }
}
