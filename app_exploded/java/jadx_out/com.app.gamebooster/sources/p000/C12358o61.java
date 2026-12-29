package p000;

/* renamed from: o61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12358o61 {

    /* renamed from: a */
    public final String f53747a;

    /* renamed from: b */
    public final Throwable f53748b;

    /* renamed from: c */
    public final boolean f53749c;

    public C12358o61(String str, Throwable th, boolean z) {
        this.f53747a = str;
        this.f53748b = th;
        this.f53749c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12358o61)) {
            return false;
        }
        C12358o61 c12358o61 = (C12358o61) obj;
        return AbstractC10379bz0.m10859k(this.f53747a, c12358o61.f53747a) && AbstractC10379bz0.m10859k(this.f53748b, c12358o61.f53748b) && this.f53749c == c12358o61.f53749c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f53749c) + ((this.f53748b.hashCode() + (this.f53747a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ReactReloadFailure(reason=" + this.f53747a + ", error=" + this.f53748b + ", canRetry=" + this.f53749c + ")";
    }
}
