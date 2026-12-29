package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.attributes.Shape;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC7544ka;
import p000.C11403iE1;
import p000.C6768ia;
import p000.InterfaceC11809km1;
import p000.InterfaceC2015cR;
import p000.MJ1;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"LiE1;", "rect", "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "cornerRadius", "LcR;", "density", "Lkm1;", "buildProgressPath", "(LiE1;Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;LcR;)Lkm1;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class LinearProgressElementKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC11809km1 buildProgressPath(C11403iE1 c11403iE1, Shape.CornerRadius cornerRadius, InterfaceC2015cR interfaceC2015cR) {
        C6768ia m32011a = AbstractC7544ka.m32011a();
        if (cornerRadius == null) {
            InterfaceC11809km1.m32042a(m32011a, c11403iE1);
            return m32011a;
        }
        float min = Math.min(c11403iE1.f47007c - c11403iE1.f47005a, c11403iE1.f47008d - c11403iE1.f47006b) / 2.0f;
        float mo1656f0 = interfaceC2015cR.mo1656f0(cornerRadius.getTopLeft());
        if (mo1656f0 > min) {
            mo1656f0 = min;
        }
        float mo1656f02 = interfaceC2015cR.mo1656f0(cornerRadius.getTopRight());
        if (mo1656f02 > min) {
            mo1656f02 = min;
        }
        float mo1656f03 = interfaceC2015cR.mo1656f0(cornerRadius.getBottomRight());
        if (mo1656f03 > min) {
            mo1656f03 = min;
        }
        float mo1656f04 = interfaceC2015cR.mo1656f0(cornerRadius.getBottomLeft());
        if (mo1656f04 <= min) {
            min = mo1656f04;
        }
        InterfaceC11809km1.m32044c(m32011a, new MJ1(c11403iE1.f47005a, c11403iE1.f47006b, c11403iE1.f47007c, c11403iE1.f47008d, (Float.floatToRawIntBits(mo1656f0) << 32) | (Float.floatToRawIntBits(mo1656f0) & 4294967295L), (Float.floatToRawIntBits(mo1656f02) << 32) | (Float.floatToRawIntBits(mo1656f02) & 4294967295L), (Float.floatToRawIntBits(mo1656f03) << 32) | (Float.floatToRawIntBits(mo1656f03) & 4294967295L), (Float.floatToRawIntBits(min) << 32) | (Float.floatToRawIntBits(min) & 4294967295L)));
        return m32011a;
    }
}
