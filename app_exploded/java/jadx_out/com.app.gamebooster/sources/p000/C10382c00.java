package p000;

/* renamed from: c00, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10382c00 {

    /* renamed from: a */
    public final int f22207a;

    /* renamed from: a */
    public static String m10891a(int i) {
        if (i == 0) {
            return "EmojiSupportMatch.Default";
        }
        if (i == 1) {
            return "EmojiSupportMatch.None";
        }
        if (i == 2) {
            return "EmojiSupportMatch.All";
        }
        return "Invalid(value=" + i + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10382c00) {
            return this.f22207a == ((C10382c00) obj).f22207a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f22207a);
    }

    public final String toString() {
        return m10891a(this.f22207a);
    }
}
