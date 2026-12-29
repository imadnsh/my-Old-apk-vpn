package p000;

import java.util.Map;

/* renamed from: Zz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C10054Zz0 implements InterfaceC8795Cq1 {

    /* renamed from: e */
    public static final /* synthetic */ InterfaceC12711qF0[] f19739e = {IF1.f6249a.mo3774h(new C8963Ft1(C10054Zz0.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0))};

    /* renamed from: a */
    public final C9576Rc0 f19740a;

    /* renamed from: b */
    public final IX1 f19741b;

    /* renamed from: c */
    public final C13550vR0 f19742c;

    /* renamed from: d */
    public final InterfaceC10000Yz0 f19743d;

    public C10054Zz0(C1320Ts c1320Ts, C10590dF1 c10590dF1, C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c1320Ts, "c");
        C13024sA0 c13024sA0 = (C13024sA0) c1320Ts.f15038b;
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        this.f19740a = c9576Rc0;
        this.f19741b = c10590dF1 != null ? c13024sA0.f56765j.m7278m(c10590dF1) : IX1.f6443j9;
        V02 v02 = c13024sA0.f56756a;
        C7713n2 c7713n2 = new C7713n2(6, c1320Ts, this);
        C14038yR0 c14038yR0 = (C14038yR0) v02;
        c14038yR0.getClass();
        this.f19742c = new C13550vR0(c14038yR0, c7713n2);
        this.f19743d = c10590dF1 != null ? (InterfaceC10000Yz0) AbstractC8207tz.m34796R0(c10590dF1.m28801b()) : null;
    }

    @Override // p000.InterfaceC0569Id
    /* renamed from: a */
    public Map mo2125a() {
        return C13157t00.f57499a;
    }

    @Override // p000.InterfaceC0569Id
    /* renamed from: b */
    public final C9576Rc0 mo3619b() {
        return this.f19740a;
    }

    @Override // p000.InterfaceC0569Id
    public final IX1 getSource() {
        return this.f19741b;
    }

    @Override // p000.InterfaceC0569Id
    public final AbstractC13206tI0 getType() {
        return (KU1) R81.m6211I(this.f19742c, f19739e[0]);
    }
}
