package p000;

import java.util.Collection;
import java.util.List;

/* renamed from: j2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7444j2 implements InterfaceC11466ig2 {

    /* renamed from: a */
    public final /* synthetic */ C7609lS f49719a;

    public C7444j2(C7609lS c7609lS) {
        this.f49719a = c7609lS;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: b */
    public final Collection mo1042b() {
        Collection mo1042b = this.f49719a.m32216J0().mo362r0().mo1042b();
        AbstractC10379bz0.m10864p(mo1042b, "getSupertypes(...)");
        return mo1042b;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: c */
    public final InterfaceC8602zx mo1043c() {
        return this.f49719a;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: d */
    public final boolean mo1044d() {
        return true;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: e */
    public final AbstractC11247hI0 mo1045e() {
        return AbstractC0557IR.m3544e(this.f49719a);
    }

    @Override // p000.InterfaceC11466ig2
    public final List getParameters() {
        List list = this.f49719a.f51577q;
        if (list != null) {
            return list;
        }
        AbstractC10379bz0.m10851d0("typeConstructorParameters");
        throw null;
    }

    public final String toString() {
        return "[typealias " + this.f49719a.getName().m32911b() + ']';
    }
}
