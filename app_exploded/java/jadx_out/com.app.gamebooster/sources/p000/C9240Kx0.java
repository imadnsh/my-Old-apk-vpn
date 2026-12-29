package p000;

import com.ironsource.C5126m4;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* renamed from: Kx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9240Kx0 implements InterfaceC11466ig2 {

    /* renamed from: a */
    public final Set f8297a;

    /* renamed from: b */
    public final C13497v42 f8298b;

    public C9240Kx0(Set set) {
        C10651dg2.f43522b.getClass();
        C10651dg2 c10651dg2 = C10651dg2.f43523c;
        AbstractC10379bz0.m10865q(c10651dg2, "attributes");
        AbstractC11621je0.m31657R(X10.m8099a(R10.f12854c, true, "unknown integer literal type"), c10651dg2, this, C12994s00.f56619a, false);
        this.f8298b = AbstractC13019s81.m34078U(new C1753aT(this));
        this.f8297a = set;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: b */
    public final Collection mo1042b() {
        return (List) this.f8298b.getValue();
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: c */
    public final InterfaceC8602zx mo1043c() {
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
        throw null;
    }

    @Override // p000.InterfaceC11466ig2
    public final List getParameters() {
        return C12994s00.f56619a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntegerLiteralType");
        sb.append(C5126m4.j.f36037d + AbstractC8207tz.m34802X0(this.f8297a, ",", null, null, C10.f1515e, 30) + ']');
        return sb.toString();
    }
}
