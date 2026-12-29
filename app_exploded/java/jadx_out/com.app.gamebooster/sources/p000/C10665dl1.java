package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: dl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10665dl1 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f43596f;

    /* renamed from: g */
    public final /* synthetic */ C10828el1 f43597g;

    /* renamed from: h */
    public int f43598h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10665dl1(C10828el1 c10828el1, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f43597g = c10828el1;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f43596f = obj;
        this.f43598h |= Integer.MIN_VALUE;
        return this.f43597g.performFling(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this);
    }
}
