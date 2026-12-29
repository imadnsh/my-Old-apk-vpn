package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.C6548fC;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;

@Metadata(m32049d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\b\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f*\u00020\u00122\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f*\u00020\u00152\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001d"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/UIElement;", "", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "layoutRelevantPropsResolved", "(LXB;I)Lcom/adapty/ui/internal/ui/element/BaseProps;", "Lkotlin/Function1;", "", "predicate", "anyLayoutVariant", "(Lkotlin/jvm/functions/Function1;)Z", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Lh11;", "modifier", "Lkotlin/Function0;", "toComposable", "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "LkK1;", "toComposableInRow", "(LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "LbA;", "toComposableInColumn", "(LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "getBaseProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "getLayoutRelevantProps", "layoutRelevantProps", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface UIElement {

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class DefaultImpls {
        public static boolean anyLayoutVariant(UIElement uIElement, Function1 function1) {
            AbstractC10379bz0.m10865q(function1, "predicate");
            return ((Boolean) function1.invoke(uIElement)).booleanValue();
        }

        public static BaseProps getLayoutRelevantProps(UIElement uIElement) {
            return uIElement.getBaseProps();
        }

        public static BaseProps layoutRelevantPropsResolved(UIElement uIElement, InterfaceC1537XB interfaceC1537XB, int i) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            c6548fC.m29338Z(-2073061805);
            BaseProps layoutRelevantProps = uIElement.getLayoutRelevantProps();
            c6548fC.m29367p(false);
            return layoutRelevantProps;
        }

        /* JADX WARN: Code restructure failed: missing block: B:3:0x0019, code lost:
        
            r2 = ((p000.C6415dA) r2).m28785b(r4, r0.floatValue(), true);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static kotlin.jvm.functions.Function2 toComposableInColumn(com.adapty.p007ui.internal.p008ui.element.UIElement r1, p000.InterfaceC1934bA r2, kotlin.jvm.functions.Function1 r3, p000.InterfaceC11202h11 r4) {
            /*
                java.lang.String r0 = "$receiver"
                p000.AbstractC10379bz0.m10865q(r2, r0)
                java.lang.String r0 = "dispatch"
                p000.AbstractC10379bz0.m10865q(r3, r0)
                java.lang.String r0 = "modifier"
                p000.AbstractC10379bz0.m10865q(r4, r0)
                com.adapty.ui.internal.ui.element.BaseProps r0 = r1.getBaseProps()
                java.lang.Float r0 = r0.getWeight$adapty_ui_release()
                if (r0 == 0) goto L25
                float r0 = r0.floatValue()
                h11 r2 = p000.InterfaceC1934bA.m10590a(r2, r4, r0)
                if (r2 != 0) goto L24
                goto L25
            L24:
                r4 = r2
            L25:
                kotlin.jvm.functions.Function2 r1 = r1.toComposable(r3, r4)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adapty.ui.internal.ui.element.UIElement.DefaultImpls.toComposableInColumn(com.adapty.ui.internal.ui.element.UIElement, bA, kotlin.jvm.functions.Function1, h11):kotlin.jvm.functions.Function2");
        }

        public static Function2 toComposableInRow(UIElement uIElement, InterfaceC11741kK1 interfaceC11741kK1, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
            InterfaceC11202h11 mo690a;
            AbstractC10379bz0.m10865q(interfaceC11741kK1, "$receiver");
            AbstractC10379bz0.m10865q(function1, "dispatch");
            AbstractC10379bz0.m10865q(interfaceC11202h11, "modifier");
            Float weight$adapty_ui_release = uIElement.getBaseProps().getWeight$adapty_ui_release();
            if (weight$adapty_ui_release != null && (mo690a = interfaceC11741kK1.mo690a(interfaceC11202h11, weight$adapty_ui_release.floatValue())) != null) {
                interfaceC11202h11 = mo690a;
            }
            return uIElement.toComposable(function1, interfaceC11202h11);
        }
    }

    boolean anyLayoutVariant(Function1 predicate);

    BaseProps getBaseProps();

    BaseProps getLayoutRelevantProps();

    BaseProps layoutRelevantPropsResolved(InterfaceC1537XB interfaceC1537XB, int i);

    Function2 toComposable(Function1 dispatch, InterfaceC11202h11 modifier);

    Function2 toComposableInColumn(InterfaceC1934bA interfaceC1934bA, Function1 function1, InterfaceC11202h11 interfaceC11202h11);

    Function2 toComposableInRow(InterfaceC11741kK1 interfaceC11741kK1, Function1 function1, InterfaceC11202h11 interfaceC11202h11);
}
