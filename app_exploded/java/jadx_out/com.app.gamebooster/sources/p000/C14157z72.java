package p000;

/* renamed from: z72, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14157z72 {

    /* renamed from: a */
    public final int f61640a;

    /* renamed from: a */
    public static String m36284a(int i) {
        return i == 1 ? "Ltr" : i == 2 ? "Rtl" : i == 3 ? "Content" : i == 4 ? "ContentOrLtr" : i == 5 ? "ContentOrRtl" : i == 0 ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C14157z72) {
            return this.f61640a == ((C14157z72) obj).f61640a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f61640a);
    }

    public final String toString() {
        return m36284a(this.f61640a);
    }
}
