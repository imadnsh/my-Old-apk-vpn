package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IW1 extends AbstractC0017AF {

    /* renamed from: f */
    public float f6431f;

    /* renamed from: g */
    public C7482jd f6432g;

    /* renamed from: h */
    public VE1 f6433h;

    /* renamed from: i */
    public /* synthetic */ Object f6434i;

    /* renamed from: j */
    public int f6435j;

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f6434i = obj;
        this.f6435j |= Integer.MIN_VALUE;
        return KW1.m4141a(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, null, null, this);
    }
}
