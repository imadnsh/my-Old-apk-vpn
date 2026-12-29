package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC11621je0;
import p000.AbstractC13426uh0;
import p000.C1090QL;
import p000.C90;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC1023PL;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.DateTimePickerElementKt$InlineDatePicker$1$1", m28806f = "DateTimePickerElement.kt", m28807l = {433}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$InlineDatePicker$1$1 extends P32 implements Function2 {
    final /* synthetic */ long $currentMs;
    final /* synthetic */ Function1 $onChange;
    final /* synthetic */ InterfaceC1023PL $state;
    int label;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.DateTimePickerElementKt$InlineDatePicker$1$1$1 */
    public static final class C22791 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ InterfaceC1023PL $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22791(InterfaceC1023PL interfaceC1023PL) {
            super(0);
            this.$state = interfaceC1023PL;
        }

        @Override // p000.InterfaceC13254te0
        public final Long invoke() {
            return ((C1090QL) this.$state).m6003b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePickerElementKt$InlineDatePicker$1$1(InterfaceC1023PL interfaceC1023PL, long j, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$state = interfaceC1023PL;
        this.$currentMs = j;
        this.$onChange = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new DateTimePickerElementKt$InlineDatePicker$1$1(this.$state, this.$currentMs, this.$onChange, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((DateTimePickerElementKt$InlineDatePicker$1$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC13999y90 m1108u = C90.m1108u(AbstractC11621je0.m31659T(new C22791(this.$state)));
            final long j = this.$currentMs;
            final Function1 function1 = this.$onChange;
            A90 a90 = new A90() { // from class: com.adapty.ui.internal.ui.element.DateTimePickerElementKt$InlineDatePicker$1$1.2
                @Override // p000.A90
                public final Object emit(Long l, InterfaceC8489yF interfaceC8489yF) {
                    if (l != null) {
                        if (l.longValue() != j) {
                            function1.invoke(l);
                        }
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
