package p000;

/* renamed from: Yr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9984Yr0 {

    /* renamed from: a */
    public final int f18853a;

    /* renamed from: a */
    public static String m8702a(int i) {
        return i == -1 ? "Unspecified" : i == 0 ? "None" : i == 1 ? "Default" : i == 2 ? "Go" : i == 3 ? "Search" : i == 4 ? "Send" : i == 5 ? "Previous" : i == 6 ? "Next" : i == 7 ? "Done" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9984Yr0) {
            return this.f18853a == ((C9984Yr0) obj).f18853a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f18853a);
    }

    public final String toString() {
        return m8702a(this.f18853a);
    }
}
