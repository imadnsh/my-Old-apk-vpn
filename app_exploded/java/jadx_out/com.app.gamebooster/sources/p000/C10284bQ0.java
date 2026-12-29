package p000;

/* renamed from: bQ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10284bQ0 extends AbstractC9087Ib0 {

    /* renamed from: c */
    public final K71 f21789c;

    public C10284bQ0(K71 k71) {
        this.f21789c = k71;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10284bQ0) {
            return this.f21789c.equals(((C10284bQ0) obj).f21789c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f21789c.hashCode();
    }

    public final String toString() {
        return "LoadedFontFamily(typeface=" + this.f21789c + ')';
    }
}
