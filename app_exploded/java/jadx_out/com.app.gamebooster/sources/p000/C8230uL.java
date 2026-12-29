package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: uL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8230uL extends P32 implements Function2 {

    /* renamed from: f */
    public int f58370f;

    /* renamed from: g */
    public final /* synthetic */ C13866xM0 f58371g;

    /* renamed from: h */
    public final /* synthetic */ Function1 f58372h;

    /* renamed from: i */
    public final /* synthetic */ AbstractC6657gt f58373i;

    /* renamed from: j */
    public final /* synthetic */ C8754Bx0 f58374j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8230uL(C13866xM0 c13866xM0, Function1 function1, AbstractC6657gt abstractC6657gt, C8754Bx0 c8754Bx0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f58371g = c13866xM0;
        this.f58372h = function1;
        this.f58373i = abstractC6657gt;
        this.f58374j = c8754Bx0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8230uL(this.f58371g, this.f58372h, this.f58373i, this.f58374j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8230uL) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f58370f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        this.f58370f = 1;
        float f = AbstractC0892NL.f10069a;
        C13866xM0 c13866xM0 = this.f58371g;
        Object collect = AbstractC11621je0.m31659T(new C7684ma(c13866xM0, 7)).collect(new C0061Av(c13866xM0, this.f58372h, this.f58373i, this.f58374j, 3), this);
        if (collect != enumC1281TG) {
            collect = ti2;
        }
        return collect == enumC1281TG ? enumC1281TG : ti2;
    }
}
