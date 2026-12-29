package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptySubscriptionUpdateParameters;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.C11071gC0;
import p000.C11411iI1;
import p000.GU1;
import p000.LB0;
import p000.MB0;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptySubscriptionUpdateParametersDeserializer;", "LMB0;", "Lcom/adapty/models/AdaptySubscriptionUpdateParameters;", "<init>", "()V", "LPB0;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "LLB0;", "context", "deserialize", "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptySubscriptionUpdateParameters;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AdaptySubscriptionUpdateParametersDeserializer implements MB0 {
    @Override // p000.MB0
    public AdaptySubscriptionUpdateParameters deserialize(PB0 json, Type typeOfT, LB0 context) {
        Object m34972o;
        AbstractC10379bz0.m10865q(json, "json");
        AbstractC10379bz0.m10865q(typeOfT, "typeOfT");
        AbstractC10379bz0.m10865q(context, "context");
        C11071gC0 c11071gC0 = json instanceof C11071gC0 ? (C11071gC0) json : null;
        if (c11071gC0 == null) {
            return null;
        }
        try {
            String mo5561n = c11071gC0.m29756w("old_sub_vendor_product_id").mo5561n();
            AbstractC10379bz0.m10864p(mo5561n, "jsonObject.getAsJsonPrim…dor_product_id\").asString");
            m34972o = (String) AbstractC13814x12.m35612X0(mo5561n, new String[]{":"}, 6).get(0);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        String str = (String) m34972o;
        PB0 m29753t = c11071gC0.m29753t("replacement_mode");
        if (str == null || m29753t == null) {
            return null;
        }
        Object m2632b = ((GU1) context).m2632b(m29753t, AdaptySubscriptionUpdateParameters.ReplacementMode.class);
        AbstractC10379bz0.m10864p(m2632b, "context.deserialize(repl…lacementMode::class.java)");
        return new AdaptySubscriptionUpdateParameters(str, (AdaptySubscriptionUpdateParameters.ReplacementMode) m2632b);
    }
}
