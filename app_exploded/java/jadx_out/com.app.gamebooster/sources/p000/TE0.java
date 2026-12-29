package p000;

import java.util.Collection;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TE0 extends AbstractC12872rE0 {

    /* renamed from: d */
    public static final /* synthetic */ int f14594d = 0;

    /* renamed from: b */
    public final Class f14595b;

    /* renamed from: c */
    public final Object f14596c;

    public TE0(Class cls) {
        AbstractC10379bz0.m10865q(cls, "jClass");
        this.f14595b = cls;
        this.f14596c = AbstractC13019s81.m34079V(OM0.f10862b, new PE0(this, 0));
    }

    @Override // p000.InterfaceC1387Uw
    /* renamed from: a */
    public final Class mo6978a() {
        return this.f14595b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TE0) {
            return AbstractC10379bz0.m10859k(this.f14595b, ((TE0) obj).f14595b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f14595b.hashCode();
    }

    @Override // p000.AbstractC12872rE0
    /* renamed from: o */
    public final Collection mo6979o() {
        return C12994s00.f56619a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.AbstractC12872rE0
    /* renamed from: p */
    public final Collection mo6980p(C12352o41 c12352o41) {
        HF1 hf1 = ((SE0) this.f14596c.getValue()).f13758d;
        InterfaceC12711qF0 interfaceC12711qF0 = SE0.f13756g[1];
        Object invoke = hf1.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        return ((InterfaceC10139aZ0) invoke).mo1497c(c12352o41, T81.f14492b);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.AbstractC12872rE0
    /* renamed from: q */
    public final InterfaceC14276zt1 mo6981q(int i) {
        Ue2 ue2 = (Ue2) ((SE0) this.f14596c.getValue()).f13760f.getValue();
        if (ue2 == null) {
            return null;
        }
        C11726kD0 c11726kD0 = (C11726kD0) ue2.f15615a;
        C12488ou1 c12488ou1 = (C12488ou1) ue2.f15616b;
        C12340o01 c12340o01 = (C12340o01) ue2.f15617c;
        C9582Rf0 c9582Rf0 = ED0.f3246n;
        AbstractC10379bz0.m10864p(c9582Rf0, "packageLocalVariable");
        C13140su1 c13140su1 = (C13140su1) C90.m1061M(c12488ou1, c9582Rf0, i);
        if (c13140su1 == null) {
            return null;
        }
        C9127Iu1 c9127Iu1 = c12488ou1.f54395g;
        AbstractC10379bz0.m10864p(c9127Iu1, "getTypeTable(...)");
        return (InterfaceC14276zt1) AbstractC11481il2.m30377f(this.f14595b, c13140su1, c11726kD0, new QU1(c9127Iu1), c12340o01, C0529I.f6132f);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.AbstractC12872rE0
    /* renamed from: s */
    public final Class mo6982s() {
        Class cls = (Class) ((SE0) this.f14596c.getValue()).f13759e.getValue();
        return cls == null ? this.f14595b : cls;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.AbstractC12872rE0
    /* renamed from: t */
    public final Collection mo6983t(C12352o41 c12352o41) {
        HF1 hf1 = ((SE0) this.f14596c.getValue()).f13758d;
        InterfaceC12711qF0 interfaceC12711qF0 = SE0.f13756g[1];
        Object invoke = hf1.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        return ((InterfaceC10139aZ0) invoke).mo1496b(c12352o41, T81.f14492b);
    }

    public final String toString() {
        return "file class " + AbstractC10426cF1.m11011a(this.f14595b).m32095a();
    }
}
