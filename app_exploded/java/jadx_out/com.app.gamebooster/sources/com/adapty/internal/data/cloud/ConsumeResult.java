package com.adapty.internal.data.cloud;

import com.android.billingclient.api.BillingResult;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/ConsumeResult;", "", "billingResult", "Lcom/android/billingclient/api/BillingResult;", "purchaseToken", "", "(Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)V", "getBillingResult", "()Lcom/android/billingclient/api/BillingResult;", "getPurchaseToken", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* data */ class ConsumeResult {
    private final BillingResult billingResult;
    private final String purchaseToken;

    public ConsumeResult(BillingResult billingResult, String str) {
        AbstractC10379bz0.m10865q(billingResult, "billingResult");
        AbstractC10379bz0.m10865q(str, "purchaseToken");
        this.billingResult = billingResult;
        this.purchaseToken = str;
    }

    public static /* synthetic */ ConsumeResult copy$default(ConsumeResult consumeResult, BillingResult billingResult, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            billingResult = consumeResult.billingResult;
        }
        if ((i & 2) != 0) {
            str = consumeResult.purchaseToken;
        }
        return consumeResult.copy(billingResult, str);
    }

    /* renamed from: component1, reason: from getter */
    public final BillingResult getBillingResult() {
        return this.billingResult;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public final ConsumeResult copy(BillingResult billingResult, String purchaseToken) {
        AbstractC10379bz0.m10865q(billingResult, "billingResult");
        AbstractC10379bz0.m10865q(purchaseToken, "purchaseToken");
        return new ConsumeResult(billingResult, purchaseToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsumeResult)) {
            return false;
        }
        ConsumeResult consumeResult = (ConsumeResult) other;
        return AbstractC10379bz0.m10859k(this.billingResult, consumeResult.billingResult) && AbstractC10379bz0.m10859k(this.purchaseToken, consumeResult.purchaseToken);
    }

    public final BillingResult getBillingResult() {
        return this.billingResult;
    }

    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public int hashCode() {
        return this.purchaseToken.hashCode() + (this.billingResult.hashCode() * 31);
    }

    public String toString() {
        return "ConsumeResult(billingResult=" + this.billingResult + ", purchaseToken=" + this.purchaseToken + ")";
    }
}
