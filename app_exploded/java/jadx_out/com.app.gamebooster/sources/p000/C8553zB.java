package p000;

import androidx.media3.common.C1848C;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: zB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8553zB implements InterfaceC9310Me0 {
    @Override // p000.InterfaceC9310Me0
    /* renamed from: k */
    public final Object mo4761k(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, C6548fC c6548fC, Integer num) {
        int i;
        String str = (String) obj;
        boolean booleanValue = bool.booleanValue();
        C7726nF c7726nF = (C7726nF) obj2;
        InterfaceC9040He0 interfaceC9040He0 = (InterfaceC9040He0) obj3;
        InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) obj4;
        int intValue = num.intValue();
        int i2 = intValue & 6;
        C10713e11 c10713e11 = C10713e11.f43760a;
        if (i2 == 0) {
            i = (c6548fC.m29349f(c10713e11) ? 4 : 2) | intValue;
        } else {
            i = intValue;
        }
        if ((intValue & 48) == 0) {
            i |= c6548fC.m29349f(str) ? 32 : 16;
        }
        if ((intValue & 384) == 0) {
            i |= c6548fC.m29351g(booleanValue) ? 256 : 128;
        }
        if ((intValue & 3072) == 0) {
            i |= c6548fC.m29349f(c7726nF) ? 2048 : 1024;
        }
        if ((intValue & 24576) == 0) {
            i |= c6548fC.m29353h(interfaceC9040He0) ? 16384 : 8192;
        }
        if ((intValue & 196608) == 0) {
            i |= c6548fC.m29353h(interfaceC13254te0) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if (c6548fC.m29327O(i & 1, (599187 & i) != 599186)) {
            AbstractC8159tF.m34625c(str, booleanValue, c7726nF, c10713e11, interfaceC9040He0, interfaceC13254te0, c6548fC, ((i >> 3) & IronSourceError.ERROR_RV_SHOW_CALLED_DURING_SHOW) | ((i << 9) & 7168) | (57344 & i) | (i & 458752));
        } else {
            c6548fC.m29330R();
        }
        return Ti2.f14964a;
    }
}
