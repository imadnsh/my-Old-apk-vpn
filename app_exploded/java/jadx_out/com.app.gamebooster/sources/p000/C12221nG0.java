package p000;

/* renamed from: nG0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12221nG0 {

    /* renamed from: a */
    public final int f53086a;

    /* renamed from: a */
    public static String m32664a(int i) {
        return i == -1 ? "Unspecified" : i == 0 ? "None" : i == 1 ? "Characters" : i == 2 ? "Words" : i == 3 ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12221nG0) {
            return this.f53086a == ((C12221nG0) obj).f53086a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f53086a);
    }

    public final String toString() {
        return m32664a(this.f53086a);
    }
}
