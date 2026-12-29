package p000;

import android.graphics.Bitmap;

/* renamed from: so */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8124so {

    /* renamed from: a */
    public int f57224a;

    /* renamed from: b */
    public long f57225b;

    /* renamed from: c */
    public final int f57226c;

    /* renamed from: d */
    public final int f57227d;

    /* renamed from: e */
    public final T41 f57228e;

    public C8124so(int i, int i2) {
        if (!(i > 0)) {
            throw new IllegalArgumentException();
        }
        if (!(i2 > 0)) {
            throw new IllegalArgumentException();
        }
        this.f57226c = i;
        this.f57227d = i2;
        this.f57228e = new T41(this, 6);
    }

    /* renamed from: a */
    public final synchronized void m34425a(Bitmap bitmap) {
        int m5035d = AbstractC0922No.m5035d(bitmap);
        AbstractC8978Ga2.m2704l(this.f57224a > 0, "No bitmaps registered.");
        long j = m5035d;
        AbstractC8978Ga2.m2706m(j <= this.f57225b, "Bitmap size bigger than the total registered size: %d, %d", Integer.valueOf(m5035d), Long.valueOf(this.f57225b));
        this.f57225b -= j;
        this.f57224a--;
    }

    /* renamed from: b */
    public final synchronized int m34426b() {
        return this.f57227d;
    }
}
