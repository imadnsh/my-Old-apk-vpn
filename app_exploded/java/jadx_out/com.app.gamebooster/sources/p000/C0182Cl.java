package p000;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* renamed from: Cl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0182Cl extends P32 implements Function2 {

    /* renamed from: f */
    public Iterator f2205f;

    /* renamed from: g */
    public int f2206g;

    /* renamed from: h */
    public final /* synthetic */ C8590zl f2207h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0182Cl(C8590zl c8590zl, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f2207h = c8590zl;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0182Cl(this.f2207h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0182Cl) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f2206g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C8590zl c8590zl = this.f2207h;
            synchronized (c8590zl.f62011d) {
                c8590zl.f62012e = 0L;
            }
            it = this.f2207h.f62009b.iterator();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f2205f;
            AbstractC13426uh0.m34954S(obj);
        }
        while (it.hasNext()) {
            InterfaceC9972Yl0 interfaceC9972Yl0 = (InterfaceC9972Yl0) it.next();
            this.f2205f = it;
            this.f2206g = 1;
            interfaceC9972Yl0.mo3146b();
            if (Ti2.f14964a == enumC1281TG) {
                return enumC1281TG;
            }
        }
        C8590zl.m36354a(this.f2207h);
        return Ti2.f14964a;
    }
}
