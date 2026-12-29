package com.adapty.p007ui.internal.p008ui.element;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.ModifierKt;
import com.adapty.p007ui.internal.p008ui.attributes.MainAxisBehaviour;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.C10713e11;
import p000.C8352wB;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;

@Metadata(m32049d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B3\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u00182\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u001d¨\u0006,"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/RowElement;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/ui/element/MultiContainer;", "", "content", "", "spacing", "Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;", "width", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "<init>", "(Ljava/util/List;Ljava/lang/Float;Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;Lcom/adapty/ui/internal/ui/element/BaseProps;)V", "", "hasExplicitFillCell", "parentImposesHeight", "Lh11;", "rowCrossAxisModifier", "(ZZ)Lh11;", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "modifier", "Lkotlin/Function0;", "toComposable", "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "Ljava/util/List;", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "Ljava/lang/Float;", "getSpacing$adapty_ui_release", "()Ljava/lang/Float;", "Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;", "getWidth$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/MainAxisBehaviour;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "getBaseProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "Lcom/adapty/ui/internal/ui/element/GridItem;", "getItems$adapty_ui_release", "items", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RowElement implements UIElement, MultiContainer {
    public static final int $stable = 0;
    private final BaseProps baseProps;
    private List<? extends UIElement> content;
    private final Float spacing;
    private final MainAxisBehaviour width;

    public RowElement(List<? extends UIElement> list, Float f, MainAxisBehaviour mainAxisBehaviour, BaseProps baseProps) {
        AbstractC10379bz0.m10865q(list, "content");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        this.content = list;
        this.spacing = f;
        this.width = mainAxisBehaviour;
        this.baseProps = baseProps;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC11202h11 rowCrossAxisModifier(boolean hasExplicitFillCell, boolean parentImposesHeight) {
        C10713e11 c10713e11 = C10713e11.f43760a;
        return (hasExplicitFillCell && parentImposesHeight) ? ModifierKt.fillBoundedHeightOrIntrinsic(c10713e11) : hasExplicitFillCell ? ModifierKt.intrinsicHeightOrHug(c10713e11) : parentImposesHeight ? AbstractC1783b.m9424c(c10713e11, 1.0f) : c10713e11;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public boolean anyLayoutVariant(Function1 function1) {
        return UIElement.DefaultImpls.anyLayoutVariant(this, function1);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getBaseProps() {
        return this.baseProps;
    }

    public final List<GridItem> getItems$adapty_ui_release() {
        List<? extends UIElement> content = getContent();
        ArrayList arrayList = new ArrayList();
        for (Object obj : content) {
            if (obj instanceof GridItem) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getLayoutRelevantProps() {
        return UIElement.DefaultImpls.getLayoutRelevantProps(this);
    }

    /* renamed from: getSpacing$adapty_ui_release, reason: from getter */
    public final Float getSpacing() {
        return this.spacing;
    }

    /* renamed from: getWidth$adapty_ui_release, reason: from getter */
    public final MainAxisBehaviour getWidth() {
        return this.width;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps layoutRelevantPropsResolved(InterfaceC1537XB interfaceC1537XB, int i) {
        return UIElement.DefaultImpls.layoutRelevantPropsResolved(this, interfaceC1537XB, i);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposable(Function1 dispatch, InterfaceC11202h11 modifier) {
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        AbstractC10379bz0.m10865q(modifier, "modifier");
        return new C8352wB(new RowElement$toComposable$1(this, modifier, dispatch), true, -49736696);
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
