package com.adapty.p007ui.internal.utils;

import android.view.View;
import com.adapty.p007ui.AdaptyFlowInsets;
import com.adapty.p007ui.internal.utils.InsetWrapper;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import java.util.WeakHashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC10695dv1;
import p000.AbstractC1277TC;
import p000.AbstractC12794qn2;
import p000.AbstractC13935xn2;
import p000.C10987fk0;
import p000.C14084yj1;
import p000.C6548fC;
import p000.C9670Sw0;
import p000.D02;
import p000.EnumC10270bJ0;
import p000.InterfaceC11994lt2;
import p000.InterfaceC1537XB;
import p000.InterfaceC2015cR;
import p000.Qt2;
import p000.Si2;
import p000.Xt2;

@Metadata(m32049d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0002\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0013\u001a\u00020\u0004*\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\" \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0014\u0010 \u001a\u00020\u001f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b \u0010!\" \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\" \u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u001e¨\u0006'"}, m32050d2 = {"Llt2;", "Lcom/adapty/ui/internal/utils/InsetWrapper$System;", "wrap", "(Llt2;)Lcom/adapty/ui/internal/utils/InsetWrapper$System;", "Lcom/adapty/ui/AdaptyFlowInsets;", "Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;", "(Lcom/adapty/ui/AdaptyFlowInsets;)Lcom/adapty/ui/internal/utils/InsetWrapper$Custom;", "Lcom/adapty/ui/internal/utils/InsetWrapper;", "getInsets", "(LXB;I)Lcom/adapty/ui/internal/utils/InsetWrapper;", "Landroid/view/View;", "LSw0;", "rootBarOrCutoutInsets", "(Landroid/view/View;)LSw0;", "", "systemInsetsDelivered", "(LXB;I)Z", "LbJ0;", "layoutDirection", "fallbackBarOrCutoutInsets", "(Landroid/view/View;LbJ0;)Lcom/adapty/ui/AdaptyFlowInsets;", "LcR;", "density", "Lcom/adapty/ui/internal/utils/SafeAreaInsets;", "computeSafeAreaInsets", "(LcR;LbJ0;LXB;I)Lcom/adapty/ui/internal/utils/SafeAreaInsets;", "Ldv1;", "LocalCustomInsets", "Ldv1;", "getLocalCustomInsets", "()Ldv1;", "", "INSETS_DELIVERY_WAIT_FRAMES", "I", "LocalSafeAreaInsets", "getLocalSafeAreaInsets", "Lcom/adapty/ui/internal/utils/ScreenDimensions;", "LocalScreenDimensions", "getLocalScreenDimensions", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class InsetWrapperKt {
    public static final int INSETS_DELIVERY_WAIT_FRAMES = 3;
    private static final AbstractC10695dv1 LocalCustomInsets = new D02(InsetWrapperKt$LocalCustomInsets$1.INSTANCE);
    private static final AbstractC10695dv1 LocalSafeAreaInsets = new D02(InsetWrapperKt$LocalSafeAreaInsets$1.INSTANCE);
    private static final AbstractC10695dv1 LocalScreenDimensions = new D02(InsetWrapperKt$LocalScreenDimensions$1.INSTANCE);

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC10270bJ0.values().length];
            try {
                EnumC10270bJ0 enumC10270bJ0 = EnumC10270bJ0.f21742a;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final SafeAreaInsets computeSafeAreaInsets(InterfaceC2015cR interfaceC2015cR, EnumC10270bJ0 enumC10270bJ0, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC2015cR, "density");
        AbstractC10379bz0.m10865q(enumC10270bJ0, "layoutDirection");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-1989124682);
        InsetWrapper insets = getInsets(c6548fC, 0);
        SafeAreaInsets safeAreaInsets = new SafeAreaInsets(interfaceC2015cR.mo1651X(insets.getLeft(interfaceC2015cR, enumC10270bJ0)), interfaceC2015cR.mo1651X(insets.getTop(interfaceC2015cR)), interfaceC2015cR.mo1651X(insets.getRight(interfaceC2015cR, enumC10270bJ0)), interfaceC2015cR.mo1651X(insets.getBottom(interfaceC2015cR)), null);
        c6548fC.m29367p(false);
        return safeAreaInsets;
    }

    public static final AdaptyFlowInsets fallbackBarOrCutoutInsets(View view, EnumC10270bJ0 enumC10270bJ0) {
        AbstractC10379bz0.m10865q(view, "<this>");
        AbstractC10379bz0.m10865q(enumC10270bJ0, "layoutDirection");
        C9670Sw0 rootBarOrCutoutInsets = rootBarOrCutoutInsets(view);
        if (rootBarOrCutoutInsets != null && !rootBarOrCutoutInsets.equals(C9670Sw0.f14251e)) {
            int width = view.getRootView().getWidth();
            int height = view.getRootView().getHeight();
            boolean z = view.getWidth() > 0 && view.getHeight() > 0 && width > 0 && height > 0;
            int[] iArr = new int[2];
            if (z) {
                view.getLocationInWindow(iArr);
            } else {
                UtilsKt.log(AdaptyLogLevel.VERBOSE, InsetWrapperKt$fallbackBarOrCutoutInsets$1.INSTANCE);
            }
            int width2 = z ? view.getWidth() : width;
            int height2 = z ? view.getHeight() : height;
            int i = iArr[0];
            int i2 = i < 0 ? 0 : i;
            int i3 = iArr[1];
            int i4 = i3 < 0 ? 0 : i3;
            int i5 = width - (i + width2);
            if (i5 < 0) {
                i5 = 0;
            }
            int i6 = height - (i3 + height2);
            if (i6 < 0) {
                i6 = 0;
            }
            int i7 = rootBarOrCutoutInsets.f14252a;
            int m29587r = C10987fk0.m29587r(i7 - i2, 0, i7);
            int i8 = rootBarOrCutoutInsets.f14253b;
            int m29587r2 = C10987fk0.m29587r(i8 - i4, 0, i8);
            int i9 = rootBarOrCutoutInsets.f14254c;
            int m29587r3 = C10987fk0.m29587r(i9 - i5, 0, i9);
            int i10 = rootBarOrCutoutInsets.f14255d;
            int m29587r4 = C10987fk0.m29587r(i10 - i6, 0, i10);
            return WhenMappings.$EnumSwitchMapping$0[enumC10270bJ0.ordinal()] == 1 ? AdaptyFlowInsets.INSTANCE.m11243of(m29587r3, m29587r2, m29587r, m29587r4) : AdaptyFlowInsets.INSTANCE.m11243of(m29587r, m29587r2, m29587r3, m29587r4);
        }
        return AdaptyFlowInsets.None;
    }

    public static final InsetWrapper getInsets(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1590750836);
        Object m29357j = c6548fC.m29357j(LocalCustomInsets);
        if (AbstractC10379bz0.m10859k(((InsetWrapper.Custom) m29357j).getInsets(), AdaptyFlowInsets.Unspecified)) {
            m29357j = null;
        }
        InsetWrapper insetWrapper = (InsetWrapper.Custom) m29357j;
        if (insetWrapper == null) {
            WeakHashMap weakHashMap = Xt2.f18073w;
            insetWrapper = wrap(C14084yj1.m36203g(c6548fC).f18085l);
        }
        c6548fC.m29367p(false);
        return insetWrapper;
    }

    public static final AbstractC10695dv1 getLocalCustomInsets() {
        return LocalCustomInsets;
    }

    public static final AbstractC10695dv1 getLocalSafeAreaInsets() {
        return LocalSafeAreaInsets;
    }

    public static final AbstractC10695dv1 getLocalScreenDimensions() {
        return LocalScreenDimensions;
    }

    public static final C9670Sw0 rootBarOrCutoutInsets(View view) {
        AbstractC10379bz0.m10865q(view, "<this>");
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        Qt2 m33688a = AbstractC12794qn2.m33688a(view);
        if (m33688a != null) {
            return m33688a.f12764a.mo2445g(647);
        }
        return null;
    }

    public static final boolean systemInsetsDelivered(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1554215317);
        WeakHashMap weakHashMap = Xt2.f18073w;
        Si2 si2 = C14084yj1.m36203g(c6548fC).f18085l;
        InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) c6548fC.m29357j(AbstractC1277TC.f14551h);
        EnumC10270bJ0 enumC10270bJ0 = (EnumC10270bJ0) c6548fC.m29357j(AbstractC1277TC.f14557n);
        boolean z = si2.mo2375a(interfaceC2015cR) > 0 || si2.mo2377c(interfaceC2015cR) > 0 || si2.mo2378d(interfaceC2015cR, enumC10270bJ0) > 0 || si2.mo2376b(interfaceC2015cR, enumC10270bJ0) > 0;
        c6548fC.m29367p(false);
        return z;
    }

    public static final InsetWrapper.System wrap(InterfaceC11994lt2 interfaceC11994lt2) {
        AbstractC10379bz0.m10865q(interfaceC11994lt2, "<this>");
        return new InsetWrapper.System(interfaceC11994lt2);
    }

    public static final InsetWrapper.Custom wrap(AdaptyFlowInsets adaptyFlowInsets) {
        AbstractC10379bz0.m10865q(adaptyFlowInsets, "<this>");
        return new InsetWrapper.Custom(adaptyFlowInsets);
    }
}
