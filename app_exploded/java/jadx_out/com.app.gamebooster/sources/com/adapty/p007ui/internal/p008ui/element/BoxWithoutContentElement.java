package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.attributes.Align;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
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

@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/BoxWithoutContentElement;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/ui/attributes/Align;", "align", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "<init>", "(Lcom/adapty/ui/internal/ui/attributes/Align;Lcom/adapty/ui/internal/ui/element/BaseProps;)V", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Lh11;", "modifier", "Lkotlin/Function0;", "toComposable", "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "Lcom/adapty/ui/internal/ui/attributes/Align;", "getAlign$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Align;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "getBaseProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BoxWithoutContentElement implements UIElement {
    public static final int $stable = 0;
    private final Align align;
    private final BaseProps baseProps;

    public BoxWithoutContentElement(Align align, BaseProps baseProps) {
        AbstractC10379bz0.m10865q(align, "align");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        this.align = align;
        this.baseProps = baseProps;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public boolean anyLayoutVariant(Function1 function1) {
        return UIElement.DefaultImpls.anyLayoutVariant(this, function1);
    }

    /* renamed from: getAlign$adapty_ui_release, reason: from getter */
    public final Align getAlign() {
        return this.align;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getBaseProps() {
        return this.baseProps;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getLayoutRelevantProps() {
        return UIElement.DefaultImpls.getLayoutRelevantProps(this);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps layoutRelevantPropsResolved(InterfaceC1537XB interfaceC1537XB, int i) {
        return UIElement.DefaultImpls.layoutRelevantPropsResolved(this, interfaceC1537XB, i);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposable(Function1 dispatch, InterfaceC11202h11 modifier) {
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        AbstractC10379bz0.m10865q(modifier, "modifier");
        return new C8352wB(new BoxWithoutContentElement$toComposable$1(this, modifier), true, -332202484);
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
