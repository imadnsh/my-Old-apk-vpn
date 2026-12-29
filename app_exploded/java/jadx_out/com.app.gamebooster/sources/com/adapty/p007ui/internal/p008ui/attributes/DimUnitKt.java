package com.adapty.p007ui.internal.p008ui.attributes;

import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.DimUnit;
import com.adapty.p007ui.internal.utils.InsetWrapper;
import com.adapty.p007ui.internal.utils.InsetWrapperKt;
import com.adapty.p007ui.internal.utils.SafeAreaInsets;
import com.adapty.p007ui.internal.utils.ScreenDimensions;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.AbstractC1277TC;
import p000.C6548fC;
import p000.EnumC10270bJ0;
import p000.InterfaceC1537XB;
import p000.InterfaceC2015cR;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001e\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a6\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/DimUnit;", "Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;", "axis", "LGV;", "toExactDp", "(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;LXB;I)F", "Lcom/adapty/ui/internal/utils/SafeAreaInsets;", "safeAreaInsets", "Lcom/adapty/ui/internal/utils/ScreenDimensions;", "screenDimensions", "LbJ0;", "layoutDirection", "toExactDpInLayout", "(Lcom/adapty/ui/internal/ui/attributes/DimUnit;Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;Lcom/adapty/ui/internal/utils/SafeAreaInsets;Lcom/adapty/ui/internal/utils/ScreenDimensions;LbJ0;)F", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DimUnitKt {

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DimSpec.Axis.values().length];
            try {
                iArr[DimSpec.Axis.X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DimSpec.Axis.Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DimUnit.SafeArea.Side.values().length];
            try {
                iArr2[DimUnit.SafeArea.Side.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[DimUnit.SafeArea.Side.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final float toExactDp(DimUnit dimUnit, DimSpec.Axis axis, InterfaceC1537XB interfaceC1537XB, int i) {
        int left;
        AbstractC10379bz0.m10865q(dimUnit, "<this>");
        AbstractC10379bz0.m10865q(axis, "axis");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(254571521);
        if (dimUnit instanceof DimUnit.Exact) {
            c6548fC.m29338Z(-1682362537);
            float value$adapty_ui_release = ((DimUnit.Exact) dimUnit).getValue$adapty_ui_release();
            c6548fC.m29367p(false);
            c6548fC.m29367p(false);
            return value$adapty_ui_release;
        }
        if (!(dimUnit instanceof DimUnit.SafeArea)) {
            if (!(dimUnit instanceof DimUnit.ScreenFraction)) {
                c6548fC.m29338Z(-1682363283);
                c6548fC.m29367p(false);
                throw new NoWhenBranchMatchedException();
            }
            c6548fC.m29338Z(-1682361691);
            ScreenDimensions screenDimensions = (ScreenDimensions) c6548fC.m29357j(InsetWrapperKt.getLocalScreenDimensions());
            float fraction$adapty_ui_release = ((DimUnit.ScreenFraction) dimUnit).getFraction$adapty_ui_release() * (axis == DimSpec.Axis.Y ? screenDimensions.getHeightDp() : screenDimensions.getWidthDp());
            c6548fC.m29367p(false);
            c6548fC.m29367p(false);
            return fraction$adapty_ui_release;
        }
        c6548fC.m29338Z(-1682362503);
        InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) c6548fC.m29357j(AbstractC1277TC.f14551h);
        EnumC10270bJ0 enumC10270bJ0 = (EnumC10270bJ0) c6548fC.m29357j(AbstractC1277TC.f14557n);
        InsetWrapper insets = InsetWrapperKt.getInsets(c6548fC, 0);
        int i2 = WhenMappings.$EnumSwitchMapping$1[((DimUnit.SafeArea) dimUnit).getSide$adapty_ui_release().ordinal()];
        if (i2 == 1) {
            int i3 = WhenMappings.$EnumSwitchMapping$0[axis.ordinal()];
            if (i3 == 1) {
                left = insets.getLeft(interfaceC2015cR, enumC10270bJ0);
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                left = insets.getTop(interfaceC2015cR);
            }
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = WhenMappings.$EnumSwitchMapping$0[axis.ordinal()];
            if (i4 == 1) {
                left = insets.getRight(interfaceC2015cR, enumC10270bJ0);
            } else {
                if (i4 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                left = insets.getBottom(interfaceC2015cR);
            }
        }
        float mo1651X = interfaceC2015cR.mo1651X(left);
        c6548fC.m29367p(false);
        c6548fC.m29367p(false);
        return mo1651X;
    }

    public static final float toExactDpInLayout(DimUnit dimUnit, DimSpec.Axis axis, SafeAreaInsets safeAreaInsets, ScreenDimensions screenDimensions, EnumC10270bJ0 enumC10270bJ0) {
        AbstractC10379bz0.m10865q(dimUnit, "<this>");
        AbstractC10379bz0.m10865q(axis, "axis");
        AbstractC10379bz0.m10865q(safeAreaInsets, "safeAreaInsets");
        AbstractC10379bz0.m10865q(screenDimensions, "screenDimensions");
        AbstractC10379bz0.m10865q(enumC10270bJ0, "layoutDirection");
        if (dimUnit instanceof DimUnit.Exact) {
            return ((DimUnit.Exact) dimUnit).getValue$adapty_ui_release();
        }
        if (!(dimUnit instanceof DimUnit.SafeArea)) {
            if (dimUnit instanceof DimUnit.ScreenFraction) {
                return ((DimUnit.ScreenFraction) dimUnit).getFraction$adapty_ui_release() * (axis == DimSpec.Axis.Y ? screenDimensions.getHeightDp() : screenDimensions.getWidthDp());
            }
            throw new NoWhenBranchMatchedException();
        }
        int i = WhenMappings.$EnumSwitchMapping$1[((DimUnit.SafeArea) dimUnit).getSide$adapty_ui_release().ordinal()];
        if (i == 1) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[axis.ordinal()];
            if (i2 == 1) {
                return enumC10270bJ0 == EnumC10270bJ0.f21743b ? safeAreaInsets.m36612getEndD9Ej5fM() : safeAreaInsets.m36613getStartD9Ej5fM();
            }
            if (i2 == 2) {
                return safeAreaInsets.m36614getTopD9Ej5fM();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[axis.ordinal()];
        if (i3 == 1) {
            return enumC10270bJ0 == EnumC10270bJ0.f21743b ? safeAreaInsets.m36613getStartD9Ej5fM() : safeAreaInsets.m36612getEndD9Ej5fM();
        }
        if (i3 == 2) {
            return safeAreaInsets.m36611getBottomD9Ej5fM();
        }
        throw new NoWhenBranchMatchedException();
    }
}
