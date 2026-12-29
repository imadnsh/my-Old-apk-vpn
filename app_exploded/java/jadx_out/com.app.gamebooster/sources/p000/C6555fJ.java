package p000;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function2;

/* renamed from: fJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C6555fJ implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f44881a;

    /* renamed from: b */
    public final /* synthetic */ Js2 f44882b;

    /* renamed from: c */
    public final /* synthetic */ Bitmap f44883c;

    public /* synthetic */ C6555fJ(Js2 js2, Bitmap bitmap, int i) {
        this.f44881a = i;
        this.f44882b = js2;
        this.f44883c = bitmap;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f44881a;
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    LV1.m4378e(null, FB1.m2174x0(884315232, new C6555fJ(this.f44882b, this.f44883c, 1), c6548fC), c6548fC, 48);
                } else {
                    c6548fC.m29330R();
                }
                break;
            case 1:
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
                if (c6548fC2.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    Js2 js2 = this.f44882b;
                    AbstractC0492HP.m3119a(AbstractC8016rJ.m33798i(Ls2.m4564b(Ls2.m4565c("app://route/DailyGG", "daily_gg_medium", AbstractC8016rJ.m33797h(js2)))), null, FB1.m2174x0(643197762, new C6555fJ(js2, this.f44883c, 2), c6548fC2), c6548fC2, 384, 2);
                } else {
                    c6548fC2.m29330R();
                }
                break;
            case 2:
                C6548fC c6548fC3 = (C6548fC) interfaceC1537XB;
                if (c6548fC3.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    AbstractC8016rJ.m33790a(this.f44882b, true, this.f44883c, c6548fC3, 48);
                } else {
                    c6548fC3.m29330R();
                }
                break;
            case 3:
                C6548fC c6548fC4 = (C6548fC) interfaceC1537XB;
                if (c6548fC4.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    LV1.m4378e(null, FB1.m2174x0(162190732, new C6555fJ(this.f44882b, this.f44883c, 4), c6548fC4), c6548fC4, 48);
                } else {
                    c6548fC4.m29330R();
                }
                break;
            case 4:
                C6548fC c6548fC5 = (C6548fC) interfaceC1537XB;
                if (c6548fC5.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    Js2 js22 = this.f44882b;
                    AbstractC0492HP.m3119a(AbstractC8016rJ.m33798i(Ls2.m4564b(Ls2.m4565c("app://route/DailyGG", "daily_gg_small", AbstractC8016rJ.m33797h(js22)))), null, FB1.m2174x0(1124244074, new C6555fJ(js22, this.f44883c, 5), c6548fC5), c6548fC5, 384, 2);
                } else {
                    c6548fC5.m29330R();
                }
                break;
            default:
                C6548fC c6548fC6 = (C6548fC) interfaceC1537XB;
                if (c6548fC6.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    AbstractC8016rJ.m33790a(this.f44882b, false, this.f44883c, c6548fC6, 48);
                } else {
                    c6548fC6.m29330R();
                }
                break;
        }
        return Ti2.f14964a;
    }
}
