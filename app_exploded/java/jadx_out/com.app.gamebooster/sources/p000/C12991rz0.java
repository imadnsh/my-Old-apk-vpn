package p000;

import java.util.Collection;
import java.util.List;

/* renamed from: rz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12991rz0 implements InterfaceC6726hw {

    /* renamed from: b */
    public static final C12991rz0 f56608b = new C12991rz0(0);

    /* renamed from: c */
    public static final C12991rz0 f56609c = new C12991rz0(1);

    /* renamed from: a */
    public final /* synthetic */ int f56610a;

    public /* synthetic */ C12991rz0(int i) {
        this.f56610a = i;
    }

    @Override // p000.InterfaceC6726hw
    /* renamed from: a */
    public final String mo8636a(C12369oA0 c12369oA0) {
        switch (this.f56610a) {
        }
        return AbstractC9028Gz0.m2860R(this, c12369oA0);
    }

    @Override // p000.InterfaceC6726hw
    /* renamed from: b */
    public final boolean mo3887b(C12369oA0 c12369oA0) {
        KU1 m31655P;
        switch (this.f56610a) {
            case 0:
                Ml2 ml2 = (Ml2) c12369oA0.mo1413z().get(1);
                C13916xh1 c13916xh1 = QF1.f12355d;
                AbstractC10379bz0.m10862n(ml2);
                InterfaceC12998s11 m3549j = AbstractC0557IR.m3549j(ml2);
                c13916xh1.getClass();
                InterfaceC6464dx m33614H = AbstractC12776qh2.m33614H(m3549j, FZ1.f4330R);
                if (m33614H == null) {
                    m31655P = null;
                } else {
                    C10651dg2.f43522b.getClass();
                    C10651dg2 c10651dg2 = C10651dg2.f43523c;
                    List parameters = m33614H.mo2811o().getParameters();
                    AbstractC10379bz0.m10864p(parameters, "getParameters(...)");
                    Object m34814j1 = AbstractC8207tz.m34814j1(parameters);
                    AbstractC10379bz0.m10864p(m34814j1, "single(...)");
                    m31655P = AbstractC11621je0.m31655P(c10651dg2, m33614H, Uv2.m7483R(new IZ1((Eg2) m34814j1)));
                }
                if (m31655P == null) {
                    return false;
                }
                AbstractC13206tI0 type = ml2.getType();
                AbstractC10379bz0.m10864p(type, "getType(...)");
                return InterfaceC13532vI0.f58956a.m4284b(m31655P, Ug2.m7394g(type, false));
            default:
                List mo1413z = c12369oA0.mo1413z();
                AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
                List<Ml2> list = mo1413z;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (Ml2 ml22 : list) {
                        AbstractC10379bz0.m10862n(ml22);
                        if (AbstractC0557IR.m3540a(ml22) || ml22.f9619k != null) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // p000.InterfaceC6726hw
    public final String getDescription() {
        switch (this.f56610a) {
            case 0:
                return "second parameter must be of type KProperty<*> or its supertype";
            default:
                return "should not have varargs or parameters with default values";
        }
    }
}
