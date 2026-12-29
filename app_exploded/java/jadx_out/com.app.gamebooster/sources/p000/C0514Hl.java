package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: Hl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0514Hl extends AbstractC11039g11 implements InterfaceC0499HW, InterfaceC12271nd1, OP1 {

    /* renamed from: a */
    public long f5963a;

    /* renamed from: b */
    public AbstractC1191Rq f5964b;

    /* renamed from: c */
    public float f5965c;

    /* renamed from: d */
    public AS1 f5966d;

    /* renamed from: e */
    public long f5967e;

    /* renamed from: f */
    public EnumC10270bJ0 f5968f;

    /* renamed from: g */
    public AbstractC13590vh1 f5969g;

    /* renamed from: h */
    public AS1 f5970h;

    /* renamed from: i */
    public AbstractC13590vh1 f5971i;

    @Override // p000.InterfaceC12271nd1
    /* renamed from: E */
    public final void mo3317E() {
        this.f5967e = 9205357640488583168L;
        this.f5968f = null;
        this.f5969g = null;
        this.f5970h = null;
        AbstractC10216az0.m10525u(this);
    }

    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
        WP1.m7943f(yp1, this.f5966d);
    }

    @Override // p000.OP1
    /* renamed from: a */
    public final boolean mo644a() {
        return false;
    }

    @Override // p000.InterfaceC0499HW
    public final void draw(InterfaceC0683KE interfaceC0683KE) {
        InterfaceC0683KE interfaceC0683KE2;
        AbstractC13590vh1 abstractC13590vh1;
        AbstractC1191Rq abstractC1191Rq;
        InterfaceC11809km1 interfaceC11809km1;
        if (this.f5966d == AbstractC6490eM.f44028d) {
            if (!C8604zz.m36409c(this.f5963a, C8604zz.f62154g)) {
                InterfaceC0562IW.m3585l(interfaceC0683KE, this.f5963a, 0L, 126);
            }
            AbstractC1191Rq abstractC1191Rq2 = this.f5964b;
            if (abstractC1191Rq2 != null) {
                interfaceC0683KE2 = interfaceC0683KE;
                InterfaceC0562IW.m3586o0(interfaceC0683KE2, abstractC1191Rq2, 0L, 0L, this.f5965c, null, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
            } else {
                interfaceC0683KE2 = interfaceC0683KE;
            }
        } else {
            interfaceC0683KE2 = interfaceC0683KE;
            C13697wJ0 c13697wJ0 = (C13697wJ0) interfaceC0683KE2;
            C8333vu c8333vu = c13697wJ0.f59631a;
            if (C12417oV1.m33002a(c8333vu.mo3592b(), this.f5967e) && c13697wJ0.getLayoutDirection() == this.f5968f && AbstractC10379bz0.m10859k(this.f5970h, this.f5966d)) {
                abstractC13590vh1 = this.f5969g;
                AbstractC10379bz0.m10862n(abstractC13590vh1);
            } else {
                AbstractC12602pe0.m33334I(this, new C1401V9(3, this, c13697wJ0));
                abstractC13590vh1 = this.f5971i;
                this.f5971i = null;
            }
            this.f5969g = abstractC13590vh1;
            this.f5967e = c8333vu.mo3592b();
            this.f5968f = c13697wJ0.getLayoutDirection();
            this.f5970h = this.f5966d;
            AbstractC10379bz0.m10862n(abstractC13590vh1);
            if (!C8604zz.m36409c(this.f5963a, C8604zz.f62154g)) {
                Y51.m8432q(interfaceC0683KE2, abstractC13590vh1, this.f5963a);
            }
            AbstractC1191Rq abstractC1191Rq3 = this.f5964b;
            if (abstractC1191Rq3 != null) {
                float f = this.f5965c;
                boolean z = abstractC13590vh1 instanceof C13264th1;
                G70 g70 = G70.f4784a;
                if (z) {
                    C11403iE1 c11403iE1 = ((C13264th1) abstractC13590vh1).f57930a;
                    float f2 = c11403iE1.f47005a;
                    float f3 = c11403iE1.f47006b;
                    c13697wJ0.m35346f(abstractC1191Rq3, (Float.floatToRawIntBits(f3) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), Y51.m8411R(c11403iE1), f, g70);
                } else {
                    if (abstractC13590vh1 instanceof C13427uh1) {
                        C13427uh1 c13427uh1 = (C13427uh1) abstractC13590vh1;
                        abstractC1191Rq = abstractC1191Rq3;
                        interfaceC11809km1 = c13427uh1.f58593b;
                        if (interfaceC11809km1 == null) {
                            MJ1 mj1 = c13427uh1.f58592a;
                            float intBitsToFloat = Float.intBitsToFloat((int) (mj1.f9284h >> 32));
                            float f4 = mj1.f9277a;
                            float f5 = mj1.f9278b;
                            long floatToRawIntBits = (Float.floatToRawIntBits(f5) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32);
                            float m4715b = mj1.m4715b();
                            float m4714a = mj1.m4714a();
                            c13697wJ0.m35347j(abstractC1191Rq, floatToRawIntBits, (Float.floatToRawIntBits(m4714a) & 4294967295L) | (Float.floatToRawIntBits(m4715b) << 32), (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), f, g70);
                        }
                    } else {
                        if (!(abstractC13590vh1 instanceof C13101sh1)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        InterfaceC11809km1 interfaceC11809km12 = ((C13101sh1) abstractC13590vh1).f57148a;
                        abstractC1191Rq = abstractC1191Rq3;
                        interfaceC11809km1 = interfaceC11809km12;
                    }
                    c13697wJ0.mo3591a0(interfaceC11809km1, abstractC1191Rq, f, g70, 3);
                }
            }
        }
        ((C13697wJ0) interfaceC0683KE2).m35344a();
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }
}
