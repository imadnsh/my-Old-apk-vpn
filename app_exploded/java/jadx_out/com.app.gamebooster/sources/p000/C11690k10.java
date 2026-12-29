package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: k10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11690k10 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ AbstractC10837eo1 f50541i;

    /* renamed from: j */
    public final /* synthetic */ long f50542j;

    /* renamed from: k */
    public final /* synthetic */ long f50543k;

    /* renamed from: l */
    public final /* synthetic */ C1991c3 f50544l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11690k10(AbstractC10837eo1 abstractC10837eo1, long j, long j2, C1991c3 c1991c3) {
        super(1);
        this.f50541i = abstractC10837eo1;
        this.f50542j = j;
        this.f50543k = j2;
        this.f50544l = c1991c3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
        long j = this.f50542j;
        long j2 = this.f50543k;
        abstractC10674do1.getClass();
        AbstractC10837eo1 abstractC10837eo1 = this.f50541i;
        AbstractC10674do1.m28910a(abstractC10674do1, abstractC10837eo1);
        abstractC10837eo1.mo1423q0(C14125yx0.m36234c(((((int) (j >> 32)) + ((int) (j2 >> 32))) << 32) | ((((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L))) & 4294967295L), abstractC10837eo1.f44413e), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f50544l);
        return Ti2.f14964a;
    }
}
