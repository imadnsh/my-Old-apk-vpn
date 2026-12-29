package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: nb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12266nb2 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f53338i;

    /* renamed from: j */
    public final /* synthetic */ ArrayList f53339j;

    /* renamed from: k */
    public final /* synthetic */ AbstractC10837eo1 f53340k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12266nb2(ArrayList arrayList, AbstractC10837eo1 abstractC10837eo1, int i) {
        super(1);
        this.f53338i = i;
        this.f53339j = arrayList;
        this.f53340k = abstractC10837eo1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f53338i) {
            case 0:
                AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
                ArrayList arrayList = this.f53339j;
                abstractC10674do1.m28918k((AbstractC10837eo1) arrayList.get(0), 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                abstractC10674do1.m28918k((AbstractC10837eo1) arrayList.get(1), ((AbstractC10837eo1) arrayList.get(0)).f44409a, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                int i = ((AbstractC10837eo1) arrayList.get(0)).f44409a;
                AbstractC10837eo1 abstractC10837eo1 = this.f53340k;
                abstractC10674do1.m28918k(abstractC10837eo1, i - (abstractC10837eo1.f44409a / 2), 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                break;
            default:
                AbstractC10674do1 abstractC10674do12 = (AbstractC10674do1) obj;
                ArrayList arrayList2 = this.f53339j;
                abstractC10674do12.m28918k((AbstractC10837eo1) arrayList2.get(0), 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                abstractC10674do12.m28918k((AbstractC10837eo1) arrayList2.get(1), 0, ((AbstractC10837eo1) arrayList2.get(0)).f44410b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                int i2 = ((AbstractC10837eo1) arrayList2.get(0)).f44410b;
                AbstractC10837eo1 abstractC10837eo12 = this.f53340k;
                abstractC10674do12.m28918k(abstractC10837eo12, 0, i2 - (abstractC10837eo12.f44410b / 2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                break;
        }
        return Ti2.f14964a;
    }
}
