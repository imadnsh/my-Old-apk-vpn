package p000;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;

/* renamed from: Qb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9521Qb2 extends P32 implements Function2 {

    /* renamed from: f */
    public int f12550f;

    /* renamed from: g */
    public /* synthetic */ Object f12551g;

    /* renamed from: h */
    public final /* synthetic */ Function2 f12552h;

    /* renamed from: i */
    public final /* synthetic */ C12732qP1 f12553i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9521Qb2(Function2 function2, C12732qP1 c12732qP1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f12552h = function2;
        this.f12553i = c12732qP1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9521Qb2 c9521Qb2 = new C9521Qb2(this.f12552h, this.f12553i, interfaceC8489yF);
        c9521Qb2.f12551g = obj;
        return c9521Qb2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9521Qb2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AtomicReference atomicReference;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f12550f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f12551g;
            AtomicReference atomicReference2 = new AtomicReference(null);
            C9467Pb2 c9467Pb2 = new C9467Pb2(this.f12552h, this.f12553i, interfaceC1218SG, atomicReference2, null);
            this.f12551g = atomicReference2;
            this.f12550f = 1;
            obj = AbstractC1676ZI.m8934m(c9467Pb2, this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
            atomicReference = atomicReference2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            atomicReference = (AtomicReference) this.f12551g;
            AbstractC13426uh0.m34954S(obj);
        }
        ZA0 za0 = (ZA0) atomicReference.get();
        if (za0 != null) {
            za0.mo8854c(null);
        }
        return obj;
    }
}
