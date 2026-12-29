package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptyFlowPaywall;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyWebPresentation;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0011\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/WebPaywallArgs;", "", "presentation", "Lcom/adapty/models/AdaptyWebPresentation;", "(Lcom/adapty/models/AdaptyWebPresentation;)V", "getPresentation", "()Lcom/adapty/models/AdaptyWebPresentation;", "Paywall", "Product", "Lcom/adapty/internal/crossplatform/WebPaywallArgs$Paywall;", "Lcom/adapty/internal/crossplatform/WebPaywallArgs$Product;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class WebPaywallArgs {
    private final AdaptyWebPresentation presentation;

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/WebPaywallArgs$Paywall;", "Lcom/adapty/internal/crossplatform/WebPaywallArgs;", "value", "Lcom/adapty/models/AdaptyFlowPaywall;", "presentation", "Lcom/adapty/models/AdaptyWebPresentation;", "(Lcom/adapty/models/AdaptyFlowPaywall;Lcom/adapty/models/AdaptyWebPresentation;)V", "getValue", "()Lcom/adapty/models/AdaptyFlowPaywall;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Paywall extends WebPaywallArgs {
        private final AdaptyFlowPaywall value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Paywall(AdaptyFlowPaywall adaptyFlowPaywall, AdaptyWebPresentation adaptyWebPresentation) {
            super(adaptyWebPresentation, null);
            AbstractC10379bz0.m10865q(adaptyFlowPaywall, "value");
            this.value = adaptyFlowPaywall;
        }

        public final AdaptyFlowPaywall getValue() {
            return this.value;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/WebPaywallArgs$Product;", "Lcom/adapty/internal/crossplatform/WebPaywallArgs;", "value", "Lcom/adapty/models/AdaptyPaywallProduct;", "presentation", "Lcom/adapty/models/AdaptyWebPresentation;", "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyWebPresentation;)V", "getValue", "()Lcom/adapty/models/AdaptyPaywallProduct;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Product extends WebPaywallArgs {
        private final AdaptyPaywallProduct value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Product(AdaptyPaywallProduct adaptyPaywallProduct, AdaptyWebPresentation adaptyWebPresentation) {
            super(adaptyWebPresentation, null);
            AbstractC10379bz0.m10865q(adaptyPaywallProduct, "value");
            this.value = adaptyPaywallProduct;
        }

        public final AdaptyPaywallProduct getValue() {
            return this.value;
        }
    }

    public /* synthetic */ WebPaywallArgs(AdaptyWebPresentation adaptyWebPresentation, DefaultConstructorMarker defaultConstructorMarker) {
        this(adaptyWebPresentation);
    }

    public final AdaptyWebPresentation getPresentation() {
        return this.presentation;
    }

    private WebPaywallArgs(AdaptyWebPresentation adaptyWebPresentation) {
        this.presentation = adaptyWebPresentation;
    }
}
