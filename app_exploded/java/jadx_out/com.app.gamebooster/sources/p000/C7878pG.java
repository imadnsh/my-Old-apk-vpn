package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: pG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7878pG extends P32 implements Function2 {

    /* renamed from: f */
    public int f54684f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC8462xq f54685g;

    /* renamed from: h */
    public final /* synthetic */ B82 f54686h;

    /* renamed from: i */
    public final /* synthetic */ C10768eN0 f54687i;

    /* renamed from: j */
    public final /* synthetic */ C10901f92 f54688j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC13578vd1 f54689k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7878pG(InterfaceC8462xq interfaceC8462xq, B82 b82, C10768eN0 c10768eN0, C10901f92 c10901f92, InterfaceC13578vd1 interfaceC13578vd1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f54685g = interfaceC8462xq;
        this.f54686h = b82;
        this.f54687i = c10768eN0;
        this.f54688j = c10901f92;
        this.f54689k = interfaceC13578vd1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C7878pG(this.f54685g, this.f54686h, this.f54687i, this.f54688j, this.f54689k, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C7878pG) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        long m3999a;
        C11403iE1 c11403iE1;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f54684f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        C13995y72 c13995y72 = this.f54687i.f44047a;
        C10738e92 c10738e92 = this.f54688j.f44681a;
        this.f54684f = 1;
        int mo238N = this.f54689k.mo238N(C13512v92.m35090e(this.f54686h.f883b));
        if (mo238N < c10738e92.f43865a.f19049a.f59823b.length()) {
            c11403iE1 = c10738e92.m29011b(mo238N);
        } else if (mo238N != 0) {
            c11403iE1 = c10738e92.m29011b(mo238N - 1);
        } else {
            m3999a = K72.m3999a(c13995y72.f60921b, c13995y72.f60926g, c13995y72.f60927h, K72.f7671a, 1);
            c11403iE1 = new C11403iE1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, (int) (m3999a & 4294967295L));
        }
        Object m322a = ((C0056Aq) this.f54685g).m322a(c11403iE1, this);
        if (m322a != enumC1281TG) {
            m322a = ti2;
        }
        return m322a == enumC1281TG ? enumC1281TG : ti2;
    }
}
