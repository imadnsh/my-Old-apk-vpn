package p000;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class VC0 implements InterfaceC9915Xj1 {

    /* renamed from: a */
    public final C14038yR0 f16123a;

    /* renamed from: b */
    public final C13161t11 f16124b;

    /* renamed from: c */
    public C0834MR f16125c;

    /* renamed from: d */
    public final C13713wR0 f16126d;

    public VC0(C14038yR0 c14038yR0, C13316ty2 c13316ty2, C13161t11 c13161t11) {
        this.f16123a = c14038yR0;
        this.f16124b = c13161t11;
        this.f16126d = c14038yR0.m36094c(new C0463H(this, 2));
    }

    @Override // p000.InterfaceC9915Xj1
    /* renamed from: a */
    public final boolean mo7595a(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        C13713wR0 c13713wR0 = this.f16126d;
        Object obj = c13713wR0.f59729b.get(c9576Rc0);
        return ((obj == null || obj == EnumC13876xR0.f60373b) ? m7597c(c9576Rc0) : (InterfaceC9753Uj1) c13713wR0.invoke(c9576Rc0)) == null;
    }

    @Override // p000.InterfaceC9915Xj1
    /* renamed from: b */
    public final void mo7596b(C9576Rc0 c9576Rc0, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        AbstractC10369bv2.m10786h(arrayList, this.f16126d.invoke(c9576Rc0));
    }

    /* renamed from: c */
    public final C8596zr m7597c(C9576Rc0 c9576Rc0) {
        InputStream m881a;
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        if (c9576Rc0.m6440c(GZ1.f5081k)) {
            C8263ur.f58678m.getClass();
            m881a = C0121Br.m881a(C8263ur.m34997a(c9576Rc0));
        } else {
            m881a = null;
        }
        if (m881a != null) {
            return AbstractC10216az0.m10511g(c9576Rc0, this.f16123a, this.f16124b, m881a);
        }
        return null;
    }

    @Override // p000.InterfaceC9915Xj1
    /* renamed from: j */
    public final Collection mo7598j(C9576Rc0 c9576Rc0, Function1 function1) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        return C13972y00.f60869a;
    }
}
