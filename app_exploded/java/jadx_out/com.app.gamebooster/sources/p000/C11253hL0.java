package p000;

import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: hL0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11253hL0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f46232a;

    /* renamed from: b */
    public final AbstractC11905lL0 f46233b;

    public /* synthetic */ C11253hL0(AbstractC11905lL0 abstractC11905lL0, int i) {
        this.f46232a = i;
        this.f46233b = abstractC11905lL0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f46232a) {
            case 0:
                C8501yR c8501yR = C8501yR.f61130m;
                InterfaceC10139aZ0.f20125a.getClass();
                C10 c10 = C10.f1532v;
                AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
                List list = c8501yR.f61137a;
                T81 t81 = T81.f14494d;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                boolean m36090a = c8501yR.m36090a(C8501yR.f61129l);
                AbstractC11905lL0 abstractC11905lL0 = this.f46233b;
                if (m36090a) {
                    for (C12352o41 c12352o41 : abstractC11905lL0.mo8575h(c8501yR, c10)) {
                        c10.invoke(c12352o41);
                        AbstractC10369bv2.m10786h(linkedHashSet, abstractC11905lL0.mo388e(c12352o41, t81));
                    }
                }
                if (c8501yR.m36090a(C8501yR.f61126i) && !list.contains(C8236uR.f58438a)) {
                    for (C12352o41 c12352o412 : abstractC11905lL0.mo8576i(c8501yR, c10)) {
                        c10.invoke(c12352o412);
                        linkedHashSet.addAll(abstractC11905lL0.mo1497c(c12352o412, t81));
                    }
                }
                if (c8501yR.m36090a(C8501yR.f61127j) && !list.contains(C8236uR.f58438a)) {
                    for (C12352o41 c12352o413 : abstractC11905lL0.mo8581o(c8501yR)) {
                        c10.invoke(c12352o413);
                        linkedHashSet.addAll(abstractC11905lL0.mo1496b(c12352o413, t81));
                    }
                }
                return AbstractC8207tz.m34825u1(linkedHashSet);
            case 1:
                return this.f46233b.mo8578k();
            case 2:
                return this.f46233b.mo8576i(C8501yR.f61133p, null);
            case 3:
                return this.f46233b.mo8581o(C8501yR.f61134q);
            default:
                return this.f46233b.mo8575h(C8501yR.f61132o, null);
        }
    }
}
