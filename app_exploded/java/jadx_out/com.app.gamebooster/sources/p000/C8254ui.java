package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: ui */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8254ui implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f58595a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC10837eo1 f58596b;

    public /* synthetic */ C8254ui(AbstractC10837eo1 abstractC10837eo1, int i) {
        this.f58595a = i;
        this.f58596b = abstractC10837eo1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
        switch (this.f58595a) {
            case 0:
                AbstractC10674do1.m28913q(abstractC10674do1, this.f58596b, 0, 0);
                break;
            case 1:
                AbstractC10674do1.m28913q(abstractC10674do1, this.f58596b, 0, 0);
                break;
            case 2:
                EnumC10270bJ0 mo8965f = abstractC10674do1.mo8965f();
                EnumC10270bJ0 enumC10270bJ0 = EnumC10270bJ0.f21742a;
                AbstractC10837eo1 abstractC10837eo1 = this.f58596b;
                if (mo8965f == enumC10270bJ0 || abstractC10674do1.mo8966j() == 0) {
                    AbstractC10674do1.m28910a(abstractC10674do1, abstractC10837eo1);
                    abstractC10837eo1.mo1423q0(C14125yx0.m36234c(0L, abstractC10837eo1.f44413e), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null);
                } else {
                    long mo8966j = ((abstractC10674do1.mo8966j() - abstractC10837eo1.f44409a) - r1) << 32;
                    AbstractC10674do1.m28910a(abstractC10674do1, abstractC10837eo1);
                    abstractC10837eo1.mo1423q0(C14125yx0.m36234c((((int) 0) & 4294967295L) | mo8966j, abstractC10837eo1.f44413e), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null);
                }
                return Ti2.f14964a;
            case 3:
                abstractC10674do1.m28918k(this.f58596b, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                break;
            case 4:
                abstractC10674do1.m28918k(this.f58596b, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                break;
            case 5:
                AbstractC10674do1.m28913q(abstractC10674do1, this.f58596b, 0, 0);
                break;
            case 6:
                abstractC10674do1.m28918k(this.f58596b, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                break;
            case 7:
                AbstractC10674do1.m28913q(abstractC10674do1, this.f58596b, 0, 0);
                break;
            case 8:
                abstractC10674do1.m28918k(this.f58596b, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                break;
            default:
                AbstractC10674do1.m28913q(abstractC10674do1, this.f58596b, 0, 0);
                break;
        }
        return Ti2.f14964a;
    }
}
