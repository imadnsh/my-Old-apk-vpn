package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.CancellationException;

/* renamed from: nP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7736nP implements InterfaceC13016s71 {

    /* renamed from: a */
    public final AbstractC9917Xk1 f53182a;

    public C7736nP(AbstractC9917Xk1 abstractC9917Xk1) {
        EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4454a;
        this.f53182a = abstractC9917Xk1;
    }

    @Override // p000.InterfaceC13016s71
    /* renamed from: F */
    public final long mo5385F(int i, long j, long j2) {
        if (i != 2) {
            return 0L;
        }
        EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4454a;
        if (Float.intBitsToFloat((int) (j2 >> 32)) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return 0L;
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // p000.InterfaceC13016s71
    /* renamed from: P */
    public final Object mo5386P(long j, long j2, InterfaceC8489yF interfaceC8489yF) {
        EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4454a;
        EnumC8937Fg1 enumC8937Fg12 = EnumC8937Fg1.f4454a;
        return new C13280tm2(C13280tm2.m34747a(j2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1));
    }

    @Override // p000.InterfaceC13016s71
    /* renamed from: v */
    public final long mo32697v(int i, long j) {
        EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4454a;
        if (i != 1) {
            return 0L;
        }
        AbstractC9917Xk1 abstractC9917Xk1 = this.f53182a;
        C11569jG0 c11569jG0 = abstractC9917Xk1.f17952d;
        C11569jG0 c11569jG02 = abstractC9917Xk1.f17952d;
        if (Math.abs(((C9217Kl1) c11569jG0.f49899d).m4181h()) <= 1.0E-6d) {
            return 0L;
        }
        int i2 = (int) (j >> 32);
        if (Math.abs(Float.intBitsToFloat(i2)) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return 0L;
        }
        float m4181h = ((C9217Kl1) c11569jG02.f49899d).m4181h() * abstractC9917Xk1.m8259n();
        float f = ((abstractC9917Xk1.m8257l().f8159b + abstractC9917Xk1.m8257l().f8160c) * (-Math.signum(((C9217Kl1) c11569jG02.f49899d).m4181h()))) + m4181h;
        if (((C9217Kl1) c11569jG02.f49899d).m4181h() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = m4181h;
            m4181h = f;
        }
        float f2 = -abstractC9917Xk1.f17959k.mo2273e(-C10987fk0.m29585q(Float.intBitsToFloat(i2), m4181h, f));
        EnumC8937Fg1 enumC8937Fg12 = EnumC8937Fg1.f4454a;
        float intBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }
}
