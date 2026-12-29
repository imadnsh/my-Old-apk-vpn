package p000;

/* renamed from: dq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10680dq1 {

    /* renamed from: a */
    public final int f43659a;

    /* renamed from: a */
    public static String m28922a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10680dq1) {
            return this.f43659a == ((C10680dq1) obj).f43659a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f43659a);
    }

    public final String toString() {
        return m28922a(this.f43659a);
    }
}
