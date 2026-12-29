package p000;

/* renamed from: f92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10901f92 {

    /* renamed from: a */
    public final C10738e92 f44681a;

    /* renamed from: b */
    public YI0 f44682b = null;

    /* renamed from: c */
    public YI0 f44683c;

    public C10901f92(C10738e92 c10738e92, YI0 yi0) {
        this.f44681a = c10738e92;
        this.f44683c = yi0;
    }

    /* renamed from: a */
    public final long m29308a(long j) {
        C11403iE1 c11403iE1;
        YI0 yi0 = this.f44682b;
        C11403iE1 c11403iE12 = C11403iE1.f47004e;
        if (yi0 != null) {
            if (yi0.mo8553k()) {
                YI0 yi02 = this.f44683c;
                c11403iE1 = yi02 != null ? yi02.mo8546C(yi0, true) : null;
            } else {
                c11403iE1 = c11403iE12;
            }
            if (c11403iE1 != null) {
                c11403iE12 = c11403iE1;
            }
        }
        int i = (int) (j >> 32);
        float intBitsToFloat = Float.intBitsToFloat(i);
        float f = c11403iE12.f47005a;
        if (intBitsToFloat >= f) {
            float intBitsToFloat2 = Float.intBitsToFloat(i);
            f = c11403iE12.f47007c;
            if (intBitsToFloat2 <= f) {
                f = Float.intBitsToFloat(i);
            }
        }
        int i2 = (int) (j & 4294967295L);
        float intBitsToFloat3 = Float.intBitsToFloat(i2);
        float f2 = c11403iE12.f47006b;
        if (intBitsToFloat3 >= f2) {
            float intBitsToFloat4 = Float.intBitsToFloat(i2);
            f2 = c11403iE12.f47008d;
            if (intBitsToFloat4 <= f2) {
                f2 = Float.intBitsToFloat(i2);
            }
        }
        return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
    }

    /* renamed from: b */
    public final int m29309b(long j, boolean z) {
        if (z) {
            j = m29308a(j);
        }
        return this.f44681a.f43866b.m6612g(m29311d(j));
    }

    /* renamed from: c */
    public final boolean m29310c(long j) {
        long m29311d = m29311d(m29308a(j));
        float intBitsToFloat = Float.intBitsToFloat((int) (4294967295L & m29311d));
        C10738e92 c10738e92 = this.f44681a;
        int m6610e = c10738e92.f43866b.m6610e(intBitsToFloat);
        int i = (int) (m29311d >> 32);
        return Float.intBitsToFloat(i) >= c10738e92.m29014e(m6610e) && Float.intBitsToFloat(i) <= c10738e92.m29015f(m6610e);
    }

    /* renamed from: d */
    public final long m29311d(long j) {
        YI0 yi0;
        YI0 yi02 = this.f44682b;
        if (yi02 == null) {
            return j;
        }
        if (!yi02.mo8553k()) {
            yi02 = null;
        }
        if (yi02 == null || (yi0 = this.f44683c) == null) {
            return j;
        }
        YI0 yi03 = yi0.mo8553k() ? yi0 : null;
        return yi03 == null ? j : yi02.mo8557x(yi03, j);
    }

    /* renamed from: e */
    public final long m29312e(long j) {
        YI0 yi0;
        YI0 yi02 = this.f44682b;
        if (yi02 == null) {
            return j;
        }
        if (!yi02.mo8553k()) {
            yi02 = null;
        }
        if (yi02 == null || (yi0 = this.f44683c) == null) {
            return j;
        }
        YI0 yi03 = yi0.mo8553k() ? yi0 : null;
        return yi03 == null ? j : yi03.mo8557x(yi02, j);
    }
}
