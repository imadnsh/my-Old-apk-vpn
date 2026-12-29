package p000;

/* renamed from: Bo1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8737Bo1 {

    /* renamed from: c */
    public static final C8737Bo1 f1300c = new C8737Bo1(0, false);

    /* renamed from: a */
    public final boolean f1301a;

    /* renamed from: b */
    public final int f1302b;

    public C8737Bo1() {
        this.f1301a = false;
        this.f1302b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8737Bo1)) {
            return false;
        }
        C8737Bo1 c8737Bo1 = (C8737Bo1) obj;
        return this.f1301a == c8737Bo1.f1301a && this.f1302b == c8737Bo1.f1302b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1302b) + (Boolean.hashCode(this.f1301a) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f1301a + ", emojiSupportMatch=" + ((Object) C10382c00.m10891a(this.f1302b)) + ')';
    }

    public C8737Bo1(int i, boolean z) {
        this.f1301a = z;
        this.f1302b = i;
    }
}
