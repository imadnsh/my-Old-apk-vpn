package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: wb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8378wb extends P32 implements Function2 {

    /* renamed from: f */
    public int f59796f;

    /* renamed from: g */
    public final /* synthetic */ AbstractC8515yb f59797g;

    /* renamed from: h */
    public final /* synthetic */ long f59798h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8378wb(AbstractC8515yb abstractC8515yb, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f59797g = abstractC8515yb;
        this.f59798h = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8378wb(this.f59797g, this.f59798h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8378wb) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f59796f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C13505v71 c13505v71 = this.f59797g.f61259a;
            this.f59796f = 1;
            if (c13505v71.m35081b(this.f59798h, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
