package p000;

import android.app.RemoteAction;
import android.graphics.drawable.Drawable;

/* renamed from: VP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1417VP implements InterfaceC9040He0 {

    /* renamed from: a */
    public final /* synthetic */ int f16234a;

    /* renamed from: b */
    public final /* synthetic */ Object f16235b;

    public /* synthetic */ C1417VP(Object obj, int i) {
        this.f16234a = i;
        this.f16235b = obj;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f16234a) {
            case 0:
                long j = ((C8604zz) obj).f62156a;
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= ((C6548fC) interfaceC1537XB).m29347e(j) ? 4 : 2;
                }
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 19) != 18)) {
                    AbstractC1486WP.m7935b(((C11873l72) ((AbstractC10079a72) this.f16235b)).f51372c, j, c6548fC, (intValue << 3) & 112);
                } else {
                    c6548fC.m29330R();
                }
                break;
            case 1:
                long j2 = ((C8604zz) obj).f62156a;
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                if (c6548fC2.m29327O(intValue2 & 1, (intValue2 & 17) != 16)) {
                    Y81.f18285j.m8449c((Drawable) this.f16235b, c6548fC2, 48);
                } else {
                    c6548fC2.m29330R();
                }
                break;
            default:
                long j3 = ((C8604zz) obj).f62156a;
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj2;
                int intValue3 = ((Number) obj3).intValue();
                C6548fC c6548fC3 = (C6548fC) interfaceC1537XB3;
                if (c6548fC3.m29327O(intValue3 & 1, (intValue3 & 17) != 16)) {
                    Y81.f18285j.m8450e(((RemoteAction) this.f16235b).getIcon(), c6548fC3, 48);
                } else {
                    c6548fC3.m29330R();
                }
                break;
        }
        return Ti2.f14964a;
    }
}
