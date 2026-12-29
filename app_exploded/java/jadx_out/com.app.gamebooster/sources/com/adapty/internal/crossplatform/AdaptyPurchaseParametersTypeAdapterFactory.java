package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptyPurchaseParameters;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.C11071gC0;
import p000.C12541pC0;
import p000.PB0;
import p000.RO0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J3\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyPurchaseParametersTypeAdapterFactory;", "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;", "Lcom/adapty/models/AdaptyPurchaseParameters;", "<init>", "()V", "LpC0;", "in", "Lpf2;", "delegateAdapter", "LPB0;", "elementAdapter", "read", "(LpC0;Lpf2;Lpf2;)Lcom/adapty/models/AdaptyPurchaseParameters;", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyPurchaseParametersTypeAdapterFactory extends BaseTypeAdapterFactory<AdaptyPurchaseParameters> {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String IS_OFFER_PERSONALIZED = "is_offer_personalized";

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyPurchaseParametersTypeAdapterFactory$Companion;", "", "()V", "IS_OFFER_PERSONALIZED", "", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AdaptyPurchaseParametersTypeAdapterFactory() {
        super(AdaptyPurchaseParameters.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.adapty.internal.crossplatform.BaseTypeAdapterFactory
    public AdaptyPurchaseParameters read(C12541pC0 in, AbstractC12607pf2 delegateAdapter, AbstractC12607pf2 elementAdapter) {
        AbstractC10379bz0.m10865q(in, "in");
        AbstractC10379bz0.m10865q(delegateAdapter, "delegateAdapter");
        AbstractC10379bz0.m10865q(elementAdapter, "elementAdapter");
        C11071gC0 m5557j = ((PB0) elementAdapter.read(in)).m5557j();
        RO0 ro0 = m5557j.f45433a;
        if (ro0.f13083d == 0) {
            return AdaptyPurchaseParameters.Empty;
        }
        if (!ro0.containsKey(IS_OFFER_PERSONALIZED)) {
            m5557j.m29751r(IS_OFFER_PERSONALIZED, Boolean.FALSE);
        }
        Object fromJsonTree = delegateAdapter.fromJsonTree(m5557j);
        AbstractC10379bz0.m10864p(fromJsonTree, "delegateAdapter.fromJsonTree(jsonObject)");
        return (AdaptyPurchaseParameters) fromJsonTree;
    }
}
