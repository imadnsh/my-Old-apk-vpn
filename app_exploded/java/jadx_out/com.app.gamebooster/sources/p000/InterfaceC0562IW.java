package p000;

/* renamed from: IW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface InterfaceC0562IW extends InterfaceC2015cR {
    /* renamed from: B */
    static void m3580B(C13697wJ0 c13697wJ0, AbstractC1191Rq abstractC1191Rq, long j, long j2, long j3, AbstractC0626JW abstractC0626JW, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j4 = j;
        c13697wJ0.m35347j(abstractC1191Rq, j4, (i & 4) != 0 ? m3581b0(c13697wJ0.f59631a.mo3592b(), j4) : j2, j3, 1.0f, (i & 32) != 0 ? G70.f4784a : abstractC0626JW);
    }

    /* renamed from: b0 */
    static long m3581b0(long j, long j2) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    /* renamed from: c0 */
    static /* synthetic */ void m3582c0(InterfaceC0562IW interfaceC0562IW, InterfaceC11809km1 interfaceC11809km1, AbstractC1191Rq abstractC1191Rq, float f, AbstractC0626JW abstractC0626JW, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            abstractC0626JW = G70.f4784a;
        }
        interfaceC0562IW.mo3591a0(interfaceC11809km1, abstractC1191Rq, f2, abstractC0626JW, (i & 32) != 0 ? 3 : 0);
    }

    /* renamed from: d */
    static void m3583d(InterfaceC0562IW interfaceC0562IW, InterfaceC9928Xq0 interfaceC9928Xq0, long j, long j2, float f, AbstractC0262Dz abstractC0262Dz, int i, int i2) {
        interfaceC0562IW.mo3590Z(interfaceC9928Xq0, 0L, j, (i2 & 16) != 0 ? j : j2, (i2 & 32) != 0 ? 1.0f : f, abstractC0262Dz, (i2 & 512) != 0 ? 1 : i);
    }

    /* renamed from: g */
    static /* synthetic */ void m3584g(InterfaceC0562IW interfaceC0562IW, long j, float f, long j2, int i, int i2) {
        if ((i2 & 2) != 0) {
            f = C12417oV1.m33004c(interfaceC0562IW.mo3592b()) / 2.0f;
        }
        float f2 = f;
        if ((i2 & 4) != 0) {
            j2 = interfaceC0562IW.mo3595k0();
        }
        long j3 = j2;
        if ((i2 & 64) != 0) {
            i = 3;
        }
        interfaceC0562IW.mo3588S(f2, i, j, j3);
    }

    /* renamed from: l */
    static /* synthetic */ void m3585l(InterfaceC0562IW interfaceC0562IW, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = m3581b0(interfaceC0562IW.mo3592b(), 0L);
        }
        interfaceC0562IW.mo3597p0(j, 0L, j2, 1.0f, (i & 64) != 0 ? 3 : 0);
    }

    /* renamed from: o0 */
    static void m3586o0(InterfaceC0683KE interfaceC0683KE, AbstractC1191Rq abstractC1191Rq, long j, long j2, float f, AbstractC0626JW abstractC0626JW, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = m3581b0(((C13697wJ0) interfaceC0683KE).f59631a.mo3592b(), j3);
        }
        ((C13697wJ0) interfaceC0683KE).m35346f(abstractC1191Rq, j3, j2, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? G70.f4784a : abstractC0626JW);
    }

    /* renamed from: H */
    void mo3587H(AbstractC1191Rq abstractC1191Rq, float f, long j, AbstractC0626JW abstractC0626JW);

    /* renamed from: S */
    void mo3588S(float f, int i, long j, long j2);

    /* renamed from: U */
    void mo3589U(AbstractC1191Rq abstractC1191Rq, float f, float f2, long j, long j2, AbstractC0626JW abstractC0626JW);

    /* renamed from: Z */
    void mo3590Z(InterfaceC9928Xq0 interfaceC9928Xq0, long j, long j2, long j3, float f, AbstractC0262Dz abstractC0262Dz, int i);

    /* renamed from: a0 */
    void mo3591a0(InterfaceC11809km1 interfaceC11809km1, AbstractC1191Rq abstractC1191Rq, float f, AbstractC0626JW abstractC0626JW, int i);

    /* renamed from: b */
    default long mo3592b() {
        return mo3594h0().m3158G();
    }

    /* renamed from: e0 */
    void mo3593e0(long j, long j2, long j3, long j4);

    EnumC10270bJ0 getLayoutDirection();

    /* renamed from: h0 */
    C0495HS mo3594h0();

    /* renamed from: k0 */
    default long mo3595k0() {
        return AbstractC14007yB2.m36044u(mo3594h0().m3158G());
    }

    /* renamed from: p */
    void mo3596p(long j, long j2, long j3, float f, int i);

    /* renamed from: p0 */
    void mo3597p0(long j, long j2, long j3, float f, int i);

    /* renamed from: r */
    void mo3598r(InterfaceC11809km1 interfaceC11809km1, long j, AbstractC0626JW abstractC0626JW);

    /* renamed from: s */
    void mo3599s(long j, float f, float f2, boolean z, long j2, long j3, AbstractC0626JW abstractC0626JW);
}
