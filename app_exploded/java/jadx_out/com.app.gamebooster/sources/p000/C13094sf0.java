package p000;

import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: sf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C13094sf0 implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f57129a;

    /* renamed from: b */
    public final /* synthetic */ Js2 f57130b;

    /* renamed from: c */
    public final /* synthetic */ Object f57131c;

    public /* synthetic */ C13094sf0(Js2 js2, Map map, int i) {
        this.f57129a = i;
        this.f57130b = js2;
        this.f57131c = map;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.Map] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f57129a;
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    LV1.m4378e(null, FB1.m2174x0(-1260894206, new C13094sf0(this.f57130b, this.f57131c, 1), c6548fC), c6548fC, 48);
                } else {
                    c6548fC.m29330R();
                }
                break;
            case 1:
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
                if (c6548fC2.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    InterfaceC10978fh0 m4322i = LD1.m4322i();
                    Js2 js2 = this.f57130b;
                    AbstractC0492HP.m3119a(LV1.m4393m(m4322i, Ls2.m4564b(Ls2.m4565c("app://route/Games?filter=A_Z", "optimization_medium", (js2 == null || js2.f7481a) ? (js2 == null || !js2.f7482b || js2.f7483c.isEmpty()) ? "empty" : null : "error"))), null, FB1.m2174x0(531438820, new C13094sf0(js2, this.f57131c, 2), c6548fC2), c6548fC2, 384, 2);
                } else {
                    c6548fC2.m29330R();
                }
                break;
            case 2:
                C6548fC c6548fC3 = (C6548fC) interfaceC1537XB;
                if (c6548fC3.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    LD1.m4317d(this.f57130b, this.f57131c, true, "optimization_medium", c6548fC3, 3456);
                } else {
                    c6548fC3.m29330R();
                }
                break;
            case 3:
                C6548fC c6548fC4 = (C6548fC) interfaceC1537XB;
                if (c6548fC4.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    LV1.m4378e(null, FB1.m2174x0(-466489314, new C13094sf0(this.f57130b, this.f57131c, 4), c6548fC4), c6548fC4, 48);
                } else {
                    c6548fC4.m29330R();
                }
                break;
            case 4:
                C6548fC c6548fC5 = (C6548fC) interfaceC1537XB;
                if (c6548fC5.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    InterfaceC10978fh0 m4322i2 = LD1.m4322i();
                    Js2 js22 = this.f57130b;
                    AbstractC0492HP.m3119a(LV1.m4393m(m4322i2, Ls2.m4564b(Ls2.m4565c("app://route/Games?filter=A_Z", "optimization_small", (js22 == null || js22.f7481a) ? (js22 == null || !js22.f7482b || js22.f7483c.isEmpty()) ? "empty" : null : "error"))), null, FB1.m2174x0(-824314116, new C13094sf0(js22, this.f57131c, 5), c6548fC5), c6548fC5, 384, 2);
                } else {
                    c6548fC5.m29330R();
                }
                break;
            default:
                C6548fC c6548fC6 = (C6548fC) interfaceC1537XB;
                if (c6548fC6.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    LD1.m4317d(this.f57130b, this.f57131c, false, "optimization_small", c6548fC6, 3456);
                } else {
                    c6548fC6.m29330R();
                }
                break;
        }
        return Ti2.f14964a;
    }
}
