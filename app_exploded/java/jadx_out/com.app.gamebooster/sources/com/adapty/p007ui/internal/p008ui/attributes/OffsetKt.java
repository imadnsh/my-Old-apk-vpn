package com.adapty.p007ui.internal.p008ui.attributes;

import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C6548fC;
import p000.InterfaceC1537XB;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Offset;", "Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "asDpOffset", "(Lcom/adapty/ui/internal/ui/attributes/Offset;LXB;I)Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OffsetKt {
    public static final DpOffset asDpOffset(Offset offset, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(offset, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-808492992);
        DpOffset dpOffset = new DpOffset(DimUnitKt.toExactDp(offset.getY(), DimSpec.Axis.Y, c6548fC, 48), DimUnitKt.toExactDp(offset.getX(), DimSpec.Axis.X, c6548fC, 48));
        c6548fC.m29367p(false);
        return dpOffset;
    }
}
