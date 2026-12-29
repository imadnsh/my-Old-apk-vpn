package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FW1 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f4291f;

    /* renamed from: g */
    public final /* synthetic */ GW1 f4292g;

    /* renamed from: h */
    public int f4293h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FW1(GW1 gw1, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f4292g = gw1;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f4291f = obj;
        this.f4293h |= Integer.MIN_VALUE;
        return GW1.m2651a(this.f4292g, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, this);
    }
}
