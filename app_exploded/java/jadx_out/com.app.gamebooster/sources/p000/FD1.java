package p000;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class FD1 implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f4108a;

    /* renamed from: b */
    public final /* synthetic */ Ns2 f4109b;

    /* renamed from: c */
    public final /* synthetic */ float f4110c;

    /* renamed from: d */
    public final /* synthetic */ Object f4111d;

    /* renamed from: e */
    public final /* synthetic */ String f4112e;

    public /* synthetic */ FD1(Ns2 ns2, float f, Bitmap bitmap, String str, int i) {
        this.f4108a = 2;
        this.f4109b = ns2;
        this.f4110c = f;
        this.f4111d = bitmap;
        this.f4112e = str;
    }

    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object, java.util.Map] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4108a) {
            case 0:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Integer) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    Ns2 ns2 = this.f4109b;
                    LD1.m4315b(ns2, this.f4110c, (Bitmap) this.f4111d.get(ns2.f10501a), this.f4112e, c6548fC, 0);
                } else {
                    c6548fC.m29330R();
                }
                break;
            case 1:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                if (c6548fC2.m29327O(intValue2 & 1, (intValue2 & 3) != 2)) {
                    Ns2 ns22 = this.f4109b;
                    LD1.m4315b(ns22, this.f4110c, (Bitmap) this.f4111d.get(ns22.f10501a), this.f4112e, c6548fC2, 0);
                } else {
                    c6548fC2.m29330R();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                LD1.m4315b(this.f4109b, this.f4110c, (Bitmap) this.f4111d, this.f4112e, (InterfaceC1537XB) obj, Cg2.m1345r0(1));
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ FD1(Ns2 ns2, float f, Map map, String str, int i) {
        this.f4108a = i;
        this.f4109b = ns2;
        this.f4110c = f;
        this.f4111d = map;
        this.f4112e = str;
    }
}
