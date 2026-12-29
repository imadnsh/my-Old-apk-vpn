package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class N22 implements InterfaceC10139aZ0 {

    /* renamed from: b */
    public final InterfaceC10139aZ0 f9842b;

    /* renamed from: c */
    public final Qg2 f9843c;

    /* renamed from: d */
    public HashMap f9844d;

    /* renamed from: e */
    public final C13497v42 f9845e;

    public N22(InterfaceC10139aZ0 interfaceC10139aZ0, Qg2 qg2) {
        AbstractC10379bz0.m10865q(interfaceC10139aZ0, "workerScope");
        AbstractC10379bz0.m10865q(qg2, "givenSubstitutor");
        this.f9842b = interfaceC10139aZ0;
        AbstractC13019s81.m34078U(new C13541vM1(qg2, 3));
        Og2 m6078f = qg2.m6078f();
        AbstractC10379bz0.m10864p(m6078f, "getSubstitution(...)");
        this.f9843c = new Qg2(AbstractC11621je0.m31681h0(m6078f));
        this.f9845e = AbstractC13019s81.m34078U(new C13541vM1(this, 4));
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: a */
    public final Set mo386a() {
        return this.f9842b.mo386a();
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: b */
    public final Collection mo1496b(C12352o41 c12352o41, T81 t81) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return m4883i(this.f9842b.mo1496b(c12352o41, t81));
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: c */
    public final Collection mo1497c(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return m4883i(this.f9842b.mo1497c(c12352o41, interfaceC10945fU0));
    }

    @Override // p000.GH1
    /* renamed from: d */
    public final Collection mo387d(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        return (Collection) this.f9845e.getValue();
    }

    @Override // p000.GH1
    /* renamed from: e */
    public final InterfaceC8602zx mo388e(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        InterfaceC8602zx mo388e = this.f9842b.mo388e(c12352o41, interfaceC10945fU0);
        if (mo388e != null) {
            return (InterfaceC8602zx) m4882h(mo388e);
        }
        return null;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: f */
    public final Set mo389f() {
        return this.f9842b.mo389f();
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: g */
    public final Set mo390g() {
        return this.f9842b.mo390g();
    }

    /* renamed from: h */
    public final InterfaceC7602lM m4882h(InterfaceC7602lM interfaceC7602lM) {
        Qg2 qg2 = this.f9843c;
        if (qg2.f12594a.mo2027e()) {
            return interfaceC7602lM;
        }
        if (this.f9844d == null) {
            this.f9844d = new HashMap();
        }
        HashMap hashMap = this.f9844d;
        AbstractC10379bz0.m10862n(hashMap);
        Object obj = hashMap.get(interfaceC7602lM);
        if (obj == null) {
            if (!(interfaceC7602lM instanceof M22)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + interfaceC7602lM).toString());
            }
            obj = ((M22) interfaceC7602lM).mo910c(qg2);
            if (obj == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + interfaceC7602lM + " substitution fails");
            }
            hashMap.put(interfaceC7602lM, obj);
        }
        return (InterfaceC7602lM) obj;
    }

    /* renamed from: i */
    public final Collection m4883i(Collection collection) {
        if (this.f9843c.f12594a.mo2027e() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? (size / 3) + size + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(m4882h((InterfaceC7602lM) it.next()));
        }
        return linkedHashSet;
    }
}
