package p000;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* renamed from: jh2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11632jh2 {

    /* renamed from: a */
    public final AbstractC9087Ib0 f50240a;

    /* renamed from: b */
    public final C12432oc0 f50241b;

    /* renamed from: c */
    public final int f50242c;

    /* renamed from: d */
    public final int f50243d;

    /* renamed from: e */
    public final Object f50244e;

    public C11632jh2(AbstractC9087Ib0 abstractC9087Ib0, C12432oc0 c12432oc0, int i, int i2, Object obj) {
        this.f50240a = abstractC9087Ib0;
        this.f50241b = c12432oc0;
        this.f50242c = i;
        this.f50243d = i2;
        this.f50244e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11632jh2)) {
            return false;
        }
        C11632jh2 c11632jh2 = (C11632jh2) obj;
        return AbstractC10379bz0.m10859k(this.f50240a, c11632jh2.f50240a) && AbstractC10379bz0.m10859k(this.f50241b, c11632jh2.f50241b) && this.f50242c == c11632jh2.f50242c && this.f50243d == c11632jh2.f50243d && AbstractC10379bz0.m10859k(this.f50244e, c11632jh2.f50244e);
    }

    public final int hashCode() {
        AbstractC9087Ib0 abstractC9087Ib0 = this.f50240a;
        int m2519a = GD0.m2519a(this.f50243d, GD0.m2519a(this.f50242c, (((abstractC9087Ib0 == null ? 0 : abstractC9087Ib0.hashCode()) * 31) + this.f50241b.f54099a) * 31, 31), 31);
        Object obj = this.f50244e;
        return m2519a + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.f50240a);
        sb.append(", fontWeight=");
        sb.append(this.f50241b);
        sb.append(", fontStyle=");
        String str = "Invalid";
        int i = this.f50242c;
        sb.append((Object) (i == 0 ? ReactProgressBarViewManager.DEFAULT_STYLE : i == 1 ? "Italic" : "Invalid"));
        sb.append(", fontSynthesis=");
        int i2 = this.f50243d;
        if (i2 == 0) {
            str = "None";
        } else if (i2 == 1) {
            str = "Weight";
        } else if (i2 == 2) {
            str = "Style";
        } else if (i2 == 65535) {
            str = "All";
        }
        sb.append((Object) str);
        sb.append(", resourceLoaderCacheKey=");
        sb.append(this.f50244e);
        sb.append(')');
        return sb.toString();
    }
}
