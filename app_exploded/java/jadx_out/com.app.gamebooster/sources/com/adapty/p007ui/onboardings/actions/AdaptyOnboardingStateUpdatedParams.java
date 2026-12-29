package com.adapty.p007ui.onboardings.actions;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams;", "", "()V", "DatePicker", "Input", "MultiSelect", "Select", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$DatePicker;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Input;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$MultiSelect;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Select;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AdaptyOnboardingStateUpdatedParams {
    public static final int $stable = 0;

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$DatePicker;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams;", "params", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingDatePickerParams;", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingDatePickerParams;)V", "getParams", "()Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingDatePickerParams;", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class DatePicker extends AdaptyOnboardingStateUpdatedParams {
        public static final int $stable = 0;
        private final AdaptyOnboardingDatePickerParams params;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DatePicker(AdaptyOnboardingDatePickerParams adaptyOnboardingDatePickerParams) {
            super(null);
            AbstractC10379bz0.m10865q(adaptyOnboardingDatePickerParams, "params");
            this.params = adaptyOnboardingDatePickerParams;
        }

        public final AdaptyOnboardingDatePickerParams getParams() {
            return this.params;
        }

        public String toString() {
            return "DatePicker(params=" + this.params + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Input;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams;", "params", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams;", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams;)V", "getParams", "()Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingInputParams;", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Input extends AdaptyOnboardingStateUpdatedParams {
        public static final int $stable = 0;
        private final AdaptyOnboardingInputParams params;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Input(AdaptyOnboardingInputParams adaptyOnboardingInputParams) {
            super(null);
            AbstractC10379bz0.m10865q(adaptyOnboardingInputParams, "params");
            this.params = adaptyOnboardingInputParams;
        }

        public final AdaptyOnboardingInputParams getParams() {
            return this.params;
        }

        public String toString() {
            return "Input(params=" + this.params + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, m32050d2 = {"Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$MultiSelect;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams;", "params", "", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;", "(Ljava/util/Collection;)V", "getParams", "()Ljava/util/Collection;", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class MultiSelect extends AdaptyOnboardingStateUpdatedParams {
        public static final int $stable = 8;
        private final Collection<AdaptyOnboardingSelectParams> params;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultiSelect(Collection<AdaptyOnboardingSelectParams> collection) {
            super(null);
            AbstractC10379bz0.m10865q(collection, "params");
            this.params = collection;
        }

        public final Collection<AdaptyOnboardingSelectParams> getParams() {
            return this.params;
        }

        public String toString() {
            return "MultiSelect(params=" + this.params + ")";
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams$Select;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams;", "params", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;)V", "getParams", "()Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Select extends AdaptyOnboardingStateUpdatedParams {
        public static final int $stable = 0;
        private final AdaptyOnboardingSelectParams params;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Select(AdaptyOnboardingSelectParams adaptyOnboardingSelectParams) {
            super(null);
            AbstractC10379bz0.m10865q(adaptyOnboardingSelectParams, "params");
            this.params = adaptyOnboardingSelectParams;
        }

        public final AdaptyOnboardingSelectParams getParams() {
            return this.params;
        }

        public String toString() {
            return "Select(params=" + this.params + ")";
        }
    }

    public /* synthetic */ AdaptyOnboardingStateUpdatedParams(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AdaptyOnboardingStateUpdatedParams() {
    }
}
