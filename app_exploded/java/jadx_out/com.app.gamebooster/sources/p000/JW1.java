package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JW1 extends AbstractC0017AF {

    /* renamed from: f */
    public float f7199f;

    /* renamed from: g */
    public float f7200g;

    /* renamed from: h */
    public C7482jd f7201h;

    /* renamed from: i */
    public VE1 f7202i;

    /* renamed from: j */
    public /* synthetic */ Object f7203j;

    /* renamed from: k */
    public int f7204k;

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f7203j = obj;
        this.f7204k |= Integer.MIN_VALUE;
        return KW1.m4142b(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, null, null, this);
    }
}
