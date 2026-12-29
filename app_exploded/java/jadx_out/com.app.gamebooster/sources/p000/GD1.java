package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class GD1 implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f4853a;

    /* renamed from: b */
    public final /* synthetic */ float f4854b;

    /* renamed from: c */
    public final /* synthetic */ String f4855c;

    public /* synthetic */ GD1(float f, String str, int i) {
        this.f4853a = 2;
        this.f4854b = f;
        this.f4855c = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        Integer num = (Integer) obj2;
        switch (this.f4853a) {
            case 0:
                int intValue = num.intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    LD1.m4314a(this.f4854b, this.f4855c, c6548fC, 0);
                } else {
                    c6548fC.m29330R();
                }
                break;
            case 1:
                int intValue2 = num.intValue();
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
                if (c6548fC2.m29327O(intValue2 & 1, (intValue2 & 3) != 2)) {
                    LD1.m4314a(this.f4854b, this.f4855c, c6548fC2, 0);
                } else {
                    c6548fC2.m29330R();
                }
                break;
            default:
                num.getClass();
                LD1.m4314a(this.f4854b, this.f4855c, interfaceC1537XB, Cg2.m1345r0(1));
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ GD1(float f, String str, int i, byte b) {
        this.f4853a = i;
        this.f4854b = f;
        this.f4855c = str;
    }
}
