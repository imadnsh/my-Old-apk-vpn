package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class L52 extends P32 implements Function2 {

    /* renamed from: f */
    public int f8424f;

    /* renamed from: g */
    public /* synthetic */ Object f8425g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC9981Yp1 f8426h;

    /* renamed from: i */
    public final /* synthetic */ P32 f8427i;

    /* renamed from: j */
    public final /* synthetic */ Function1 f8428j;

    /* renamed from: k */
    public final /* synthetic */ C8851Dr1 f8429k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public L52(InterfaceC9981Yp1 interfaceC9981Yp1, InterfaceC9040He0 interfaceC9040He0, Function1 function1, C8851Dr1 c8851Dr1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8426h = interfaceC9981Yp1;
        this.f8427i = (P32) interfaceC9040He0;
        this.f8428j = function1;
        this.f8429k = c8851Dr1;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        L52 l52 = new L52(this.f8426h, this.f8427i, this.f8428j, this.f8429k, interfaceC8489yF);
        l52.f8425g = obj;
        return l52;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((L52) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f8424f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            K52 k52 = new K52((InterfaceC1218SG) this.f8425g, this.f8427i, this.f8428j, this.f8429k, null);
            this.f8424f = 1;
            if (U51.m7255n(this.f8426h, k52, this) == enumC1281TG) {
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
