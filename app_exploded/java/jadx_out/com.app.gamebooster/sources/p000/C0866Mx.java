package p000;

import android.view.KeyEvent;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collection;

/* renamed from: Mx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C0866Mx extends AbstractC7442j0 {

    /* renamed from: y */
    public C9765Up1 f9761y;

    @Override // p000.AbstractC7442j0
    /* renamed from: D0 */
    public final boolean mo4859D0(KeyEvent keyEvent) {
        return false;
    }

    @Override // p000.AbstractC7442j0
    /* renamed from: E0 */
    public final void mo4860E0(KeyEvent keyEvent) {
        this.f49689i.invoke();
    }

    @Override // p000.AbstractC7442j0, p000.InterfaceC9927Xp1
    /* renamed from: V */
    public final void mo4502V() {
        super.mo4502V();
        if (this.f9761y != null) {
            this.f9761y = null;
            m31403y0(false);
        }
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object, java.util.List] */
    @Override // p000.AbstractC7442j0, p000.InterfaceC9927Xp1
    /* renamed from: m */
    public final void mo4505m(C9279Lp1 c9279Lp1, EnumC9387Np1 enumC9387Np1, long j) {
        super.mo4505m(c9279Lp1, enumC9387Np1, j);
        if (enumC9387Np1 != EnumC9387Np1.f10456b) {
            if (enumC9387Np1 != EnumC9387Np1.f10457c || this.f9761y == null) {
                return;
            }
            ?? r12 = c9279Lp1.f8964a;
            int size = ((Collection) r12).size();
            for (int i = 0; i < size; i++) {
                C9765Up1 c9765Up1 = (C9765Up1) r12.get(i);
                if (c9765Up1.m7424b() && !c9765Up1.equals(this.f9761y)) {
                    this.f9761y = null;
                    m31403y0(false);
                    return;
                }
            }
            return;
        }
        C9765Up1 c9765Up12 = this.f9761y;
        if (c9765Up12 == null) {
            if (AbstractC10402c62.m10988e(c9279Lp1, true)) {
                C9765Up1 c9765Up13 = (C9765Up1) c9279Lp1.f8964a.get(0);
                c9765Up13.m7423a();
                this.f9761y = c9765Up13;
                if (this.f49688h) {
                    m31396A0(c9765Up13.f15746c, false);
                    return;
                }
                return;
            }
            return;
        }
        ?? r122 = c9279Lp1.f8964a;
        int size2 = ((Collection) r122).size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (!AbstractC12586pY0.m33280h((C9765Up1) r122.get(i2))) {
                long mo1660m0 = IK1.m3494s0(this).f20688z.mo1660m0(((Bn2) AbstractC10379bz0.m10819B(this, AbstractC1277TC.f14562s)).mo853d());
                float max = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Float.intBitsToFloat((int) (mo1660m0 >> 32)) - ((int) (j >> 32))) / 2.0f;
                float max2 = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Float.intBitsToFloat((int) (mo1660m0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
                long floatToRawIntBits = (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & 4294967295L);
                int size3 = ((Collection) r122).size();
                for (int i3 = 0; i3 < size3; i3++) {
                    C9765Up1 c9765Up14 = (C9765Up1) r122.get(i3);
                    if (c9765Up14.m7424b() || AbstractC12586pY0.m33296x(c9765Up14, j, floatToRawIntBits)) {
                        this.f9761y = null;
                        m31403y0(false);
                        return;
                    }
                }
                return;
            }
        }
        ((C9765Up1) r122.get(0)).m7423a();
        if (this.f49688h) {
            m31404z0(c9765Up12.f15746c, false);
            this.f49689i.invoke();
        }
        this.f9761y = null;
    }

    @Override // p000.AbstractC7442j0
    /* renamed from: v0 */
    public final Z32 mo4861v0() {
        return null;
    }
}
