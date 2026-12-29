package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: Wb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1498Wb extends P32 implements Function2 {

    /* renamed from: f */
    public int f17028f;

    /* renamed from: g */
    public final /* synthetic */ Object f17029g;

    /* renamed from: h */
    public final /* synthetic */ C0844Mb f17030h;

    /* renamed from: i */
    public final /* synthetic */ V31 f17031i;

    /* renamed from: j */
    public final /* synthetic */ V31 f17032j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1498Wb(Object obj, C0844Mb c0844Mb, V31 v31, V31 v312, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17029g = obj;
        this.f17030h = c0844Mb;
        this.f17031i = v31;
        this.f17032j = v312;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C1498Wb(this.f17029g, this.f17030h, this.f17031i, this.f17032j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1498Wb) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f17028f;
        C0844Mb c0844Mb = this.f17030h;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            Object value = c0844Mb.f9414e.getValue();
            Object obj2 = this.f17029g;
            if (!AbstractC10379bz0.m10859k(obj2, value)) {
                MY1 my1 = AbstractC1628Yb.f18692a;
                InterfaceC6771id interfaceC6771id = (InterfaceC6771id) this.f17031i.getValue();
                this.f17028f = 1;
                if (C0844Mb.m4753c(c0844Mb, obj2, interfaceC6771id, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            }
            return Ti2.f14964a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        MY1 my12 = AbstractC1628Yb.f18692a;
        Function1 function1 = (Function1) this.f17032j.getValue();
        if (function1 != null) {
            function1.invoke(c0844Mb.m4754d());
        }
        return Ti2.f14964a;
    }
}
