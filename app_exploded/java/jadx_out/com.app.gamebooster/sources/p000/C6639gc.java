package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: gc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6639gc extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f45683i = 1;

    /* renamed from: j */
    public final /* synthetic */ int f45684j;

    /* renamed from: k */
    public final /* synthetic */ int f45685k;

    /* renamed from: l */
    public final /* synthetic */ Object f45686l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6639gc(AbstractC10837eo1 abstractC10837eo1, int i, int i2) {
        super(1);
        this.f45684j = i;
        this.f45686l = abstractC10837eo1;
        this.f45685k = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f;
        AbstractC10837eo1[] abstractC10837eo1Arr;
        int i = this.f45683i;
        Ti2 ti2 = Ti2.f14964a;
        int i2 = this.f45685k;
        float f2 = 2.0f;
        Object obj2 = this.f45686l;
        int i3 = this.f45684j;
        switch (i) {
            case 0:
                AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
                AbstractC10837eo1[] abstractC10837eo1Arr2 = (AbstractC10837eo1[]) obj2;
                int length = abstractC10837eo1Arr2.length;
                int i4 = 0;
                while (i4 < length) {
                    AbstractC10837eo1 abstractC10837eo1 = abstractC10837eo1Arr2[i4];
                    if (abstractC10837eo1 != null) {
                        long j = (abstractC10837eo1.f44409a << 32) | (abstractC10837eo1.f44410b & 4294967295L);
                        f = f2;
                        abstractC10837eo1Arr = abstractC10837eo1Arr2;
                        long j2 = (i2 & 4294967295L) | (i3 << 32);
                        EnumC10270bJ0 enumC10270bJ0 = EnumC10270bJ0.f21742a;
                        EnumC10270bJ0 enumC10270bJ02 = EnumC10270bJ0.f21742a;
                        float f3 = 1;
                        float f4 = (f3 - 1.0f) * ((((int) (j2 >> 32)) - ((int) (j >> 32))) / f);
                        float f5 = (f3 - 1.0f) * ((((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) / f);
                        long round = (Math.round(f5) & 4294967295L) | (Math.round(f4) << 32);
                        abstractC10674do1.m28918k(abstractC10837eo1, (int) (round >> 32), (int) (round & 4294967295L), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    } else {
                        f = f2;
                        abstractC10837eo1Arr = abstractC10837eo1Arr2;
                    }
                    i4++;
                    abstractC10837eo1Arr2 = abstractC10837eo1Arr;
                    f2 = f;
                }
                break;
            default:
                ((AbstractC10674do1) obj).m28918k((AbstractC10837eo1) obj2, C10987fk0.m29576l0((i3 - r5.f44409a) / 2.0f), C10987fk0.m29576l0((i2 - r5.f44410b) / 2.0f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                break;
        }
        return ti2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6639gc(AbstractC10837eo1[] abstractC10837eo1Arr, C6705hc c6705hc, int i, int i2) {
        super(1);
        this.f45686l = abstractC10837eo1Arr;
        this.f45684j = i;
        this.f45685k = i2;
    }
}
