package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: gL0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11090gL0 extends AbstractC12396oL0 {

    /* renamed from: n */
    public final C13853xF1 f45546n;

    /* renamed from: o */
    public final C10111aL0 f45547o;

    /* renamed from: p */
    public final C13387uR0 f45548p;

    /* renamed from: q */
    public final C13713wR0 f45549q;

    public C11090gL0(C1320Ts c1320Ts, C13853xF1 c13853xF1, C10111aL0 c10111aL0) {
        super(c1320Ts, null);
        this.f45546n = c13853xF1;
        this.f45547o = c10111aL0;
        V02 v02 = ((C13024sA0) c1320Ts.f15038b).f56756a;
        C7713n2 c7713n2 = new C7713n2(14, c1320Ts, this);
        C14038yR0 c14038yR0 = (C14038yR0) v02;
        c14038yR0.getClass();
        this.f45548p = new C13387uR0(c14038yR0, c7713n2);
        this.f45549q = ((C14038yR0) v02).m36094c(new C6405d2(10, this, c1320Ts));
    }

    @Override // p000.AbstractC11905lL0, p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: b */
    public final Collection mo1496b(C12352o41 c12352o41, T81 t81) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return C12994s00.f56619a;
    }

    @Override // p000.AbstractC11905lL0, p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: d */
    public final Collection mo387d(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        if (!c8501yR.m36090a(C8501yR.f61129l | C8501yR.f61122e)) {
            return C12994s00.f56619a;
        }
        Iterable iterable = (Iterable) this.f51491d.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            InterfaceC7602lM interfaceC7602lM = (InterfaceC7602lM) obj;
            if (interfaceC7602lM instanceof InterfaceC6464dx) {
                C12352o41 name = ((InterfaceC6464dx) interfaceC7602lM).getName();
                AbstractC10379bz0.m10864p(name, "getName(...)");
                if (((Boolean) function1.invoke(name)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: e */
    public final InterfaceC8602zx mo388e(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        return m29762v(c12352o41, null);
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: h */
    public final Set mo8575h(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        if (!c8501yR.m36090a(C8501yR.f61122e)) {
            return C13972y00.f60869a;
        }
        Set set = (Set) this.f45548p.invoke();
        if (set == null) {
            this.f45546n.getClass();
            return new LinkedHashSet();
        }
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(C12352o41.m32908e((String) it.next()));
        }
        return hashSet;
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: i */
    public final Set mo8576i(C8501yR c8501yR, C10 c10) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        return C13972y00.f60869a;
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: k */
    public final InterfaceC8096sM mo8578k() {
        return C8019rM.f56085a;
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: m */
    public final void mo8579m(LinkedHashSet linkedHashSet, C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: o */
    public final Set mo8581o(C8501yR c8501yR) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        return C13972y00.f60869a;
    }

    @Override // p000.AbstractC11905lL0
    /* renamed from: q */
    public final InterfaceC7602lM mo8583q() {
        return this.f45547o;
    }

    /* renamed from: v */
    public final InterfaceC6464dx m29762v(C12352o41 c12352o41, C12220nF1 c12220nF1) {
        C12352o41 c12352o412 = AbstractC10954fY1.f45042a;
        AbstractC10379bz0.m10865q(c12352o41, "name");
        String m32911b = c12352o41.m32911b();
        AbstractC10379bz0.m10864p(m32911b, "asString(...)");
        if (m32911b.length() <= 0 || c12352o41.f53732b) {
            return null;
        }
        Set set = (Set) this.f45548p.invoke();
        if (c12220nF1 == null && set != null && !set.contains(c12352o41.m32911b())) {
            return null;
        }
        return (InterfaceC6464dx) this.f45549q.invoke(new C10437cL0(c12352o41, c12220nF1));
    }
}
