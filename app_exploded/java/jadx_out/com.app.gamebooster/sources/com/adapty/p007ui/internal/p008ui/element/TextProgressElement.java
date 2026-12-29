package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.attributes.Interpolator;
import com.adapty.p007ui.internal.p008ui.attributes.TextAlign;
import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.utils.OneWayBinding;
import com.applovin.sdk.AppLovinMediationProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.C8352wB;
import p000.InterfaceC11202h11;

@Metadata(m32049d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001:\u00029:Bg\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0 2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\b\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b,\u0010+R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\f\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b1\u00102R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u00103\u001a\u0004\b4\u00105R\u001a\u0010\u0011\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u00106\u001a\u0004\b7\u00108¨\u0006;"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/TextProgressElement;", "Lcom/adapty/ui/internal/ui/element/BaseTextElement;", "Lcom/adapty/ui/internal/utils/OneWayBinding;", "value", "", "durationMillis", "", "min", AppLovinMediationProvider.MAX, "", "skipAnimationOnOverflow", "Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "interpolator", "", "Lcom/adapty/ui/internal/ui/element/Action;", "actions", "Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;", "format", "Lcom/adapty/ui/internal/ui/attributes/TextAlign;", "textAlign", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "attributes", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "<init>", "(Lcom/adapty/ui/internal/utils/OneWayBinding;IFFZLcom/adapty/ui/internal/ui/attributes/Interpolator;Ljava/util/List;Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/BaseProps;)V", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Lh11;", "modifier", "Lkotlin/Function0;", "toComposable", "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "Lcom/adapty/ui/internal/utils/OneWayBinding;", "getValue$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/OneWayBinding;", "I", "getDurationMillis$adapty_ui_release", "()I", "F", "getMin$adapty_ui_release", "()F", "getMax$adapty_ui_release", "Z", "getSkipAnimationOnOverflow$adapty_ui_release", "()Z", "Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "getInterpolator$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "Ljava/util/List;", "getActions$adapty_ui_release", "()Ljava/util/List;", "Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;", "getFormat$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;", "Format", "FormatItem", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TextProgressElement extends BaseTextElement {
    public static final int $stable = 0;
    private final List<Action> actions;
    private final int durationMillis;
    private final Format format;
    private final Interpolator interpolator;
    private final float max;
    private final float min;
    private final boolean skipAnimationOnOverflow;
    private final OneWayBinding value;

    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/TextProgressElement$Format;", "", "formatItemsDesc", "", "Lcom/adapty/ui/internal/ui/element/TextProgressElement$FormatItem;", "(Ljava/util/List;)V", "getFormatItemsDesc", "()Ljava/util/List;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Format {
        private final List<FormatItem> formatItemsDesc;

        public Format(List<FormatItem> list) {
            AbstractC10379bz0.m10865q(list, "formatItemsDesc");
            this.formatItemsDesc = list;
        }

        public final List<FormatItem> getFormatItemsDesc() {
            return this.formatItemsDesc;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/TextProgressElement$FormatItem;", "", "fromValue", "", "stringId", "Lcom/adapty/ui/internal/text/StringId;", "(DLcom/adapty/ui/internal/text/StringId;)V", "getFromValue", "()D", "getStringId", "()Lcom/adapty/ui/internal/text/StringId;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class FormatItem {
        private final double fromValue;
        private final StringId stringId;

        public FormatItem(double d, StringId stringId) {
            AbstractC10379bz0.m10865q(stringId, "stringId");
            this.fromValue = d;
            this.stringId = stringId;
        }

        public final double getFromValue() {
            return this.fromValue;
        }

        public final StringId getStringId() {
            return this.stringId;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextProgressElement(OneWayBinding oneWayBinding, int i, float f, float f2, boolean z, Interpolator interpolator, List<Action> list, Format format, TextAlign textAlign, BaseTextElement.Attributes attributes, BaseProps baseProps) {
        super(textAlign, attributes, baseProps);
        AbstractC10379bz0.m10865q(oneWayBinding, "value");
        AbstractC10379bz0.m10865q(interpolator, "interpolator");
        AbstractC10379bz0.m10865q(list, "actions");
        AbstractC10379bz0.m10865q(format, "format");
        AbstractC10379bz0.m10865q(textAlign, "textAlign");
        AbstractC10379bz0.m10865q(attributes, "attributes");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        this.value = oneWayBinding;
        this.durationMillis = i;
        this.min = f;
        this.max = f2;
        this.skipAnimationOnOverflow = z;
        this.interpolator = interpolator;
        this.actions = list;
        this.format = format;
    }

    public final List<Action> getActions$adapty_ui_release() {
        return this.actions;
    }

    /* renamed from: getDurationMillis$adapty_ui_release, reason: from getter */
    public final int getDurationMillis() {
        return this.durationMillis;
    }

    /* renamed from: getFormat$adapty_ui_release, reason: from getter */
    public final Format getFormat() {
        return this.format;
    }

    /* renamed from: getInterpolator$adapty_ui_release, reason: from getter */
    public final Interpolator getInterpolator() {
        return this.interpolator;
    }

    /* renamed from: getMax$adapty_ui_release, reason: from getter */
    public final float getMax() {
        return this.max;
    }

    /* renamed from: getMin$adapty_ui_release, reason: from getter */
    public final float getMin() {
        return this.min;
    }

    /* renamed from: getSkipAnimationOnOverflow$adapty_ui_release, reason: from getter */
    public final boolean getSkipAnimationOnOverflow() {
        return this.skipAnimationOnOverflow;
    }

    /* renamed from: getValue$adapty_ui_release, reason: from getter */
    public final OneWayBinding getValue() {
        return this.value;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposable(Function1 dispatch, InterfaceC11202h11 modifier) {
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        AbstractC10379bz0.m10865q(modifier, "modifier");
        return new C8352wB(new TextProgressElement$toComposable$1(this, dispatch, modifier), true, -219618538);
    }
}
