package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class OW1 {

    /* renamed from: a */
    public TW1 f10925a;

    /* renamed from: b */
    public long f10926b;

    /* renamed from: c */
    public boolean f10927c;

    /* renamed from: d */
    public int f10928d;

    public OW1(long j, TW1 tw1) {
        int i;
        int numberOfTrailingZeros;
        this.f10925a = tw1;
        this.f10926b = j;
        NL1 nl1 = VW1.f16301a;
        if (j != 0) {
            TW1 mo5216d = mo5216d();
            long j2 = mo5216d.f14747c;
            long[] jArr = mo5216d.f14748d;
            if (jArr != null) {
                j = jArr[0];
            } else {
                long j3 = mo5216d.f14746b;
                if (j3 != 0) {
                    numberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                } else {
                    long j4 = mo5216d.f14745a;
                    if (j4 != 0) {
                        j2 += 64;
                        numberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                    }
                }
                j = numberOfTrailingZeros + j2;
            }
            synchronized (VW1.f16303c) {
                i = VW1.f16306f.m6425c(j);
            }
        } else {
            i = -1;
        }
        this.f10928d = i;
    }

    /* renamed from: q */
    public static void m5213q(OW1 ow1) {
        VW1.f16302b.m33205q(ow1);
    }

    /* renamed from: a */
    public final void m5214a() {
        synchronized (VW1.f16303c) {
            mo5215b();
            mo5225p();
        }
    }

    /* renamed from: b */
    public void mo5215b() {
        VW1.f16304d = VW1.f16304d.m7010b(mo5219g());
    }

    /* renamed from: c */
    public abstract void mo3866c();

    /* renamed from: d */
    public TW1 mo5216d() {
        return this.f10925a;
    }

    /* renamed from: e */
    public abstract Function1 mo5217e();

    /* renamed from: f */
    public abstract boolean mo5218f();

    /* renamed from: g */
    public long mo5219g() {
        return this.f10926b;
    }

    /* renamed from: h */
    public int mo5220h() {
        return 0;
    }

    /* renamed from: i */
    public abstract Function1 mo5221i();

    /* renamed from: j */
    public final OW1 m5222j() {
        C12555pI1 c12555pI1 = VW1.f16302b;
        OW1 ow1 = (OW1) c12555pI1.get();
        c12555pI1.m33205q(this);
        return ow1;
    }

    /* renamed from: k */
    public abstract void mo3867k();

    /* renamed from: l */
    public abstract void mo3868l();

    /* renamed from: m */
    public abstract void mo3869m();

    /* renamed from: n */
    public abstract void mo5223n(InterfaceC12507p02 interfaceC12507p02);

    /* renamed from: o */
    public final void m5224o() {
        int i = this.f10928d;
        if (i >= 0) {
            VW1.m7661u(i);
            this.f10928d = -1;
        }
    }

    /* renamed from: p */
    public void mo5225p() {
        m5224o();
    }

    /* renamed from: r */
    public void mo5226r(TW1 tw1) {
        this.f10925a = tw1;
    }

    /* renamed from: s */
    public void mo5227s(long j) {
        this.f10926b = j;
    }

    /* renamed from: t */
    public void mo5228t(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    /* renamed from: u */
    public abstract OW1 mo3870u(Function1 function1);
}
