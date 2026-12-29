package androidx.glance.appwidget.protobuf;

import p000.AbstractC8988Gf0;
import p000.C6664gz;
import p000.C7985qs;
import p000.GD0;
import p000.InterfaceC12234nM1;
import p000.K71;
import p000.V40;
import p000.Z40;

/* renamed from: androidx.glance.appwidget.protobuf.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1841h implements InterfaceC12234nM1 {

    /* renamed from: a */
    public final AbstractC1834a f21132a;

    /* renamed from: b */
    public final AbstractC1843j f21133b;

    /* renamed from: c */
    public final Z40 f21134c;

    public C1841h(AbstractC1843j abstractC1843j, Z40 z40, AbstractC1834a abstractC1834a) {
        this.f21133b = abstractC1843j;
        z40.getClass();
        this.f21134c = z40;
        this.f21132a = abstractC1834a;
    }

    @Override // p000.InterfaceC12234nM1
    /* renamed from: a */
    public final AbstractC1838e mo9984a() {
        AbstractC1834a abstractC1834a = this.f21132a;
        return abstractC1834a instanceof AbstractC1838e ? ((AbstractC1838e) abstractC1834a).m9959h() : ((AbstractC8988Gf0) ((AbstractC1838e) abstractC1834a).mo4926b(5)).m2762b();
    }

    @Override // p000.InterfaceC12234nM1
    /* renamed from: b */
    public final void mo9985b(Object obj, Object obj2) {
        AbstractC1842i.m10047x(this.f21133b, obj, obj2);
    }

    @Override // p000.InterfaceC12234nM1
    /* renamed from: c */
    public final void mo9986c(Object obj) {
        ((C1845l) this.f21133b).getClass();
        ((AbstractC1838e) obj).unknownFields.f21144e = false;
        this.f21134c.getClass();
        GD0.m2537s(obj);
        throw null;
    }

    @Override // p000.InterfaceC12234nM1
    /* renamed from: d */
    public final boolean mo9987d(Object obj) {
        this.f21134c.getClass();
        GD0.m2537s(obj);
        throw null;
    }

    @Override // p000.InterfaceC12234nM1
    /* renamed from: e */
    public final int mo9988e(AbstractC1838e abstractC1838e) {
        ((C1845l) this.f21133b).getClass();
        return abstractC1838e.unknownFields.hashCode();
    }

    @Override // p000.InterfaceC12234nM1
    /* renamed from: f */
    public final int mo9989f(AbstractC1838e abstractC1838e) {
        ((C1845l) this.f21133b).getClass();
        C1844k c1844k = abstractC1838e.unknownFields;
        int i = c1844k.f21143d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < c1844k.f21140a; i3++) {
            int i4 = c1844k.f21141b[i3] >>> 3;
            i2 += C6664gz.m29925e0(3, (C7985qs) c1844k.f21142c[i3]) + C6664gz.m29933m0(i4) + C6664gz.m29932l0(2) + (C6664gz.m29932l0(1) * 2);
        }
        c1844k.f21143d = i2;
        return i2;
    }

    @Override // p000.InterfaceC12234nM1
    /* renamed from: g */
    public final void mo9990g(Object obj, C1837d c1837d, V40 v40) {
        this.f21133b.mo10050a(obj);
        this.f21134c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // p000.InterfaceC12234nM1
    /* renamed from: h */
    public final void mo9991h(Object obj, K71 k71) {
        this.f21134c.getClass();
        GD0.m2537s(obj);
        throw null;
    }

    @Override // p000.InterfaceC12234nM1
    /* renamed from: i */
    public final boolean mo9992i(AbstractC1838e abstractC1838e, AbstractC1838e abstractC1838e2) {
        C1845l c1845l = (C1845l) this.f21133b;
        c1845l.getClass();
        C1844k c1844k = abstractC1838e.unknownFields;
        c1845l.getClass();
        return c1844k.equals(abstractC1838e2.unknownFields);
    }
}
