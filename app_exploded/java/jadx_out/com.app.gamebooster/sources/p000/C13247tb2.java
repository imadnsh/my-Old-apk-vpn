package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: tb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13247tb2 extends AbstractC0017AF {

    /* renamed from: f */
    public C0335F7 f57837f;

    /* renamed from: g */
    public boolean f57838g;

    /* renamed from: h */
    public /* synthetic */ Object f57839h;

    /* renamed from: i */
    public int f57840i;

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f57839h = obj;
        this.f57840i |= Integer.MIN_VALUE;
        return AbstractC13573vb2.m35167p(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, 0L, this);
    }
}
