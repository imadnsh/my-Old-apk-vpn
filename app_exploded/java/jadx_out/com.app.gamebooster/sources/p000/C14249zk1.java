package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: zk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14249zk1 implements InterfaceC0657Jq {

    /* renamed from: b */
    public final AbstractC9917Xk1 f61997b;

    /* renamed from: c */
    public final InterfaceC0657Jq f61998c;

    public C14249zk1(AbstractC9917Xk1 abstractC9917Xk1, InterfaceC0657Jq interfaceC0657Jq) {
        this.f61997b = abstractC9917Xk1;
        this.f61998c = interfaceC0657Jq;
    }

    @Override // p000.InterfaceC0657Jq
    /* renamed from: a */
    public final float mo3910a(float f, float f2, float f3) {
        float mo3910a = this.f61998c.mo3910a(f, f2, f3);
        boolean z = false;
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? f + f2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : f + f2 > f3) {
            z = true;
        }
        float abs = Math.abs(mo3910a);
        AbstractC9917Xk1 abstractC9917Xk1 = this.f61997b;
        if (abs == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || !z) {
            if (Math.abs(abstractC9917Xk1.f17954f) < 1.0E-6d) {
                return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            float f4 = abstractC9917Xk1.f17954f * (-1.0f);
            if (((Boolean) abstractC9917Xk1.f17947G.getValue()).booleanValue()) {
                f4 += abstractC9917Xk1.m8260o();
            }
            return C10987fk0.m29585q(f4, -f3, f3);
        }
        float f5 = abstractC9917Xk1.f17954f * (-1);
        while (mo3910a > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f5 < mo3910a) {
            f5 += abstractC9917Xk1.m8260o();
        }
        while (mo3910a < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f5 > mo3910a) {
            f5 -= abstractC9917Xk1.m8260o();
        }
        return f5;
    }
}
