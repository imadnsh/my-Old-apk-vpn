package p000;

/* renamed from: Ha0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9030Ha0 {

    /* renamed from: a */
    public final int f5857a;

    /* renamed from: a */
    public static String m3234a(int i) {
        return i == 1 ? "Next" : i == 2 ? "Previous" : i == 3 ? "Left" : i == 4 ? "Right" : i == 5 ? "Up" : i == 6 ? "Down" : i == 7 ? "Enter" : i == 8 ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9030Ha0) {
            return this.f5857a == ((C9030Ha0) obj).f5857a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5857a);
    }

    public final String toString() {
        return m3234a(this.f5857a);
    }
}
