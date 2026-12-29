package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DM0 implements InterfaceC10139aZ0 {

    /* renamed from: b */
    public final /* synthetic */ int f2597b = 0;

    /* renamed from: c */
    public final Object f2598c;

    public DM0(InterfaceC10139aZ0 interfaceC10139aZ0) {
        this.f2598c = interfaceC10139aZ0;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: a */
    public final Set mo386a() {
        return m1502l().mo386a();
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: b */
    public Collection mo1496b(C12352o41 c12352o41, T81 t81) {
        switch (this.f2597b) {
            case 1:
                AbstractC10379bz0.m10865q(c12352o41, "name");
                return AbstractC8978Ga2.m2695f0(m1501k(c12352o41, t81), OF1.f10760s);
            default:
                return m1501k(c12352o41, t81);
        }
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: c */
    public Collection mo1497c(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        switch (this.f2597b) {
            case 1:
                AbstractC10379bz0.m10865q(c12352o41, "name");
                return AbstractC8978Ga2.m2695f0(m1500j(c12352o41, interfaceC10945fU0), OF1.f10759r);
            default:
                return m1500j(c12352o41, interfaceC10945fU0);
        }
    }

    @Override // p000.GH1
    /* renamed from: d */
    public Collection mo387d(C8501yR c8501yR, Function1 function1) {
        switch (this.f2597b) {
            case 1:
                AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
                Collection m1499i = m1499i(c8501yR, function1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : m1499i) {
                    if (((InterfaceC7602lM) obj) instanceof InterfaceC7564kt) {
                        arrayList.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                return AbstractC8207tz.m34810f1(arrayList2, AbstractC8978Ga2.m2695f0(arrayList, OF1.f10761t));
            default:
                return m1499i(c8501yR, function1);
        }
    }

    @Override // p000.GH1
    /* renamed from: e */
    public final InterfaceC8602zx mo388e(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        return m1502l().mo388e(c12352o41, interfaceC10945fU0);
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: f */
    public final Set mo389f() {
        return m1502l().mo389f();
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: g */
    public final Set mo390g() {
        return m1502l().mo390g();
    }

    /* renamed from: h */
    public final InterfaceC10139aZ0 m1498h() {
        if (!(m1502l() instanceof DM0)) {
            return m1502l();
        }
        InterfaceC10139aZ0 m1502l = m1502l();
        AbstractC10379bz0.m10863o(m1502l, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((DM0) m1502l).m1498h();
    }

    /* renamed from: i */
    public final Collection m1499i(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        return m1502l().mo387d(c8501yR, function1);
    }

    /* renamed from: j */
    public final Collection m1500j(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return m1502l().mo1497c(c12352o41, interfaceC10945fU0);
    }

    /* renamed from: k */
    public final Collection m1501k(C12352o41 c12352o41, T81 t81) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return m1502l().mo1496b(c12352o41, t81);
    }

    /* renamed from: l */
    public final InterfaceC10139aZ0 m1502l() {
        switch (this.f2597b) {
            case 0:
                return (InterfaceC10139aZ0) ((C13550vR0) this.f2598c).invoke();
            default:
                return (InterfaceC10139aZ0) this.f2598c;
        }
    }

    public DM0(V02 v02, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(v02, "storageManager");
        this.f2598c = new C13550vR0((C14038yR0) v02, new C6433dS(interfaceC13254te0, 1));
    }
}
