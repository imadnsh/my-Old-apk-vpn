package com.adapty.p007ui.internal.store;

import com.adapty.models.AdaptyPaywallProduct;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m32050d2 = {"Lcom/adapty/ui/internal/store/PurchaseFlowState;", "", "AwaitingParams", "Idle", "InProgress", "ObserverModeInitiated", "Lcom/adapty/ui/internal/store/PurchaseFlowState$AwaitingParams;", "Lcom/adapty/ui/internal/store/PurchaseFlowState$Idle;", "Lcom/adapty/ui/internal/store/PurchaseFlowState$InProgress;", "Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface PurchaseFlowState {

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/store/PurchaseFlowState$AwaitingParams;", "Lcom/adapty/ui/internal/store/PurchaseFlowState;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "callbackId", "", "(Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class AwaitingParams implements PurchaseFlowState {
        public static final int $stable = 8;
        private final String callbackId;
        private final AdaptyPaywallProduct product;

        public AwaitingParams(AdaptyPaywallProduct adaptyPaywallProduct, String str) {
            AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
            this.product = adaptyPaywallProduct;
            this.callbackId = str;
        }

        public static /* synthetic */ AwaitingParams copy$default(AwaitingParams awaitingParams, AdaptyPaywallProduct adaptyPaywallProduct, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyPaywallProduct = awaitingParams.product;
            }
            if ((i & 2) != 0) {
                str = awaitingParams.callbackId;
            }
            return awaitingParams.copy(adaptyPaywallProduct, str);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        public final AwaitingParams copy(AdaptyPaywallProduct product, String callbackId) {
            AbstractC10379bz0.m10865q(product, "product");
            return new AwaitingParams(product, callbackId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AwaitingParams)) {
                return false;
            }
            AwaitingParams awaitingParams = (AwaitingParams) other;
            return AbstractC10379bz0.m10859k(this.product, awaitingParams.product) && AbstractC10379bz0.m10859k(this.callbackId, awaitingParams.callbackId);
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public int hashCode() {
            int hashCode = this.product.hashCode() * 31;
            String str = this.callbackId;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "AwaitingParams(product=" + this.product + ", callbackId=" + this.callbackId + ")";
        }

        public /* synthetic */ AwaitingParams(AdaptyPaywallProduct adaptyPaywallProduct, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(adaptyPaywallProduct, (i & 2) != 0 ? null : str);
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/internal/store/PurchaseFlowState$Idle;", "Lcom/adapty/ui/internal/store/PurchaseFlowState;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Idle implements PurchaseFlowState {
        public static final int $stable = 0;
        public static final Idle INSTANCE = new Idle();

        private Idle() {
        }
    }

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/store/PurchaseFlowState$InProgress;", "Lcom/adapty/ui/internal/store/PurchaseFlowState;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "callbackId", "", "(Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class InProgress implements PurchaseFlowState {
        public static final int $stable = 8;
        private final String callbackId;
        private final AdaptyPaywallProduct product;

        public InProgress(AdaptyPaywallProduct adaptyPaywallProduct, String str) {
            AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
            this.product = adaptyPaywallProduct;
            this.callbackId = str;
        }

        public static /* synthetic */ InProgress copy$default(InProgress inProgress, AdaptyPaywallProduct adaptyPaywallProduct, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyPaywallProduct = inProgress.product;
            }
            if ((i & 2) != 0) {
                str = inProgress.callbackId;
            }
            return inProgress.copy(adaptyPaywallProduct, str);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        public final InProgress copy(AdaptyPaywallProduct product, String callbackId) {
            AbstractC10379bz0.m10865q(product, "product");
            return new InProgress(product, callbackId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InProgress)) {
                return false;
            }
            InProgress inProgress = (InProgress) other;
            return AbstractC10379bz0.m10859k(this.product, inProgress.product) && AbstractC10379bz0.m10859k(this.callbackId, inProgress.callbackId);
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public int hashCode() {
            int hashCode = this.product.hashCode() * 31;
            String str = this.callbackId;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "InProgress(product=" + this.product + ", callbackId=" + this.callbackId + ")";
        }

        public /* synthetic */ InProgress(AdaptyPaywallProduct adaptyPaywallProduct, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(adaptyPaywallProduct, (i & 2) != 0 ? null : str);
        }
    }

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;", "Lcom/adapty/ui/internal/store/PurchaseFlowState;", "product", "Lcom/adapty/models/AdaptyPaywallProduct;", "callbackId", "", "(Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "getProduct", "()Lcom/adapty/models/AdaptyPaywallProduct;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class ObserverModeInitiated implements PurchaseFlowState {
        public static final int $stable = 8;
        private final String callbackId;
        private final AdaptyPaywallProduct product;

        public ObserverModeInitiated(AdaptyPaywallProduct adaptyPaywallProduct, String str) {
            AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
            this.product = adaptyPaywallProduct;
            this.callbackId = str;
        }

        public static /* synthetic */ ObserverModeInitiated copy$default(ObserverModeInitiated observerModeInitiated, AdaptyPaywallProduct adaptyPaywallProduct, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                adaptyPaywallProduct = observerModeInitiated.product;
            }
            if ((i & 2) != 0) {
                str = observerModeInitiated.callbackId;
            }
            return observerModeInitiated.copy(adaptyPaywallProduct, str);
        }

        /* renamed from: component1, reason: from getter */
        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCallbackId() {
            return this.callbackId;
        }

        public final ObserverModeInitiated copy(AdaptyPaywallProduct product, String callbackId) {
            AbstractC10379bz0.m10865q(product, "product");
            return new ObserverModeInitiated(product, callbackId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ObserverModeInitiated)) {
                return false;
            }
            ObserverModeInitiated observerModeInitiated = (ObserverModeInitiated) other;
            return AbstractC10379bz0.m10859k(this.product, observerModeInitiated.product) && AbstractC10379bz0.m10859k(this.callbackId, observerModeInitiated.callbackId);
        }

        public final String getCallbackId() {
            return this.callbackId;
        }

        public final AdaptyPaywallProduct getProduct() {
            return this.product;
        }

        public int hashCode() {
            int hashCode = this.product.hashCode() * 31;
            String str = this.callbackId;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ObserverModeInitiated(product=" + this.product + ", callbackId=" + this.callbackId + ")";
        }

        public /* synthetic */ ObserverModeInitiated(AdaptyPaywallProduct adaptyPaywallProduct, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(adaptyPaywallProduct, (i & 2) != 0 ? null : str);
        }
    }
}
