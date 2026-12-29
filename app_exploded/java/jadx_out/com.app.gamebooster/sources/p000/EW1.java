package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EW1 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f3439f;

    /* renamed from: g */
    public final /* synthetic */ GW1 f3440g;

    /* renamed from: h */
    public int f3441h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EW1(GW1 gw1, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f3440g = gw1;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f3439f = obj;
        this.f3441h |= Integer.MIN_VALUE;
        return this.f3440g.m2653c(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, this);
    }
}
