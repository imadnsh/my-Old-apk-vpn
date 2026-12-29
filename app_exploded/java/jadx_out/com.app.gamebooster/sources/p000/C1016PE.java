package p000;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* renamed from: PE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1016PE extends P32 implements Function2 {

    /* renamed from: f */
    public int f11421f;

    /* renamed from: g */
    public /* synthetic */ Object f11422g;

    /* renamed from: h */
    public final /* synthetic */ C1083QE f11423h;

    /* renamed from: i */
    public final /* synthetic */ C12293nk2 f11424i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC0657Jq f11425j;

    /* renamed from: k */
    public final /* synthetic */ long f11426k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1016PE(C1083QE c1083qe, C12293nk2 c12293nk2, InterfaceC0657Jq interfaceC0657Jq, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f11423h = c1083qe;
        this.f11424i = c12293nk2;
        this.f11425j = interfaceC0657Jq;
        this.f11426k = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C1016PE c1016pe = new C1016PE(this.f11423h, this.f11424i, this.f11425j, this.f11426k, interfaceC8489yF);
        c1016pe.f11422g = obj;
        return c1016pe;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1016PE) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C1083QE c1083qe = this.f11423h;
        C13316ty2 c13316ty2 = c1083qe.f12340f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f11421f;
        try {
            try {
                if (i == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    ZA0 m34980y = AbstractC13426uh0.m34980y(((InterfaceC1218SG) this.f11422g).getCoroutineContext());
                    c1083qe.f12343i = true;
                    C11912lO1 c11912lO1 = c1083qe.f12336b;
                    Z31 z31 = Z31.f18970a;
                    C0950OE c0950oe = new C0950OE(this.f11424i, c1083qe, this.f11425j, this.f11426k, m34980y, null);
                    this.f11421f = 1;
                    if (c11912lO1.m32207f(z31, c0950oe, this) == enumC1281TG) {
                        return enumC1281TG;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC13426uh0.m34954S(obj);
                }
                c13316ty2.m34781i();
                c1083qe.f12343i = false;
                c13316ty2.m34778d(null);
                c1083qe.f12341g = false;
                return Ti2.f14964a;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th) {
            c1083qe.f12343i = false;
            c13316ty2.m34778d(null);
            c1083qe.f12341g = false;
            throw th;
        }
    }
}
