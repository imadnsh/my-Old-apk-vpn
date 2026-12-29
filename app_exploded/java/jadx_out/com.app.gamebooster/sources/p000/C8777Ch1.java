package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: Ch1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8777Ch1 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ boolean f2150i;

    /* renamed from: j */
    public final /* synthetic */ boolean f2151j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC13004s31 f2152k;

    /* renamed from: l */
    public final /* synthetic */ F72 f2153l;

    /* renamed from: m */
    public final /* synthetic */ AS1 f2154m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8777Ch1(boolean z, boolean z2, InterfaceC13004s31 interfaceC13004s31, F72 f72, AS1 as1) {
        super(2);
        this.f2150i = z;
        this.f2151j = z2;
        this.f2152k = interfaceC13004s31;
        this.f2153l = f72;
        this.f2154m = as1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return Ti2.f14964a;
            }
        }
        C8723Bh1.f1211a.m715a(this.f2150i, this.f2151j, this.f2152k, null, this.f2153l, this.f2154m, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, interfaceC1537XB, 100663296, 200);
        return Ti2.f14964a;
    }
}
