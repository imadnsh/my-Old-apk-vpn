package com.adapty.p007ui.onboardings.actions;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams;", "", "()V", "Email", "Number", "Text", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Email;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Number;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Text;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AdaptyOnboardingInputParams {
    public static final int $stable = 0;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Email;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams;", "value", "", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Email extends AdaptyOnboardingInputParams {
        public static final int $stable = 0;
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Email(String str) {
            super(null);
            AbstractC10379bz0.m10865q(str, "value");
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }

        public String toString() {
            return AbstractC8323vk.m35203n("Email(value='", this.value, "')");
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Number;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams;", "value", "", "(D)V", "getValue", "()D", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Number extends AdaptyOnboardingInputParams {
        public static final int $stable = 0;
        private final double value;

        public Number(double d) {
            super(null);
            this.value = d;
        }

        public final double getValue() {
            return this.value;
        }

        public String toString() {
            return "Number(value=" + this.value + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams$Text;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams;", "value", "", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Text extends AdaptyOnboardingInputParams {
        public static final int $stable = 0;
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(String str) {
            super(null);
            AbstractC10379bz0.m10865q(str, "value");
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }

        public String toString() {
            return AbstractC8323vk.m35203n("Text(value='", this.value, "')");
        }
    }

    public /* synthetic */ AdaptyOnboardingInputParams(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AdaptyOnboardingInputParams() {
    }
}
