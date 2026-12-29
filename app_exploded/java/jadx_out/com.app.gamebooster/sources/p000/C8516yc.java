package p000;

import android.net.Uri;
import com.ironsource.C5211o4;

/* renamed from: yc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8516yc implements InterfaceC0993Os {

    /* renamed from: a */
    public final C1629Yc f61295a;

    /* renamed from: b */
    public final int f61296b;

    public C8516yc(C1629Yc c1629Yc, int i) {
        this.f61295a = c1629Yc;
        this.f61296b = i;
    }

    @Override // p000.InterfaceC0993Os
    /* renamed from: a */
    public final String mo2003a() {
        return null;
    }

    @Override // p000.InterfaceC0993Os
    /* renamed from: b */
    public final boolean mo2004b(Uri uri) {
        return this.f61295a.mo2004b(uri);
    }

    @Override // p000.InterfaceC0993Os
    /* renamed from: c */
    public final boolean mo2005c() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8516yc)) {
            return false;
        }
        C8516yc c8516yc = (C8516yc) obj;
        return this.f61296b == c8516yc.f61296b && this.f61295a.equals(c8516yc.f61295a);
    }

    public final int hashCode() {
        return (this.f61295a.hashCode() * C5211o4.f36846i) + this.f61296b;
    }

    public final String toString() {
        C7473jU m1094j0 = C90.m1094j0(this);
        m1094j0.m31524f(this.f61295a, "imageCacheKey");
        m1094j0.m31522d(this.f61296b, "frameIndex");
        return m1094j0.toString();
    }
}
