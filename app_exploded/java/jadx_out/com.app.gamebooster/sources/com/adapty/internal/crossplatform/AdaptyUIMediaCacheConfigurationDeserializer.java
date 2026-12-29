package com.adapty.internal.crossplatform;

import com.adapty.p007ui.AdaptyUI;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11071gC0;
import p000.C11411iI1;
import p000.C11886lC0;
import p000.LB0;
import p000.MB0;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyUIMediaCacheConfigurationDeserializer;", "LMB0;", "Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;", "<init>", "()V", "LPB0;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "LLB0;", "context", "deserialize", "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyUIMediaCacheConfigurationDeserializer implements MB0 {
    @Override // p000.MB0
    public AdaptyUI.MediaCacheConfiguration deserialize(PB0 json, Type typeOfT, LB0 context) {
        Object m34972o;
        C11886lC0 m29756w;
        Number mo5560m;
        AbstractC10379bz0.m10865q(json, "json");
        AbstractC10379bz0.m10865q(typeOfT, "typeOfT");
        AbstractC10379bz0.m10865q(context, "context");
        try {
            C11071gC0 c11071gC0 = json instanceof C11071gC0 ? (C11071gC0) json : null;
            m34972o = (c11071gC0 == null || (m29756w = c11071gC0.m29756w("disk_storage_size_limit")) == null || (mo5560m = m29756w.mo5560m()) == null) ? null : Long.valueOf(mo5560m.longValue());
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Long l = (Long) (m34972o instanceof C11411iI1 ? null : m34972o);
        AdaptyUI.MediaCacheConfiguration.Builder builder = new AdaptyUI.MediaCacheConfiguration.Builder();
        if (l != null) {
            builder = builder.overrideDiskStorageSizeLimit(l.longValue());
        }
        return builder.build();
    }
}
