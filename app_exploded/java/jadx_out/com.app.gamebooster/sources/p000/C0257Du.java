package p000;

import java.util.Collection;
import java.util.List;

/* renamed from: Du */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0257Du implements InterfaceC0191Cu {

    /* renamed from: a */
    public final Ig2 f2983a;

    /* renamed from: b */
    public C81 f2984b;

    public C0257Du(Ig2 ig2) {
        AbstractC10379bz0.m10865q(ig2, "projection");
        this.f2983a = ig2;
        ig2.mo3230a();
        Rl2 rl2 = Rl2.f13333c;
    }

    @Override // p000.InterfaceC0191Cu
    /* renamed from: a */
    public final Ig2 mo1041a() {
        return this.f2983a;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: b */
    public final Collection mo1042b() {
        Ig2 ig2 = this.f2983a;
        AbstractC13206tI0 mo3231b = ig2.mo3230a() == Rl2.f13335e ? ig2.mo3231b() : mo1045e().m30019p();
        AbstractC10379bz0.m10862n(mo3231b);
        return Uv2.m7483R(mo3231b);
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ InterfaceC8602zx mo1043c() {
        return null;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: d */
    public final boolean mo1044d() {
        return false;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: e */
    public final AbstractC11247hI0 mo1045e() {
        AbstractC11247hI0 mo1045e = this.f2983a.mo3231b().mo362r0().mo1045e();
        AbstractC10379bz0.m10864p(mo1045e, "getBuiltIns(...)");
        return mo1045e;
    }

    @Override // p000.InterfaceC11466ig2
    public final List getParameters() {
        return C12994s00.f56619a;
    }

    public final String toString() {
        return "CapturedTypeConstructor(" + this.f2983a + ')';
    }
}
