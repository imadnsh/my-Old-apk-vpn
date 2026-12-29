package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: l21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11857l21 extends AbstractC0017AF {

    /* renamed from: f */
    public C11912lO1 f51325f;

    /* renamed from: g */
    public VE1 f51326g;

    /* renamed from: h */
    public float f51327h;

    /* renamed from: i */
    public /* synthetic */ Object f51328i;

    /* renamed from: j */
    public final /* synthetic */ C2018cT f51329j;

    /* renamed from: k */
    public int f51330k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11857l21(C2018cT c2018cT, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f51329j = c2018cT;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f51328i = obj;
        this.f51330k |= Integer.MIN_VALUE;
        return C2018cT.m11040a(this.f51329j, null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this);
    }
}
