package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpecKt;
import com.adapty.p007ui.internal.p008ui.attributes.HorizontalAlign;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC9028Gz0;
import p000.C6415dA;
import p000.C6548fC;
import p000.C8352wB;
import p000.FB1;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;
import p000.ND1;

@Metadata(m32049d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0014\u001a\u00020\u0010*\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0019\u001a\u00020\u0017*\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/VStackElement;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/ui/element/MultiContainer;", "", "content", "Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;", "align", "", "spacing", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "<init>", "(Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/element/BaseProps;)V", "LbA;", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "", "heightBounded", "renderContent", "(LbA;Lkotlin/jvm/functions/Function1;ZLXB;I)V", "element", "Lh11;", "modifier", "fillModifierForFlexibleColumn", "(LbA;Lcom/adapty/ui/internal/ui/element/UIElement;Lh11;ZLXB;I)Lh11;", "Lkotlin/Function0;", "toComposable", "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "Ljava/util/List;", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;", "getAlign$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;", "Ljava/lang/Float;", "getSpacing$adapty_ui_release", "()Ljava/lang/Float;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "getBaseProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VStackElement implements UIElement, MultiContainer {
    public static final int $stable = 0;
    private final HorizontalAlign align;
    private final BaseProps baseProps;
    private List<? extends UIElement> content;
    private final Float spacing;

    public VStackElement(List<? extends UIElement> list, HorizontalAlign horizontalAlign, Float f, BaseProps baseProps) {
        AbstractC10379bz0.m10865q(list, "content");
        AbstractC10379bz0.m10865q(horizontalAlign, "align");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        this.content = list;
        this.align = horizontalAlign;
        this.spacing = f;
        this.baseProps = baseProps;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC11202h11 fillModifierForFlexibleColumn(InterfaceC1934bA interfaceC1934bA, UIElement uIElement, InterfaceC11202h11 interfaceC11202h11, boolean z, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-296110437);
        int i2 = (i >> 3) & 14;
        Float weight$adapty_ui_release = uIElement.layoutRelevantPropsResolved(c6548fC, i2).getWeight$adapty_ui_release();
        if (weight$adapty_ui_release != null) {
            interfaceC11202h11 = ((C6415dA) interfaceC1934bA).m28785b(interfaceC11202h11, weight$adapty_ui_release.floatValue(), true);
        } else {
            c6548fC.m29338Z(650286021);
            boolean z2 = ElementBaseKt.fillsColumnMainAxisResolved(uIElement, c6548fC, i2) && z;
            c6548fC.m29367p(false);
            if (z2) {
                interfaceC11202h11 = ((C6415dA) interfaceC1934bA).m28785b(interfaceC11202h11, 1.0f, true);
            }
        }
        c6548fC.m29367p(false);
        return interfaceC11202h11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderContent(InterfaceC1934bA interfaceC1934bA, Function1 function1, boolean z, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1364370045);
        if ((i & 14) == 0) {
            i2 = (c6548fC.m29349f(interfaceC1934bA) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c6548fC.m29351g(z) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c6548fC.m29349f(this) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 5851) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            AbstractC9028Gz0.m2871b(DimSpecKt.getLocalParentImposesHeight().mo1432a(Boolean.FALSE), FB1.m2147S(c6548fC, -1973948221, new VStackElement$renderContent$1(this, function1, i3, interfaceC1934bA, z)), c6548fC, 56);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new VStackElement$renderContent$2(this, interfaceC1934bA, function1, z, i);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public boolean anyLayoutVariant(Function1 function1) {
        return UIElement.DefaultImpls.anyLayoutVariant(this, function1);
    }

    /* renamed from: getAlign$adapty_ui_release, reason: from getter */
    public final HorizontalAlign getAlign() {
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

    /* renamed from: getSpacing$adapty_ui_release, reason: from getter */
    public final Float getSpacing() {
        return this.spacing;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps layoutRelevantPropsResolved(InterfaceC1537XB interfaceC1537XB, int i) {
        return UIElement.DefaultImpls.layoutRelevantPropsResolved(this, interfaceC1537XB, i);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposable(Function1 dispatch, InterfaceC11202h11 modifier) {
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        AbstractC10379bz0.m10865q(modifier, "modifier");
        return new C8352wB(new VStackElement$toComposable$1(this, modifier, dispatch), true, 1021064790);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposableInColumn(InterfaceC1934bA interfaceC1934bA, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        return UIElement.DefaultImpls.toComposableInColumn(this, interfaceC1934bA, function1, interfaceC11202h11);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposableInRow(InterfaceC11741kK1 interfaceC11741kK1, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        return UIElement.DefaultImpls.toComposableInRow(this, interfaceC11741kK1, function1, interfaceC11202h11);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.Container
    public List<? extends UIElement> getContent() {
        return this.content;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.Container
    public void setContent(List<? extends UIElement> list) {
        AbstractC10379bz0.m10865q(list, "<set-?>");
        this.content = list;
    }
}
