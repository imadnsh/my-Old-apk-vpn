package com.adapty.p007ui.internal.p008ui.attributes;

import com.adapty.p007ui.internal.p008ui.attributes.Interpolator;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC0970OY;
import p000.AbstractC10379bz0;
import p000.AbstractC1037PY;
import p000.C1154RH;
import p000.InterfaceC0905NY;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001c\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "LNY;", "toEasing", "(Lcom/adapty/ui/internal/ui/attributes/Interpolator;)LNY;", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "getEasing", "(Lcom/adapty/ui/internal/ui/attributes/Animation;)LNY;", "easing", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AnimationKt {
    public static final InterfaceC0905NY getEasing(Animation<?> animation) {
        AbstractC10379bz0.m10865q(animation, "<this>");
        return toEasing(animation.getInterpolator$adapty_ui_release());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final InterfaceC0905NY toEasing(Interpolator interpolator) {
        AbstractC10379bz0.m10865q(interpolator, "<this>");
        if (!(interpolator instanceof Interpolator.Named)) {
            if (!(interpolator instanceof Interpolator.CubicBezier)) {
                throw new NoWhenBranchMatchedException();
            }
            Interpolator.CubicBezier cubicBezier = (Interpolator.CubicBezier) interpolator;
            return new C1154RH(cubicBezier.getA(), cubicBezier.getB(), cubicBezier.getC(), cubicBezier.getD());
        }
        String name = ((Interpolator.Named) interpolator).getName();
        switch (name.hashCode()) {
            case -2020613750:
                if (name.equals("ease_out_bounce")) {
                    return AbstractC0970OY.f10941g;
                }
                break;
            case -2010168660:
                if (name.equals("ease_in_elastic")) {
                    return AbstractC0970OY.f10938d;
                }
                break;
            case -1965072618:
                if (name.equals("ease_in")) {
                    return AbstractC0970OY.f10936b;
                }
                break;
            case -1158568133:
                if (name.equals("ease_in_out_elastic")) {
                    return AbstractC0970OY.f10940f;
                }
                break;
            case -1102672091:
                if (name.equals("linear")) {
                    return AbstractC1037PY.f11648b;
                }
                break;
            case -787702915:
                if (name.equals("ease_out")) {
                    return AbstractC0970OY.f10935a;
                }
                break;
            case 48834579:
                if (name.equals("ease_out_elastic")) {
                    return AbstractC0970OY.f10939e;
                }
                break;
            case 406818769:
                if (name.equals("ease_in_bounce")) {
                    return AbstractC0970OY.f10942h;
                }
                break;
            case 711384418:
                if (name.equals("ease_in_out_bounce")) {
                    return AbstractC0970OY.f10943i;
                }
                break;
            case 1065009829:
                if (name.equals("ease_in_out")) {
                    return AbstractC0970OY.f10937c;
                }
                break;
        }
        return AbstractC0970OY.f10937c;
    }
}
