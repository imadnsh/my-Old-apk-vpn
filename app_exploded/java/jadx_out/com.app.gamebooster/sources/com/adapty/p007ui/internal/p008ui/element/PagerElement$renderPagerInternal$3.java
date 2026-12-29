package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC9917Xk1;
import p000.EI0;
import p000.InterfaceC10548d02;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.V31;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$3", m28806f = "PagerElement.kt", m28807l = {161, 162}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PagerElement$renderPagerInternal$3 extends P32 implements Function2 {
    final /* synthetic */ boolean $animationsDisabled;
    final /* synthetic */ InterfaceC10548d02 $isDragged;
    final /* synthetic */ AbstractC9917Xk1 $pagerState;
    final /* synthetic */ List<UIElement> $pages;
    final /* synthetic */ boolean $shouldAnimate;
    final /* synthetic */ V31 $wasFinishedForever;
    final /* synthetic */ V31 $wasInterrupted;
    int label;
    final /* synthetic */ PagerElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$3$1 */
    public static final class C22941 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ V31 $wasFinishedForever;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22941(V31 v31) {
            super(0);
            this.$wasFinishedForever = v31;
        }

        @Override // p000.InterfaceC13254te0
        public /* bridge */ /* synthetic */ Object invoke() {
            m36586invoke();
            return Ti2.f14964a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m36586invoke() {
            this.$wasFinishedForever.setValue(Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PagerElement$renderPagerInternal$3(InterfaceC10548d02 interfaceC10548d02, V31 v31, boolean z, PagerElement pagerElement, AbstractC9917Xk1 abstractC9917Xk1, List<? extends UIElement> list, boolean z2, V31 v312, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$isDragged = interfaceC10548d02;
        this.$wasInterrupted = v31;
        this.$shouldAnimate = z;
        this.this$0 = pagerElement;
        this.$pagerState = abstractC9917Xk1;
        this.$pages = list;
        this.$animationsDisabled = z2;
        this.$wasFinishedForever = v312;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new PagerElement$renderPagerInternal$3(this.$isDragged, this.$wasInterrupted, this.$shouldAnimate, this.this$0, this.$pagerState, this.$pages, this.$animationsDisabled, this.$wasFinishedForever, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((PagerElement$renderPagerInternal$3) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (p000.FB1.m2152Y(r5, r11) == r0) goto L28;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r11.label
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p000.AbstractC13426uh0.m34954S(r12)
            return r2
        L12:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1a:
            p000.AbstractC13426uh0.m34954S(r12)
            goto L6e
        L1e:
            p000.AbstractC13426uh0.m34954S(r12)
            d02 r12 = r11.$isDragged
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L36
            V31 r12 = r11.$wasInterrupted
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r12.setValue(r1)
        L36:
            boolean r12 = r11.$shouldAnimate
            if (r12 != 0) goto L3b
            goto L8b
        L3b:
            V31 r12 = r11.$wasInterrupted
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L5b
            com.adapty.ui.internal.ui.element.PagerElement r12 = r11.this$0
            com.adapty.ui.internal.ui.attributes.PagerAnimation r12 = r12.getAnimation()
            long r5 = r12.getAfterInteractionDelayMillis()
            r7 = 500(0x1f4, double:2.47E-321)
            int r12 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r12 >= 0) goto L65
            r5 = r7
            goto L65
        L5b:
            com.adapty.ui.internal.ui.element.PagerElement r12 = r11.this$0
            com.adapty.ui.internal.ui.attributes.PagerAnimation r12 = r12.getAnimation()
            long r5 = r12.getStartDelayMillis()
        L65:
            r11.label = r4
            java.lang.Object r12 = p000.FB1.m2152Y(r5, r11)
            if (r12 != r0) goto L6e
            goto L8a
        L6e:
            com.adapty.ui.internal.ui.element.PagerElement r4 = r11.this$0
            Xk1 r5 = r11.$pagerState
            java.util.List<com.adapty.ui.internal.ui.element.UIElement> r6 = r11.$pages
            com.adapty.ui.internal.ui.attributes.PagerAnimation r7 = r4.getAnimation()
            boolean r8 = r11.$animationsDisabled
            com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$3$1 r9 = new com.adapty.ui.internal.ui.element.PagerElement$renderPagerInternal$3$1
            V31 r12 = r11.$wasFinishedForever
            r9.<init>(r12)
            r11.label = r3
            r10 = r11
            java.lang.Object r12 = com.adapty.p007ui.internal.p008ui.element.PagerElement.access$slideNext(r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L8b
        L8a:
            return r0
        L8b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.PagerElement$renderPagerInternal$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
