package p000;

import android.graphics.Bitmap;
import java.util.Locale;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class ED1 implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f3247a = 1;

    /* renamed from: b */
    public final /* synthetic */ float f3248b;

    /* renamed from: c */
    public final /* synthetic */ Bitmap f3249c;

    /* renamed from: d */
    public final /* synthetic */ Ns2 f3250d;

    public /* synthetic */ ED1(float f, Bitmap bitmap, Ns2 ns2) {
        this.f3248b = f;
        this.f3249c = bitmap;
        this.f3250d = ns2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3247a) {
            case 0:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Integer) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    Bitmap bitmap = this.f3249c;
                    float f = this.f3248b;
                    if (bitmap != null) {
                        c6548fC.m29337Y(-936287707);
                        AbstractC0492HP.m3122d(new C0118Bo(bitmap), AbstractC10369bv2.m10794p(AbstractC13032sC2.m34167U(f), f / 2), 0, null, c6548fC, 48, 16);
                        c6548fC.m29367p(false);
                    } else {
                        c6548fC.m29337Y(-935962703);
                        String upperCase = AbstractC13814x12.m35625k1(2, this.f3250d.f10502b).toUpperCase(Locale.ROOT);
                        AbstractC10379bz0.m10864p(upperCase, "toUpperCase(...)");
                        AbstractC8978Ga2.m2692e(upperCase, null, new E92(LD1.f8524a, new M92(AbstractC14007yB2.m36013Q(f * 0.34f, 4294967296L)), new C12267nc0(700), null, 120), 0, c6548fC, 0, 10);
                        c6548fC.m29367p(false);
                    }
                } else {
                    c6548fC.m29330R();
                }
                break;
            default:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                if (c6548fC2.m29327O(intValue2 & 1, (intValue2 & 3) != 2)) {
                    float f2 = this.f3248b;
                    AbstractC0492HP.m3119a(H02.m2936h(AbstractC13032sC2.m34167U(f2), new C0171Ca(2131231383)), C7785o7.f53756f, FB1.m2174x0(47256317, new ED1(this.f3249c, f2, this.f3250d), c6548fC2), c6548fC2, 384, 0);
                } else {
                    c6548fC2.m29330R();
                }
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ ED1(Bitmap bitmap, float f, Ns2 ns2) {
        this.f3249c = bitmap;
        this.f3248b = f;
        this.f3250d = ns2;
    }
}
