package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: rG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12877rG1 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f56037f;

    /* renamed from: g */
    public final /* synthetic */ C9970Yk0 f56038g;

    /* renamed from: h */
    public int f56039h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12877rG1(C9970Yk0 c9970Yk0, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f56038g = c9970Yk0;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f56037f = obj;
        this.f56039h |= Integer.MIN_VALUE;
        return this.f56038g.m8673b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this);
    }
}
