package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: qJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7950qJ implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f55429a;

    /* renamed from: b */
    public final /* synthetic */ C8668Ah0 f55430b;

    public /* synthetic */ C7950qJ(C8668Ah0 c8668Ah0) {
        this.f55429a = 0;
        this.f55430b = c8668Ah0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        Integer num = (Integer) obj2;
        switch (this.f55429a) {
            case 0:
                int intValue = num.intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    C10652dh0 c10652dh0 = C10652dh0.f43526a;
                    float f = 16;
                    LV1.m4375c(AbstractC12776qh2.m33638g0(AbstractC13032sC2.m34197u(c10652dh0), f), 1, 1, FB1.m2174x0(-1501260486, new C7526kJ(this.f55430b, 0), c6548fC), c6548fC, 3072, 0);
                    float f2 = 0;
                    AbstractC0492HP.m3119a(AbstractC13032sC2.m34197u(c10652dh0).mo28858b(new C12621pk1(AbstractC12776qh2.m33658r0(f2), AbstractC12776qh2.m33658r0(f), AbstractC12776qh2.m33658r0(f), AbstractC12776qh2.m33658r0(f2))), C7785o7.f53755e, AbstractC8978Ga2.f5096c, c6548fC, 384, 0);
                } else {
                    c6548fC.m29330R();
                }
                return Ti2.f14964a;
            case 1:
                num.getClass();
                AbstractC8016rJ.m33793d(this.f55430b, interfaceC1537XB, Cg2.m1345r0(1));
                break;
            case 2:
                num.getClass();
                LD1.m4318e(this.f55430b, interfaceC1537XB, Cg2.m1345r0(1));
                break;
            default:
                num.getClass();
                Hs2.m3328a(this.f55430b, interfaceC1537XB, Cg2.m1345r0(1));
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ C7950qJ(C8668Ah0 c8668Ah0, int i, int i2) {
        this.f55429a = i2;
        this.f55430b = c8668Ah0;
    }
}
