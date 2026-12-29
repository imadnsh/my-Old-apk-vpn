package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: zz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8604zz {

    /* renamed from: b */
    public static final long f62149b = AbstractC14007yB2.m36029f(4278190080L);

    /* renamed from: c */
    public static final long f62150c;

    /* renamed from: d */
    public static final long f62151d;

    /* renamed from: e */
    public static final long f62152e;

    /* renamed from: f */
    public static final long f62153f;

    /* renamed from: g */
    public static final long f62154g;

    /* renamed from: h */
    public static final /* synthetic */ int f62155h = 0;

    /* renamed from: a */
    public final long f62156a;

    static {
        AbstractC14007yB2.m36029f(4282664004L);
        AbstractC14007yB2.m36029f(4287137928L);
        AbstractC14007yB2.m36029f(4291611852L);
        f62150c = AbstractC14007yB2.m36029f(4294967295L);
        f62151d = AbstractC14007yB2.m36029f(4294901760L);
        AbstractC14007yB2.m36029f(4278255360L);
        f62152e = AbstractC14007yB2.m36029f(4278190335L);
        AbstractC14007yB2.m36029f(4294967040L);
        AbstractC14007yB2.m36029f(4278255615L);
        AbstractC14007yB2.m36029f(4294902015L);
        f62153f = AbstractC14007yB2.m36028e(0);
        f62154g = AbstractC14007yB2.m36026d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, C1067Pz.f12108u);
    }

    public /* synthetic */ C8604zz(long j) {
        this.f62156a = j;
    }

    /* renamed from: a */
    public static final long m36407a(long j, AbstractC0934Nz abstractC0934Nz) {
        C0146CD c0146cd;
        AbstractC0934Nz m36412f = m36412f(j);
        int i = m36412f.f10561c;
        int i2 = abstractC0934Nz.f10561c;
        if ((i | i2) < 0) {
            c0146cd = AbstractC13032sC2.m34193q(m36412f, abstractC0934Nz);
        } else {
            C12515p31 c12515p31 = AbstractC0213DD.f2524a;
            int i3 = i | (i2 << 6);
            Object m35548b = c12515p31.m35548b(i3);
            if (m35548b == null) {
                m35548b = AbstractC13032sC2.m34193q(m36412f, abstractC0934Nz);
                c12515p31.m33137i(i3, m35548b);
            }
            c0146cd = (C0146CD) m35548b;
        }
        return c0146cd.mo121a(j);
    }

    /* renamed from: b */
    public static long m36408b(float f, long j) {
        return AbstractC14007yB2.m36026d(m36414h(j), m36413g(j), m36411e(j), f, m36412f(j));
    }

    /* renamed from: c */
    public static final boolean m36409c(long j, long j2) {
        return j == j2;
    }

    /* renamed from: d */
    public static final float m36410d(long j) {
        float m3117U;
        float f;
        if ((63 & j) == 0) {
            m3117U = (float) AbstractC0492HP.m3117U((j >>> 56) & 255);
            f = 255.0f;
        } else {
            m3117U = (float) AbstractC0492HP.m3117U((j >>> 6) & 1023);
            f = 1023.0f;
        }
        return m3117U / f;
    }

    /* renamed from: e */
    public static final float m36411e(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) AbstractC0492HP.m3117U((j >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 16) & 65535);
        int i4 = 32768 & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - AbstractC11062g90.f45402a;
                return i4 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    /* renamed from: f */
    public static final AbstractC0934Nz m36412f(long j) {
        float[] fArr = C1067Pz.f12088a;
        return C1067Pz.f12112y[(int) (j & 63)];
    }

    /* renamed from: g */
    public static final float m36413g(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) AbstractC0492HP.m3117U((j >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 32) & 65535);
        int i4 = 32768 & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - AbstractC11062g90.f45402a;
                return i4 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    /* renamed from: h */
    public static final float m36414h(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) AbstractC0492HP.m3117U((j >>> 48) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 48) & 65535);
        int i4 = 32768 & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - AbstractC11062g90.f45402a;
                return i4 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    /* renamed from: i */
    public static String m36415i(long j) {
        StringBuilder sb = new StringBuilder("Color(");
        sb.append(m36414h(j));
        sb.append(", ");
        sb.append(m36413g(j));
        sb.append(", ");
        sb.append(m36411e(j));
        sb.append(", ");
        sb.append(m36410d(j));
        sb.append(", ");
        return GD0.m2531m(sb, m36412f(j).f10559a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8604zz) {
            return this.f62156a == ((C8604zz) obj).f62156a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f62156a);
    }

    public final String toString() {
        return m36415i(this.f62156a);
    }
}
