package p000;

/* renamed from: n92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12205n92 {

    /* renamed from: c */
    public static final C12205n92 f52963c = new C12205n92(2, false);

    /* renamed from: d */
    public static final C12205n92 f52964d = new C12205n92(1, true);

    /* renamed from: a */
    public final int f52965a;

    /* renamed from: b */
    public final boolean f52966b;

    public C12205n92(int i, boolean z) {
        this.f52965a = i;
        this.f52966b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12205n92)) {
            return false;
        }
        C12205n92 c12205n92 = (C12205n92) obj;
        return this.f52965a == c12205n92.f52965a && this.f52966b == c12205n92.f52966b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f52966b) + (Integer.hashCode(this.f52965a) * 31);
    }

    public final String toString() {
        return equals(f52963c) ? "TextMotion.Static" : equals(f52964d) ? "TextMotion.Animated" : "Invalid";
    }
}
