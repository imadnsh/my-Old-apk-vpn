package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: do1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC10674do1 implements InterfaceC2015cR {

    /* renamed from: a */
    public boolean f43640a;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final void m28910a(AbstractC10674do1 abstractC10674do1, AbstractC10837eo1 abstractC10837eo1) {
        abstractC10674do1.getClass();
        if (abstractC10837eo1 instanceof InterfaceC10553d21) {
            ((InterfaceC10553d21) abstractC10837eo1).mo8617v(abstractC10674do1.f43640a);
        }
    }

    /* renamed from: o */
    public static void m28912o(AbstractC10674do1 abstractC10674do1, AbstractC10837eo1 abstractC10837eo1, long j) {
        abstractC10674do1.getClass();
        m28910a(abstractC10674do1, abstractC10837eo1);
        abstractC10837eo1.mo1423q0(C14125yx0.m36234c(j, abstractC10837eo1.f44413e), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null);
    }

    /* renamed from: q */
    public static void m28913q(AbstractC10674do1 abstractC10674do1, AbstractC10837eo1 abstractC10837eo1, int i, int i2) {
        long j = (i << 32) | (i2 & 4294967295L);
        if (abstractC10674do1.mo8965f() == EnumC10270bJ0.f21742a || abstractC10674do1.mo8966j() == 0) {
            m28910a(abstractC10674do1, abstractC10837eo1);
            abstractC10837eo1.mo1423q0(C14125yx0.m36234c(j, abstractC10837eo1.f44413e), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null);
        } else {
            int mo8966j = (abstractC10674do1.mo8966j() - abstractC10837eo1.f44409a) - ((int) (j >> 32));
            m28910a(abstractC10674do1, abstractC10837eo1);
            abstractC10837eo1.mo1423q0(C14125yx0.m36234c((mo8966j << 32) | (((int) (j & 4294967295L)) & 4294967295L), abstractC10837eo1.f44413e), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null);
        }
    }

    /* renamed from: t */
    public static void m28914t(AbstractC10674do1 abstractC10674do1, AbstractC10837eo1 abstractC10837eo1, int i, int i2) {
        int i3 = AbstractC11000fo1.f45212b;
        C9267Lj1 c9267Lj1 = C9267Lj1.f8853q;
        long j = (i << 32) | (i2 & 4294967295L);
        if (abstractC10674do1.mo8965f() == EnumC10270bJ0.f21742a || abstractC10674do1.mo8966j() == 0) {
            m28910a(abstractC10674do1, abstractC10837eo1);
            abstractC10837eo1.mo1423q0(C14125yx0.m36234c(j, abstractC10837eo1.f44413e), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c9267Lj1);
        } else {
            int mo8966j = (abstractC10674do1.mo8966j() - abstractC10837eo1.f44409a) - ((int) (j >> 32));
            m28910a(abstractC10674do1, abstractC10837eo1);
            abstractC10837eo1.mo1423q0(C14125yx0.m36234c((mo8966j << 32) | (((int) (j & 4294967295L)) & 4294967295L), abstractC10837eo1.f44413e), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c9267Lj1);
        }
    }

    /* renamed from: v */
    public static void m28915v(AbstractC10674do1 abstractC10674do1, AbstractC10837eo1 abstractC10837eo1, long j) {
        int i = AbstractC11000fo1.f45212b;
        C9267Lj1 c9267Lj1 = C9267Lj1.f8853q;
        if (abstractC10674do1.mo8965f() == EnumC10270bJ0.f21742a || abstractC10674do1.mo8966j() == 0) {
            m28910a(abstractC10674do1, abstractC10837eo1);
            abstractC10837eo1.mo1423q0(C14125yx0.m36234c(j, abstractC10837eo1.f44413e), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c9267Lj1);
        } else {
            int mo8966j = (abstractC10674do1.mo8966j() - abstractC10837eo1.f44409a) - ((int) (j >> 32));
            m28910a(abstractC10674do1, abstractC10837eo1);
            abstractC10837eo1.mo1423q0(C14125yx0.m36234c((((int) (j & 4294967295L)) & 4294967295L) | (mo8966j << 32), abstractC10837eo1.f44413e), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c9267Lj1);
        }
    }

    /* renamed from: w */
    public static void m28916w(AbstractC10674do1 abstractC10674do1, AbstractC10837eo1 abstractC10837eo1, int i, int i2, Function1 function1, int i3) {
        if ((i3 & 8) != 0) {
            int i4 = AbstractC11000fo1.f45212b;
            function1 = C9267Lj1.f8853q;
        }
        abstractC10674do1.getClass();
        m28910a(abstractC10674do1, abstractC10837eo1);
        abstractC10837eo1.mo1423q0(C14125yx0.m36234c((i2 & 4294967295L) | (i << 32), abstractC10837eo1.f44413e), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, function1);
    }

    /* renamed from: x */
    public static void m28917x(AbstractC10674do1 abstractC10674do1, AbstractC10837eo1 abstractC10837eo1, long j) {
        int i = AbstractC11000fo1.f45212b;
        C9267Lj1 c9267Lj1 = C9267Lj1.f8853q;
        abstractC10674do1.getClass();
        m28910a(abstractC10674do1, abstractC10837eo1);
        abstractC10837eo1.mo1423q0(C14125yx0.m36234c(j, abstractC10837eo1.f44413e), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c9267Lj1);
    }

    /* renamed from: c */
    public float mo8964c(C10174al0 c10174al0) {
        return Float.NaN;
    }

    /* renamed from: f */
    public abstract EnumC10270bJ0 mo8965f();

    /* renamed from: j */
    public abstract int mo8966j();

    /* renamed from: k */
    public final void m28918k(AbstractC10837eo1 abstractC10837eo1, int i, int i2, float f) {
        m28910a(this, abstractC10837eo1);
        abstractC10837eo1.mo1423q0(C14125yx0.m36234c((i2 & 4294967295L) | (i << 32), abstractC10837eo1.f44413e), f, null);
    }
}
