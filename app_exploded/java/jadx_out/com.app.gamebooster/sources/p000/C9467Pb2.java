package p000;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;

/* renamed from: Pb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9467Pb2 extends P32 implements Function2 {

    /* renamed from: f */
    public int f11681f;

    /* renamed from: g */
    public /* synthetic */ Object f11682g;

    /* renamed from: h */
    public final /* synthetic */ Function2 f11683h;

    /* renamed from: i */
    public final /* synthetic */ C12732qP1 f11684i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC1218SG f11685j;

    /* renamed from: k */
    public final /* synthetic */ AtomicReference f11686k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9467Pb2(Function2 function2, C12732qP1 c12732qP1, InterfaceC1218SG interfaceC1218SG, AtomicReference atomicReference, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f11683h = function2;
        this.f11684i = c12732qP1;
        this.f11685j = interfaceC1218SG;
        this.f11686k = atomicReference;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9467Pb2 c9467Pb2 = new C9467Pb2(this.f11683h, this.f11684i, this.f11685j, this.f11686k, interfaceC8489yF);
        c9467Pb2.f11682g = obj;
        return c9467Pb2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9467Pb2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f11681f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        C9413Ob2 c9413Ob2 = new C9413Ob2((InterfaceC1218SG) this.f11682g, this.f11684i, this.f11685j, this.f11683h, this.f11686k);
        this.f11681f = 1;
        Object invoke = this.f11683h.invoke(c9413Ob2, this);
        return invoke == enumC1281TG ? enumC1281TG : invoke;
    }
}
