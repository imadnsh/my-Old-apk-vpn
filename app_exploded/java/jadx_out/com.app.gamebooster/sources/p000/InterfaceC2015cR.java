package p000;

/* renamed from: cR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface InterfaceC2015cR {
    /* renamed from: G */
    default int mo1649G(float f) {
        float mo1656f0 = mo1656f0(f);
        if (Float.isInfinite(mo1656f0)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(mo1656f0);
    }

    /* renamed from: I */
    default float mo1650I(long j) {
        if (!N92.m4900a(M92.m4648b(j), 4294967296L)) {
            AbstractC13471uw0.m35011b("Only Sp can convert to Px");
        }
        return mo1656f0(mo1661n(j));
    }

    /* renamed from: X */
    default float mo1651X(int i) {
        return i / getDensity();
    }

    /* renamed from: Y */
    default float mo1652Y(float f) {
        return f / getDensity();
    }

    /* renamed from: d0 */
    float mo498d0();

    /* renamed from: f0 */
    default float mo1656f0(float f) {
        return getDensity() * f;
    }

    float getDensity();

    /* renamed from: h */
    default long mo1657h(float f) {
        float[] fArr = AbstractC10963fc0.f45071a;
        if (mo498d0() < 1.03f) {
            return AbstractC14007yB2.m36013Q(f / mo498d0(), 4294967296L);
        }
        InterfaceC10800ec0 m29491a = AbstractC10963fc0.m29491a(mo498d0());
        return AbstractC14007yB2.m36013Q(m29491a != null ? m29491a.mo29162a(f) : f / mo498d0(), 4294967296L);
    }

    /* renamed from: i */
    default long mo1658i(long j) {
        if (j != 9205357640488583168L) {
            return AbstractC12937rh0.m33908b(mo1652Y(Float.intBitsToFloat((int) (j >> 32))), mo1652Y(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    /* renamed from: m0 */
    default long mo1660m0(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float mo1656f0 = mo1656f0(C0625JV.m3802b(j));
        float mo1656f02 = mo1656f0(C0625JV.m3801a(j));
        return (Float.floatToRawIntBits(mo1656f02) & 4294967295L) | (Float.floatToRawIntBits(mo1656f0) << 32);
    }

    /* renamed from: n */
    default float mo1661n(long j) {
        float m4649c;
        float mo498d0;
        if (!N92.m4900a(M92.m4648b(j), 4294967296L)) {
            AbstractC13471uw0.m35011b("Only Sp can convert to Px");
        }
        float[] fArr = AbstractC10963fc0.f45071a;
        if (mo498d0() >= 1.03f) {
            InterfaceC10800ec0 m29491a = AbstractC10963fc0.m29491a(mo498d0());
            m4649c = M92.m4649c(j);
            if (m29491a != null) {
                return m29491a.mo29163b(m4649c);
            }
            mo498d0 = mo498d0();
        } else {
            m4649c = M92.m4649c(j);
            mo498d0 = mo498d0();
        }
        return mo498d0 * m4649c;
    }

    /* renamed from: u */
    default long mo1662u(float f) {
        return mo1657h(mo1652Y(f));
    }
}
