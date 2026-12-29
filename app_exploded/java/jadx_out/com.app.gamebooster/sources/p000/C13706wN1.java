package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: wN1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13706wN1 extends AbstractC0017AF {

    /* renamed from: f */
    public VE1 f59693f;

    /* renamed from: g */
    public /* synthetic */ Object f59694g;

    /* renamed from: h */
    public int f59695h;

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f59694g = obj;
        this.f59695h |= Integer.MIN_VALUE;
        return AbstractC1676ZI.m8927f(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, this);
    }
}
