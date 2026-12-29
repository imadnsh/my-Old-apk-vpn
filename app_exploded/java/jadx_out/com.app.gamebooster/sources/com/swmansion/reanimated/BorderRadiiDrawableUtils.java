package com.swmansion.reanimated;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.swmansion.reanimated.ReactNativeUtils;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC10379bz0;
import p000.AbstractC1676ZI;
import p000.C0058As;
import p000.C0316Ep;
import p000.C11257hN0;
import p000.C7455jC;
import p000.EnumC0252Dp;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class BorderRadiiDrawableUtils {
    public static ReactNativeUtils.BorderRadii getBorderRadii(View view) {
        return new ReactNativeUtils.BorderRadii(getRadiusForCorner(view, EnumC0252Dp.f2938a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), getRadiusForCorner(view, EnumC0252Dp.f2939b, Float.NaN), getRadiusForCorner(view, EnumC0252Dp.f2940c, Float.NaN), getRadiusForCorner(view, EnumC0252Dp.f2942e, Float.NaN), getRadiusForCorner(view, EnumC0252Dp.f2941d, Float.NaN));
    }

    private static float getRadiusForCorner(View view, EnumC0252Dp enumC0252Dp, float f) {
        C0316Ep c0316Ep;
        C0316Ep c0316Ep2;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(enumC0252Dp, "corner");
        C11257hN0 c11257hN0 = null;
        if (AbstractC1676ZI.m8942u()) {
            Drawable background = view.getBackground();
            C7455jC c7455jC = background instanceof C7455jC ? (C7455jC) background : null;
            if (c7455jC != null && (c0316Ep2 = c7455jC.f49874k) != null) {
                c11257hN0 = c0316Ep2.m2009b(enumC0252Dp);
            }
        } else {
            Drawable background2 = view.getBackground();
            C7455jC c7455jC2 = background2 instanceof C7455jC ? (C7455jC) background2 : null;
            C0058As c0058As = c7455jC2 != null ? c7455jC2.f49867d : null;
            if (c0058As != null && (c0316Ep = c0058As.f596y) != null) {
                c11257hN0 = c0316Ep.m2009b(enumC0252Dp);
            }
        }
        return c11257hN0 == null ? f : c11257hN0.m30050a(view.getBackground().getBounds().width());
    }
}
