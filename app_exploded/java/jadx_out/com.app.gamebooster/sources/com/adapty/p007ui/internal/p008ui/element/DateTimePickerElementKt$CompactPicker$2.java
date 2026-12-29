package com.adapty.p007ui.internal.p008ui.element;

import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0892NL;
import p000.AbstractC10379bz0;
import p000.AbstractC1745aL;
import p000.C1472WB;
import p000.C6548fC;
import p000.EI0;
import p000.FB1;
import p000.InterfaceC1023PL;
import p000.InterfaceC13254te0;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;
import p000.InterfaceC9040He0;
import p000.Ti2;
import p000.U51;
import p000.V31;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$CompactPicker$2 extends EI0 implements Function2 {
    final /* synthetic */ long $currentMs;
    final /* synthetic */ V31 $dateDialogOpen$delegate;
    final /* synthetic */ Function1 $onChange;
    final /* synthetic */ InterfaceC1023PL $state;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.DateTimePickerElementKt$CompactPicker$2$2 */
    public static final class C22742 extends EI0 implements Function2 {
        final /* synthetic */ long $currentMs;
        final /* synthetic */ V31 $dateDialogOpen$delegate;
        final /* synthetic */ Function1 $onChange;
        final /* synthetic */ InterfaceC1023PL $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22742(InterfaceC1023PL interfaceC1023PL, Function1 function1, long j, V31 v31) {
            super(2);
            this.$state = interfaceC1023PL;
            this.$onChange = function1;
            this.$currentMs = j;
            this.$dateDialogOpen$delegate = v31;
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
            InterfaceC1023PL interfaceC1023PL = this.$state;
            Function1 function1 = this.$onChange;
            Long valueOf = Long.valueOf(this.$currentMs);
            V31 v31 = this.$dateDialogOpen$delegate;
            Object[] objArr = {interfaceC1023PL, function1, valueOf, v31};
            InterfaceC1023PL interfaceC1023PL2 = this.$state;
            Function1 function12 = this.$onChange;
            long j = this.$currentMs;
            boolean z = false;
            for (int i2 = 0; i2 < 4; i2++) {
                z |= ((C6548fC) interfaceC1537XB).m29349f(objArr[i2]);
            }
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            Object m29325L = c6548fC2.m29325L();
            if (z || m29325L == C1472WB.f16785a) {
                DateTimePickerElementKt$CompactPicker$2$2$1$1 dateTimePickerElementKt$CompactPicker$2$2$1$1 = new DateTimePickerElementKt$CompactPicker$2$2$1$1(interfaceC1023PL2, function12, j, v31);
                c6548fC2.m29358j0(dateTimePickerElementKt$CompactPicker$2$2$1$1);
                m29325L = dateTimePickerElementKt$CompactPicker$2$2$1$1;
            }
            U51.m7247f((InterfaceC13254te0) m29325L, null, false, null, null, null, ComposableSingletons$DateTimePickerElementKt.INSTANCE.m36556getLambda1$adapty_ui_release(), c6548fC2, 805306368, 510);
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.DateTimePickerElementKt$CompactPicker$2$3 */
    public static final class C22753 extends EI0 implements Function2 {
        final /* synthetic */ V31 $dateDialogOpen$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22753(V31 v31) {
            super(2);
            this.$dateDialogOpen$delegate = v31;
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
            V31 v31 = this.$dateDialogOpen$delegate;
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            boolean m29349f = c6548fC2.m29349f(v31);
            Object m29325L = c6548fC2.m29325L();
            if (m29349f || m29325L == C1472WB.f16785a) {
                m29325L = new DateTimePickerElementKt$CompactPicker$2$3$1$1(v31);
                c6548fC2.m29358j0(m29325L);
            }
            U51.m7247f((InterfaceC13254te0) m29325L, null, false, null, null, null, ComposableSingletons$DateTimePickerElementKt.INSTANCE.m36557getLambda2$adapty_ui_release(), c6548fC2, 805306368, 510);
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.DateTimePickerElementKt$CompactPicker$2$4 */
    public static final class C22764 extends EI0 implements InterfaceC9040He0 {
        final /* synthetic */ InterfaceC1023PL $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22764(InterfaceC1023PL interfaceC1023PL) {
            super(3);
            this.$state = interfaceC1023PL;
        }

        @Override // p000.InterfaceC9040He0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((InterfaceC1934bA) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
            return Ti2.f14964a;
        }

        public final void invoke(InterfaceC1934bA interfaceC1934bA, InterfaceC1537XB interfaceC1537XB, int i) {
            AbstractC10379bz0.m10865q(interfaceC1934bA, "$this$DatePickerDialog");
            if ((i & 81) == 16) {
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29314A()) {
                    c6548fC.m29330R();
                    return;
                }
            }
            AbstractC0892NL.m4933b(this.$state, null, null, null, null, false, null, interfaceC1537XB, 0, 126);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePickerElementKt$CompactPicker$2(V31 v31, InterfaceC1023PL interfaceC1023PL, Function1 function1, long j) {
        super(2);
        this.$dateDialogOpen$delegate = v31;
        this.$state = interfaceC1023PL;
        this.$onChange = function1;
        this.$currentMs = j;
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
        V31 v31 = this.$dateDialogOpen$delegate;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        boolean m29349f = c6548fC2.m29349f(v31);
        Object m29325L = c6548fC2.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            m29325L = new DateTimePickerElementKt$CompactPicker$2$1$1(v31);
            c6548fC2.m29358j0(m29325L);
        }
        AbstractC1745aL.m9238a((InterfaceC13254te0) m29325L, FB1.m2147S(c6548fC2, -1003817018, new C22742(this.$state, this.$onChange, this.$currentMs, this.$dateDialogOpen$delegate)), null, FB1.m2147S(c6548fC2, 183160324, new C22753(this.$dateDialogOpen$delegate)), null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, null, FB1.m2147S(c6548fC2, -1483003889, new C22764(this.$state)), c6548fC2, 100666416);
    }
}
