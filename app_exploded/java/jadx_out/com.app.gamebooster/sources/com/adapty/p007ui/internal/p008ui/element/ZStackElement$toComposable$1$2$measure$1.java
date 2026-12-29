package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC10674do1;
import p000.AbstractC10837eo1;
import p000.EI0;
import p000.InterfaceC12584pX0;
import p000.InterfaceC7869p7;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ZStackElement$toComposable$1$2$measure$1 extends EI0 implements Function1 {
    final /* synthetic */ InterfaceC7869p7 $alignment;
    final /* synthetic */ int $height;
    final /* synthetic */ List<AbstractC10837eo1> $placeables;
    final /* synthetic */ InterfaceC12584pX0 $this_Layout;
    final /* synthetic */ int $width;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ZStackElement$toComposable$1$2$measure$1(List<? extends AbstractC10837eo1> list, InterfaceC7869p7 interfaceC7869p7, int i, int i2, InterfaceC12584pX0 interfaceC12584pX0) {
        super(1);
        this.$placeables = list;
        this.$alignment = interfaceC7869p7;
        this.$width = i;
        this.$height = i2;
        this.$this_Layout = interfaceC12584pX0;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AbstractC10674do1) obj);
        return Ti2.f14964a;
    }

    public final void invoke(AbstractC10674do1 abstractC10674do1) {
        AbstractC10379bz0.m10865q(abstractC10674do1, "$this$layout");
        List<AbstractC10837eo1> list = this.$placeables;
        InterfaceC7869p7 interfaceC7869p7 = this.$alignment;
        int i = this.$width;
        int i2 = this.$height;
        InterfaceC12584pX0 interfaceC12584pX0 = this.$this_Layout;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC10674do1.m28912o(abstractC10674do1, (AbstractC10837eo1) it.next(), interfaceC7869p7.mo312a((r12.f44409a << 32) | (r12.f44410b & 4294967295L), (i << 32) | (i2 & 4294967295L), interfaceC12584pX0.getLayoutDirection()));
        }
    }
}
