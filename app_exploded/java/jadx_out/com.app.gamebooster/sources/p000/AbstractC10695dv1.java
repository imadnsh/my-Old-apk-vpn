package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: dv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC10695dv1 {

    /* renamed from: a */
    public final PM0 f43714a;

    public AbstractC10695dv1(InterfaceC13254te0 interfaceC13254te0) {
        this.f43714a = new PM0(interfaceC13254te0);
    }

    /* renamed from: a */
    public abstract C11021fv1 mo1432a(Object obj);

    /* renamed from: b */
    public El2 mo8473b() {
        return this.f43714a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final El2 m28942c(C11021fv1 c11021fv1, El2 el2) {
        C0628JY c0628jy = null;
        if (el2 instanceof C0628JY) {
            if (c11021fv1.f45305d) {
                c0628jy = (C0628JY) el2;
                c0628jy.f7213a.setValue(c11021fv1.m29655a());
            }
        } else if (el2 instanceof G02) {
            if ((c11021fv1.f45303b || c11021fv1.f45306e != null) && !c11021fv1.f45305d) {
                G02 g02 = (G02) el2;
                if (AbstractC10379bz0.m10859k(c11021fv1.m29655a(), g02.f4727a)) {
                    c0628jy = g02;
                }
            }
        } else if (el2 instanceof C1670ZC) {
            c11021fv1.getClass();
            Function1 function1 = ((C1670ZC) el2).f19077a;
        }
        if (c0628jy != null) {
            return c0628jy;
        }
        if (!c11021fv1.f45305d) {
            return new G02(c11021fv1.m29655a());
        }
        Object obj = c11021fv1.f45306e;
        InterfaceC10299bX1 interfaceC10299bX1 = c11021fv1.f45304c;
        if (interfaceC10299bX1 == null) {
            interfaceC10299bX1 = U81.f15242l;
        }
        return new C0628JY(new C9433Ol1(obj, interfaceC10299bX1));
    }
}
