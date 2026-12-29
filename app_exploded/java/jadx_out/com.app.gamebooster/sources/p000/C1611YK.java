package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: YK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1611YK extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ AS1 f18478i;

    /* renamed from: j */
    public final /* synthetic */ C1285TK f18479j;

    /* renamed from: k */
    public final /* synthetic */ float f18480k;

    /* renamed from: l */
    public final /* synthetic */ C8352wB f18481l;

    /* renamed from: m */
    public final /* synthetic */ Function2 f18482m;

    /* renamed from: n */
    public final /* synthetic */ C8352wB f18483n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1611YK(AS1 as1, C1285TK c1285tk, float f, C8352wB c8352wB, Function2 function2, C8352wB c8352wB2) {
        super(2);
        this.f18478i = as1;
        this.f18479j = c1285tk;
        this.f18480k = f;
        this.f18481l = c8352wB;
        this.f18482m = function2;
        this.f18483n = c8352wB2;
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
        G32.m2477a(AbstractC1783b.m9428g(AbstractC1783b.m9432k(AbstractC0957OL.f10826b), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, AbstractC0957OL.f10825a, 1), this.f18478i, this.f18479j.f14628a, this.f18480k, FB1.m2174x0(-1706202235, new C6406d3(this.f18481l, this.f18482m, this.f18483n, 3), interfaceC1537XB), interfaceC1537XB, 12582918);
        return Ti2.f14964a;
    }
}
