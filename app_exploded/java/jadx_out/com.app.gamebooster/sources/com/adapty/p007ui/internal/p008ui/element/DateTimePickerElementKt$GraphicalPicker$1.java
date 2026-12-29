package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0785Lh;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.AbstractC1655Yz;
import p000.C0039Ab;
import p000.C0648Jh;
import p000.C10713e11;
import p000.C1081QC;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C1734aA;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.InterfaceC11202h11;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.Ti2;
import p000.Z81;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$GraphicalPicker$1 extends EI0 implements Function2 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ long $currentMs;
    final /* synthetic */ Long $maxMs;
    final /* synthetic */ Long $minMs;
    final /* synthetic */ Function1 $onChange;
    final /* synthetic */ boolean $showDate;
    final /* synthetic */ boolean $showTime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePickerElementKt$GraphicalPicker$1(boolean z, long j, Long l, Long l2, Function1 function1, int i, boolean z2) {
        super(2);
        this.$showDate = z;
        this.$currentMs = j;
        this.$minMs = l;
        this.$maxMs = l2;
        this.$onChange = function1;
        this.$$dirty = i;
        this.$showTime = z2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        long j;
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        C0648Jh m4472g = AbstractC0785Lh.m4472g(12);
        boolean z = this.$showDate;
        long j2 = this.$currentMs;
        Long l = this.$minMs;
        Long l2 = this.$maxMs;
        Function1 function1 = this.$onChange;
        int i2 = this.$$dirty;
        boolean z2 = this.$showTime;
        C1734aA m8779a = AbstractC1655Yz.m8779a(m4472g, C14046yV0.f61203n, interfaceC1537XB, 6);
        int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, C10713e11.f43760a);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC2.m29344c0();
        if (c6548fC2.f44762S) {
            c6548fC2.m29359k(c1081qc);
        } else {
            c6548fC2.m29364m0();
        }
        C90.m1074Z(interfaceC1537XB, m8779a, C1276TB.f14537f);
        C90.m1074Z(interfaceC1537XB, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y))) {
            AbstractC0804Lz.m4602s(m33931y, c6548fC2, m33931y, c0039Ab);
        }
        C90.m1074Z(interfaceC1537XB, m34941E, C1276TB.f14535d);
        c6548fC2.m29338Z(1742873412);
        Z81 z81 = C1472WB.f16785a;
        if (z) {
            boolean m29349f = c6548fC2.m29349f(Long.valueOf(j2)) | c6548fC2.m29349f(function1);
            Object m29325L = c6548fC2.m29325L();
            if (m29349f || m29325L == z81) {
                m29325L = new DateTimePickerElementKt$GraphicalPicker$1$1$1$1(function1, j2);
                c6548fC2.m29358j0(m29325L);
            }
            int i3 = i2 >> 6;
            j = j2;
            DateTimePickerElementKt.InlineDatePicker(j, l, l2, (Function1) m29325L, interfaceC1537XB, (i2 & 14) | (i3 & 112) | (i3 & 896));
        } else {
            j = j2;
        }
        c6548fC2.m29367p(false);
        if (z2) {
            boolean m29349f2 = c6548fC2.m29349f(Long.valueOf(j)) | c6548fC2.m29349f(function1);
            Object m29325L2 = c6548fC2.m29325L();
            if (m29349f2 || m29325L2 == z81) {
                m29325L2 = new DateTimePickerElementKt$GraphicalPicker$1$1$2$1(function1, j);
                c6548fC2.m29358j0(m29325L2);
            }
            DateTimePickerElementKt.InlineTimePicker(j, (Function2) m29325L2, interfaceC1537XB, i2 & 14);
        }
        c6548fC2.m29367p(true);
    }
}
