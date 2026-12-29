package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC11621je0;
import p000.AbstractC13426uh0;
import p000.C90;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC13899xb2;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.DateTimePickerElementKt$InlineTimePicker$1", m28806f = "DateTimePickerElement.kt", m28807l = {454}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$InlineTimePicker$1 extends P32 implements Function2 {
    final /* synthetic */ int $initialHour;
    final /* synthetic */ int $initialMinute;
    final /* synthetic */ Function2 $onChange;
    final /* synthetic */ InterfaceC13899xb2 $state;
    int label;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.DateTimePickerElementKt$InlineTimePicker$1$1 */
    public static final class C22811 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ InterfaceC13899xb2 $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22811(InterfaceC13899xb2 interfaceC13899xb2) {
            super(0);
            this.$state = interfaceC13899xb2;
        }

        @Override // p000.InterfaceC13254te0
        public final Pair<Integer, Integer> invoke() {
            return new Pair<>(Integer.valueOf(this.$state.mo2099h()), Integer.valueOf(this.$state.mo2097f()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePickerElementKt$InlineTimePicker$1(InterfaceC13899xb2 interfaceC13899xb2, int i, int i2, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$state = interfaceC13899xb2;
        this.$initialHour = i;
        this.$initialMinute = i2;
        this.$onChange = function2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new DateTimePickerElementKt$InlineTimePicker$1(this.$state, this.$initialHour, this.$initialMinute, this.$onChange, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((DateTimePickerElementKt$InlineTimePicker$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC13999y90 m1108u = C90.m1108u(AbstractC11621je0.m31659T(new C22811(this.$state)));
            final int i2 = this.$initialHour;
            final int i3 = this.$initialMinute;
            final Function2 function2 = this.$onChange;
            A90 a90 = new A90() { // from class: com.adapty.ui.internal.ui.element.DateTimePickerElementKt$InlineTimePicker$1.2
                @Override // p000.A90
                public final Object emit(Pair<Integer, Integer> pair, InterfaceC8489yF interfaceC8489yF) {
                    int intValue = ((Number) pair.f51157a).intValue();
                    int intValue2 = ((Number) pair.f51158b).intValue();
                    if (intValue != i2 || intValue2 != i3) {
                        function2.invoke(new Integer(intValue), new Integer(intValue2));
                    }
                    return Ti2.f14964a;
                }
            };
            this.label = 1;
            if (m1108u.collect(a90, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
