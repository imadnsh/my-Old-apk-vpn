package com.adapty.p007ui.internal.p008ui;

import android.annotation.SuppressLint;
import android.content.Context;
import com.adapty.p007ui.AdaptyFlowInsets;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.script.ActionHandler;
import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.internal.utils.InsetWrapperKt;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import p000.AQ0;
import p000.AbstractC0796Lr;
import p000.AbstractC0868Mz;
import p000.AbstractC1010P8;
import p000.AbstractC10379bz0;
import p000.AbstractC11621je0;
import p000.AbstractC1277TC;
import p000.AbstractC9028Gz0;
import p000.C0729Kr;
import p000.C0737Kz;
import p000.C11021fv1;
import p000.C13273tk1;
import p000.C1472WB;
import p000.C6548fC;
import p000.C90;
import p000.EnumC10270bJ0;
import p000.FB1;
import p000.InterfaceC13254te0;
import p000.InterfaceC1537XB;
import p000.ND1;
import p000.U51;
import p000.V31;
import p000.XN0;

@Metadata(m32049d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a5\u0010\u0015\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00020\u0007H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001d\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a7\u0010(\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010'2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b(\u0010)\u001a3\u0010,\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b,\u0010-¨\u0006."}, m32050d2 = {"Lcom/adapty/ui/internal/ui/FlowViewModel;", "viewModel", "LTi2;", "AdaptyFlowInternal", "(Lcom/adapty/ui/internal/ui/FlowViewModel;LXB;I)V", "Lcom/adapty/ui/internal/store/AlertDialogState;", "alert", "Lkotlin/Function1;", "", "onResolved", "AlertDialogHost", "(Lcom/adapty/ui/internal/store/AlertDialogState;Lkotlin/jvm/functions/Function1;LXB;I)V", "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;", "action", "AlertActionButton", "(Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;Lkotlin/jvm/functions/Function1;LXB;I)V", "", "key", "Lkotlin/Function0;", "onEnter", "onExit", "OnScreenLifecycle", "(Ljava/lang/Object;Lte0;Lte0;LXB;I)V", "Lcom/adapty/ui/internal/store/Message;", "dispatch", "createActionHandler", "(Lcom/adapty/ui/internal/ui/FlowViewModel;Lkotlin/jvm/functions/Function1;LXB;I)V", "Lcom/adapty/ui/internal/ui/element/Action;", "navigatorId", "backActionToMessage", "(Lcom/adapty/ui/internal/ui/element/Action;Ljava/lang/String;)Lcom/adapty/ui/internal/store/Message;", "Lcom/adapty/ui/internal/ui/LifecycleEvent;", "event", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "entry", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;", "screenBundle", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;", "navigatorConfig", "", "resolveScreenLifecycle", "(Lcom/adapty/ui/internal/ui/LifecycleEvent;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;)Ljava/util/List;", "Lcom/adapty/ui/internal/ui/VisibleNavigator;", "visible", "NavigatorLayer", "(Lcom/adapty/ui/internal/ui/VisibleNavigator;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;LXB;I)V", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowInternalKt {

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Message.JSCallback.ShowAlertDialog.AlertAction.Style.values().length];
            try {
                iArr[Message.JSCallback.ShowAlertDialog.AlertAction.Style.DESTRUCTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[LifecycleEvent.values().length];
            try {
                iArr2[LifecycleEvent.WILL_APPEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[LifecycleEvent.DID_APPEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[LifecycleEvent.WILL_DISAPPEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[LifecycleEvent.DID_DISAPPEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @SuppressLint({"UnusedBoxWithConstraintsScope"})
    public static final void AdaptyFlowInternal(FlowViewModel flowViewModel, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(flowViewModel, "viewModel");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1611541791);
        UserArgs userArgs = (UserArgs) flowViewModel.getDataState().getValue();
        if (userArgs == null) {
            ND1 m29369r = c6548fC.m29369r();
            if (m29369r == null) {
                return;
            }
            m29369r.f9985d = new AdaptyFlowInternalKt$AdaptyFlowInternal$userArgs$1(flowViewModel, i);
            return;
        }
        AdaptyUI.FlowConfiguration viewConfig = userArgs.getViewConfig();
        boolean m29349f = c6548fC.m29349f(userArgs.getUserInsets());
        Object m29325L = c6548fC.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            m29325L = AbstractC11621je0.m31648I(null);
            c6548fC.m29358j0(m29325L);
        }
        V31 v31 = (V31) m29325L;
        AdaptyFlowInsets AdaptyFlowInternal$lambda$1 = AdaptyFlowInternal$lambda$1(v31);
        c6548fC.m29338Z(2029390527);
        if (AdaptyFlowInternal$lambda$1 == null) {
            AdaptyFlowInternal$lambda$1 = userArgs.getUserInsets();
        } else {
            c6548fC.m29338Z(2029390597);
            boolean systemInsetsDelivered = InsetWrapperKt.systemInsetsDelivered(c6548fC, 0);
            c6548fC.m29367p(false);
            if (systemInsetsDelivered) {
                AdaptyFlowInternal$lambda$1 = userArgs.getUserInsets();
            }
        }
        c6548fC.m29367p(false);
        AbstractC9028Gz0.m2873c(new C11021fv1[]{AbstractC1277TC.f14557n.mo1432a(viewConfig.getIsRtl() ? EnumC10270bJ0.f21743b : EnumC10270bJ0.f21742a), InsetWrapperKt.getLocalCustomInsets().mo1432a(InsetWrapperKt.wrap(AdaptyFlowInternal$lambda$1))}, FB1.m2147S(c6548fC, 2015465567, new AdaptyFlowInternalKt$AdaptyFlowInternal$1(flowViewModel, v31, viewConfig, userArgs)), c6548fC, 56);
        ND1 m29369r2 = c6548fC.m29369r();
        if (m29369r2 == null) {
            return;
        }
        m29369r2.f9985d = new AdaptyFlowInternalKt$AdaptyFlowInternal$2(flowViewModel, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdaptyFlowInsets AdaptyFlowInternal$lambda$1(V31 v31) {
        return (AdaptyFlowInsets) v31.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AlertActionButton(Message.JSCallback.ShowAlertDialog.AlertAction alertAction, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C0729Kr m4555a;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1209130574);
        if ((i & 14) == 0) {
            i2 = (c6548fC.m29349f(alertAction) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            if (WhenMappings.$EnumSwitchMapping$0[alertAction.getStyle().ordinal()] == 1) {
                c6548fC.m29338Z(-2043914435);
                C13273tk1 c13273tk1 = AbstractC0796Lr.f8978a;
                m4555a = AbstractC0796Lr.m4556b(0L, ((C0737Kz) c6548fC.m29357j(AbstractC0868Mz.f9806a)).f8349w, c6548fC, 13);
                c6548fC.m29367p(false);
            } else {
                c6548fC.m29338Z(-2043914255);
                C13273tk1 c13273tk12 = AbstractC0796Lr.f8978a;
                m4555a = AbstractC0796Lr.m4555a((C0737Kz) c6548fC.m29357j(AbstractC0868Mz.f9806a));
                c6548fC.m29367p(false);
            }
            boolean m29349f = c6548fC.m29349f(function1) | c6548fC.m29349f(alertAction);
            Object m29325L = c6548fC.m29325L();
            if (m29349f || m29325L == C1472WB.f16785a) {
                m29325L = new AdaptyFlowInternalKt$AlertActionButton$1$1(function1, alertAction);
                c6548fC.m29358j0(m29325L);
            }
            U51.m7247f((InterfaceC13254te0) m29325L, null, false, null, m4555a, null, FB1.m2147S(c6548fC, -1919177973, new AdaptyFlowInternalKt$AlertActionButton$2(alertAction)), c6548fC, 805306368, 494);
            c6548fC = c6548fC;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new AdaptyFlowInternalKt$AlertActionButton$3(alertAction, function1, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AlertDialogHost(com.adapty.p007ui.internal.store.AlertDialogState r22, kotlin.jvm.functions.Function1 r23, p000.InterfaceC1537XB r24, int r25) {
        /*
            r0 = r22
            r1 = r23
            r2 = r25
            r3 = r24
            fC r3 = (p000.C6548fC) r3
            r4 = 1583733605(0x5e65db65, float:4.14073578E18)
            r3.m29340a0(r4)
            java.util.List r4 = r0.getActions()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L1a:
            boolean r5 = r4.hasNext()
            r6 = 0
            if (r5 == 0) goto L31
            java.lang.Object r5 = r4.next()
            r7 = r5
            com.adapty.ui.internal.store.Message$JSCallback$ShowAlertDialog$AlertAction r7 = (com.adapty.ui.internal.store.Message.JSCallback.ShowAlertDialog.AlertAction) r7
            com.adapty.ui.internal.store.Message$JSCallback$ShowAlertDialog$AlertAction$Style r7 = r7.getStyle()
            com.adapty.ui.internal.store.Message$JSCallback$ShowAlertDialog$AlertAction$Style r8 = com.adapty.ui.internal.store.Message.JSCallback.ShowAlertDialog.AlertAction.Style.CANCEL
            if (r7 != r8) goto L1a
            goto L32
        L31:
            r5 = r6
        L32:
            com.adapty.ui.internal.store.Message$JSCallback$ShowAlertDialog$AlertAction r5 = (com.adapty.ui.internal.store.Message.JSCallback.ShowAlertDialog.AlertAction) r5
            java.util.List r4 = r0.getActions()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r4 = r4.iterator()
        L43:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L56
            java.lang.Object r8 = r4.next()
            r9 = r8
            com.adapty.ui.internal.store.Message$JSCallback$ShowAlertDialog$AlertAction r9 = (com.adapty.ui.internal.store.Message.JSCallback.ShowAlertDialog.AlertAction) r9
            if (r9 == r5) goto L43
            r7.add(r8)
            goto L43
        L56:
            java.lang.String r4 = r0.getTitle()
            if (r4 == 0) goto L73
            int r8 = r4.length()
            if (r8 <= 0) goto L63
            goto L64
        L63:
            r4 = r6
        L64:
            if (r4 == 0) goto L73
            com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AlertDialogHost$2$1 r8 = new com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AlertDialogHost$2$1
            r8.<init>(r4)
            r4 = 956301948(0x3900027c, float:1.2207957E-4)
            wB r4 = p000.FB1.m2147S(r3, r4, r8)
            goto L74
        L73:
            r4 = r6
        L74:
            java.lang.String r8 = r0.getMessage()
            if (r8 == 0) goto L91
            int r9 = r8.length()
            if (r9 <= 0) goto L81
            goto L82
        L81:
            r8 = r6
        L82:
            if (r8 == 0) goto L91
            com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AlertDialogHost$4$1 r9 = new com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AlertDialogHost$4$1
            r9.<init>(r8)
            r8 = 1760715272(0x68f26208, float:9.1569684E24)
            wB r8 = p000.FB1.m2147S(r3, r8, r9)
            goto L92
        L91:
            r8 = r6
        L92:
            if (r5 == 0) goto La0
            com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AlertDialogHost$5$1 r6 = new com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AlertDialogHost$5$1
            r6.<init>(r5, r1, r2)
            r5 = -987769819(0xffffffffc51fd425, float:-2557.259)
            wB r6 = p000.FB1.m2147S(r3, r5, r6)
        La0:
            boolean r5 = r3.m29349f(r1)
            java.lang.Object r9 = r3.m29325L()
            if (r5 != 0) goto Lae
            Z81 r5 = p000.C1472WB.f16785a
            if (r9 != r5) goto Lb6
        Lae:
            com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AlertDialogHost$6$1 r9 = new com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AlertDialogHost$6$1
            r9.<init>(r1)
            r3.m29358j0(r9)
        Lb6:
            te0 r9 = (p000.InterfaceC13254te0) r9
            com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AlertDialogHost$7 r5 = new com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AlertDialogHost$7
            r5.<init>(r0, r1, r2, r7)
            r7 = -391283795(0xffffffffe8ad7bad, float:-6.5540065E24)
            wB r5 = p000.FB1.m2147S(r3, r7, r5)
            r19 = 0
            r21 = 48
            r7 = r4
            r4 = r5
            r5 = 0
            r20 = r3
            r3 = r9
            r9 = 0
            r10 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            p000.AbstractC13263th0.m34706a(r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r16, r18, r19, r20, r21)
            ND1 r3 = r20.m29369r()
            if (r3 != 0) goto Le3
            return
        Le3:
            com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AlertDialogHost$8 r4 = new com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AlertDialogHost$8
            r4.<init>(r0, r1, r2)
            r3.f9985d = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.AdaptyFlowInternalKt.AlertDialogHost(com.adapty.ui.internal.store.AlertDialogState, kotlin.jvm.functions.Function1, XB, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0283 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0248 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0193 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x043c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0333  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void NavigatorLayer(com.adapty.p007ui.internal.p008ui.VisibleNavigator r33, kotlin.jvm.functions.Function1 r34, com.adapty.ui.AdaptyUI.FlowConfiguration.ScreenBundle r35, p000.InterfaceC1537XB r36, int r37) {
        /*
            Method dump skipped, instructions count: 1095
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.AdaptyFlowInternalKt.NavigatorLayer(com.adapty.ui.internal.ui.VisibleNavigator, kotlin.jvm.functions.Function1, com.adapty.ui.AdaptyUI$FlowConfiguration$ScreenBundle, XB, int):void");
    }

    private static final boolean NavigatorLayer$lambda$16(V31 v31) {
        return ((Boolean) v31.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NavigatorLayer$lambda$17(V31 v31, boolean z) {
        v31.setValue(Boolean.valueOf(z));
    }

    public static final void OnScreenLifecycle(Object obj, InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "onEnter");
        AbstractC10379bz0.m10865q(interfaceC13254te02, "onExit");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(143866638);
        XN0 xn0 = (XN0) c6548fC.m29357j(AQ0.f216a);
        AbstractC9028Gz0.m2877e(xn0, new AdaptyFlowInternalKt$OnScreenLifecycle$1(xn0, (V31) C90.m1072X(new Object[]{obj}, null, AdaptyFlowInternalKt$OnScreenLifecycle$hasAppeared$1.INSTANCE, c6548fC, 3080, 6), interfaceC13254te0, (Context) c6548fC.m29357j(AbstractC1010P8.f11357b), interfaceC13254te02), c6548fC);
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new AdaptyFlowInternalKt$OnScreenLifecycle$2(obj, interfaceC13254te0, interfaceC13254te02, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Message backActionToMessage(Action action, String str) {
        String func = action.getFunc();
        if (!AbstractC10379bz0.m10859k(func, "SDK.closeScreen")) {
            if (AbstractC10379bz0.m10859k(func, "SDK.closeAll")) {
                return Message.JSCallback.CloseAll.INSTANCE;
            }
            UtilsKt.log(AdaptyLogLevel.WARN, new AdaptyFlowInternalKt$backActionToMessage$1(action));
            return Message.JSCallback.CloseAll.INSTANCE;
        }
        Object obj = action.getParams$adapty_ui_release().get("navigatorId");
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 != null) {
            str = str2;
        }
        return new Message.JSCallback.CloseScreen(str, "on_disappear");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createActionHandler(FlowViewModel flowViewModel, final Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1496126778);
        boolean m29349f = c6548fC.m29349f(flowViewModel);
        Object m29325L = c6548fC.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            m29325L = new ActionHandler() { // from class: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1
                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onChangeFocus(String str) {
                    Function1.this.invoke(new Message.JSCallback.ChangeFocus(str));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onCloseAll() {
                    Function1.this.invoke(Message.JSCallback.CloseAll.INSTANCE);
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onCloseScreen(String str, String str2) {
                    AbstractC10379bz0.m10865q(str, "navigatorId");
                    AbstractC10379bz0.m10865q(str2, "transitionId");
                    Function1.this.invoke(new Message.JSCallback.CloseScreen(str, str2));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onJsError(String str) {
                    AbstractC10379bz0.m10865q(str, "message");
                    Function1.this.invoke(new Message.JSError(str));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onMoveScroll(String str, String str2, String str3) {
                    AbstractC10379bz0.m10865q(str, "instanceId");
                    AbstractC10379bz0.m10865q(str2, "kind");
                    AbstractC10379bz0.m10865q(str3, "value");
                    Function1.this.invoke(new Message.JSCallback.MoveScroll(str, str2, str3));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onOpenScreen(NavigationEntry navigationEntry) {
                    AbstractC10379bz0.m10865q(navigationEntry, "navEntry");
                    Function1.this.invoke(new Message.JSCallback.OpenScreen(navigationEntry));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onOpenUrl(Message.JSCallback.OpenUrl.Source source, String str) {
                    AbstractC10379bz0.m10865q(source, "source");
                    Function1.this.invoke(new Message.JSCallback.OpenUrl(source, str));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onPurchaseProduct(String str, String str2, String str3) {
                    AbstractC10379bz0.m10865q(str, InAppPurchaseMetaData.KEY_PRODUCT_ID);
                    Function1.this.invoke(new Message.JSCallback.PurchaseProduct(str, str2, str3));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onRestorePurchases(String str) {
                    Function1.this.invoke(new Message.JSCallback.RestorePurchases(str));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onSelectProduct(String str, String str2) {
                    AbstractC10379bz0.m10865q(str, InAppPurchaseMetaData.KEY_PRODUCT_ID);
                    Function1.this.invoke(new Message.JSCallback.SelectProduct(str, str2));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onSendAnalyticsEvent(String str, Map<String, ? extends Object> map) {
                    AbstractC10379bz0.m10865q(str, "name");
                    AbstractC10379bz0.m10865q(map, "params");
                    Function1.this.invoke(new Message.JSCallback.SendAnalyticsEvent(str, map));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onSendEvents(String str, List<String> list) {
                    AbstractC10379bz0.m10865q(list, "eventIds");
                    Function1.this.invoke(new Message.JSCallback.SendEvents(str, list));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onSetTimer(String str, Long l, Long l2, String str2) {
                    AbstractC10379bz0.m10865q(str, "timerId");
                    Function1.this.invoke(new Message.JSCallback.SetTimer(str, l, l2, str2));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onShowAlertDialog(String str, String str2, List<Message.JSCallback.ShowAlertDialog.AlertAction> list, String str3) {
                    AbstractC10379bz0.m10865q(list, "actions");
                    Function1.this.invoke(new Message.JSCallback.ShowAlertDialog(str, str2, list, str3));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onShowAppRate() {
                    Function1.this.invoke(Message.JSCallback.ShowAppRate.INSTANCE);
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onShowRequestPermission(String str, Map<String, String> map, String str2) {
                    Function1.this.invoke(new Message.JSCallback.ShowRequestPermission(str, map, str2));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onUserCustomAction(String str) {
                    AbstractC10379bz0.m10865q(str, "userCustomId");
                    Function1.this.invoke(new Message.JSCallback.CustomAction(str));
                }

                @Override // com.adapty.p007ui.internal.script.ActionHandler
                public void onWebPurchaseProduct(String str, String str2, String str3, String str4) {
                    AbstractC10379bz0.m10865q(str, InAppPurchaseMetaData.KEY_PRODUCT_ID);
                    Function1.this.invoke(new Message.JSCallback.WebPurchaseProduct(str, str2, str3, str4));
                }
            };
            c6548fC.m29358j0(m29325L);
        }
        flowViewModel.setActionHandler((AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1) m29325L);
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new AdaptyFlowInternalKt$createActionHandler$1(flowViewModel, function1, i);
    }

    public static final List<Action> resolveScreenLifecycle(LifecycleEvent lifecycleEvent, NavigationEntry navigationEntry, AdaptyUI.FlowConfiguration.ScreenBundle screenBundle, AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig) {
        AbstractC10379bz0.m10865q(lifecycleEvent, "event");
        AbstractC10379bz0.m10865q(navigationEntry, "entry");
        AbstractC10379bz0.m10865q(screenBundle, "screenBundle");
        AbstractC10379bz0.m10865q(navigatorConfig, "navigatorConfig");
        AdaptyUI.FlowConfiguration.Screen screen = screenBundle.getScreens().get(navigationEntry.getScreenType());
        int[] iArr = WhenMappings.$EnumSwitchMapping$1;
        int i = iArr[lifecycleEvent.ordinal()];
        List<Action> list = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (screen != null) {
                        list = screen.getOnDidDisappear$adapty_ui_release();
                    }
                } else if (screen != null) {
                    list = screen.getOnWillDisappear$adapty_ui_release();
                }
            } else if (screen != null) {
                list = screen.getOnDidAppear$adapty_ui_release();
            }
        } else if (screen != null) {
            list = screen.getOnWillAppear$adapty_ui_release();
        }
        if (list != null) {
            return list;
        }
        int i2 = iArr[lifecycleEvent.ordinal()];
        if (i2 == 1) {
            return navigatorConfig.getOnWillAppear();
        }
        if (i2 == 2) {
            return navigatorConfig.getOnDidAppear();
        }
        if (i2 == 3) {
            return navigatorConfig.getOnWillDisappear();
        }
        if (i2 == 4) {
            return navigatorConfig.getOnDidDisappear();
        }
        throw new NoWhenBranchMatchedException();
    }
}
