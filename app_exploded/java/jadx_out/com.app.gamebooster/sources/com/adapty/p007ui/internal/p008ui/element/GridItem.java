package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.attributes.Align;
import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpecKt;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC9028Gz0;
import p000.C11021fv1;
import p000.C6548fC;
import p000.C8352wB;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;
import p000.ND1;
import p000.Uv2;
import p000.XO0;

@Metadata(m32049d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B3\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0001\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00120\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020\u001c2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00120\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020\u001f2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00120\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b \u0010!R\"\u0010\u0007\u001a\u00020\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/GridItem;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/ui/element/SingleContainer;", "Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;", "dimAxis", "Lcom/adapty/ui/internal/ui/attributes/DimSpec;", "sideSpec", "content", "Lcom/adapty/ui/internal/ui/attributes/Align;", "align", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "<init>", "(Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;Lcom/adapty/ui/internal/ui/attributes/DimSpec;Lcom/adapty/ui/internal/ui/element/UIElement;Lcom/adapty/ui/internal/ui/attributes/Align;Lcom/adapty/ui/internal/ui/element/BaseProps;)V", "", "horizontal", "vertical", "Lkotlin/Function0;", "LTi2;", "provideOverflowAnchors", "(ZZLkotlin/jvm/functions/Function2;LXB;I)V", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "dispatch", "Lh11;", "modifier", "toComposable", "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "LbA;", "toComposableInColumn", "(LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "LkK1;", "toComposableInRow", "(LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "getContent", "()Lcom/adapty/ui/internal/ui/element/UIElement;", "setContent", "(Lcom/adapty/ui/internal/ui/element/UIElement;)V", "Lcom/adapty/ui/internal/ui/attributes/Align;", "getAlign$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Align;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "getBaseProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class GridItem implements UIElement, SingleContainer {
    public static final int $stable = 0;
    private final Align align;
    private final BaseProps baseProps;
    private UIElement content;

    public GridItem(DimSpec.Axis axis, DimSpec dimSpec, UIElement uIElement, Align align, BaseProps baseProps) {
        AbstractC10379bz0.m10865q(axis, "dimAxis");
        AbstractC10379bz0.m10865q(uIElement, "content");
        AbstractC10379bz0.m10865q(align, "align");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        this.content = uIElement;
        this.align = align;
        this.baseProps = axis == DimSpec.Axis.X ? BaseProps.copy$default(baseProps, dimSpec, null, null, null, null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, null, null, null, null, 4094, null) : BaseProps.copy$default(baseProps, null, dimSpec, null, null, null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, null, null, null, null, 4093, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void provideOverflowAnchors(boolean z, boolean z2, Function2 function2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1736659432);
        if ((i & 14) == 0) {
            i2 = (c6548fC.m29351g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c6548fC.m29351g(z2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c6548fC.m29353h(function2) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c6548fC.m29349f(this) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            XO0 m7534x = Uv2.m7534x();
            m7534x.add(DimSpecKt.getLocalParentImposesHeight().mo1432a(Boolean.TRUE));
            if (z) {
                m7534x.add(AlignKt.getLocalOverflowAnchorHorizontal().mo1432a(AlignKt.toComposeHorizontalAlignment(this.align)));
            }
            if (z2) {
                m7534x.add(AlignKt.getLocalOverflowAnchorVertical().mo1432a(AlignKt.toComposeVerticalAlignment(this.align)));
            }
            C11021fv1[] c11021fv1Arr = (C11021fv1[]) Uv2.m7518n(m7534x).toArray(new C11021fv1[0]);
            AbstractC9028Gz0.m2873c((C11021fv1[]) Arrays.copyOf(c11021fv1Arr, c11021fv1Arr.length), function2, c6548fC, ((i2 >> 3) & 112) | 8);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new GridItem$provideOverflowAnchors$1(this, z, z2, function2, i);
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
        return new C8352wB(new GridItem$toComposable$1(this, modifier, dispatch), true, -1400635750);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposableInColumn(InterfaceC1934bA interfaceC1934bA, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        AbstractC10379bz0.m10865q(interfaceC1934bA, "<this>");
        AbstractC10379bz0.m10865q(function1, "dispatch");
        AbstractC10379bz0.m10865q(interfaceC11202h11, "modifier");
        return new C8352wB(new GridItem$toComposableInColumn$1(this, interfaceC11202h11, function1, interfaceC1934bA), true, 2028188111);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposableInRow(InterfaceC11741kK1 interfaceC11741kK1, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        AbstractC10379bz0.m10865q(interfaceC11741kK1, "<this>");
        AbstractC10379bz0.m10865q(function1, "dispatch");
        AbstractC10379bz0.m10865q(interfaceC11202h11, "modifier");
        return new C8352wB(new GridItem$toComposableInRow$1(this, interfaceC11202h11, interfaceC11741kK1, function1), true, 1777813737);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.adapty.p007ui.internal.p008ui.element.Container
    public UIElement getContent() {
        return this.content;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.Container
    public void setContent(UIElement uIElement) {
        AbstractC10379bz0.m10865q(uIElement, "<set-?>");
        this.content = uIElement;
    }
}
