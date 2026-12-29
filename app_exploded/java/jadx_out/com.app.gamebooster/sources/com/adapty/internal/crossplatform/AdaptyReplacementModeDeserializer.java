package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptySubscriptionUpdateParameters;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.LB0;
import p000.MB0;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyReplacementModeDeserializer;", "LMB0;", "Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;", "<init>", "()V", "LPB0;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "LLB0;", "context", "deserialize", "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptySubscriptionUpdateParameters$ReplacementMode;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AdaptyReplacementModeDeserializer implements MB0 {
    @Override // p000.MB0
    public AdaptySubscriptionUpdateParameters.ReplacementMode deserialize(PB0 json, Type typeOfT, LB0 context) {
        AbstractC10379bz0.m10865q(json, "json");
        AbstractC10379bz0.m10865q(typeOfT, "typeOfT");
        AbstractC10379bz0.m10865q(context, "context");
        String mo5561n = json.mo5561n();
        if (mo5561n == null) {
            return null;
        }
        switch (mo5561n.hashCode()) {
            case -1683224060:
                if (mo5561n.equals("charge_full_price")) {
                    return AdaptySubscriptionUpdateParameters.ReplacementMode.CHARGE_FULL_PRICE;
                }
                return null;
            case -216757012:
                if (mo5561n.equals("charge_prorated_price")) {
                    return AdaptySubscriptionUpdateParameters.ReplacementMode.CHARGE_PRORATED_PRICE;
                }
                return null;
            case 647890911:
                if (mo5561n.equals("deferred")) {
                    return AdaptySubscriptionUpdateParameters.ReplacementMode.DEFERRED;
                }
                return null;
            case 1666355193:
                if (mo5561n.equals("without_proration")) {
                    return AdaptySubscriptionUpdateParameters.ReplacementMode.WITHOUT_PRORATION;
                }
                return null;
            case 1932277847:
                if (mo5561n.equals("with_time_proration")) {
                    return AdaptySubscriptionUpdateParameters.ReplacementMode.WITH_TIME_PRORATION;
                }
                return null;
            default:
                return null;
        }
    }
}
