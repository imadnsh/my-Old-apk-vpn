package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: mD0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12052mD0 implements InterfaceC10139aZ0 {

    /* renamed from: f */
    public static final /* synthetic */ InterfaceC12711qF0[] f52203f = {IF1.f6249a.mo3774h(new C8963Ft1(C12052mD0.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* renamed from: b */
    public final C1320Ts f52204b;

    /* renamed from: c */
    public final C10111aL0 f52205c;

    /* renamed from: d */
    public final C11090gL0 f52206d;

    /* renamed from: e */
    public final C13550vR0 f52207e;

    public C12052mD0(C1320Ts c1320Ts, C13853xF1 c13853xF1, C10111aL0 c10111aL0) {
        this.f52204b = c1320Ts;
        this.f52205c = c10111aL0;
        this.f52206d = new C11090gL0(c1320Ts, c13853xF1, c10111aL0);
        V02 v02 = ((C13024sA0) c1320Ts.f15038b).f56756a;
        C6733i2 c6733i2 = new C6733i2(this, 20);
        C14038yR0 c14038yR0 = (C14038yR0) v02;
        c14038yR0.getClass();
        this.f52207e = new C13550vR0(c14038yR0, c6733i2);
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: a */
    public final Set mo386a() {
        InterfaceC10139aZ0[] m32402h = m32402h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC10139aZ0 interfaceC10139aZ0 : m32402h) {
            AbstractC8539yz.m36252x0(interfaceC10139aZ0.mo386a(), linkedHashSet);
        }
        linkedHashSet.addAll(this.f52206d.mo386a());
        return linkedHashSet;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: b */
    public final Collection mo1496b(C12352o41 c12352o41, T81 t81) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        m32403i(c12352o41, t81);
        InterfaceC10139aZ0[] m32402h = m32402h();
        this.f52206d.getClass();
        Collection collection = C12994s00.f56619a;
        for (InterfaceC10139aZ0 interfaceC10139aZ0 : m32402h) {
            collection = AbstractC14007yB2.m36037n(collection, interfaceC10139aZ0.mo1496b(c12352o41, t81));
        }
        return collection == null ? C13972y00.f60869a : collection;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: c */
    public final Collection mo1497c(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        m32403i(c12352o41, interfaceC10945fU0);
        InterfaceC10139aZ0[] m32402h = m32402h();
        Collection mo1497c = this.f52206d.mo1497c(c12352o41, interfaceC10945fU0);
        for (InterfaceC10139aZ0 interfaceC10139aZ0 : m32402h) {
            mo1497c = AbstractC14007yB2.m36037n(mo1497c, interfaceC10139aZ0.mo1497c(c12352o41, interfaceC10945fU0));
        }
        return mo1497c == null ? C13972y00.f60869a : mo1497c;
    }

    @Override // p000.GH1
    /* renamed from: d */
    public final Collection mo387d(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        InterfaceC10139aZ0[] m32402h = m32402h();
        Collection mo387d = this.f52206d.mo387d(c8501yR, function1);
        for (InterfaceC10139aZ0 interfaceC10139aZ0 : m32402h) {
            mo387d = AbstractC14007yB2.m36037n(mo387d, interfaceC10139aZ0.mo387d(c8501yR, function1));
        }
        return mo387d == null ? C13972y00.f60869a : mo387d;
    }

    @Override // p000.GH1
    /* renamed from: e */
    public final InterfaceC8602zx mo388e(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        m32403i(c12352o41, interfaceC10945fU0);
        C11090gL0 c11090gL0 = this.f52206d;
        c11090gL0.getClass();
        InterfaceC8602zx interfaceC8602zx = null;
        InterfaceC6464dx m29762v = c11090gL0.m29762v(c12352o41, null);
        if (m29762v != null) {
            return m29762v;
        }
        for (InterfaceC10139aZ0 interfaceC10139aZ0 : m32402h()) {
            InterfaceC8602zx mo388e = interfaceC10139aZ0.mo388e(c12352o41, interfaceC10945fU0);
            if (mo388e != null) {
                if (!(mo388e instanceof InterfaceC0063Ax) || !((QY0) mo388e).mo907Z()) {
                    return mo388e;
                }
                if (interfaceC8602zx == null) {
                    interfaceC8602zx = mo388e;
                }
            }
        }
        return interfaceC8602zx;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: f */
    public final Set mo389f() {
        HashSet m10823F = AbstractC10379bz0.m10823F(AbstractC7626li.m32281Z(m32402h()));
        if (m10823F == null) {
            return null;
        }
        m10823F.addAll(this.f52206d.mo389f());
        return m10823F;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: g */
    public final Set mo390g() {
        InterfaceC10139aZ0[] m32402h = m32402h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InterfaceC10139aZ0 interfaceC10139aZ0 : m32402h) {
            AbstractC8539yz.m36252x0(interfaceC10139aZ0.mo390g(), linkedHashSet);
        }
        linkedHashSet.addAll(this.f52206d.mo390g());
        return linkedHashSet;
    }

    /* renamed from: h */
    public final InterfaceC10139aZ0[] m32402h() {
        return (InterfaceC10139aZ0[]) R81.m6211I(this.f52207e, f52203f[0]);
    }

    /* renamed from: i */
    public final void m32403i(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        C10987fk0.m29568h0(((C13024sA0) this.f52204b.f15038b).f56769n, interfaceC10945fU0, this.f52205c, c12352o41);
    }

    public final String toString() {
        return "scope for " + this.f52205c;
    }
}
