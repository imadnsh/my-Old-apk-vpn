package p000;

import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class UG0 {

    /* renamed from: a */
    public static final C9568Qz0 f15306a = C9568Qz0.m6130w("k");

    /* renamed from: a */
    public static ArrayList m7295a(AbstractC12704qC0 abstractC12704qC0, C13393uU0 c13393uU0, float f, Nl2 nl2, boolean z) {
        AbstractC12704qC0 abstractC12704qC02;
        C13393uU0 c13393uU02;
        float f2;
        Nl2 nl22;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (abstractC12704qC0.mo2240g() == 6) {
            c13393uU0.m34907a("Lottie doesn't support expressions.");
            return arrayList;
        }
        abstractC12704qC0.beginObject();
        while (abstractC12704qC0.hasNext()) {
            if (abstractC12704qC0.mo2243i(f15306a) != 0) {
                abstractC12704qC0.skipValue();
            } else if (abstractC12704qC0.mo2240g() == 1) {
                abstractC12704qC0.beginArray();
                if (abstractC12704qC0.mo2240g() == 7) {
                    AbstractC12704qC0 abstractC12704qC03 = abstractC12704qC0;
                    C13393uU0 c13393uU03 = c13393uU0;
                    float f3 = f;
                    Nl2 nl23 = nl2;
                    boolean z3 = z;
                    RG0 m6987b = TG0.m6987b(abstractC12704qC03, c13393uU03, f3, nl23, false, z3);
                    abstractC12704qC02 = abstractC12704qC03;
                    c13393uU02 = c13393uU03;
                    f2 = f3;
                    nl22 = nl23;
                    z2 = z3;
                    arrayList.add(m6987b);
                } else {
                    abstractC12704qC02 = abstractC12704qC0;
                    c13393uU02 = c13393uU0;
                    f2 = f;
                    nl22 = nl2;
                    z2 = z;
                    while (abstractC12704qC02.hasNext()) {
                        arrayList.add(TG0.m6987b(abstractC12704qC02, c13393uU02, f2, nl22, true, z2));
                    }
                }
                abstractC12704qC02.endArray();
                abstractC12704qC0 = abstractC12704qC02;
                c13393uU0 = c13393uU02;
                f = f2;
                nl2 = nl22;
                z = z2;
            } else {
                AbstractC12704qC0 abstractC12704qC04 = abstractC12704qC0;
                arrayList.add(TG0.m6987b(abstractC12704qC04, c13393uU0, f, nl2, false, z));
                abstractC12704qC0 = abstractC12704qC04;
            }
        }
        abstractC12704qC0.endObject();
        m7296b(arrayList);
        return arrayList;
    }

    /* renamed from: b */
    public static void m7296b(ArrayList arrayList) {
        int i;
        Object obj;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            RG0 rg0 = (RG0) arrayList.get(i2);
            i2++;
            RG0 rg02 = (RG0) arrayList.get(i2);
            rg0.f12996h = Float.valueOf(rg02.f12995g);
            if (rg0.f12991c == null && (obj = rg02.f12990b) != null) {
                rg0.f12991c = obj;
                if (rg0 instanceof C12627pm1) {
                    ((C12627pm1) rg0).m33411d();
                }
            }
        }
        RG0 rg03 = (RG0) arrayList.get(i);
        if ((rg03.f12990b == null || rg03.f12991c == null) && arrayList.size() > 1) {
            arrayList.remove(rg03);
        }
    }
}
