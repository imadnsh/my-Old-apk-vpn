package p000;

import android.graphics.Bitmap;

/* renamed from: tV1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13233tV1 implements InterfaceC12639pq1 {

    /* renamed from: a */
    public final UU0 f57779a;

    /* renamed from: b */
    public int f57780b;

    /* renamed from: c */
    public Bitmap.Config f57781c;

    public C13233tV1(UU0 uu0) {
        this.f57779a = uu0;
    }

    @Override // p000.InterfaceC12639pq1
    /* renamed from: a */
    public final void mo7005a() {
        this.f57779a.m7E0(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C13233tV1) {
            C13233tV1 c13233tV1 = (C13233tV1) obj;
            if (this.f57780b == c13233tV1.f57780b && AbstractC10992fl2.m29624b(this.f57781c, c13233tV1.f57781c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f57780b * 31;
        Bitmap.Config config = this.f57781c;
        return i + (config != null ? config.hashCode() : 0);
    }

    public final String toString() {
        return C13396uV1.m34913c(this.f57780b, this.f57781c);
    }
}
