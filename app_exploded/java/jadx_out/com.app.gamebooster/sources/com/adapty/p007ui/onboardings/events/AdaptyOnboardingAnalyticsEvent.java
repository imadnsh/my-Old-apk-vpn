package com.adapty.p007ui.onboardings.events;

import com.adapty.p007ui.onboardings.AdaptyOnboardingMetaParams;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0007\b\t\n\u000b\f\r\u000e\u000fB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\t\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "", "meta", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V", "getMeta", "()Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "OnboardingCompleted", "OnboardingStarted", "ProductsScreenPresented", "RegistrationScreenPresented", "ScreenCompleted", "ScreenPresented", "SecondScreenPresented", "Unknown", "UserEmailCollected", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$OnboardingCompleted;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$OnboardingStarted;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ProductsScreenPresented;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$RegistrationScreenPresented;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ScreenCompleted;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ScreenPresented;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$SecondScreenPresented;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$Unknown;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$UserEmailCollected;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AdaptyOnboardingAnalyticsEvent {
    public static final int $stable = 0;
    private final AdaptyOnboardingMetaParams meta;

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$OnboardingCompleted;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "meta", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class OnboardingCompleted extends AdaptyOnboardingAnalyticsEvent {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnboardingCompleted(AdaptyOnboardingMetaParams adaptyOnboardingMetaParams) {
            super(adaptyOnboardingMetaParams, null);
            AbstractC10379bz0.m10865q(adaptyOnboardingMetaParams, "meta");
        }

        public String toString() {
            return "OnboardingCompleted(meta=" + getMeta() + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$OnboardingStarted;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "meta", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class OnboardingStarted extends AdaptyOnboardingAnalyticsEvent {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnboardingStarted(AdaptyOnboardingMetaParams adaptyOnboardingMetaParams) {
            super(adaptyOnboardingMetaParams, null);
            AbstractC10379bz0.m10865q(adaptyOnboardingMetaParams, "meta");
        }

        public String toString() {
            return "OnboardingStarted(meta=" + getMeta() + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ProductsScreenPresented;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "meta", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ProductsScreenPresented extends AdaptyOnboardingAnalyticsEvent {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductsScreenPresented(AdaptyOnboardingMetaParams adaptyOnboardingMetaParams) {
            super(adaptyOnboardingMetaParams, null);
            AbstractC10379bz0.m10865q(adaptyOnboardingMetaParams, "meta");
        }

        public String toString() {
            return "ProductsScreenPresented(meta=" + getMeta() + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$RegistrationScreenPresented;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "meta", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class RegistrationScreenPresented extends AdaptyOnboardingAnalyticsEvent {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RegistrationScreenPresented(AdaptyOnboardingMetaParams adaptyOnboardingMetaParams) {
            super(adaptyOnboardingMetaParams, null);
            AbstractC10379bz0.m10865q(adaptyOnboardingMetaParams, "meta");
        }

        public String toString() {
            return "RegistrationScreenPresented(meta=" + getMeta() + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\u0005H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\f"}, m32050d2 = {"Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ScreenCompleted;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "meta", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "elementId", "", "reply", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;Ljava/lang/String;Ljava/lang/String;)V", "getElementId", "()Ljava/lang/String;", "getReply", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ScreenCompleted extends AdaptyOnboardingAnalyticsEvent {
        public static final int $stable = 0;
        private final String elementId;
        private final String reply;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScreenCompleted(AdaptyOnboardingMetaParams adaptyOnboardingMetaParams, String str, String str2) {
            super(adaptyOnboardingMetaParams, null);
            AbstractC10379bz0.m10865q(adaptyOnboardingMetaParams, "meta");
            this.elementId = str;
            this.reply = str2;
        }

        public final String getElementId() {
            return this.elementId;
        }

        public final String getReply() {
            return this.reply;
        }

        public String toString() {
            AdaptyOnboardingMetaParams meta = getMeta();
            String str = this.elementId;
            String str2 = this.reply;
            StringBuilder sb = new StringBuilder("ScreenCompleted(meta=");
            sb.append(meta);
            sb.append(", elementId=");
            sb.append(str);
            sb.append(", reply=");
            return AbstractC0804Lz.m4595l(str2, ")", sb);
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$ScreenPresented;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "meta", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ScreenPresented extends AdaptyOnboardingAnalyticsEvent {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScreenPresented(AdaptyOnboardingMetaParams adaptyOnboardingMetaParams) {
            super(adaptyOnboardingMetaParams, null);
            AbstractC10379bz0.m10865q(adaptyOnboardingMetaParams, "meta");
        }

        public String toString() {
            return "ScreenPresented(meta=" + getMeta() + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$SecondScreenPresented;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "meta", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class SecondScreenPresented extends AdaptyOnboardingAnalyticsEvent {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SecondScreenPresented(AdaptyOnboardingMetaParams adaptyOnboardingMetaParams) {
            super(adaptyOnboardingMetaParams, null);
            AbstractC10379bz0.m10865q(adaptyOnboardingMetaParams, "meta");
        }

        public String toString() {
            return "SecondScreenPresented(meta=" + getMeta() + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\u0005H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m32050d2 = {"Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$Unknown;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "meta", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "name", "", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Unknown extends AdaptyOnboardingAnalyticsEvent {
        public static final int $stable = 0;
        private final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unknown(AdaptyOnboardingMetaParams adaptyOnboardingMetaParams, String str) {
            super(adaptyOnboardingMetaParams, null);
            AbstractC10379bz0.m10865q(adaptyOnboardingMetaParams, "meta");
            AbstractC10379bz0.m10865q(str, "name");
            this.name = str;
        }

        public final String getName() {
            return this.name;
        }

        public String toString() {
            return "Unknown(meta=" + getMeta() + ", name='" + this.name + "')";
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent$UserEmailCollected;", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "meta", "Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;)V", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class UserEmailCollected extends AdaptyOnboardingAnalyticsEvent {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserEmailCollected(AdaptyOnboardingMetaParams adaptyOnboardingMetaParams) {
            super(adaptyOnboardingMetaParams, null);
            AbstractC10379bz0.m10865q(adaptyOnboardingMetaParams, "meta");
        }

        public String toString() {
            return "UserEmailCollected(meta=" + getMeta() + ")";
        }
    }

    public /* synthetic */ AdaptyOnboardingAnalyticsEvent(AdaptyOnboardingMetaParams adaptyOnboardingMetaParams, DefaultConstructorMarker defaultConstructorMarker) {
        this(adaptyOnboardingMetaParams);
    }

    public final AdaptyOnboardingMetaParams getMeta() {
        return this.meta;
    }

    private AdaptyOnboardingAnalyticsEvent(AdaptyOnboardingMetaParams adaptyOnboardingMetaParams) {
        this.meta = adaptyOnboardingMetaParams;
    }
}
