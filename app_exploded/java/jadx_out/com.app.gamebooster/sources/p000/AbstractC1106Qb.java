package p000;

import java.util.ArrayList;

/* renamed from: Qb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1106Qb {

    /* renamed from: a */
    public static final C9568Qz0 f12544a = C9568Qz0.m6130w("k", "x", "y");

    /* renamed from: a */
    public static C1040Pb m6065a(FC0 fc0, C13393uU0 c13393uU0) {
        ArrayList arrayList = new ArrayList();
        if (fc0.mo2240g() == 1) {
            fc0.beginArray();
            while (fc0.hasNext()) {
                FC0 fc02 = fc0;
                C13393uU0 c13393uU02 = c13393uU0;
                arrayList.add(new C12627pm1(c13393uU02, TG0.m6987b(fc02, c13393uU02, AbstractC11644jl2.m31761c(), V81.f16069j, fc0.mo2240g() == 3, false)));
                fc0 = fc02;
                c13393uU0 = c13393uU02;
            }
            fc0.endArray();
            UG0.m7296b(arrayList);
        } else {
            arrayList.add(new RG0(GC0.m2509b(fc0, AbstractC11644jl2.m31761c())));
        }
        return new C1040Pb(arrayList);
    }

    /* renamed from: b */
    public static InterfaceC1429Vb m6066b(FC0 fc0, C13393uU0 c13393uU0) {
        fc0.beginObject();
        C1040Pb c1040Pb = null;
        C0974Ob c0974Ob = null;
        boolean z = false;
        C0974Ob c0974Ob2 = null;
        while (fc0.mo2240g() != 4) {
            int mo2243i = fc0.mo2243i(f12544a);
            if (mo2243i == 0) {
                c1040Pb = m6065a(fc0, c13393uU0);
            } else if (mo2243i != 1) {
                if (mo2243i != 2) {
                    fc0.mo2244p();
                    fc0.skipValue();
                } else if (fc0.mo2240g() == 6) {
                    fc0.skipValue();
                    z = true;
                } else {
                    c0974Ob = AbstractC14007yB2.m36015S(fc0, c13393uU0, true);
                }
            } else if (fc0.mo2240g() == 6) {
                fc0.skipValue();
                z = true;
            } else {
                c0974Ob2 = AbstractC14007yB2.m36015S(fc0, c13393uU0, true);
            }
        }
        fc0.endObject();
        if (z) {
            c13393uU0.m34907a("Lottie doesn't support expressions.");
        }
        return c1040Pb != null ? c1040Pb : new C1174Rb(c0974Ob2, c0974Ob);
    }
}
