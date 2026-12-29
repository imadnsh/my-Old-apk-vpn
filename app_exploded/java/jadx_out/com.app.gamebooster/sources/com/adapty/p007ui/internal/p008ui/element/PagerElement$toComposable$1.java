package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC8835Dj1;
import p000.AbstractC9028Gz0;
import p000.C6548fC;
import p000.EI0;
import p000.FB1;
import p000.InterfaceC11202h11;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PagerElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ PagerElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.PagerElement$toComposable$1$1 */
    public static final class C22951 extends EI0 implements Function2 {
        final /* synthetic */ Function1 $dispatch;
        final /* synthetic */ InterfaceC11202h11 $modifier;
        final /* synthetic */ PagerElement this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22951(PagerElement pagerElement, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
            super(2);
            this.this$0 = pagerElement;
            this.$dispatch = function1;
            this.$modifier = interfaceC11202h11;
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
            this.this$0.renderPagerInternal(this.$dispatch, this.$modifier, interfaceC1537XB, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerElement$toComposable$1(PagerElement pagerElement, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        super(2);
        this.this$0 = pagerElement;
        this.$dispatch = function1;
        this.$modifier = interfaceC11202h11;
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
        AbstractC9028Gz0.m2871b(AbstractC8835Dj1.f2865a.mo1432a(null), FB1.m2147S(interfaceC1537XB, -339954726, new C22951(this.this$0, this.$dispatch, this.$modifier)), interfaceC1537XB, 56);
    }
}
