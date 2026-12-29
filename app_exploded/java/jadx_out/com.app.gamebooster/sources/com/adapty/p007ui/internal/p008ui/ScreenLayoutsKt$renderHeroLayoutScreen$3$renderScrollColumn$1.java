package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.utils.ContentWrapper;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC8835Dj1;
import p000.AbstractC9028Gz0;
import p000.C6548fC;
import p000.EI0;
import p000.FB1;
import p000.HN1;
import p000.InterfaceC12841r31;
import p000.InterfaceC1537XB;
import p000.InterfaceC2015cR;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1 extends EI0 implements Function2 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ int $boxMaxHeightPx;
    final /* synthetic */ boolean $contentFillsViewport;
    final /* synthetic */ float $contentTopPadding;
    final /* synthetic */ ContentWrapper $contentWrapper;
    final /* synthetic */ InterfaceC2015cR $density;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC12841r31 $measuredContentHeightPxState;
    final /* synthetic */ InterfaceC12841r31 $measuredFooterHeightPxState;
    final /* synthetic */ HN1 $scrollState;
    final /* synthetic */ BaseProps $wrapperProps;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1$1 */
    public static final class C22701 extends EI0 implements Function2 {
        final /* synthetic */ int $$dirty;
        final /* synthetic */ int $boxMaxHeightPx;
        final /* synthetic */ boolean $contentFillsViewport;
        final /* synthetic */ float $contentTopPadding;
        final /* synthetic */ ContentWrapper $contentWrapper;
        final /* synthetic */ InterfaceC2015cR $density;
        final /* synthetic */ Function1 $dispatch;
        final /* synthetic */ InterfaceC12841r31 $measuredContentHeightPxState;
        final /* synthetic */ InterfaceC12841r31 $measuredFooterHeightPxState;
        final /* synthetic */ HN1 $scrollState;
        final /* synthetic */ BaseProps $wrapperProps;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22701(ContentWrapper contentWrapper, HN1 hn1, float f, InterfaceC2015cR interfaceC2015cR, BaseProps baseProps, int i, InterfaceC12841r31 interfaceC12841r31, boolean z, InterfaceC12841r31 interfaceC12841r312, Function1 function1, int i2) {
            super(2);
            this.$contentWrapper = contentWrapper;
            this.$scrollState = hn1;
            this.$contentTopPadding = f;
            this.$density = interfaceC2015cR;
            this.$wrapperProps = baseProps;
            this.$boxMaxHeightPx = i;
            this.$measuredFooterHeightPxState = interfaceC12841r31;
            this.$contentFillsViewport = z;
            this.$measuredContentHeightPxState = interfaceC12841r312;
            this.$dispatch = function1;
            this.$$dirty = i2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
            return Ti2.f14964a;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x00ba, code lost:
        
            if (p000.AbstractC10379bz0.m10859k(r7.m29325L(), java.lang.Integer.valueOf(r4)) == false) goto L19;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v2 */
        /* JADX WARN: Type inference failed for: r9v3, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r9v4 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void invoke(p000.InterfaceC1537XB r31, int r32) {
            /*
                Method dump skipped, instructions count: 555
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1.C22701.invoke(XB, int):void");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenLayoutsKt$renderHeroLayoutScreen$3$renderScrollColumn$1(ContentWrapper contentWrapper, HN1 hn1, float f, InterfaceC2015cR interfaceC2015cR, BaseProps baseProps, int i, InterfaceC12841r31 interfaceC12841r31, boolean z, InterfaceC12841r31 interfaceC12841r312, Function1 function1, int i2) {
        super(2);
        this.$contentWrapper = contentWrapper;
        this.$scrollState = hn1;
        this.$contentTopPadding = f;
        this.$density = interfaceC2015cR;
        this.$wrapperProps = baseProps;
        this.$boxMaxHeightPx = i;
        this.$measuredFooterHeightPxState = interfaceC12841r31;
        this.$contentFillsViewport = z;
        this.$measuredContentHeightPxState = interfaceC12841r312;
        this.$dispatch = function1;
        this.$$dirty = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        AbstractC9028Gz0.m2871b(AbstractC8835Dj1.f2865a.mo1432a(null), FB1.m2147S(interfaceC1537XB, 1600920330, new C22701(this.$contentWrapper, this.$scrollState, this.$contentTopPadding, this.$density, this.$wrapperProps, this.$boxMaxHeightPx, this.$measuredFooterHeightPxState, this.$contentFillsViewport, this.$measuredContentHeightPxState, this.$dispatch, this.$$dirty)), interfaceC1537XB, 56);
    }
}
