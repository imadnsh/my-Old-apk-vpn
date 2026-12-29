package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.attributes.Shape;
import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.C8352wB;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;

@Metadata(m32049d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0007\u0018\u00002\u00020\u0001Bc\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u001d2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b2\u00101R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u00103\u001a\u0004\b4\u00105R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u00106\u001a\u0004\b7\u00108R\u001a\u0010\u0014\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u00109\u001a\u0004\b:\u0010;¨\u0006<"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/WheelPickerElement;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "value", "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;", "dataSource", "", "itemHeightDp", "", "visibleItems", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "textAttributes", "Lcom/adapty/ui/internal/utils/VisualValue;", "selectedColor", "indicatorColor", "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "indicatorCornerRadius", "Lcom/adapty/ui/internal/text/StringId;", "stringId", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "<init>", "(Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;FILcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseProps;)V", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Lh11;", "modifier", "Lkotlin/Function0;", "toComposable", "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "getValue$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/TwoWayBinding;", "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;", "getDataSource$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;", "F", "getItemHeightDp$adapty_ui_release", "()F", "I", "getVisibleItems$adapty_ui_release", "()I", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "getTextAttributes$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "Lcom/adapty/ui/internal/utils/VisualValue;", "getSelectedColor$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/VisualValue;", "getIndicatorColor$adapty_ui_release", "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "getIndicatorCornerRadius$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "Lcom/adapty/ui/internal/text/StringId;", "getStringId$adapty_ui_release", "()Lcom/adapty/ui/internal/text/StringId;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "getBaseProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WheelPickerElement implements UIElement {
    public static final int $stable = 0;
    private final BaseProps baseProps;
    private final WheelPickerDataSource dataSource;
    private final VisualValue indicatorColor;
    private final Shape.CornerRadius indicatorCornerRadius;
    private final float itemHeightDp;
    private final VisualValue selectedColor;
    private final StringId stringId;
    private final BaseTextElement.Attributes textAttributes;
    private final TwoWayBinding value;
    private final int visibleItems;

    public WheelPickerElement(TwoWayBinding twoWayBinding, WheelPickerDataSource wheelPickerDataSource, float f, int i, BaseTextElement.Attributes attributes, VisualValue visualValue, VisualValue visualValue2, Shape.CornerRadius cornerRadius, StringId stringId, BaseProps baseProps) {
        AbstractC10379bz0.m10865q(twoWayBinding, "value");
        AbstractC10379bz0.m10865q(wheelPickerDataSource, "dataSource");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        this.value = twoWayBinding;
        this.dataSource = wheelPickerDataSource;
        this.itemHeightDp = f;
        this.visibleItems = i;
        this.textAttributes = attributes;
        this.selectedColor = visualValue;
        this.indicatorColor = visualValue2;
        this.indicatorCornerRadius = cornerRadius;
        this.stringId = stringId;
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

    /* renamed from: getDataSource$adapty_ui_release, reason: from getter */
    public final WheelPickerDataSource getDataSource() {
        return this.dataSource;
    }

    /* renamed from: getIndicatorColor$adapty_ui_release, reason: from getter */
    public final VisualValue getIndicatorColor() {
        return this.indicatorColor;
    }

    /* renamed from: getIndicatorCornerRadius$adapty_ui_release, reason: from getter */
    public final Shape.CornerRadius getIndicatorCornerRadius() {
        return this.indicatorCornerRadius;
    }

    /* renamed from: getItemHeightDp$adapty_ui_release, reason: from getter */
    public final float getItemHeightDp() {
        return this.itemHeightDp;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getLayoutRelevantProps() {
        return UIElement.DefaultImpls.getLayoutRelevantProps(this);
    }

    /* renamed from: getSelectedColor$adapty_ui_release, reason: from getter */
    public final VisualValue getSelectedColor() {
        return this.selectedColor;
    }

    /* renamed from: getStringId$adapty_ui_release, reason: from getter */
    public final StringId getStringId() {
        return this.stringId;
    }

    /* renamed from: getTextAttributes$adapty_ui_release, reason: from getter */
    public final BaseTextElement.Attributes getTextAttributes() {
        return this.textAttributes;
    }

    /* renamed from: getValue$adapty_ui_release, reason: from getter */
    public final TwoWayBinding getValue() {
        return this.value;
    }

    /* renamed from: getVisibleItems$adapty_ui_release, reason: from getter */
    public final int getVisibleItems() {
        return this.visibleItems;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps layoutRelevantPropsResolved(InterfaceC1537XB interfaceC1537XB, int i) {
        return UIElement.DefaultImpls.layoutRelevantPropsResolved(this, interfaceC1537XB, i);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposable(Function1 dispatch, InterfaceC11202h11 modifier) {
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        AbstractC10379bz0.m10865q(modifier, "modifier");
        return new C8352wB(new WheelPickerElement$toComposable$1(this, dispatch, modifier), true, 182451494);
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
