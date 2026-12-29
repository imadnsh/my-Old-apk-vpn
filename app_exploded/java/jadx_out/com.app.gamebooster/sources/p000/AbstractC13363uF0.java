package p000;

/* renamed from: uF0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC13363uF0 extends AbstractC13037sF0 implements InterfaceC10099aF0 {

    /* renamed from: i */
    public static final /* synthetic */ InterfaceC12711qF0[] f58307i = {IF1.f6249a.mo3774h(new C8963Ft1(AbstractC13363uF0.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", 0))};

    /* renamed from: g */
    public final HF1 f58308g = AbstractC1609YI.m8541w(null, new C13200tF0(this, 0));

    /* renamed from: h */
    public final Object f58309h = AbstractC13019s81.m34079V(OM0.f10862b, new C13200tF0(this, 1));

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC13363uF0) && AbstractC10379bz0.m10859k(mo2253u(), ((AbstractC13363uF0) obj).mo2253u());
    }

    @Override // p000.SD0
    public final String getName() {
        return GD0.m2531m(new StringBuilder("<get-"), mo2253u().f60241h, '>');
    }

    public final int hashCode() {
        return mo2253u().hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.WD0
    /* renamed from: m */
    public final InterfaceC0059At mo7880m() {
        return (InterfaceC0059At) this.f58309h.getValue();
    }

    @Override // p000.WD0
    /* renamed from: p */
    public final InterfaceC7703mt mo7883p() {
        InterfaceC12711qF0 interfaceC12711qF0 = f58307i[0];
        Object invoke = this.f58308g.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        return (C8801Ct1) invoke;
    }

    @Override // p000.AbstractC13037sF0
    /* renamed from: t */
    public final InterfaceC13300tt1 mo34210t() {
        InterfaceC12711qF0 interfaceC12711qF0 = f58307i[0];
        Object invoke = this.f58308g.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        return (C8801Ct1) invoke;
    }

    public final String toString() {
        return "getter of " + mo2253u();
    }
}
