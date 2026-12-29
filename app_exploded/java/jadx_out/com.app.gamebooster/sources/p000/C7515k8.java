package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: k8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7515k8 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f50620i;

    /* renamed from: j */
    public final /* synthetic */ AbstractC10837eo1 f50621j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7515k8(AbstractC10837eo1 abstractC10837eo1, int i) {
        super(1);
        this.f50620i = i;
        this.f50621j = abstractC10837eo1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f50620i) {
            case 0:
                ((AbstractC10674do1) obj).m28918k(this.f50621j, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                break;
            case 1:
                AbstractC10674do1.m28913q((AbstractC10674do1) obj, this.f50621j, 0, 0);
                break;
            case 2:
                ((AbstractC10674do1) obj).m28918k(this.f50621j, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                break;
            case 3:
                ((AbstractC10674do1) obj).m28918k(this.f50621j, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                break;
            case 4:
                ((AbstractC10674do1) obj).m28918k(this.f50621j, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                break;
            case 5:
                AbstractC10674do1.m28913q((AbstractC10674do1) obj, this.f50621j, 0, 0);
                break;
            default:
                AbstractC10674do1.m28914t((AbstractC10674do1) obj, this.f50621j, 0, 0);
                break;
        }
        return Ti2.f14964a;
    }
}
