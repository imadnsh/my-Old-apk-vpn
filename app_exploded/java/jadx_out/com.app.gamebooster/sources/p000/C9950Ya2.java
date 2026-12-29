package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: Ya2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9950Ya2 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ AbstractC10837eo1 f18686i;

    /* renamed from: j */
    public final /* synthetic */ ArrayList f18687j;

    /* renamed from: k */
    public final /* synthetic */ AbstractC10837eo1 f18688k;

    /* renamed from: l */
    public final /* synthetic */ long f18689l;

    /* renamed from: m */
    public final /* synthetic */ float f18690m;

    /* renamed from: n */
    public final /* synthetic */ float f18691n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9950Ya2(AbstractC10837eo1 abstractC10837eo1, ArrayList arrayList, AbstractC10837eo1 abstractC10837eo12, long j, float f, float f2) {
        super(1);
        this.f18686i = abstractC10837eo1;
        this.f18687j = arrayList;
        this.f18688k = abstractC10837eo12;
        this.f18689l = j;
        this.f18690m = f;
        this.f18691n = f2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
        int i = 0;
        AbstractC10837eo1 abstractC10837eo1 = this.f18686i;
        if (abstractC10837eo1 != null) {
            abstractC10674do1.m28918k(abstractC10837eo1, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        ArrayList arrayList = this.f18687j;
        int size = arrayList.size();
        while (true) {
            j = this.f18689l;
            if (i >= size) {
                break;
            }
            AbstractC10837eo1 abstractC10837eo12 = (AbstractC10837eo1) arrayList.get(i);
            int m33513h = (C7945qE.m33513h(j) / 2) - (abstractC10837eo12.f44409a / 2);
            int m33512g = (C7945qE.m33512g(j) / 2) - (abstractC10837eo12.f44410b / 2);
            double d = this.f18690m;
            double d2 = (this.f18691n * i) - 1.5707963267948966d;
            abstractC10674do1.m28918k(abstractC10837eo12, C10987fk0.m29574k0((Math.cos(d2) * d) + m33513h), C10987fk0.m29574k0((Math.sin(d2) * d) + m33512g), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            i++;
            arrayList = arrayList;
        }
        AbstractC10837eo1 abstractC10837eo13 = this.f18688k;
        if (abstractC10837eo13 != null) {
            abstractC10674do1.m28918k(abstractC10837eo13, (C7945qE.m33515j(j) - abstractC10837eo13.f44409a) / 2, (C7945qE.m33514i(j) - abstractC10837eo13.f44410b) / 2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        return Ti2.f14964a;
    }
}
