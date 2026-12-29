package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: yv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8535yv extends P32 implements Function2 {

    /* renamed from: f */
    public int f61497f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC13999y90 f61498g;

    /* renamed from: h */
    public final /* synthetic */ C11427iQ1 f61499h;

    /* renamed from: i */
    public final /* synthetic */ C10775eQ1 f61500i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8535yv(InterfaceC13999y90 interfaceC13999y90, C11427iQ1 c11427iQ1, C10775eQ1 c10775eQ1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f61498g = interfaceC13999y90;
        this.f61499h = c11427iQ1;
        this.f61500i = c10775eQ1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8535yv(this.f61498g, this.f61499h, this.f61500i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8535yv) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f61497f;
        C10775eQ1 c10775eQ1 = this.f61500i;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                InterfaceC13999y90 interfaceC13999y90 = this.f61498g;
                C11427iQ1 c11427iQ1 = this.f61499h;
                this.f61497f = 1;
                if (interfaceC13999y90.collect(c11427iQ1, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            c10775eQ1.m28821c();
            return Ti2.f14964a;
        } catch (Throwable th) {
            c10775eQ1.m28821c();
            throw th;
        }
    }
}
