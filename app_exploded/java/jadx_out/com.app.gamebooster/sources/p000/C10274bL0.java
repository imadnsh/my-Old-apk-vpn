package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: bL0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10274bL0 implements InterfaceC9915Xj1 {

    /* renamed from: a */
    public final C1320Ts f21759a;

    /* renamed from: b */
    public final C13061sR0 f21760b;

    public C10274bL0(C13024sA0 c13024sA0) {
        this.f21759a = new C1320Ts(c13024sA0, U81.f15243m, new C12164mw0());
        C14038yR0 c14038yR0 = (C14038yR0) c13024sA0.f56756a;
        c14038yR0.getClass();
        this.f21760b = new C13061sR0(c14038yR0, new ConcurrentHashMap(3, 1.0f, 2), new C0824MH(18), 0);
    }

    @Override // p000.InterfaceC9915Xj1
    /* renamed from: a */
    public final boolean mo7595a(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        ((C13024sA0) this.f21759a.f15038b).f56757b.getClass();
        return false;
    }

    @Override // p000.InterfaceC9915Xj1
    /* renamed from: b */
    public final void mo7596b(C9576Rc0 c9576Rc0, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        arrayList.add(m10639c(c9576Rc0));
    }

    /* renamed from: c */
    public final C10111aL0 m10639c(C9576Rc0 c9576Rc0) {
        ((C13024sA0) this.f21759a.f15038b).f56757b.getClass();
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        C7713n2 c7713n2 = new C7713n2(13, this, new C13853xF1(c9576Rc0));
        C13061sR0 c13061sR0 = this.f21760b;
        c13061sR0.getClass();
        Object invoke = c13061sR0.invoke(new C13224tR0(c9576Rc0, c7713n2));
        if (invoke != null) {
            return (C10111aL0) invoke;
        }
        C13061sR0.m34233a(3);
        throw null;
    }

    @Override // p000.InterfaceC9915Xj1
    /* renamed from: j */
    public final Collection mo7598j(C9576Rc0 c9576Rc0, Function1 function1) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        Collection collection = (List) m10639c(c9576Rc0).f19966l.invoke();
        if (collection == null) {
            collection = C12994s00.f56619a;
        }
        return collection;
    }

    public final String toString() {
        return "LazyJavaPackageFragmentProvider of module " + ((C13024sA0) this.f21759a.f15038b).f56770o;
    }
}
