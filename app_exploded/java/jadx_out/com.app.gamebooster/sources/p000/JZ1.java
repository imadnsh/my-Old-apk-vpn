package p000;

import java.util.ArrayList;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JZ1 extends AbstractC11792kg2 {

    /* renamed from: c */
    public final /* synthetic */ int f7236c;

    /* renamed from: d */
    public final /* synthetic */ Object f7237d;

    public /* synthetic */ JZ1(Object obj, int i) {
        this.f7236c = i;
        this.f7237d = obj;
    }

    @Override // p000.Og2
    /* renamed from: a */
    public boolean mo2023a() {
        switch (this.f7236c) {
            case 1:
                return false;
            default:
                return super.mo2023a();
        }
    }

    @Override // p000.Og2
    /* renamed from: e */
    public boolean mo2027e() {
        switch (this.f7236c) {
            case 1:
                return ((Map) this.f7237d).isEmpty();
            default:
                return super.mo2027e();
        }
    }

    @Override // p000.AbstractC11792kg2
    /* renamed from: g */
    public final Ig2 mo921g(InterfaceC11466ig2 interfaceC11466ig2) {
        switch (this.f7236c) {
            case 0:
                AbstractC10379bz0.m10865q(interfaceC11466ig2, "key");
                if (!((ArrayList) this.f7237d).contains(interfaceC11466ig2)) {
                    return null;
                }
                InterfaceC8602zx mo1043c = interfaceC11466ig2.mo1043c();
                AbstractC10379bz0.m10863o(mo1043c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
                return Ug2.m7397j((Eg2) mo1043c);
            default:
                AbstractC10379bz0.m10865q(interfaceC11466ig2, "key");
                return (Ig2) ((Map) this.f7237d).get(interfaceC11466ig2);
        }
    }
}
