package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class X52 extends P32 implements Function2 {

    /* renamed from: f */
    public int f17399f;

    /* renamed from: g */
    public /* synthetic */ Object f17400g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC9981Yp1 f17401h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC9040He0 f17402i;

    /* renamed from: j */
    public final /* synthetic */ Function1 f17403j;

    /* renamed from: k */
    public final /* synthetic */ Function1 f17404k;

    /* renamed from: l */
    public final /* synthetic */ Function1 f17405l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X52(InterfaceC9981Yp1 interfaceC9981Yp1, InterfaceC9040He0 interfaceC9040He0, Function1 function1, Function1 function12, Function1 function13, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17401h = interfaceC9981Yp1;
        this.f17402i = interfaceC9040He0;
        this.f17403j = function1;
        this.f17404k = function12;
        this.f17405l = function13;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        X52 x52 = new X52(this.f17401h, this.f17402i, this.f17403j, this.f17404k, this.f17405l, interfaceC8489yF);
        x52.f17400g = obj;
        return x52;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((X52) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f17399f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f17400g;
            InterfaceC9981Yp1 interfaceC9981Yp1 = this.f17401h;
            C8851Dr1 c8851Dr1 = new C8851Dr1(interfaceC9981Yp1);
            W52 w52 = new W52(interfaceC1218SG, this.f17402i, this.f17403j, this.f17404k, this.f17405l, c8851Dr1, null);
            this.f17399f = 1;
            if (U51.m7255n(interfaceC9981Yp1, w52, this) == enumC1281TG) {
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
