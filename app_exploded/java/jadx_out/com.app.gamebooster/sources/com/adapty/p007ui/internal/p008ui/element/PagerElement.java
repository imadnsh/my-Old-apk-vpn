package com.adapty.p007ui.internal.p008ui.element;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.ModifierKt;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.ZeroIntrinsicsModifier;
import com.adapty.p007ui.internal.p008ui.attributes.ComposeFill;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.DimUnit;
import com.adapty.p007ui.internal.p008ui.attributes.DimUnitKt;
import com.adapty.p007ui.internal.p008ui.attributes.EdgeEntities;
import com.adapty.p007ui.internal.p008ui.attributes.EdgeEntitiesKt;
import com.adapty.p007ui.internal.p008ui.attributes.InteractionBehavior;
import com.adapty.p007ui.internal.p008ui.attributes.PageSize;
import com.adapty.p007ui.internal.p008ui.attributes.PagerAnimation;
import com.adapty.p007ui.internal.p008ui.attributes.PagerIndicator;
import com.adapty.p007ui.internal.p008ui.attributes.VerticalAlign;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.script.StateAccessor;
import com.adapty.p007ui.internal.script.StateHandlerKt;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0492HP;
import p000.AbstractC10025Zk1;
import p000.AbstractC1010P8;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC11621je0;
import p000.AbstractC12602pe0;
import p000.AbstractC1609YI;
import p000.AbstractC9028Gz0;
import p000.AbstractC9917Xk1;
import p000.C0184Cn;
import p000.C0250Dn;
import p000.C0432GV;
import p000.C10713e11;
import p000.C10987fk0;
import p000.C13167t31;
import p000.C13273tk1;
import p000.C13762wk1;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C6730i;
import p000.C7887pP;
import p000.C8106sW;
import p000.C8352wB;
import p000.C90;
import p000.Cg2;
import p000.FB1;
import p000.GD0;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC13254te0;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;
import p000.ND1;
import p000.PH1;
import p000.V31;

@Metadata(m32049d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\"\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002Bi\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001e2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J+\u0010!\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b!\u0010\"J_\u0010+\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b)\u0010*JG\u0010/\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001eH\u0082@ø\u0001\u0001¢\u0006\u0004\b/\u00100J/\u00105\u001a\u00020\u001a*\u00020&2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u0010-\u001a\u00020,H\u0082@ø\u0001\u0001¢\u0006\u0004\b5\u00106J7\u0010:\u001a\u00020\u001a*\u00020&2\u0006\u00107\u001a\u0002012\u0006\u00108\u001a\u0002032\u0006\u00109\u001a\u0002032\u0006\u0010-\u001a\u00020,H\u0082@ø\u0001\u0001¢\u0006\u0004\b:\u0010;J)\u0010=\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020&2\u0006\u0010<\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b=\u0010>J!\u0010A\u001a\u00020\u001a2\b\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\bA\u0010BR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010\u0005\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010C\u001a\u0004\bF\u0010ER\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010G\u001a\u0004\bH\u0010IR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010J\u001a\u0004\bK\u0010LR(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010R\u001a\u0004\bS\u0010TR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010U\u001a\u0004\bV\u0010WR\u001a\u0010\u0011\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010X\u001a\u0004\bY\u0010ZR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010[\u001a\u0004\b\\\u0010]R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010^\u001a\u0004\b_\u0010`\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006a"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/PagerElement;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/ui/element/MultiContainer;", "Lcom/adapty/ui/internal/ui/attributes/PageSize;", "pageWidth", "pageHeight", "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;", "pagePadding", "", "spacing", "", "content", "Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;", "pagerIndicator", "Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;", "animation", "Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;", "interactionBehavior", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "pageIndex", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "<init>", "(Lcom/adapty/ui/internal/ui/attributes/PageSize;Lcom/adapty/ui/internal/ui/attributes/PageSize;Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;Ljava/lang/Float;Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/ui/element/BaseProps;)V", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Lh11;", "modifier", "Lkotlin/Function0;", "toComposable", "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "renderPagerInternal", "(Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V", "LGV;", "maxAvailableWidth", "maxAvailableHeight", "LXk1;", "pagerState", "pages", "renderHorizontalPager-X35cekY", "(FFLXk1;Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;Lkotlin/jvm/functions/Function1;Lh11;Ljava/util/List;LXB;I)V", "renderHorizontalPager", "", "animationsDisabled", "onFinishedForever", "slideNext", "(LXk1;Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;ZLte0;LyF;)Ljava/lang/Object;", "", "page", "Lcom/adapty/ui/internal/ui/attributes/Transition;", "transition", "slideToPage", "(LXk1;ILcom/adapty/ui/internal/ui/attributes/Transition;ZLyF;)Ljava/lang/Object;", "targetPage", "repeatTransition", "pageTransition", "slideBackToStart", "(LXk1;ILcom/adapty/ui/internal/ui/attributes/Transition;Lcom/adapty/ui/internal/ui/attributes/Transition;ZLyF;)Ljava/lang/Object;", "data", "renderHorizontalPagerIndicator", "(LXk1;Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;Lh11;LXB;II)V", "Lcom/adapty/ui/internal/ui/attributes/ComposeFill;", "fill", "RoundDot", "(Lcom/adapty/ui/internal/ui/attributes/ComposeFill;Lh11;LXB;I)V", "Lcom/adapty/ui/internal/ui/attributes/PageSize;", "getPageWidth$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/PageSize;", "getPageHeight$adapty_ui_release", "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;", "getPagePadding$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;", "Ljava/lang/Float;", "getSpacing$adapty_ui_release", "()Ljava/lang/Float;", "Ljava/util/List;", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;", "getPagerIndicator$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/PagerIndicator;", "Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;", "getAnimation$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/PagerAnimation;", "Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;", "getInteractionBehavior$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/InteractionBehavior;", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "getPageIndex$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/TwoWayBinding;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "getBaseProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PagerElement implements UIElement, MultiContainer {
    public static final int $stable = 0;
    private final PagerAnimation animation;
    private final BaseProps baseProps;
    private List<? extends UIElement> content;
    private final InteractionBehavior interactionBehavior;
    private final PageSize pageHeight;
    private final TwoWayBinding pageIndex;
    private final EdgeEntities pagePadding;
    private final PageSize pageWidth;
    private final PagerIndicator pagerIndicator;
    private final Float spacing;

    public PagerElement(PageSize pageSize, PageSize pageSize2, EdgeEntities edgeEntities, Float f, List<? extends UIElement> list, PagerIndicator pagerIndicator, PagerAnimation pagerAnimation, InteractionBehavior interactionBehavior, TwoWayBinding twoWayBinding, BaseProps baseProps) {
        AbstractC10379bz0.m10865q(pageSize, "pageWidth");
        AbstractC10379bz0.m10865q(pageSize2, "pageHeight");
        AbstractC10379bz0.m10865q(list, "content");
        AbstractC10379bz0.m10865q(interactionBehavior, "interactionBehavior");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        this.pageWidth = pageSize;
        this.pageHeight = pageSize2;
        this.pagePadding = edgeEntities;
        this.spacing = f;
        this.content = list;
        this.pagerIndicator = pagerIndicator;
        this.animation = pagerAnimation;
        this.interactionBehavior = interactionBehavior;
        this.pageIndex = twoWayBinding;
        this.baseProps = baseProps;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void RoundDot(ComposeFill composeFill, InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(153740972);
        if ((i & 14) == 0) {
            i2 = (c6548fC.m29349f(composeFill) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            boolean m29349f = c6548fC.m29349f(composeFill);
            Object m29325L = c6548fC.m29325L();
            if (m29349f || m29325L == C1472WB.f16785a) {
                m29325L = new PagerElement$RoundDot$1$1(composeFill);
                c6548fC.m29358j0(m29325L);
            }
            AbstractC1609YI.m8518a((Function1) m29325L, interfaceC11202h11, c6548fC, (i2 >> 3) & 14);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new PagerElement$RoundDot$2(this, composeFill, interfaceC11202h11, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: renderHorizontalPager-X35cekY, reason: not valid java name */
    public final void m36585renderHorizontalPagerX35cekY(float f, float f2, AbstractC9917Xk1 abstractC9917Xk1, InteractionBehavior interactionBehavior, Function1 function1, InterfaceC11202h11 interfaceC11202h11, List<? extends UIElement> list, InterfaceC1537XB interfaceC1537XB, int i) {
        float fraction;
        C0432GV c0432gv;
        int i2;
        C13273tk1 c13273tk1;
        InterfaceC11202h11 interfaceC11202h112;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1732202190);
        Float f3 = this.spacing;
        float floatValue = f3 != null ? f3.floatValue() : 0;
        float horizontalSumOrDefault = EdgeEntitiesKt.getHorizontalSumOrDefault(this.pagePadding, c6548fC, 0);
        float verticalSumOrDefault = EdgeEntitiesKt.getVerticalSumOrDefault(this.pagePadding, c6548fC, 0);
        PageSize pageSize = this.pageWidth;
        if (pageSize instanceof PageSize.Unit) {
            fraction = DimUnitKt.toExactDp(((PageSize.Unit) pageSize).getValue(), DimSpec.Axis.X, c6548fC, 48);
        } else {
            if (!(pageSize instanceof PageSize.PageFraction)) {
                throw new NoWhenBranchMatchedException();
            }
            fraction = ((PageSize.PageFraction) pageSize).getFraction() * f;
        }
        float f4 = ((C0432GV) GD0.m2523e(1, new C0432GV(fraction - horizontalSumOrDefault))).f5027a;
        PageSize pageSize2 = this.pageHeight;
        c6548fC.m29338Z(-1813494354);
        if (pageSize2 instanceof PageSize.Unit) {
            c0432gv = (C0432GV) GD0.m2523e(0, new C0432GV(DimUnitKt.toExactDp(((PageSize.Unit) pageSize2).getValue(), DimSpec.Axis.Y, c6548fC, 48) - verticalSumOrDefault));
        } else {
            if (!(pageSize2 instanceof PageSize.PageFraction)) {
                throw new NoWhenBranchMatchedException();
            }
            PageSize.PageFraction pageFraction = (PageSize.PageFraction) pageSize2;
            c0432gv = (pageFraction.getFraction() != 1.0f && (Float.floatToRawIntBits(f2) & Integer.MAX_VALUE) < 2139095040) ? (C0432GV) GD0.m2523e(0, new C0432GV((pageFraction.getFraction() * f2) - verticalSumOrDefault)) : null;
        }
        c6548fC.m29367p(false);
        EdgeEntities edgeEntities = this.pagePadding;
        if (edgeEntities == null || !EdgeEntitiesKt.getHasAnyNegative(edgeEntities)) {
            i2 = Integer.MAX_VALUE;
            c6548fC.m29338Z(-1813492821);
            EdgeEntities edgeEntities2 = this.pagePadding;
            DimUnit start = edgeEntities2 != null ? edgeEntities2.getStart() : null;
            c6548fC.m29338Z(-1813492770);
            C0432GV c0432gv2 = start == null ? null : new C0432GV(DimUnitKt.toExactDp(start, DimSpec.Axis.X, c6548fC, 48));
            c6548fC.m29367p(false);
            float f5 = c0432gv2 != null ? c0432gv2.f5027a : 0;
            EdgeEntities edgeEntities3 = this.pagePadding;
            DimUnit end = edgeEntities3 != null ? edgeEntities3.getEnd() : null;
            c6548fC.m29338Z(-1813492691);
            C0432GV c0432gv3 = end == null ? null : new C0432GV(DimUnitKt.toExactDp(end, DimSpec.Axis.X, c6548fC, 48));
            c6548fC.m29367p(false);
            float f6 = c0432gv3 != null ? c0432gv3.f5027a : 0;
            EdgeEntities edgeEntities4 = this.pagePadding;
            DimUnit top = edgeEntities4 != null ? edgeEntities4.getTop() : null;
            c6548fC.m29338Z(-1813492612);
            C0432GV c0432gv4 = top == null ? null : new C0432GV(DimUnitKt.toExactDp(top, DimSpec.Axis.Y, c6548fC, 48));
            c6548fC.m29367p(false);
            float f7 = c0432gv4 != null ? c0432gv4.f5027a : 0;
            EdgeEntities edgeEntities5 = this.pagePadding;
            DimUnit bottom = edgeEntities5 != null ? edgeEntities5.getBottom() : null;
            C0432GV c0432gv5 = bottom != null ? new C0432GV(DimUnitKt.toExactDp(bottom, DimSpec.Axis.Y, c6548fC, 48)) : null;
            C13273tk1 c13273tk12 = new C13273tk1(f5, f7, ((C0432GV) AbstractC0492HP.m3104H(new C0432GV(f6), new C0432GV(((C0432GV) GD0.m2523e(0, new C0432GV((f - f4) - f5))).f5027a))).f5027a, c0432gv5 != null ? c0432gv5.f5027a : 0);
            c6548fC.m29367p(false);
            c13273tk1 = c13273tk12;
            interfaceC11202h112 = interfaceC11202h11;
        } else {
            c6548fC.m29338Z(-1813493861);
            DimUnit start2 = this.pagePadding.getStart();
            DimSpec.Axis axis = DimSpec.Axis.X;
            C0432GV c0432gv6 = new C0432GV(DimUnitKt.toExactDp(start2, axis, c6548fC, 48));
            float f8 = 0;
            float f9 = ((C0432GV) C10987fk0.m29581o(c0432gv6, new C0432GV(f8))).f5027a;
            float f10 = ((C0432GV) C10987fk0.m29581o(new C0432GV(DimUnitKt.toExactDp(this.pagePadding.getEnd(), axis, c6548fC, 48)), new C0432GV(f8))).f5027a;
            float f11 = ((C0432GV) GD0.m2523e(f8, new C0432GV(DimUnitKt.toExactDp(this.pagePadding.getStart(), axis, c6548fC, 48)))).f5027a;
            float f12 = ((C0432GV) GD0.m2523e(f8, new C0432GV(DimUnitKt.toExactDp(this.pagePadding.getEnd(), axis, c6548fC, 48)))).f5027a;
            DimUnit top2 = this.pagePadding.getTop();
            i2 = Integer.MAX_VALUE;
            DimSpec.Axis axis2 = DimSpec.Axis.Y;
            C13273tk1 c13273tk13 = new C13273tk1(f11, ((C0432GV) GD0.m2523e(f8, new C0432GV(DimUnitKt.toExactDp(top2, axis2, c6548fC, 48)))).f5027a, ((C0432GV) AbstractC0492HP.m3104H(new C0432GV(f12), new C0432GV(((C0432GV) GD0.m2523e(f8, new C0432GV((((f - f9) - f10) - f4) - f11))).f5027a))).f5027a, ((C0432GV) GD0.m2523e(f8, new C0432GV(DimUnitKt.toExactDp(this.pagePadding.getBottom(), axis2, c6548fC, 48)))).f5027a);
            interfaceC11202h112 = ModifierKt.negativePaddingInset(interfaceC11202h11, this.pagePadding, c6548fC, (i >> 15) & 14);
            c6548fC.m29367p(false);
            c13273tk1 = c13273tk13;
        }
        C13762wk1 c13762wk1 = new C13762wk1(f4);
        int size = (Float.floatToRawIntBits(f2) & i2) < 2139095040 ? 0 : list.size();
        C0184Cn c0184Cn = c0432gv != null ? C14046yV0.f61200k : C14046yV0.f61201l;
        boolean z = interactionBehavior != InteractionBehavior.NONE;
        if (c0432gv != null) {
            interfaceC11202h112 = AbstractC1783b.m9424c(interfaceC11202h112, 1.0f);
        }
        AbstractC10369bv2.m10779a(abstractC9917Xk1, interfaceC11202h112, c13273tk1, c13762wk1, size, floatValue, c0184Cn, null, z, null, null, null, FB1.m2147S(c6548fC, 235889075, new PagerElement$renderHorizontalPager$1(c0432gv, f4, list, function1, i)), c6548fC, (i >> 6) & 14);
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new PagerElement$renderHorizontalPager$2(this, f, f2, abstractC9917Xk1, interactionBehavior, function1, interfaceC11202h11, list, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void renderHorizontalPagerIndicator(p000.AbstractC9917Xk1 r17, com.adapty.p007ui.internal.p008ui.attributes.PagerIndicator r18, p000.InterfaceC11202h11 r19, p000.InterfaceC1537XB r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.PagerElement.renderHorizontalPagerIndicator(Xk1, com.adapty.ui.internal.ui.attributes.PagerIndicator, h11, XB, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderPagerInternal(Function1 function1, InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i) {
        C7887pP c7887pP;
        int i2;
        boolean z;
        List<? extends UIElement> list;
        PagerElement pagerElement;
        Function1 function12;
        InterfaceC11202h11 interfaceC11202h112;
        C6548fC c6548fC;
        Object pagerElement$renderPagerInternal$1$1;
        StateAccessor stateAccessor;
        Integer num;
        PagerElement pagerElement2 = this;
        C0250Dn c0250Dn = C14046yV0.f61195f;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-293848413);
        int i3 = (i & 14) == 0 ? (c6548fC2.m29353h(function1) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i3 |= c6548fC2.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c6548fC2.m29349f(pagerElement2) ? 256 : 128;
        }
        int i4 = i3;
        if ((i4 & 731) == 146 && c6548fC2.m29314A()) {
            c6548fC2.m29330R();
            pagerElement = pagerElement2;
            function12 = function1;
            interfaceC11202h112 = interfaceC11202h11;
            c6548fC = c6548fC2;
        } else {
            List<? extends UIElement> content = pagerElement2.getContent();
            PagerElement$renderPagerInternal$pagerState$1 pagerElement$renderPagerInternal$pagerState$1 = new PagerElement$renderPagerInternal$pagerState$1(content);
            float f = AbstractC10025Zk1.f19555a;
            int i5 = 0;
            Object[] objArr = new Object[0];
            PH1 ph1 = C7887pP.f54796J;
            boolean m29345d = c6548fC2.m29345d(0) | c6548fC2.m29343c(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) | c6548fC2.m29349f(pagerElement$renderPagerInternal$pagerState$1);
            Object m29325L = c6548fC2.m29325L();
            Object obj = C1472WB.f16785a;
            if (m29345d || m29325L == obj) {
                m29325L = new C6730i(pagerElement$renderPagerInternal$pagerState$1, 5);
                c6548fC2.m29358j0(m29325L);
            }
            C7887pP c7887pP2 = (C7887pP) C90.m1071W(objArr, ph1, (InterfaceC13254te0) m29325L, c6548fC2, 0);
            c7887pP2.f54797I.setValue(pagerElement$renderPagerInternal$pagerState$1);
            C13167t31 c13167t31 = c7887pP2.f17966r;
            Object m29325L2 = c6548fC2.m29325L();
            if (m29325L2 == obj) {
                m29325L2 = AbstractC11621je0.m31648I(Boolean.FALSE);
                c6548fC2.m29358j0(m29325L2);
            }
            V31 v31 = (V31) m29325L2;
            boolean m29349f = c6548fC2.m29349f(c13167t31);
            Object m29325L3 = c6548fC2.m29325L();
            if (m29349f || m29325L3 == obj) {
                m29325L3 = new C8106sW(c13167t31, v31, null);
                c6548fC2.m29358j0(m29325L3);
            }
            AbstractC9028Gz0.m2883h(c6548fC2, c13167t31, (Function2) m29325L3);
            Object m29325L4 = c6548fC2.m29325L();
            if (m29325L4 == obj) {
                m29325L4 = AbstractC11621je0.m31648I(Boolean.FALSE);
                c6548fC2.m29358j0(m29325L4);
            }
            V31 v312 = (V31) m29325L4;
            Object m29325L5 = c6548fC2.m29325L();
            if (m29325L5 == obj) {
                m29325L5 = AbstractC11621je0.m31648I(Boolean.FALSE);
                c6548fC2.m29358j0(m29325L5);
            }
            V31 v313 = (V31) m29325L5;
            Context context = (Context) c6548fC2.m29357j(AbstractC1010P8.f11357b);
            boolean m29349f2 = c6548fC2.m29349f(context);
            Object m29325L6 = c6548fC2.m29325L();
            if (m29349f2 || m29325L6 == obj) {
                m29325L6 = Boolean.valueOf(UtilsKt.areAnimationsDisabled(context));
                c6548fC2.m29358j0(m29325L6);
            }
            boolean booleanValue = ((Boolean) m29325L6).booleanValue();
            c6548fC2.m29338Z(-169817768);
            if (pagerElement2.pageIndex != null) {
                StateAccessor resolveState = CompositionLocalUtilsKt.resolveState(c6548fC2, 0);
                NavigationEntry navigationEntry = (NavigationEntry) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalScreenInstance());
                Object[] objArr2 = {c7887pP2, function1, pagerElement2, navigationEntry};
                boolean z2 = false;
                for (int i6 = 4; i5 < i6; i6 = 4) {
                    z2 |= c6548fC2.m29349f(objArr2[i5]);
                    i5++;
                }
                Object m29325L7 = c6548fC2.m29325L();
                if (z2 || m29325L7 == obj) {
                    i2 = 1;
                    stateAccessor = resolveState;
                    pagerElement$renderPagerInternal$1$1 = new PagerElement$renderPagerInternal$1$1(c7887pP2, function1, this, navigationEntry, null);
                    c7887pP = c7887pP2;
                    pagerElement2 = this;
                    c6548fC2.m29358j0(pagerElement$renderPagerInternal$1$1);
                } else {
                    stateAccessor = resolveState;
                    pagerElement$renderPagerInternal$1$1 = m29325L7;
                    c7887pP = c7887pP2;
                    i2 = 1;
                }
                AbstractC9028Gz0.m2883h(c6548fC2, c7887pP, (Function2) pagerElement$renderPagerInternal$1$1);
                Integer jsInt = StateHandlerKt.toJsInt(StateHandlerKt.get(stateAccessor, pagerElement2.pageIndex, c6548fC2, 64));
                if (jsInt != null) {
                    int intValue = jsInt.intValue();
                    int size = content.size() - 1;
                    if (size < 0) {
                        size = 0;
                    }
                    num = Integer.valueOf(C10987fk0.m29587r(intValue, 0, size));
                } else {
                    num = null;
                }
                boolean m29349f3 = c6548fC2.m29349f(num) | c6548fC2.m29349f(c7887pP);
                Object m29325L8 = c6548fC2.m29325L();
                if (m29349f3 || m29325L8 == obj) {
                    m29325L8 = new PagerElement$renderPagerInternal$2$1(num, c7887pP, null);
                    c6548fC2.m29358j0(m29325L8);
                }
                AbstractC9028Gz0.m2883h(c6548fC2, num, (Function2) m29325L8);
                z = false;
            } else {
                c7887pP = c7887pP2;
                i2 = 1;
                z = false;
            }
            c6548fC2.m29367p(z);
            c6548fC2.m29338Z(-169816779);
            if (pagerElement2.animation == null || content.size() <= i2) {
                list = content;
            } else {
                boolean z3 = (((Boolean) v31.getValue()).booleanValue() || (pagerElement2.interactionBehavior == InteractionBehavior.CANCEL_ANIMATION && ((Boolean) v312.getValue()).booleanValue()) || ((Boolean) v313.getValue()).booleanValue()) ? false : true;
                Boolean valueOf = Boolean.valueOf(z3);
                PagerElement pagerElement3 = pagerElement2;
                C7887pP c7887pP3 = c7887pP;
                PagerElement$renderPagerInternal$3 pagerElement$renderPagerInternal$3 = new PagerElement$renderPagerInternal$3(v31, v312, z3, pagerElement3, c7887pP3, content, booleanValue, v313, null);
                pagerElement2 = pagerElement3;
                c7887pP = c7887pP3;
                list = content;
                AbstractC9028Gz0.m2883h(c6548fC2, valueOf, pagerElement$renderPagerInternal$3);
            }
            c6548fC2.m29367p(false);
            EdgeEntities edgeEntities = pagerElement2.pagePadding;
            InterfaceC11202h11 interfaceC11202h113 = C10713e11.f43760a;
            if (edgeEntities != null && EdgeEntitiesKt.getHasAnyNegative(edgeEntities)) {
                interfaceC11202h113 = Cg2.m1307W(interfaceC11202h113, PagerElement$renderPagerInternal$pagerClipModifier$1.INSTANCE);
            }
            ZeroIntrinsicsModifier zeroIntrinsicsModifier = ZeroIntrinsicsModifier.INSTANCE;
            InterfaceC11202h11 then = interfaceC11202h113.then(zeroIntrinsicsModifier);
            PagerIndicator pagerIndicator = pagerElement2.pagerIndicator;
            if (pagerIndicator == null) {
                c6548fC2.m29338Z(-169815834);
                pagerElement = pagerElement2;
                c6548fC = c6548fC2;
                AbstractC12602pe0.m33355c(then, c0250Dn, FB1.m2147S(c6548fC2, 91327857, new PagerElement$renderPagerInternal$4(pagerElement2, c7887pP, function1, interfaceC11202h11, list, i4)), c6548fC, 3120, 4);
                c6548fC.m29367p(false);
            } else {
                PagerElement pagerElement4 = pagerElement2;
                C7887pP c7887pP4 = c7887pP;
                if (pagerIndicator.getLayout() == PagerIndicator.Layout.OVERLAID || pagerElement4.pagerIndicator.getVAlign() == VerticalAlign.CENTER) {
                    c6548fC2.m29338Z(-169815324);
                    pagerElement = this;
                    function12 = function1;
                    interfaceC11202h112 = interfaceC11202h11;
                    c6548fC = c6548fC2;
                    AbstractC12602pe0.m33355c(then, c0250Dn, FB1.m2147S(c6548fC2, 1409337818, new PagerElement$renderPagerInternal$5(this, c7887pP4, function1, interfaceC11202h11, list, i4)), c6548fC, 3120, 4);
                    c6548fC.m29367p(false);
                } else {
                    c6548fC2.m29338Z(-169814192);
                    c6548fC = c6548fC2;
                    AbstractC12602pe0.m33355c(zeroIntrinsicsModifier, null, FB1.m2147S(c6548fC2, -1316636678, new PagerElement$renderPagerInternal$6(interfaceC11202h11, i4, pagerElement4, c7887pP4, function1, list)), c6548fC, 3078, 6);
                    c6548fC2.m29367p(false);
                    pagerElement = this;
                }
            }
            function12 = function1;
            interfaceC11202h112 = interfaceC11202h11;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new PagerElement$renderPagerInternal$7(pagerElement, function12, interfaceC11202h112, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009d, code lost:
    
        if (p000.FB1.m2152Y(r6, r3) == r5) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object slideBackToStart(p000.AbstractC9917Xk1 r18, int r19, com.adapty.p007ui.internal.p008ui.attributes.Transition r20, com.adapty.p007ui.internal.p008ui.attributes.Transition r21, boolean r22, p000.InterfaceC8489yF r23) {
        /*
            r17 = this;
            r0 = r18
            r1 = r19
            r2 = r23
            boolean r3 = r2 instanceof com.adapty.p007ui.internal.p008ui.element.PagerElement$slideBackToStart$1
            if (r3 == 0) goto L1b
            r3 = r2
            com.adapty.ui.internal.ui.element.PagerElement$slideBackToStart$1 r3 = (com.adapty.p007ui.internal.p008ui.element.PagerElement$slideBackToStart$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1b
            int r4 = r4 - r5
            r3.label = r4
            r4 = r17
            goto L22
        L1b:
            com.adapty.ui.internal.ui.element.PagerElement$slideBackToStart$1 r3 = new com.adapty.ui.internal.ui.element.PagerElement$slideBackToStart$1
            r4 = r17
            r3.<init>(r4, r2)
        L22:
            java.lang.Object r2 = r3.result
            TG r5 = p000.EnumC1281TG.f14601a
            int r6 = r3.label
            r7 = 3
            r8 = 2
            r9 = 1
            Ti2 r10 = p000.Ti2.f14964a
            if (r6 == 0) goto L54
            if (r6 == r9) goto L45
            if (r6 == r8) goto L41
            if (r6 != r7) goto L39
            p000.AbstractC13426uh0.m34954S(r2)
            return r10
        L39:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            p000.AbstractC13426uh0.m34954S(r2)
            return r10
        L45:
            int r0 = r3.I$0
            java.lang.Object r1 = r3.L$0
            Xk1 r1 = (p000.AbstractC9917Xk1) r1
            p000.AbstractC13426uh0.m34954S(r2)
            r16 = r1
            r1 = r0
            r0 = r16
            goto La0
        L54:
            p000.AbstractC13426uh0.m34954S(r2)
            Kk1 r2 = r0.m8257l()
            int r2 = r2.f8159b
            Kk1 r6 = r0.m8257l()
            int r6 = r6.f8160c
            jG0 r11 = r0.f17952d
            java.lang.Object r11 = r11.f49898c
            Ll1 r11 = (p000.C9271Ll1) r11
            int r11 = r11.m4510h()
            if (r11 != r1) goto L70
            goto Lce
        L70:
            float r12 = r21.getDurationMillis()
            float r13 = r21.getStartDelayMillis()
            float r13 = r13 + r12
            float r12 = r20.getDurationMillis()
            float r12 = r13 - r12
            r14 = 0
            int r15 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r15 >= 0) goto L85
            r12 = r14
        L85:
            if (r22 == 0) goto Lac
            double r6 = (double) r13
            long r6 = p000.C10987fk0.m29578m0(r6)
            r11 = 500(0x1f4, double:2.47E-321)
            int r2 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r2 >= 0) goto L93
            r6 = r11
        L93:
            r3.L$0 = r0
            r3.I$0 = r1
            r3.label = r9
            java.lang.Object r2 = p000.FB1.m2152Y(r6, r3)
            if (r2 != r5) goto La0
            goto Lcd
        La0:
            r2 = 0
            r3.L$0 = r2
            r3.label = r8
            java.lang.Object r0 = p000.AbstractC9917Xk1.m8252t(r0, r1, r3)
            if (r0 != r5) goto Lce
            goto Lcd
        Lac:
            int r1 = r1 - r11
            int r2 = r2 + r6
            int r2 = r2 * r1
            float r1 = (float) r2
            float r2 = r20.getDurationMillis()
            int r2 = p000.C10987fk0.m29576l0(r2)
            int r6 = p000.C10987fk0.m29576l0(r12)
            NY r8 = com.adapty.p007ui.internal.p008ui.attributes.TransitionKt.getEasing(r20)
            lf2 r9 = new lf2
            r9.<init>(r2, r6, r8)
            r3.label = r7
            java.lang.Object r0 = p000.AbstractC1676ZI.m8927f(r0, r1, r9, r3)
            if (r0 != r5) goto Lce
        Lcd:
            return r5
        Lce:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.PagerElement.slideBackToStart(Xk1, int, com.adapty.ui.internal.ui.attributes.Transition, com.adapty.ui.internal.ui.attributes.Transition, boolean, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object slideNext(p000.AbstractC9917Xk1 r17, java.util.List<? extends com.adapty.p007ui.internal.p008ui.element.UIElement> r18, com.adapty.p007ui.internal.p008ui.attributes.PagerAnimation r19, boolean r20, p000.InterfaceC13254te0 r21, p000.InterfaceC8489yF r22) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.PagerElement.slideNext(Xk1, java.util.List, com.adapty.ui.internal.ui.attributes.PagerAnimation, boolean, te0, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0064, code lost:
    
        if (p000.FB1.m2152Y(r12, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0094 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object slideToPage(p000.AbstractC9917Xk1 r10, int r11, com.adapty.p007ui.internal.p008ui.attributes.Transition r12, boolean r13, p000.InterfaceC8489yF r14) {
        /*
            r9 = this;
            boolean r0 = r14 instanceof com.adapty.p007ui.internal.p008ui.element.PagerElement$slideToPage$1
            if (r0 == 0) goto L13
            r0 = r14
            com.adapty.ui.internal.ui.element.PagerElement$slideToPage$1 r0 = (com.adapty.p007ui.internal.p008ui.element.PagerElement$slideToPage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.ui.element.PagerElement$slideToPage$1 r0 = new com.adapty.ui.internal.ui.element.PagerElement$slideToPage$1
            r0.<init>(r9, r14)
        L18:
            java.lang.Object r14 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L45
            if (r2 == r6) goto L3b
            if (r2 == r5) goto L37
            if (r2 != r4) goto L2f
            p000.AbstractC13426uh0.m34954S(r14)
            return r3
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            p000.AbstractC13426uh0.m34954S(r14)
            return r3
        L3b:
            int r11 = r0.I$0
            java.lang.Object r10 = r0.L$0
            Xk1 r10 = (p000.AbstractC9917Xk1) r10
            p000.AbstractC13426uh0.m34954S(r14)
            goto L67
        L45:
            p000.AbstractC13426uh0.m34954S(r14)
            if (r13 == 0) goto L73
            float r12 = r12.getStartDelayMillis()
            double r12 = (double) r12
            long r12 = p000.C10987fk0.m29578m0(r12)
            r7 = 500(0x1f4, double:2.47E-321)
            int r14 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r14 >= 0) goto L5a
            r12 = r7
        L5a:
            r0.L$0 = r10
            r0.I$0 = r11
            r0.label = r6
            java.lang.Object r12 = p000.FB1.m2152Y(r12, r0)
            if (r12 != r1) goto L67
            goto L94
        L67:
            r12 = 0
            r0.L$0 = r12
            r0.label = r5
            java.lang.Object r10 = p000.AbstractC9917Xk1.m8252t(r10, r11, r0)
            if (r10 != r1) goto L95
            goto L94
        L73:
            float r13 = r12.getDurationMillis()
            int r13 = p000.C10987fk0.m29576l0(r13)
            float r14 = r12.getStartDelayMillis()
            int r14 = p000.C10987fk0.m29576l0(r14)
            NY r12 = com.adapty.p007ui.internal.p008ui.attributes.TransitionKt.getEasing(r12)
            lf2 r2 = new lf2
            r2.<init>(r13, r14, r12)
            r0.label = r4
            java.lang.Object r10 = p000.AbstractC9917Xk1.m8249g(r10, r11, r2, r0, r5)
            if (r10 != r1) goto L95
        L94:
            return r1
        L95:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.PagerElement.slideToPage(Xk1, int, com.adapty.ui.internal.ui.attributes.Transition, boolean, yF):java.lang.Object");
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public boolean anyLayoutVariant(Function1 function1) {
        return UIElement.DefaultImpls.anyLayoutVariant(this, function1);
    }

    /* renamed from: getAnimation$adapty_ui_release, reason: from getter */
    public final PagerAnimation getAnimation() {
        return this.animation;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getBaseProps() {
        return this.baseProps;
    }

    /* renamed from: getInteractionBehavior$adapty_ui_release, reason: from getter */
    public final InteractionBehavior getInteractionBehavior() {
        return this.interactionBehavior;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getLayoutRelevantProps() {
        return UIElement.DefaultImpls.getLayoutRelevantProps(this);
    }

    /* renamed from: getPageHeight$adapty_ui_release, reason: from getter */
    public final PageSize getPageHeight() {
        return this.pageHeight;
    }

    /* renamed from: getPageIndex$adapty_ui_release, reason: from getter */
    public final TwoWayBinding getPageIndex() {
        return this.pageIndex;
    }

    /* renamed from: getPagePadding$adapty_ui_release, reason: from getter */
    public final EdgeEntities getPagePadding() {
        return this.pagePadding;
    }

    /* renamed from: getPageWidth$adapty_ui_release, reason: from getter */
    public final PageSize getPageWidth() {
        return this.pageWidth;
    }

    /* renamed from: getPagerIndicator$adapty_ui_release, reason: from getter */
    public final PagerIndicator getPagerIndicator() {
        return this.pagerIndicator;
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
        return new C8352wB(new PagerElement$toComposable$1(this, dispatch, modifier), true, 820903706);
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
