package com.adapty.p007ui.internal.p008ui.attributes;

import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.DimUnit;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.C0432GV;
import p000.C13273tk1;
import p000.C6548fC;
import p000.GD0;
import p000.InterfaceC12947rk1;
import p000.InterfaceC1537XB;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u001b\u0010\f\u001a\u00020\t*\u00020\u00008AX\u0080\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u001b\u0010\u000e\u001a\u00020\t*\u00020\u00008AX\u0080\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b\"\u001d\u0010\u0010\u001a\u00020\t*\u0004\u0018\u00010\u00008AX\u0080\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b\"\u001d\u0010\u0012\u001a\u00020\t*\u0004\u0018\u00010\u00008AX\u0080\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b\"\u0018\u0010\u0015\u001a\u00020\u0006*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;", "Lrk1;", "toPaddingValues", "(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)Lrk1;", "toPositivePaddingValues", "Lcom/adapty/ui/internal/ui/attributes/DimUnit;", "", "isNegative", "(Lcom/adapty/ui/internal/ui/attributes/DimUnit;)Z", "LGV;", "getHorizontalSum", "(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;LXB;I)F", "horizontalSum", "getVerticalSum", "verticalSum", "getHorizontalSumOrDefault", "horizontalSumOrDefault", "getVerticalSumOrDefault", "verticalSumOrDefault", "getHasAnyNegative", "(Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;)Z", "hasAnyNegative", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EdgeEntitiesKt {
    public static final boolean getHasAnyNegative(EdgeEntities edgeEntities) {
        AbstractC10379bz0.m10865q(edgeEntities, "<this>");
        return isNegative(edgeEntities.getStart()) || isNegative(edgeEntities.getTop()) || isNegative(edgeEntities.getEnd()) || isNegative(edgeEntities.getBottom());
    }

    public static final float getHorizontalSum(EdgeEntities edgeEntities, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(edgeEntities, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1448989357);
        DimUnit start = edgeEntities.getStart();
        DimSpec.Axis axis = DimSpec.Axis.X;
        float exactDp = DimUnitKt.toExactDp(edgeEntities.getEnd(), axis, c6548fC, 48) + DimUnitKt.toExactDp(start, axis, c6548fC, 48);
        c6548fC.m29367p(false);
        return exactDp;
    }

    public static final float getHorizontalSumOrDefault(EdgeEntities edgeEntities, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(2095132513);
        C0432GV c0432gv = edgeEntities == null ? null : new C0432GV(getHorizontalSum(edgeEntities, c6548fC, i & 14));
        float f = c0432gv != null ? c0432gv.f5027a : 0;
        c6548fC.m29367p(false);
        return f;
    }

    public static final float getVerticalSum(EdgeEntities edgeEntities, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(edgeEntities, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-760867731);
        DimUnit top = edgeEntities.getTop();
        DimSpec.Axis axis = DimSpec.Axis.Y;
        float exactDp = DimUnitKt.toExactDp(edgeEntities.getBottom(), axis, c6548fC, 48) + DimUnitKt.toExactDp(top, axis, c6548fC, 48);
        c6548fC.m29367p(false);
        return exactDp;
    }

    public static final float getVerticalSumOrDefault(EdgeEntities edgeEntities, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1666398085);
        C0432GV c0432gv = edgeEntities == null ? null : new C0432GV(getVerticalSum(edgeEntities, c6548fC, i & 14));
        float f = c0432gv != null ? c0432gv.f5027a : 0;
        c6548fC.m29367p(false);
        return f;
    }

    private static final boolean isNegative(DimUnit dimUnit) {
        if (dimUnit instanceof DimUnit.Exact) {
            return ((DimUnit.Exact) dimUnit).getValue$adapty_ui_release() < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        if (dimUnit instanceof DimUnit.ScreenFraction) {
            return ((DimUnit.ScreenFraction) dimUnit).getFraction$adapty_ui_release() < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        if (dimUnit instanceof DimUnit.SafeArea) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final InterfaceC12947rk1 toPaddingValues(EdgeEntities edgeEntities, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(edgeEntities, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1337762355);
        DimUnit start = edgeEntities.getStart();
        DimSpec.Axis axis = DimSpec.Axis.X;
        float exactDp = DimUnitKt.toExactDp(start, axis, c6548fC, 48);
        DimUnit top = edgeEntities.getTop();
        DimSpec.Axis axis2 = DimSpec.Axis.Y;
        C13273tk1 c13273tk1 = new C13273tk1(exactDp, DimUnitKt.toExactDp(top, axis2, c6548fC, 48), DimUnitKt.toExactDp(edgeEntities.getEnd(), axis, c6548fC, 48), DimUnitKt.toExactDp(edgeEntities.getBottom(), axis2, c6548fC, 48));
        c6548fC.m29367p(false);
        return c13273tk1;
    }

    public static final InterfaceC12947rk1 toPositivePaddingValues(EdgeEntities edgeEntities, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(edgeEntities, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1895370252);
        DimUnit start = edgeEntities.getStart();
        DimSpec.Axis axis = DimSpec.Axis.X;
        float f = 0;
        float f2 = ((C0432GV) GD0.m2523e(f, new C0432GV(DimUnitKt.toExactDp(start, axis, c6548fC, 48)))).f5027a;
        DimUnit top = edgeEntities.getTop();
        DimSpec.Axis axis2 = DimSpec.Axis.Y;
        C13273tk1 c13273tk1 = new C13273tk1(f2, ((C0432GV) GD0.m2523e(f, new C0432GV(DimUnitKt.toExactDp(top, axis2, c6548fC, 48)))).f5027a, ((C0432GV) GD0.m2523e(f, new C0432GV(DimUnitKt.toExactDp(edgeEntities.getEnd(), axis, c6548fC, 48)))).f5027a, ((C0432GV) GD0.m2523e(f, new C0432GV(DimUnitKt.toExactDp(edgeEntities.getBottom(), axis2, c6548fC, 48)))).f5027a);
        c6548fC.m29367p(false);
        return c13273tk1;
    }
}
