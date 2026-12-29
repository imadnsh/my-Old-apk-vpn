package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SJ1 implements AS1 {

    /* renamed from: a */
    public final InterfaceC0216DG f13802a;

    /* renamed from: b */
    public final InterfaceC0216DG f13803b;

    /* renamed from: c */
    public final InterfaceC0216DG f13804c;

    /* renamed from: d */
    public final InterfaceC0216DG f13805d;

    public SJ1(InterfaceC0216DG interfaceC0216DG, InterfaceC0216DG interfaceC0216DG2, InterfaceC0216DG interfaceC0216DG3, InterfaceC0216DG interfaceC0216DG4) {
        this.f13802a = interfaceC0216DG;
        this.f13803b = interfaceC0216DG2;
        this.f13804c = interfaceC0216DG3;
        this.f13805d = interfaceC0216DG4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [DG] */
    /* JADX WARN: Type inference failed for: r3v2, types: [DG] */
    /* JADX WARN: Type inference failed for: r4v2, types: [DG] */
    /* JADX WARN: Type inference failed for: r5v2, types: [DG] */
    /* renamed from: a */
    public static SJ1 m6677a(SJ1 sj1, C0498HV c0498hv, C0498HV c0498hv2, C0498HV c0498hv3, C0498HV c0498hv4, int i) {
        C0498HV c0498hv5 = c0498hv;
        if ((i & 1) != 0) {
            c0498hv5 = sj1.f13802a;
        }
        C0498HV c0498hv6 = c0498hv2;
        if ((i & 2) != 0) {
            c0498hv6 = sj1.f13803b;
        }
        C0498HV c0498hv7 = c0498hv3;
        if ((i & 4) != 0) {
            c0498hv7 = sj1.f13804c;
        }
        C0498HV c0498hv8 = c0498hv4;
        if ((i & 8) != 0) {
            c0498hv8 = sj1.f13805d;
        }
        sj1.getClass();
        return new SJ1(c0498hv5, c0498hv6, c0498hv7, c0498hv8);
    }

    @Override // p000.AS1
    /* renamed from: createOutline-Pq9zytI */
    public final AbstractC13590vh1 mo36416createOutlinePq9zytI(long j, EnumC10270bJ0 enumC10270bJ0, InterfaceC2015cR interfaceC2015cR) {
        float mo1483a = this.f13802a.mo1483a(j, interfaceC2015cR);
        float mo1483a2 = this.f13803b.mo1483a(j, interfaceC2015cR);
        float mo1483a3 = this.f13804c.mo1483a(j, interfaceC2015cR);
        float mo1483a4 = this.f13805d.mo1483a(j, interfaceC2015cR);
        float m33004c = C12417oV1.m33004c(j);
        float f = mo1483a + mo1483a4;
        if (f > m33004c) {
            float f2 = m33004c / f;
            mo1483a *= f2;
            mo1483a4 *= f2;
        }
        float f3 = mo1483a2 + mo1483a3;
        if (f3 > m33004c) {
            float f4 = m33004c / f3;
            mo1483a2 *= f4;
            mo1483a3 *= f4;
        }
        if (mo1483a < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || mo1483a2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || mo1483a3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || mo1483a4 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            AbstractC13634vw0.m35244a("Corner size in Px can't be negative(topStart = " + mo1483a + ", topEnd = " + mo1483a2 + ", bottomEnd = " + mo1483a3 + ", bottomStart = " + mo1483a4 + ")!");
        }
        if (mo1483a + mo1483a2 + mo1483a3 + mo1483a4 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return new C13264th1(Uv2.m7504g(0L, j));
        }
        C11403iE1 m7504g = Uv2.m7504g(0L, j);
        EnumC10270bJ0 enumC10270bJ02 = EnumC10270bJ0.f21742a;
        float f5 = enumC10270bJ0 == enumC10270bJ02 ? mo1483a : mo1483a2;
        long floatToRawIntBits = (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L);
        if (enumC10270bJ0 == enumC10270bJ02) {
            mo1483a = mo1483a2;
        }
        long floatToRawIntBits2 = (Float.floatToRawIntBits(mo1483a) << 32) | (Float.floatToRawIntBits(mo1483a) & 4294967295L);
        float f6 = enumC10270bJ0 == enumC10270bJ02 ? mo1483a3 : mo1483a4;
        long floatToRawIntBits3 = (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L);
        if (enumC10270bJ0 != enumC10270bJ02) {
            mo1483a4 = mo1483a3;
        }
        return new C13427uh1(new MJ1(m7504g.f47005a, m7504g.f47006b, m7504g.f47007c, m7504g.f47008d, floatToRawIntBits, floatToRawIntBits2, floatToRawIntBits3, (Float.floatToRawIntBits(mo1483a4) << 32) | (Float.floatToRawIntBits(mo1483a4) & 4294967295L)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SJ1)) {
            return false;
        }
        SJ1 sj1 = (SJ1) obj;
        return AbstractC10379bz0.m10859k(this.f13802a, sj1.f13802a) && AbstractC10379bz0.m10859k(this.f13803b, sj1.f13803b) && AbstractC10379bz0.m10859k(this.f13804c, sj1.f13804c) && AbstractC10379bz0.m10859k(this.f13805d, sj1.f13805d);
    }

    public final int hashCode() {
        return this.f13805d.hashCode() + ((this.f13804c.hashCode() + ((this.f13803b.hashCode() + (this.f13802a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f13802a + ", topEnd = " + this.f13803b + ", bottomEnd = " + this.f13804c + ", bottomStart = " + this.f13805d + ')';
    }
}
