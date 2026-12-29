package p000;

import android.net.Uri;

/* renamed from: tU1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13231tU1 implements InterfaceC0993Os {

    /* renamed from: a */
    public final String f57777a;

    public C13231tU1(String str) {
        str.getClass();
        this.f57777a = str;
    }

    @Override // p000.InterfaceC0993Os
    /* renamed from: a */
    public final String mo2003a() {
        return this.f57777a;
    }

    @Override // p000.InterfaceC0993Os
    /* renamed from: b */
    public final boolean mo2004b(Uri uri) {
        return this.f57777a.contains(uri.toString());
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
        if (obj instanceof C13231tU1) {
            return this.f57777a.equals(((C13231tU1) obj).f57777a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f57777a.hashCode();
    }

    public final String toString() {
        return this.f57777a;
    }
}
