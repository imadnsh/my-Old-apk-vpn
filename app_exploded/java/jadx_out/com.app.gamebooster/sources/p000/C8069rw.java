package p000;

import android.os.SystemClock;

/* renamed from: rw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8069rw {

    /* renamed from: a */
    public final /* synthetic */ int f56558a;

    /* renamed from: b */
    public long f56559b;

    /* renamed from: c */
    public Object f56560c;

    public C8069rw(C1303Tc c1303Tc) {
        this.f56558a = 2;
        this.f56560c = c1303Tc;
        this.f56559b = -1L;
    }

    /* renamed from: a */
    public long m33994a(long j, long j2, float f) {
        long m34282g = C13089sd1.m34282g(this.f56559b, C13089sd1.m34281f(j, j2));
        this.f56559b = m34282g;
        if ((((EnumC8937Fg1) this.f56560c) == null ? C13089sd1.m34278c(m34282g) : Math.abs(m34001h(m34282g))) < f) {
            return 9205357640488583168L;
        }
        if (((EnumC8937Fg1) this.f56560c) == null) {
            long j3 = this.f56559b;
            float intBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32)) / C13089sd1.m34278c(j3);
            return C13089sd1.m34281f(this.f56559b, C13089sd1.m34283h(f, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j3 & 4294967295L)) / r6) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)));
        }
        float m34001h = m34001h(this.f56559b) - (Math.signum(m34001h(this.f56559b)) * f);
        long j4 = this.f56559b;
        EnumC8937Fg1 enumC8937Fg1 = (EnumC8937Fg1) this.f56560c;
        EnumC8937Fg1 enumC8937Fg12 = EnumC8937Fg1.f4455b;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (enumC8937Fg1 == enumC8937Fg12 ? j4 & 4294967295L : j4 >> 32));
        if (((EnumC8937Fg1) this.f56560c) == enumC8937Fg12) {
            return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(m34001h) << 32);
        }
        return (Float.floatToRawIntBits(m34001h) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat2) << 32);
    }

    /* renamed from: b */
    public void m33995b(int i) {
        if (i < 64) {
            this.f56559b &= ~(1 << i);
            return;
        }
        C8069rw c8069rw = (C8069rw) this.f56560c;
        if (c8069rw != null) {
            c8069rw.m33995b(i - 64);
        }
    }

    /* renamed from: c */
    public int m33996c(int i) {
        C8069rw c8069rw = (C8069rw) this.f56560c;
        if (c8069rw == null) {
            return i >= 64 ? Long.bitCount(this.f56559b) : Long.bitCount(this.f56559b & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.f56559b & ((1 << i) - 1));
        }
        return Long.bitCount(this.f56559b) + c8069rw.m33996c(i - 64);
    }

    /* renamed from: d */
    public void m33997d() {
        if (((C8069rw) this.f56560c) == null) {
            this.f56560c = new C8069rw(0);
        }
    }

    /* renamed from: e */
    public boolean m33998e(int i) {
        if (i < 64) {
            return (this.f56559b & (1 << i)) != 0;
        }
        m33997d();
        return ((C8069rw) this.f56560c).m33998e(i - 64);
    }

    /* renamed from: f */
    public long m33999f() {
        C1303Tc c1303Tc = (C1303Tc) this.f56560c;
        long j = this.f56559b;
        if (j != -1) {
            return j;
        }
        this.f56559b = 0L;
        int m7031a = c1303Tc.m7031a();
        for (int i = 0; i < m7031a; i++) {
            this.f56559b += c1303Tc.m7032b(i);
        }
        return this.f56559b;
    }

    /* renamed from: g */
    public void m34000g(int i, boolean z) {
        if (i >= 64) {
            m33997d();
            ((C8069rw) this.f56560c).m34000g(i - 64, z);
            return;
        }
        long j = this.f56559b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.f56559b = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            m34004k(i);
        } else {
            m33995b(i);
        }
        if (z2 || ((C8069rw) this.f56560c) != null) {
            m33997d();
            ((C8069rw) this.f56560c).m34000g(0, z2);
        }
    }

    /* renamed from: h */
    public float m34001h(long j) {
        return Float.intBitsToFloat((int) (((EnumC8937Fg1) this.f56560c) == EnumC8937Fg1.f4455b ? j >> 32 : j & 4294967295L));
    }

    /* renamed from: i */
    public boolean m34002i(int i) {
        if (i >= 64) {
            m33997d();
            return ((C8069rw) this.f56560c).m34002i(i - 64);
        }
        long j = 1 << i;
        long j2 = this.f56559b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.f56559b = j3;
        long j4 = j - 1;
        this.f56559b = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        C8069rw c8069rw = (C8069rw) this.f56560c;
        if (c8069rw != null) {
            if (c8069rw.m33998e(0)) {
                m34004k(63);
            }
            ((C8069rw) this.f56560c).m34002i(0);
        }
        return z;
    }

    /* renamed from: j */
    public void m34003j() {
        this.f56559b = 0L;
        C8069rw c8069rw = (C8069rw) this.f56560c;
        if (c8069rw != null) {
            c8069rw.m34003j();
        }
    }

    /* renamed from: k */
    public void m34004k(int i) {
        if (i < 64) {
            this.f56559b |= 1 << i;
        } else {
            m33997d();
            ((C8069rw) this.f56560c).m34004k(i - 64);
        }
    }

    /* renamed from: l */
    public void m34005l(Exception exc) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.f56560c) == null) {
            this.f56560c = exc;
            this.f56559b = 100 + elapsedRealtime;
        }
        if (elapsedRealtime >= this.f56559b) {
            Exception exc2 = (Exception) this.f56560c;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = (Exception) this.f56560c;
            this.f56560c = null;
            throw exc3;
        }
    }

    public String toString() {
        switch (this.f56558a) {
            case 0:
                if (((C8069rw) this.f56560c) == null) {
                    return Long.toBinaryString(this.f56559b);
                }
                return ((C8069rw) this.f56560c).toString() + "xx" + Long.toBinaryString(this.f56559b);
            default:
                return super.toString();
        }
    }

    public C8069rw(long j, C11081gG1 c11081gG1) {
        this.f56558a = 3;
        this.f56559b = j;
        this.f56560c = c11081gG1;
    }

    public C8069rw(int i) {
        this.f56558a = i;
        switch (i) {
            case 1:
                break;
            default:
                this.f56559b = 0L;
                break;
        }
    }

    public C8069rw(long j, EnumC8937Fg1 enumC8937Fg1) {
        this.f56558a = 4;
        this.f56560c = enumC8937Fg1;
        this.f56559b = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8069rw(EnumC8937Fg1 enumC8937Fg1) {
        this(0L, enumC8937Fg1);
        this.f56558a = 4;
    }
}
