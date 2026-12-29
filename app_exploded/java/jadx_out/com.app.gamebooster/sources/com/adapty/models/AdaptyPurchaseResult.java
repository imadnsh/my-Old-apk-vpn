package com.adapty.models;

import com.android.billingclient.api.Purchase;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/models/AdaptyPurchaseResult;", "", "()V", "Pending", "Success", "UserCanceled", "Lcom/adapty/models/AdaptyPurchaseResult$Pending;", "Lcom/adapty/models/AdaptyPurchaseResult$Success;", "Lcom/adapty/models/AdaptyPurchaseResult$UserCanceled;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AdaptyPurchaseResult {

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/models/AdaptyPurchaseResult$Pending;", "Lcom/adapty/models/AdaptyPurchaseResult;", "()V", "toString", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Pending extends AdaptyPurchaseResult {
        public static final Pending INSTANCE = new Pending();

        private Pending() {
            super(null);
        }

        public String toString() {
            return "AdaptyPurchaseResult.Pending";
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, m32050d2 = {"Lcom/adapty/models/AdaptyPurchaseResult$Success;", "Lcom/adapty/models/AdaptyPurchaseResult;", "profile", "Lcom/adapty/models/AdaptyProfile;", FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/Purchase;", "(Lcom/adapty/models/AdaptyProfile;Lcom/android/billingclient/api/Purchase;)V", "getProfile", "()Lcom/adapty/models/AdaptyProfile;", "getPurchase", "()Lcom/android/billingclient/api/Purchase;", "toString", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Success extends AdaptyPurchaseResult {
        private final AdaptyProfile profile;
        private final Purchase purchase;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(AdaptyProfile adaptyProfile, Purchase purchase) {
            super(null);
            AbstractC10379bz0.m10865q(adaptyProfile, "profile");
            this.profile = adaptyProfile;
            this.purchase = purchase;
        }

        public final AdaptyProfile getProfile() {
            return this.profile;
        }

        public final Purchase getPurchase() {
            return this.purchase;
        }

        public String toString() {
            return "AdaptyPurchaseResult.Success(profile=" + this.profile + ", purchase=" + this.purchase + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/models/AdaptyPurchaseResult$UserCanceled;", "Lcom/adapty/models/AdaptyPurchaseResult;", "()V", "toString", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class UserCanceled extends AdaptyPurchaseResult {
        public static final UserCanceled INSTANCE = new UserCanceled();

        private UserCanceled() {
            super(null);
        }

        public String toString() {
            return "AdaptyPurchaseResult.UserCanceled";
        }
    }

    public /* synthetic */ AdaptyPurchaseResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AdaptyPurchaseResult() {
    }
}
