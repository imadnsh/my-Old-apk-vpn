package com.unity3d.ads.core.utils;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.C11698k32;
import p000.InterfaceC1147RA;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.ZA0;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m32050d2 = {"Lcom/unity3d/ads/core/utils/CommonCoroutineTimer;", "Lcom/unity3d/ads/core/utils/CoroutineTimer;", "LKG;", "dispatcher", "<init>", "(LKG;)V", "", "delayStartMillis", "repeatMillis", "Lkotlin/Function0;", "LTi2;", "action", "LZA0;", "start", "(JJLte0;)LZA0;", "LKG;", "LRA;", "job", "LRA;", "LSG;", "scope", "LSG;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CommonCoroutineTimer implements CoroutineTimer {
    private final AbstractC0685KG dispatcher;
    private final InterfaceC1147RA job;
    private final InterfaceC1218SG scope;

    public CommonCoroutineTimer(AbstractC0685KG abstractC0685KG) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "dispatcher");
        this.dispatcher = abstractC0685KG;
        C11698k32 m8520b = AbstractC1609YI.m8520b();
        this.job = m8520b;
        this.scope = AbstractC1676ZI.m8923b(abstractC0685KG.plus(m8520b));
    }

    @Override // com.unity3d.ads.core.utils.CoroutineTimer
    public ZA0 start(long delayStartMillis, long repeatMillis, InterfaceC13254te0 action) {
        AbstractC10379bz0.m10865q(action, "action");
        return AbstractC13263th0.m34687G(this.scope, this.dispatcher, null, new CommonCoroutineTimer$start$1(delayStartMillis, action, repeatMillis, null), 2);
    }
}
