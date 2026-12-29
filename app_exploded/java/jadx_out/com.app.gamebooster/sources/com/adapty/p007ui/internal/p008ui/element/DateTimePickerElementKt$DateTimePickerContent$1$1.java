package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.DateTimePickerElementKt$DateTimePickerContent$1$1", m28806f = "DateTimePickerElement.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$DateTimePickerContent$1$1 extends P32 implements Function2 {
    final /* synthetic */ Long $resolvedMax;
    final /* synthetic */ Long $resolvedMin;
    int label;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.DateTimePickerElementKt$DateTimePickerContent$1$1$1 */
    public static final class C22781 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ Long $resolvedMax;
        final /* synthetic */ Long $resolvedMin;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22781(Long l, Long l2) {
            super(0);
            this.$resolvedMin = l;
            this.$resolvedMax = l2;
        }

        @Override // p000.InterfaceC13254te0
        public final String invoke() {
            return "UI v4.0.2: DateTimePicker: min (" + this.$resolvedMin + ") is later than max (" + this.$resolvedMax + "); clamping min to max";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePickerElementKt$DateTimePickerContent$1$1(Long l, Long l2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$resolvedMin = l;
        this.$resolvedMax = l2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new DateTimePickerElementKt$DateTimePickerContent$1$1(this.$resolvedMin, this.$resolvedMax, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((DateTimePickerElementKt$DateTimePickerContent$1$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        UtilsKt.log(AdaptyLogLevel.WARN, new C22781(this.$resolvedMin, this.$resolvedMax));
        return Ti2.f14964a;
    }
}
