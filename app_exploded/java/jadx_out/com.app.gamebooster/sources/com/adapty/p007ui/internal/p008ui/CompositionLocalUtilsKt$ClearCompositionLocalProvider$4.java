package com.adapty.p007ui.internal.p008ui;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10695dv1;
import p000.Cg2;
import p000.EI0;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CompositionLocalUtilsKt$ClearCompositionLocalProvider$4 extends EI0 implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ AbstractC10695dv1[] $locals;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompositionLocalUtilsKt$ClearCompositionLocalProvider$4(AbstractC10695dv1[] abstractC10695dv1Arr, Function2 function2, int i) {
        super(2);
        this.$locals = abstractC10695dv1Arr;
        this.$content = function2;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10695dv1[] abstractC10695dv1Arr = this.$locals;
        CompositionLocalUtilsKt.ClearCompositionLocalProvider((AbstractC10695dv1[]) Arrays.copyOf(abstractC10695dv1Arr, abstractC10695dv1Arr.length), this.$content, interfaceC1537XB, Cg2.m1345r0(this.$$changed | 1));
    }
}
