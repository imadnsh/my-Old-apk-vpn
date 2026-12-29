package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: ua0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C13405ua0 implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f58533a = 0;

    /* renamed from: b */
    public final /* synthetic */ C8352wB f58534b;

    public /* synthetic */ C13405ua0(C8352wB c8352wB) {
        this.f58534b = c8352wB;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        Integer num = (Integer) obj2;
        switch (this.f58533a) {
            case 0:
                int intValue = num.intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    this.f58534b.invoke(C8706Ba0.f1149a, c6548fC, 6);
                } else {
                    c6548fC.m29330R();
                }
                break;
            default:
                num.getClass();
                AbstractC13032sC2.m34177c(this.f58534b, interfaceC1537XB, Cg2.m1345r0(7));
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ C13405ua0(C8352wB c8352wB, int i) {
        this.f58534b = c8352wB;
    }
}
