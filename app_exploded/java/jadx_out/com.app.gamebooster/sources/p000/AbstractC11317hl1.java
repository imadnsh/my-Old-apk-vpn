package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: hl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC11317hl1 {

    /* renamed from: a */
    public C1760aa f46578a;

    /* renamed from: b */
    public AbstractC0262Dz f46579b;

    /* renamed from: c */
    public float f46580c = 1.0f;

    /* renamed from: d */
    public EnumC10270bJ0 f46581d = EnumC10270bJ0.f21742a;

    public AbstractC11317hl1() {
        new C9739Uc1(this, 2);
    }

    /* renamed from: a */
    public abstract void mo9452a(float f);

    /* renamed from: b */
    public abstract void mo9453b(AbstractC0262Dz abstractC0262Dz);

    /* renamed from: c */
    public final void m30125c(C13697wJ0 c13697wJ0, long j, float f, AbstractC0262Dz abstractC0262Dz) {
        C8333vu c8333vu = c13697wJ0.f59631a;
        if (this.f46580c != f) {
            mo9452a(f);
            this.f46580c = f;
        }
        if (!AbstractC10379bz0.m10859k(this.f46579b, abstractC0262Dz)) {
            mo9453b(abstractC0262Dz);
            this.f46579b = abstractC0262Dz;
        }
        EnumC10270bJ0 layoutDirection = c13697wJ0.getLayoutDirection();
        if (this.f46581d != layoutDirection) {
            this.f46581d = layoutDirection;
        }
        int i = (int) (j >> 32);
        float intBitsToFloat = Float.intBitsToFloat((int) (c8333vu.mo3592b() >> 32)) - Float.intBitsToFloat(i);
        int i2 = (int) (j & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (c8333vu.mo3592b() & 4294967295L)) - Float.intBitsToFloat(i2);
        ((Q71) c8333vu.f59386b.f5793a).m5908w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, intBitsToFloat, intBitsToFloat2);
        if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            try {
                if (Float.intBitsToFloat(i) > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && Float.intBitsToFloat(i2) > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    mo9455e(c13697wJ0);
                }
            } finally {
                ((Q71) c8333vu.f59386b.f5793a).m5908w(-0.0f, -0.0f, -intBitsToFloat, -intBitsToFloat2);
            }
        }
    }

    /* renamed from: d */
    public abstract long mo9454d();

    /* renamed from: e */
    public abstract void mo9455e(InterfaceC0562IW interfaceC0562IW);
}
