package com.unity3d.ads.core.domain;

import com.google.protobuf.AbstractC3086e;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC9042Hf0;
import p000.C10987fk0;
import p000.C11540j51;
import p000.C11703k51;
import p000.C11866l51;
import p000.C12029m51;
import p000.C12192n51;
import p000.C12355o51;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetSafeguardedInitializationPolicy;", "Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;", "<init>", "()V", "Lk51;", "requestPolicy", "invoke", "(Lk51;)Lk51;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AndroidGetSafeguardedInitializationPolicy implements GetSafeguardedInitializationPolicy {
    @Override // com.unity3d.ads.core.domain.GetSafeguardedInitializationPolicy
    public C11703k51 invoke(C11703k51 requestPolicy) {
        AbstractC10379bz0.m10865q(requestPolicy, "requestPolicy");
        AbstractC9042Hf0 m36801toBuilder = requestPolicy.m36801toBuilder();
        AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
        C11540j51 c11540j51 = (C11540j51) m36801toBuilder;
        C12029m51 m31433b = c11540j51.m31433b();
        AbstractC10379bz0.m10864p(m31433b, "getRetryPolicy(...)");
        AbstractC9042Hf0 m36801toBuilder2 = m31433b.m36801toBuilder();
        AbstractC10379bz0.m10864p(m36801toBuilder2, "toBuilder(...)");
        C11866l51 c11866l51 = (C11866l51) m36801toBuilder2;
        int m32139b = c11866l51.m32139b();
        if (m32139b < 5000) {
            m32139b = 5000;
        }
        c11866l51.m32144g(m32139b);
        int m32143f = c11866l51.m32143f();
        if (m32143f < 0) {
            m32143f = 0;
        }
        c11866l51.m32148k(m32143f);
        int m32141d = c11866l51.m32141d();
        c11866l51.m32146i(m32141d >= 0 ? m32141d : 0);
        float m32142e = c11866l51.m32142e();
        if (m32142e < 0.1f) {
            m32142e = 0.1f;
        }
        c11866l51.m32147j(m32142e);
        c11866l51.m32145h(C10987fk0.m29585q(c11866l51.m32140c(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f));
        AbstractC3086e build = c11866l51.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        c11540j51.m31435d((C12029m51) build);
        C12355o51 m31434c = c11540j51.m31434c();
        AbstractC10379bz0.m10864p(m31434c, "getTimeoutPolicy(...)");
        AbstractC9042Hf0 m36801toBuilder3 = m31434c.m36801toBuilder();
        AbstractC10379bz0.m10864p(m36801toBuilder3, "toBuilder(...)");
        C12192n51 c12192n51 = (C12192n51) m36801toBuilder3;
        int m32581b = c12192n51.m32581b();
        if (m32581b < 1000) {
            m32581b = 1000;
        }
        c12192n51.m32585f(m32581b);
        int m32583d = c12192n51.m32583d();
        if (m32583d < 1000) {
            m32583d = 1000;
        }
        c12192n51.m32587h(m32583d);
        int m32584e = c12192n51.m32584e();
        if (m32584e < 1000) {
            m32584e = 1000;
        }
        c12192n51.m32588i(m32584e);
        int m32582c = c12192n51.m32582c();
        c12192n51.m32586g(m32582c >= 1000 ? m32582c : 1000);
        AbstractC3086e build2 = c12192n51.build();
        AbstractC10379bz0.m10864p(build2, "build(...)");
        c11540j51.m31436e((C12355o51) build2);
        AbstractC3086e build3 = c11540j51.build();
        AbstractC10379bz0.m10864p(build3, "build(...)");
        return (C11703k51) build3;
    }
}
