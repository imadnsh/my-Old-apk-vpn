package com.adapty.p007ui.internal.p008ui.attributes;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.EnumC10270bJ0;
import p000.Gd2;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a \u0010\b\u001a\u00020\u0007*\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Rotation;", "LbJ0;", "layoutDirection", "", "degreesIn", "(Lcom/adapty/ui/internal/ui/attributes/Rotation;LbJ0;)F", "Lcom/adapty/ui/internal/ui/attributes/Point;", "LGd2;", "asTransformOrigin", "(Lcom/adapty/ui/internal/ui/attributes/Point;LbJ0;)J", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RotationKt {
    public static final long asTransformOrigin(Point point, EnumC10270bJ0 enumC10270bJ0) {
        AbstractC10379bz0.m10865q(point, "<this>");
        AbstractC10379bz0.m10865q(enumC10270bJ0, "layoutDirection");
        if (!point.equals(Point.INSTANCE.getNormalizedCenter())) {
            return enumC10270bJ0 == EnumC10270bJ0.f21743b ? AbstractC13426uh0.m34964e(1.0f - point.getX(), point.getY()) : AbstractC13426uh0.m34964e(point.getX(), point.getY());
        }
        int i = Gd2.f5154c;
        return Gd2.f5153b;
    }

    public static /* synthetic */ long asTransformOrigin$default(Point point, EnumC10270bJ0 enumC10270bJ0, int i, Object obj) {
        if ((i & 1) != 0) {
            enumC10270bJ0 = EnumC10270bJ0.f21742a;
        }
        return asTransformOrigin(point, enumC10270bJ0);
    }

    public static final float degreesIn(Rotation rotation, EnumC10270bJ0 enumC10270bJ0) {
        AbstractC10379bz0.m10865q(rotation, "<this>");
        AbstractC10379bz0.m10865q(enumC10270bJ0, "layoutDirection");
        EnumC10270bJ0 enumC10270bJ02 = EnumC10270bJ0.f21743b;
        float degrees = rotation.getDegrees();
        return enumC10270bJ0 == enumC10270bJ02 ? -degrees : degrees;
    }
}
