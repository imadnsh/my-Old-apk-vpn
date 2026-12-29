package p000;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.common.time.RealtimeSinceBootClock;

/* renamed from: Eo */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0315Eo implements InterfaceC0993Os {

    /* renamed from: a */
    public final String f3716a;

    /* renamed from: b */
    public final FH1 f3717b;

    /* renamed from: c */
    public final LJ1 f3718c;

    /* renamed from: d */
    public final C10192ar0 f3719d;

    /* renamed from: e */
    public final InterfaceC0993Os f3720e;

    /* renamed from: f */
    public final String f3721f;

    /* renamed from: g */
    public Object f3722g;

    /* renamed from: h */
    public final int f3723h;

    public C0315Eo(String str, FH1 fh1, LJ1 lj1, C10192ar0 c10192ar0, InterfaceC0993Os interfaceC0993Os, String str2) {
        AbstractC10379bz0.m10865q(str, "sourceString");
        AbstractC10379bz0.m10865q(lj1, "rotationOptions");
        AbstractC10379bz0.m10865q(c10192ar0, "imageDecodeOptions");
        this.f3716a = str;
        this.f3717b = fh1;
        this.f3718c = lj1;
        this.f3719d = c10192ar0;
        this.f3720e = interfaceC0993Os;
        this.f3721f = str2;
        this.f3723h = ((((c10192ar0.hashCode() + ((lj1.hashCode() + (((str.hashCode() * 31) + (fh1 != null ? fh1.hashCode() : 0)) * 31)) * 31)) * 31) + (interfaceC0993Os != null ? interfaceC0993Os.hashCode() : 0)) * 31) + (str2 != null ? str2.hashCode() : 0);
        RealtimeSinceBootClock.get().getClass();
        SystemClock.elapsedRealtime();
    }

    @Override // p000.InterfaceC0993Os
    /* renamed from: a */
    public final String mo2003a() {
        return this.f3716a;
    }

    @Override // p000.InterfaceC0993Os
    /* renamed from: b */
    public final boolean mo2004b(Uri uri) {
        AbstractC10379bz0.m10865q(uri, "uri");
        String uri2 = uri.toString();
        AbstractC10379bz0.m10864p(uri2, "toString(...)");
        return AbstractC13814x12.m35631y0(this.f3716a, uri2, false);
    }

    @Override // p000.InterfaceC0993Os
    /* renamed from: c */
    public final boolean mo2005c() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0315Eo.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.cache.BitmapMemoryCacheKey");
        C0315Eo c0315Eo = (C0315Eo) obj;
        return AbstractC10379bz0.m10859k(this.f3716a, c0315Eo.f3716a) && AbstractC10379bz0.m10859k(this.f3717b, c0315Eo.f3717b) && AbstractC10379bz0.m10859k(this.f3718c, c0315Eo.f3718c) && AbstractC10379bz0.m10859k(this.f3719d, c0315Eo.f3719d) && AbstractC10379bz0.m10859k(this.f3720e, c0315Eo.f3720e) && AbstractC10379bz0.m10859k(this.f3721f, c0315Eo.f3721f);
    }

    public final int hashCode() {
        return this.f3723h;
    }

    public final String toString() {
        return "BitmapMemoryCacheKey(sourceString=" + this.f3716a + ", resizeOptions=" + this.f3717b + ", rotationOptions=" + this.f3718c + ", imageDecodeOptions=" + this.f3719d + ", postprocessorCacheKey=" + this.f3720e + ", postprocessorName=" + this.f3721f + ")";
    }
}
