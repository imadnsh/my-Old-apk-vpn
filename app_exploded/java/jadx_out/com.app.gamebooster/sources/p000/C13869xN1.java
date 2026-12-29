package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: xN1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13869xN1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f60330f;

    /* renamed from: g */
    public /* synthetic */ Object f60331g;

    /* renamed from: h */
    public final /* synthetic */ float f60332h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC6771id f60333i;

    /* renamed from: j */
    public final /* synthetic */ VE1 f60334j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13869xN1(float f, InterfaceC6771id interfaceC6771id, VE1 ve1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f60332h = f;
        this.f60333i = interfaceC6771id;
        this.f60334j = ve1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C13869xN1 c13869xN1 = new C13869xN1(this.f60332h, this.f60333i, this.f60334j, interfaceC8489yF);
        c13869xN1.f60331g = obj;
        return c13869xN1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13869xN1) create((FN1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f60330f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C6719hq c6719hq = new C6719hq(13, this.f60334j, (FN1) this.f60331g);
            this.f60330f = 1;
            if (AbstractC6490eM.m29063g(this.f60332h, this.f60333i, c6719hq, this, 4) == enumC1281TG) {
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
