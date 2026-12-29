package com.adapty.p007ui.internal.p008ui;

import android.graphics.Path;
import android.graphics.RectF;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AS1;
import p000.AbstractC10379bz0;
import p000.AbstractC13590vh1;
import p000.AbstractC7544ka;
import p000.C13101sh1;
import p000.C6768ia;
import p000.EnumC10270bJ0;
import p000.EnumC11646jm1;
import p000.InterfaceC2015cR;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/CircleShape;", "LAS1;", "<init>", "()V", "LoV1;", "size", "LbJ0;", "layoutDirection", "LcR;", "density", "Lvh1;", "createOutline-Pq9zytI", "(JLbJ0;LcR;)Lvh1;", "createOutline", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CircleShape implements AS1 {
    public static final CircleShape INSTANCE = new CircleShape();

    private CircleShape() {
    }

    @Override // p000.AS1
    /* renamed from: createOutline-Pq9zytI */
    public AbstractC13590vh1 mo36416createOutlinePq9zytI(long size, EnumC10270bJ0 layoutDirection, InterfaceC2015cR density) {
        AbstractC10379bz0.m10865q(layoutDirection, "layoutDirection");
        AbstractC10379bz0.m10865q(density, "density");
        int i = (int) (size >> 32);
        int i2 = (int) (size & 4294967295L);
        float min = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)) / 2.0f;
        float intBitsToFloat = Float.intBitsToFloat(i) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat(i2) / 2.0f;
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
        C6768ia m32011a = AbstractC7544ka.m32011a();
        int i3 = (int) (floatToRawIntBits >> 32);
        float intBitsToFloat3 = Float.intBitsToFloat(i3) - min;
        int i4 = (int) (floatToRawIntBits & 4294967295L);
        float intBitsToFloat4 = Float.intBitsToFloat(i4) - min;
        float intBitsToFloat5 = Float.intBitsToFloat(i3) + min;
        float intBitsToFloat6 = Float.intBitsToFloat(i4) + min;
        EnumC11646jm1 enumC11646jm1 = EnumC11646jm1.f50359a;
        if (m32011a.f47187b == null) {
            m32011a.f47187b = new RectF();
        }
        RectF rectF = m32011a.f47187b;
        AbstractC10379bz0.m10862n(rectF);
        rectF.set(intBitsToFloat3, intBitsToFloat4, intBitsToFloat5, intBitsToFloat6);
        Path path = m32011a.f47186a;
        RectF rectF2 = m32011a.f47187b;
        AbstractC10379bz0.m10862n(rectF2);
        path.addOval(rectF2, AbstractC7544ka.m32012b(enumC11646jm1));
        return new C13101sh1(m32011a);
    }
}
