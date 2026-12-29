package p000;

/* renamed from: wF0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC13689wF0 extends AbstractC13037sF0 implements CE0 {

    /* renamed from: i */
    public static final /* synthetic */ InterfaceC12711qF0[] f59613i = {IF1.f6249a.mo3774h(new C8963Ft1(AbstractC13689wF0.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", 0))};

    /* renamed from: g */
    public final HF1 f59614g = AbstractC1609YI.m8541w(null, new C13526vF0(this, 0));

    /* renamed from: h */
    public final Object f59615h = AbstractC13019s81.m34079V(OM0.f10862b, new C13526vF0(this, 1));

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC13689wF0) && AbstractC10379bz0.m10859k(mo2253u(), ((AbstractC13689wF0) obj).mo2253u());
    }

    @Override // p000.SD0
    public final String getName() {
        return GD0.m2531m(new StringBuilder("<set-"), mo2253u().f60241h, '>');
    }

    public final int hashCode() {
        return mo2253u().hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.WD0
    /* renamed from: m */
    public final InterfaceC0059At mo7880m() {
        return (InterfaceC0059At) this.f59615h.getValue();
    }

    @Override // p000.WD0
    /* renamed from: p */
    public final InterfaceC7703mt mo7883p() {
        InterfaceC12711qF0 interfaceC12711qF0 = f59613i[0];
        Object invoke = this.f59614g.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        return (C9125It1) invoke;
    }

    @Override // p000.AbstractC13037sF0
    /* renamed from: t */
    public final InterfaceC13300tt1 mo34210t() {
        InterfaceC12711qF0 interfaceC12711qF0 = f59613i[0];
        Object invoke = this.f59614g.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        return (C9125It1) invoke;
    }

    public final String toString() {
        return "setter of " + mo2253u();
    }
}
