package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: Wg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9855Wg1 extends AbstractC0017AF {

    /* renamed from: f */
    public C10326bh1 f17108f;

    /* renamed from: g */
    public String f17109g;

    /* renamed from: h */
    public C9531Qg1 f17110h;

    /* renamed from: i */
    public long f17111i;

    /* renamed from: j */
    public /* synthetic */ Object f17112j;

    /* renamed from: k */
    public final /* synthetic */ C10326bh1 f17113k;

    /* renamed from: l */
    public int f17114l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9855Wg1(C10326bh1 c10326bh1, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f17113k = c10326bh1;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f17112j = obj;
        this.f17114l |= Integer.MIN_VALUE;
        return this.f17113k.m10694d(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0L, null, this);
    }
}
