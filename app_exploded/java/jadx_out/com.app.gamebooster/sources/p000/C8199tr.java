package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: tr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8199tr implements InterfaceC6596fx {

    /* renamed from: a */
    public final C14038yR0 f58022a;

    /* renamed from: b */
    public final InterfaceC12998s11 f58023b;

    public C8199tr(C14038yR0 c14038yR0, C13161t11 c13161t11) {
        AbstractC10379bz0.m10865q(c13161t11, "module");
        this.f58022a = c14038yR0;
        this.f58023b = c13161t11;
    }

    @Override // p000.InterfaceC6596fx
    /* renamed from: a */
    public final InterfaceC6464dx mo4679a(C7576kx c7576kx) {
        C9576Rc0 c9576Rc0;
        C11298hf0 m30351a;
        AbstractC10379bz0.m10865q(c7576kx, "classId");
        if (c7576kx.f51277c || c7576kx.m32100g()) {
            return null;
        }
        String str = c7576kx.f51276b.f13237a.f14001a;
        if (!AbstractC13814x12.m35631y0(str, "Function", false) || (m30351a = C11461if0.f47226c.m30351a((c9576Rc0 = c7576kx.f51275a), str)) == null) {
            return null;
        }
        AbstractC11135gf0 abstractC11135gf0 = m30351a.f46428a;
        int i = m30351a.f46429b;
        List list = (List) R81.m6211I(((BM0) this.f58023b.mo3719L(c9576Rc0)).f1002f, BM0.f999i[0]);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof C8596zr) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        if (AbstractC8207tz.m34797S0(arrayList2) == null) {
            return new C9634Se0(this.f58022a, (C8596zr) AbstractC8207tz.m34795Q0(arrayList), abstractC11135gf0, i);
        }
        throw new ClassCastException();
    }

    @Override // p000.InterfaceC6596fx
    /* renamed from: b */
    public final Collection mo4680b(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "packageFqName");
        return C13972y00.f60869a;
    }

    @Override // p000.InterfaceC6596fx
    /* renamed from: c */
    public final boolean mo4681c(C9576Rc0 c9576Rc0, C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c9576Rc0, "packageFqName");
        AbstractC10379bz0.m10865q(c12352o41, "name");
        String m32911b = c12352o41.m32911b();
        AbstractC10379bz0.m10864p(m32911b, "asString(...)");
        return (E12.m1735v0(m32911b, "Function", false) || E12.m1735v0(m32911b, "KFunction", false) || E12.m1735v0(m32911b, "SuspendFunction", false) || E12.m1735v0(m32911b, "KSuspendFunction", false)) && C11461if0.f47226c.m30351a(c9576Rc0, m32911b) != null;
    }
}
