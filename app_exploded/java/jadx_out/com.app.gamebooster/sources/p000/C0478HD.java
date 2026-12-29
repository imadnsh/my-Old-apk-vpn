package p000;

import androidx.media3.common.C1848C;

/* renamed from: HD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0478HD implements ZO1, VO1 {

    /* renamed from: a */
    public final long f5569a;

    /* renamed from: b */
    public final long f5570b;

    /* renamed from: c */
    public final int f5571c;

    /* renamed from: d */
    public final long f5572d;

    /* renamed from: e */
    public final int f5573e;

    /* renamed from: f */
    public final long f5574f;

    /* renamed from: g */
    public final boolean f5575g;

    /* renamed from: h */
    public final int f5576h;

    /* renamed from: i */
    public final long f5577i;

    public C0478HD(long j, int i, int i2, long j2, boolean z) {
        this.f5569a = j;
        this.f5570b = j2;
        this.f5571c = i2 == -1 ? 1 : i2;
        this.f5573e = i;
        this.f5575g = z;
        if (j == -1) {
            this.f5572d = -1L;
            this.f5574f = C1848C.TIME_UNSET;
        } else {
            long j3 = j - j2;
            this.f5572d = j3;
            this.f5574f = (Math.max(0L, j3) * 8000000) / i;
        }
        this.f5576h = i;
        this.f5577i = j == -1 ? -1L : j;
    }

    @Override // p000.VO1
    /* renamed from: d */
    public final UO1 mo383d(long j) {
        long j2 = this.f5572d;
        long j3 = this.f5570b;
        if (j2 == -1 && !this.f5575g) {
            XO1 xo1 = new XO1(0L, j3);
            return new UO1(xo1, xo1);
        }
        int i = this.f5573e;
        long j4 = this.f5571c;
        long j5 = (((i * j) / 8000000) / j4) * j4;
        if (j2 != -1) {
            j5 = Math.min(j5, j2 - j4);
        }
        long max = Math.max(j5, 0L) + j3;
        long max2 = (Math.max(0L, max - j3) * 8000000) / i;
        XO1 xo12 = new XO1(max2, max);
        if (j2 != -1 && max2 < j) {
            long j6 = max + j4;
            if (j6 < this.f5569a) {
                return new UO1(xo12, new XO1((Math.max(0L, j6 - j3) * 8000000) / i, j6));
            }
        }
        return new UO1(xo12, xo12);
    }

    @Override // p000.ZO1
    /* renamed from: f */
    public final long mo2059f() {
        return this.f5577i;
    }

    @Override // p000.VO1
    /* renamed from: g */
    public final boolean mo384g() {
        return this.f5572d != -1 || this.f5575g;
    }

    @Override // p000.ZO1
    /* renamed from: h */
    public final long mo2060h(long j) {
        return (Math.max(0L, j - this.f5570b) * 8000000) / this.f5573e;
    }

    @Override // p000.ZO1
    /* renamed from: j */
    public final int mo2061j() {
        return this.f5576h;
    }

    @Override // p000.VO1
    /* renamed from: k */
    public final long mo385k() {
        return this.f5574f;
    }
}
