package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.attributes.TextAlign;
import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.Cg2;
import p000.EI0;
import p000.InterfaceC11202h11;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BaseTextElement$renderTextInternal$2 extends EI0 implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ Integer $maxLines;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ BaseTextElement.OnOverflowMode $onOverflow;
    final /* synthetic */ Function2 $resolveText;
    final /* synthetic */ TextAlign $textAlign;
    final /* synthetic */ BaseTextElement.Attributes $textAttrs;
    final /* synthetic */ BaseTextElement $tmp4_rcvr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTextElement$renderTextInternal$2(BaseTextElement baseTextElement, BaseTextElement.Attributes attributes, TextAlign textAlign, Integer num, BaseTextElement.OnOverflowMode onOverflowMode, InterfaceC11202h11 interfaceC11202h11, Function1 function1, Function2 function2, int i, int i2) {
        super(2);
        this.$tmp4_rcvr = baseTextElement;
        this.$textAttrs = attributes;
        this.$textAlign = textAlign;
        this.$maxLines = num;
        this.$onOverflow = onOverflowMode;
        this.$modifier = interfaceC11202h11;
        this.$dispatch = function1;
        this.$resolveText = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        this.$tmp4_rcvr.renderTextInternal(this.$textAttrs, this.$textAlign, this.$maxLines, this.$onOverflow, this.$modifier, this.$dispatch, this.$resolveText, interfaceC1537XB, Cg2.m1345r0(this.$$changed | 1), this.$$default);
    }
}
