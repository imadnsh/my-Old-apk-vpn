package com.adapty.models;

import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/models/AdaptyInstallationStatus;", "", "()V", "Determined", "NotDetermined", "Lcom/adapty/models/AdaptyInstallationStatus$Determined;", "Lcom/adapty/models/AdaptyInstallationStatus$NotDetermined;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AdaptyInstallationStatus {

    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/models/AdaptyInstallationStatus$Determined;", "Lcom/adapty/models/AdaptyInstallationStatus;", "()V", "NotAvailable", "Success", "Lcom/adapty/models/AdaptyInstallationStatus$Determined$NotAvailable;", "Lcom/adapty/models/AdaptyInstallationStatus$Determined$Success;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static abstract class Determined extends AdaptyInstallationStatus {

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/models/AdaptyInstallationStatus$Determined$NotAvailable;", "Lcom/adapty/models/AdaptyInstallationStatus$Determined;", "()V", "toString", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class NotAvailable extends Determined {
            public static final NotAvailable INSTANCE = new NotAvailable();

            private NotAvailable() {
                super(null);
            }

            public String toString() {
                return "AdaptyInstallationStatusNotAvailable";
            }
        }

        @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/models/AdaptyInstallationStatus$Determined$Success;", "Lcom/adapty/models/AdaptyInstallationStatus$Determined;", AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "Lcom/adapty/models/AdaptyInstallationDetails;", "(Lcom/adapty/models/AdaptyInstallationDetails;)V", "getDetails", "()Lcom/adapty/models/AdaptyInstallationDetails;", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Success extends Determined {
            private final AdaptyInstallationDetails details;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(AdaptyInstallationDetails adaptyInstallationDetails) {
                super(null);
                AbstractC10379bz0.m10865q(adaptyInstallationDetails, AdaptyInstallationStatusTypeAdapterFactory.DETAILS);
                this.details = adaptyInstallationDetails;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!Success.class.equals(other != null ? other.getClass() : null)) {
                    return false;
                }
                AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyInstallationStatus.Determined.Success");
                return AbstractC10379bz0.m10859k(this.details, ((Success) other).details);
            }

            public final AdaptyInstallationDetails getDetails() {
                return this.details;
            }

            public int hashCode() {
                return this.details.hashCode();
            }

            public String toString() {
                return "AdaptyInstallationStatusSuccess(details=" + this.details + ")";
            }
        }

        public /* synthetic */ Determined(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Determined() {
            super(null);
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/models/AdaptyInstallationStatus$NotDetermined;", "Lcom/adapty/models/AdaptyInstallationStatus;", "()V", "toString", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class NotDetermined extends AdaptyInstallationStatus {
        public static final NotDetermined INSTANCE = new NotDetermined();

        private NotDetermined() {
            super(null);
        }

        public String toString() {
            return "AdaptyInstallationStatusNotDetermined";
        }
    }

    public /* synthetic */ AdaptyInstallationStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AdaptyInstallationStatus() {
    }
}
