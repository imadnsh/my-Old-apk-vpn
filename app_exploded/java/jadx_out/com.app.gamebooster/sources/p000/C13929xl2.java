package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.Collections;

/* renamed from: xl2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13929xl2 extends AbstractC8458xm {

    /* renamed from: i */
    public final Object f60584i;

    public C13929xl2(C9076Hw0 c9076Hw0, Object obj) {
        super(Collections.EMPTY_LIST);
        m35840j(c9076Hw0);
        this.f60584i = obj;
    }

    @Override // p000.AbstractC8458xm
    /* renamed from: b */
    public final float mo35835b() {
        return 1.0f;
    }

    @Override // p000.AbstractC8458xm
    /* renamed from: e */
    public final Object mo1903e() {
        C9076Hw0 c9076Hw0 = this.f60589e;
        Object obj = this.f60584i;
        float f = this.f60588d;
        return c9076Hw0.m3341G(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, obj, obj, f, f, f);
    }

    @Override // p000.AbstractC8458xm
    /* renamed from: f */
    public final Object mo1904f(RG0 rg0, float f) {
        return mo1903e();
    }

    @Override // p000.AbstractC8458xm
    /* renamed from: h */
    public final void mo35836h() {
        if (this.f60589e != null) {
            super.mo35836h();
        }
    }

    @Override // p000.AbstractC8458xm
    /* renamed from: i */
    public final void mo1905i(float f) {
        this.f60588d = f;
    }
}
