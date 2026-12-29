package p000;

import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function2;

/* renamed from: UD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1342UD extends P32 implements Function2 {

    /* renamed from: f */
    public int f15279f;

    /* renamed from: g */
    public /* synthetic */ Object f15280g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC1405VD f15281h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1342UD(AbstractC1405VD abstractC1405VD, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f15281h = abstractC1405VD;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C1342UD c1342ud = new C1342UD(this.f15281h, interfaceC8489yF);
        c1342ud.f15280g = obj;
        return c1342ud;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1342UD) create((InterfaceC14273zs1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f15279f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC14273zs1 interfaceC14273zs1 = (InterfaceC14273zs1) this.f15280g;
            AbstractC1405VD abstractC1405VD = this.f15281h;
            C1278TD c1278td = new C1278TD(abstractC1405VD, interfaceC14273zs1);
            AbstractC7457jE abstractC7457jE = abstractC1405VD.f16128a;
            abstractC7457jE.getClass();
            synchronized (abstractC7457jE.f49884c) {
                try {
                    if (((LinkedHashSet) abstractC7457jE.f49886e).add(c1278td)) {
                        if (((LinkedHashSet) abstractC7457jE.f49886e).size() == 1) {
                            abstractC7457jE.f49885d = abstractC7457jE.mo31453g();
                            C13996y80.m35989h().m35991e(AbstractC7521kE.f50699a, abstractC7457jE.getClass().getSimpleName() + ": initial state = " + abstractC7457jE.f49885d);
                            abstractC7457jE.mo31455i();
                        }
                        c1278td.m6977a(abstractC7457jE.f49885d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C6539f3 c6539f3 = new C6539f3(6, this.f15281h, c1278td);
            this.f15279f = 1;
            if (LV1.m4387j(interfaceC14273zs1, c6539f3, this) == enumC1281TG) {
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
