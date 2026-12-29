package p000;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function2;

/* renamed from: mJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7667mJ implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f52325a;

    /* renamed from: b */
    public final /* synthetic */ int f52326b;

    /* renamed from: c */
    public final /* synthetic */ Object f52327c;

    public /* synthetic */ C7667mJ(int i, Bitmap bitmap) {
        this.f52325a = 0;
        this.f52326b = i;
        this.f52327c = bitmap;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f52325a) {
            case 0:
                Bitmap bitmap = (Bitmap) this.f52327c;
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Integer) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    AbstractC0492HP.m3122d(new C0171Ca(this.f52326b), AbstractC13032sC2.m34167U(80), 0, null, c6548fC, 48, 24);
                    AbstractC8016rJ.m33795f(bitmap, c6548fC, 0);
                } else {
                    c6548fC.m29330R();
                }
                break;
            case 1:
                C12558pK0 c12558pK0 = (C12558pK0) this.f52327c;
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                if (c6548fC2.m29327O(intValue2 & 1, (intValue2 & 3) != 2)) {
                    C0473H9 c0473h9 = c12558pK0.f54727b.f53918g;
                    int i = this.f52326b;
                    C9512Py0 m2990h = c0473h9.m2990h(i);
                    ((C12229nK0) m2990h.f12071c).f53118c.invoke(C12884rK0.f56067a, Integer.valueOf(i - m2990h.f12069a), c6548fC2, 6);
                } else {
                    c6548fC2.m29330R();
                }
                break;
            case 2:
                C11744kM0 c11744kM0 = (C11744kM0) this.f52327c;
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj;
                int intValue3 = ((Integer) obj2).intValue();
                C6548fC c6548fC3 = (C6548fC) interfaceC1537XB3;
                if (c6548fC3.m29327O(intValue3 & 1, (intValue3 & 3) != 2)) {
                    C0473H9 c0473h92 = c11744kM0.f50786b.f49961f;
                    int i2 = this.f52326b;
                    C9512Py0 m2990h2 = c0473h92.m2990h(i2);
                    ((C11418iM0) m2990h2.f12071c).f47082a.invoke(c11744kM0.f50787c, Integer.valueOf(i2 - m2990h2.f12069a), c6548fC3, 0);
                } else {
                    c6548fC3.m29330R();
                }
                break;
            default:
                C9107Ik1 c9107Ik1 = (C9107Ik1) this.f52327c;
                InterfaceC1537XB interfaceC1537XB4 = (InterfaceC1537XB) obj;
                int intValue4 = ((Integer) obj2).intValue();
                C6548fC c6548fC4 = (C6548fC) interfaceC1537XB4;
                if (c6548fC4.m29327O(intValue4 & 1, (intValue4 & 3) != 2)) {
                    C0473H9 mo2191g0 = c9107Ik1.f6568b.mo2191g0();
                    int i3 = this.f52326b;
                    C9512Py0 m2990h3 = mo2191g0.m2990h(i3);
                    ((C8729Bk1) m2990h3.f12071c).f1267b.invoke(C9323Mk1.f9606a, Integer.valueOf(i3 - m2990h3.f12069a), c6548fC4, 0);
                } else {
                    c6548fC4.m29330R();
                }
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ C7667mJ(EL0 el0, int i, int i2) {
        this.f52325a = i2;
        this.f52327c = el0;
        this.f52326b = i;
    }
}
