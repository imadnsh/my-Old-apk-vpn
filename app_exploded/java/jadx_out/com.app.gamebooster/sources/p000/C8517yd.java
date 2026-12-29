package p000;

import android.graphics.Bitmap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: yd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8517yd implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f61300a;

    /* renamed from: b */
    public final /* synthetic */ int f61301b;

    /* renamed from: c */
    public final /* synthetic */ Object f61302c;

    /* renamed from: d */
    public final /* synthetic */ Object f61303d;

    public /* synthetic */ C8517yd(EL0 el0, int i, Object obj, int i2, int i3) {
        this.f61300a = i3;
        this.f61302c = el0;
        this.f61301b = i;
        this.f61303d = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f61300a) {
            case 0:
                ((Integer) obj2).intValue();
                AbstractC0041Ad.m235a((C8380wd) this.f61302c, (List) this.f61303d, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f61301b | 1));
                break;
            case 1:
                InterfaceC11202h11 interfaceC11202h11 = (InterfaceC11202h11) this.f61302c;
                ((Integer) obj2).intValue();
                AbstractC1609YI.m8518a((Function1) this.f61303d, interfaceC11202h11, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f61301b | 1));
                break;
            case 2:
                ((Integer) obj2).intValue();
                ((C8352wB) this.f61302c).m35333b(this.f61303d, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f61301b) | 1);
                break;
            case 3:
                ((Integer) obj2).intValue();
                AbstractC9028Gz0.m2871b((C11021fv1) this.f61302c, (Function2) this.f61303d, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f61301b | 1));
                break;
            case 4:
                ((Integer) obj2).intValue();
                AbstractC9028Gz0.m2873c((C11021fv1[]) this.f61302c, (Function2) this.f61303d, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f61301b | 1));
                break;
            case 5:
                C8668Ah0 c8668Ah0 = (C8668Ah0) this.f61302c;
                Bitmap bitmap = (Bitmap) this.f61303d;
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Integer) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    C10652dh0 c10652dh0 = C10652dh0.f43526a;
                    float f = 16;
                    LV1.m4375c(AbstractC12776qh2.m33638g0(AbstractC13032sC2.m34197u(c10652dh0), f), 1, 1, FB1.m2174x0(1325466894, new C7599lJ(c8668Ah0, this.f61301b, bitmap), c6548fC), c6548fC, 3072, 0);
                    AbstractC0492HP.m3119a(AbstractC12776qh2.m33638g0(AbstractC13032sC2.m34197u(c10652dh0), f), C7785o7.f53754d, AbstractC8978Ga2.f5094a, c6548fC, 384, 0);
                } else {
                    c6548fC.m29330R();
                }
                return Ti2.f14964a;
            case 6:
                ((Integer) obj2).getClass();
                ((C12558pK0) this.f61302c).mo1853b(this.f61301b, this.f61303d, (InterfaceC1537XB) obj, Cg2.m1345r0(1));
                break;
            case 7:
                EL0 el0 = (EL0) this.f61302c;
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                if (c6548fC2.m29327O(intValue2 & 1, (intValue2 & 3) != 2)) {
                    el0.mo1853b(this.f61301b, this.f61303d, c6548fC2, 0);
                } else {
                    c6548fC2.m29330R();
                }
                return Ti2.f14964a;
            case 8:
                ((Integer) obj2).getClass();
                ((C11744kM0) this.f61302c).mo1853b(this.f61301b, this.f61303d, (InterfaceC1537XB) obj, Cg2.m1345r0(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                ((C9107Ik1) this.f61302c).mo1853b(this.f61301b, this.f61303d, (InterfaceC1537XB) obj, Cg2.m1345r0(1));
                break;
            default:
                ((Integer) obj2).intValue();
                ((C10645de2) this.f61302c).m28845a(this.f61303d, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f61301b | 1));
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ C8517yd(Object obj, int i, Object obj2, int i2) {
        this.f61300a = i2;
        this.f61302c = obj;
        this.f61301b = i;
        this.f61303d = obj2;
    }

    public /* synthetic */ C8517yd(Object obj, Object obj2, int i, int i2) {
        this.f61300a = i2;
        this.f61302c = obj;
        this.f61303d = obj2;
        this.f61301b = i;
    }
}
