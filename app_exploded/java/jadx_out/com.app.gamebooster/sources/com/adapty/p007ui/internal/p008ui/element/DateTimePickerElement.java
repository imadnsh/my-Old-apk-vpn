package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.attributes.DateTime;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C8352wB;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;

@Metadata(m32049d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001:\u0002-.BG\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00172\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b&\u0010%R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b+\u0010,¨\u0006/"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;", "kind", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "value", "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;", "components", "Lcom/adapty/ui/internal/ui/attributes/DateTime;", "minDate", "maxDate", "Lcom/adapty/ui/internal/utils/VisualValue;", C5126m4.i.f35949V, "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "<init>", "(Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;Lcom/adapty/ui/internal/ui/attributes/DateTime;Lcom/adapty/ui/internal/ui/attributes/DateTime;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/element/BaseProps;)V", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Lh11;", "modifier", "Lkotlin/Function0;", "toComposable", "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;", "getKind$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "getValue$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/TwoWayBinding;", "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;", "getComponents$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;", "Lcom/adapty/ui/internal/ui/attributes/DateTime;", "getMinDate$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/DateTime;", "getMaxDate$adapty_ui_release", "Lcom/adapty/ui/internal/utils/VisualValue;", "getColor$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/VisualValue;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "getBaseProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "Components", "Kind", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DateTimePickerElement implements UIElement {
    public static final int $stable = 0;
    private final BaseProps baseProps;
    private final VisualValue color;
    private final Components components;
    private final Kind kind;
    private final DateTime maxDate;
    private final DateTime minDate;
    private final TwoWayBinding value;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\n"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;", "", "date", "", "hourAndMinute", "(ZZ)V", "getDate", "()Z", "getHourAndMinute", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Components {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Components Default = new Components(true, true);
        private final boolean date;
        private final boolean hourAndMinute;

        @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components$Companion;", "", "()V", "Default", "Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;", "getDefault", "()Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Components;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Components getDefault() {
                return Components.Default;
            }

            private Companion() {
            }
        }

        public Components(boolean z, boolean z2) {
            this.date = z;
            this.hourAndMinute = z2;
        }

        public final boolean getDate() {
            return this.date;
        }

        public final boolean getHourAndMinute() {
            return this.hourAndMinute;
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/DateTimePickerElement$Kind;", "", "(Ljava/lang/String;I)V", "Compact", "Wheel", "Graphical", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public enum Kind {
        Compact,
        Wheel,
        Graphical
    }

    public DateTimePickerElement(Kind kind, TwoWayBinding twoWayBinding, Components components, DateTime dateTime, DateTime dateTime2, VisualValue visualValue, BaseProps baseProps) {
        AbstractC10379bz0.m10865q(kind, "kind");
        AbstractC10379bz0.m10865q(twoWayBinding, "value");
        AbstractC10379bz0.m10865q(components, "components");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        this.kind = kind;
        this.value = twoWayBinding;
        this.components = components;
        this.minDate = dateTime;
        this.maxDate = dateTime2;
        this.color = visualValue;
        this.baseProps = baseProps;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public boolean anyLayoutVariant(Function1 function1) {
        return UIElement.DefaultImpls.anyLayoutVariant(this, function1);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getBaseProps() {
        return this.baseProps;
    }

    /* renamed from: getColor$adapty_ui_release, reason: from getter */
    public final VisualValue getColor() {
        return this.color;
    }

    /* renamed from: getComponents$adapty_ui_release, reason: from getter */
    public final Components getComponents() {
        return this.components;
    }

    /* renamed from: getKind$adapty_ui_release, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getLayoutRelevantProps() {
        return UIElement.DefaultImpls.getLayoutRelevantProps(this);
    }

    /* renamed from: getMaxDate$adapty_ui_release, reason: from getter */
    public final DateTime getMaxDate() {
        return this.maxDate;
    }

    /* renamed from: getMinDate$adapty_ui_release, reason: from getter */
    public final DateTime getMinDate() {
        return this.minDate;
    }

    /* renamed from: getValue$adapty_ui_release, reason: from getter */
    public final TwoWayBinding getValue() {
        return this.value;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps layoutRelevantPropsResolved(InterfaceC1537XB interfaceC1537XB, int i) {
        return UIElement.DefaultImpls.layoutRelevantPropsResolved(this, interfaceC1537XB, i);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposable(Function1 dispatch, InterfaceC11202h11 modifier) {
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        AbstractC10379bz0.m10865q(modifier, "modifier");
        return new C8352wB(new DateTimePickerElement$toComposable$1(this, dispatch, modifier), true, -1155391946);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposableInColumn(InterfaceC1934bA interfaceC1934bA, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        return UIElement.DefaultImpls.toComposableInColumn(this, interfaceC1934bA, function1, interfaceC11202h11);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposableInRow(InterfaceC11741kK1 interfaceC11741kK1, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        return UIElement.DefaultImpls.toComposableInRow(this, interfaceC11741kK1, function1, interfaceC11202h11);
    }
}
