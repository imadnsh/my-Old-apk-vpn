package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.attributes.AnimationKt;
import com.adapty.p007ui.internal.p008ui.attributes.Interpolator;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.p008ui.event.EventHandler;
import com.adapty.p007ui.internal.script.StateHandlerKt;
import com.adapty.p007ui.internal.utils.OneWayBinding;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC6575fc;
import p000.AbstractC8207tz;
import p000.C1472WB;
import p000.C6548fC;
import p000.C8352wB;
import p000.FB1;
import p000.IF1;
import p000.InterfaceC0905NY;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;
import p000.InterfaceC9040He0;
import p000.ND1;

@Metadata(m32049d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 72\u00020\u00012\u00020\u0002:\u00017B?\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100!2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010&R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b3\u00104R\u0014\u00106\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00104¨\u00068"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/SectionElement;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/ui/element/MultiContainer;", "Lcom/adapty/ui/internal/utils/OneWayBinding;", FirebaseAnalytics.Param.INDEX, "", "content", "", "animationDurationMillis", "Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "animationInterpolator", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "<init>", "(Lcom/adapty/ui/internal/utils/OneWayBinding;Ljava/util/List;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/attributes/Interpolator;Lcom/adapty/ui/internal/ui/element/BaseProps;)V", "Lkotlin/Function1;", "LTi2;", "renderChild", "renderSection", "(LHe0;LXB;I)V", "layoutRelevantPropsResolved", "(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;", "", "predicate", "anyLayoutVariant", "(Lkotlin/jvm/functions/Function1;)Z", "activeSlotOrNull$adapty_ui_release", "(LXB;I)Lcom/adapty/ui/internal/ui/element/UIElement;", "activeSlotOrNull", "Lcom/adapty/ui/internal/store/Message;", "dispatch", "Lh11;", "modifier", "Lkotlin/Function0;", "toComposable", "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "Lcom/adapty/ui/internal/utils/OneWayBinding;", "getIndex$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/OneWayBinding;", "Ljava/util/List;", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "Ljava/lang/Integer;", "getAnimationDurationMillis$adapty_ui_release", "()Ljava/lang/Integer;", "Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "getAnimationInterpolator$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "getBaseProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "getLayoutRelevantProps", "layoutRelevantProps", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class SectionElement implements UIElement, MultiContainer {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer animationDurationMillis;
    private final Interpolator animationInterpolator;
    private final BaseProps baseProps;
    private List<? extends UIElement> content;
    private final OneWayBinding index;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/SectionElement$Companion;", "", "()V", "getKey", "", "sectionId", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getKey(String sectionId) {
            AbstractC10379bz0.m10865q(sectionId, "sectionId");
            return "section_".concat(sectionId);
        }

        private Companion() {
        }
    }

    public SectionElement(OneWayBinding oneWayBinding, List<? extends UIElement> list, Integer num, Interpolator interpolator, BaseProps baseProps) {
        AbstractC10379bz0.m10865q(oneWayBinding, FirebaseAnalytics.Param.INDEX);
        AbstractC10379bz0.m10865q(list, "content");
        AbstractC10379bz0.m10865q(interpolator, "animationInterpolator");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        this.index = oneWayBinding;
        this.content = list;
        this.animationDurationMillis = num;
        this.animationInterpolator = interpolator;
        this.baseProps = baseProps;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderSection(InterfaceC9040He0 interfaceC9040He0, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-719408949);
        if ((i & 14) == 0) {
            i2 = (c6548fC.m29353h(interfaceC9040He0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c6548fC.m29349f(this) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            Integer jsInt = StateHandlerKt.toJsInt(StateHandlerKt.get(CompositionLocalUtilsKt.resolveState(c6548fC, 0), this.index, c6548fC, 64));
            int intValue = jsInt != null ? jsInt.intValue() : 0;
            if (intValue < 0 || intValue >= getContent().size()) {
                ND1 m29369r = c6548fC.m29369r();
                if (m29369r == null) {
                    return;
                }
                m29369r.f9985d = new SectionElement$renderSection$1(this, interfaceC9040He0, i);
                return;
            }
            Integer num = this.animationDurationMillis;
            if (num == null || num.intValue() <= 0) {
                c6548fC.m29338Z(412925881);
                UIElement uIElement = getContent().get(intValue);
                List<EventHandler> eventHandlers$adapty_ui_release = uIElement.getBaseProps().getEventHandlers$adapty_ui_release();
                c6548fC.m29334V(412926051, (eventHandlers$adapty_ui_release == null || eventHandlers$adapty_ui_release.isEmpty()) ? IF1.f6249a.mo3768b(uIElement.getClass()) : Integer.valueOf(intValue));
                interfaceC9040He0.invoke(Integer.valueOf(intValue), c6548fC, Integer.valueOf((i2 << 3) & 112));
                c6548fC.m29367p(false);
                c6548fC.m29367p(false);
            } else {
                c6548fC.m29338Z(412926109);
                InterfaceC0905NY easing = AnimationKt.toEasing(this.animationInterpolator);
                Integer valueOf = Integer.valueOf(intValue);
                boolean m29349f = c6548fC.m29349f(num) | c6548fC.m29349f(easing);
                Object m29325L = c6548fC.m29325L();
                if (m29349f || m29325L == C1472WB.f16785a) {
                    m29325L = new SectionElement$renderSection$2$1(num, easing);
                    c6548fC.m29358j0(m29325L);
                }
                AbstractC6575fc.m29490b(valueOf, null, (Function1) m29325L, null, "SectionAnimatedContent", null, FB1.m2147S(c6548fC, 1853841350, new SectionElement$renderSection$3(interfaceC9040He0, i2)), c6548fC, 1597440, 42);
                c6548fC.m29367p(false);
            }
        }
        ND1 m29369r2 = c6548fC.m29369r();
        if (m29369r2 == null) {
            return;
        }
        m29369r2.f9985d = new SectionElement$renderSection$4(this, interfaceC9040He0, i);
    }

    public final UIElement activeSlotOrNull$adapty_ui_release(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(265132091);
        Integer jsInt = StateHandlerKt.toJsInt(StateHandlerKt.get(CompositionLocalUtilsKt.resolveState(c6548fC, 0), this.index, c6548fC, 64));
        UIElement uIElement = (UIElement) AbstractC8207tz.m34798T0(jsInt != null ? jsInt.intValue() : 0, getContent());
        c6548fC.m29367p(false);
        return uIElement;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public boolean anyLayoutVariant(Function1 predicate) {
        AbstractC10379bz0.m10865q(predicate, "predicate");
        List<? extends UIElement> content = getContent();
        if ((content instanceof Collection) && content.isEmpty()) {
            return false;
        }
        Iterator<T> it = content.iterator();
        while (it.hasNext()) {
            if (((UIElement) it.next()).anyLayoutVariant(predicate)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: getAnimationDurationMillis$adapty_ui_release, reason: from getter */
    public final Integer getAnimationDurationMillis() {
        return this.animationDurationMillis;
    }

    /* renamed from: getAnimationInterpolator$adapty_ui_release, reason: from getter */
    public final Interpolator getAnimationInterpolator() {
        return this.animationInterpolator;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getBaseProps() {
        return this.baseProps;
    }

    /* renamed from: getIndex$adapty_ui_release, reason: from getter */
    public final OneWayBinding getIndex() {
        return this.index;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getLayoutRelevantProps() {
        BaseProps layoutRelevantProps;
        UIElement uIElement = (UIElement) AbstractC8207tz.m34797S0(getContent());
        return (uIElement == null || (layoutRelevantProps = uIElement.getLayoutRelevantProps()) == null) ? BaseProps.INSTANCE.getEMPTY() : layoutRelevantProps;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps layoutRelevantPropsResolved(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(5009755);
        UIElement activeSlotOrNull$adapty_ui_release = activeSlotOrNull$adapty_ui_release(c6548fC, i & 14);
        BaseProps layoutRelevantPropsResolved = activeSlotOrNull$adapty_ui_release == null ? null : activeSlotOrNull$adapty_ui_release.layoutRelevantPropsResolved(c6548fC, 0);
        if (layoutRelevantPropsResolved == null) {
            layoutRelevantPropsResolved = BaseProps.INSTANCE.getEMPTY();
        }
        c6548fC.m29367p(false);
        return layoutRelevantPropsResolved;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposable(Function1 dispatch, InterfaceC11202h11 modifier) {
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        AbstractC10379bz0.m10865q(modifier, "modifier");
        return new C8352wB(new SectionElement$toComposable$1(modifier, this, dispatch), true, -1340006306);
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

    public /* synthetic */ SectionElement(OneWayBinding oneWayBinding, List list, Integer num, Interpolator interpolator, BaseProps baseProps, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(oneWayBinding, list, (i & 4) != 0 ? null : num, (i & 8) != 0 ? new Interpolator.Named("ease_in_out") : interpolator, (i & 16) != 0 ? BaseProps.INSTANCE.getEMPTY() : baseProps);
    }
}
