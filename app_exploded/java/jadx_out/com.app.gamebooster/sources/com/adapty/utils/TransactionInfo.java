package com.adapty.utils;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00032\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m32050d2 = {"Lcom/adapty/utils/TransactionInfo;", "", "()V", "Companion", "Id", "Purchase", "Lcom/adapty/utils/TransactionInfo$Id;", "Lcom/adapty/utils/TransactionInfo$Purchase;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class TransactionInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, m32050d2 = {"Lcom/adapty/utils/TransactionInfo$Companion;", "", "()V", "fromId", "Lcom/adapty/utils/TransactionInfo;", "transactionId", "", "fromPurchase", FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/Purchase;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TransactionInfo fromId(String transactionId) {
            AbstractC10379bz0.m10865q(transactionId, "transactionId");
            return new C2348Id(transactionId);
        }

        public final TransactionInfo fromPurchase(com.android.billingclient.api.Purchase purchase) {
            AbstractC10379bz0.m10865q(purchase, FirebaseAnalytics.Event.PURCHASE);
            return new Purchase(purchase);
        }

        private Companion() {
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/utils/TransactionInfo$Id;", "Lcom/adapty/utils/TransactionInfo;", "transactionId", "", "(Ljava/lang/String;)V", "getTransactionId", "()Ljava/lang/String;", "toString", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.utils.TransactionInfo$Id */
    public static final class C2348Id extends TransactionInfo {
        private final String transactionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2348Id(String str) {
            super(null);
            AbstractC10379bz0.m10865q(str, "transactionId");
            this.transactionId = str;
        }

        public final String getTransactionId() {
            return this.transactionId;
        }

        public String toString() {
            return AbstractC8323vk.m35203n("TransactionInfo(transactionId='", this.transactionId, "')");
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/utils/TransactionInfo$Purchase;", "Lcom/adapty/utils/TransactionInfo;", FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/Purchase;", "(Lcom/android/billingclient/api/Purchase;)V", "getPurchase", "()Lcom/android/billingclient/api/Purchase;", "toString", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Purchase extends TransactionInfo {
        private final com.android.billingclient.api.Purchase purchase;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Purchase(com.android.billingclient.api.Purchase purchase) {
            super(null);
            AbstractC10379bz0.m10865q(purchase, FirebaseAnalytics.Event.PURCHASE);
            this.purchase = purchase;
        }

        public final com.android.billingclient.api.Purchase getPurchase() {
            return this.purchase;
        }

        public String toString() {
            return AbstractC8323vk.m35203n("TransactionInfo(purchase.orderId=", this.purchase.getOrderId(), ")");
        }
    }

    public /* synthetic */ TransactionInfo(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final TransactionInfo fromId(String str) {
        return INSTANCE.fromId(str);
    }

    public static final TransactionInfo fromPurchase(com.android.billingclient.api.Purchase purchase) {
        return INSTANCE.fromPurchase(purchase);
    }

    private TransactionInfo() {
    }
}
