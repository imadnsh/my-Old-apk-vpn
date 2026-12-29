package p000;

import android.net.Uri;

/* renamed from: oE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7792oE {

    /* renamed from: a */
    public final Uri f53871a;

    /* renamed from: b */
    public final boolean f53872b;

    public C7792oE(boolean z, Uri uri) {
        this.f53871a = uri;
        this.f53872b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C7792oE.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
        C7792oE c7792oE = (C7792oE) obj;
        return AbstractC10379bz0.m10859k(this.f53871a, c7792oE.f53871a) && this.f53872b == c7792oE.f53872b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f53872b) + (this.f53871a.hashCode() * 31);
    }
}
