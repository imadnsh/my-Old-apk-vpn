package p000;

import android.net.Uri;

/* renamed from: Yc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1629Yc implements InterfaceC0993Os {

    /* renamed from: a */
    public final boolean f18695a;

    /* renamed from: b */
    public final String f18696b;

    public C1629Yc(int i, boolean z) {
        this.f18695a = z;
        this.f18696b = AbstractC9327Mm1.m4805l(i, "anim://");
    }

    @Override // p000.InterfaceC0993Os
    /* renamed from: a */
    public final String mo2003a() {
        return this.f18696b;
    }

    @Override // p000.InterfaceC0993Os
    /* renamed from: b */
    public final boolean mo2004b(Uri uri) {
        AbstractC10379bz0.m10865q(uri, "uri");
        String uri2 = uri.toString();
        AbstractC10379bz0.m10864p(uri2, "toString(...)");
        return E12.m1735v0(uri2, this.f18696b, false);
    }

    @Override // p000.InterfaceC0993Os
    /* renamed from: c */
    public final boolean mo2005c() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (!this.f18695a) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || !C1629Yc.class.equals(obj.getClass())) {
            return false;
        }
        return AbstractC10379bz0.m10859k(this.f18696b, ((C1629Yc) obj).f18696b);
    }

    public final int hashCode() {
        return !this.f18695a ? super.hashCode() : this.f18696b.hashCode();
    }
}
