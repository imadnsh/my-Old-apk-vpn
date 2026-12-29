package com.adapty.p007ui.internal.p008ui;

import android.content.res.Resources;
import android.graphics.Shader;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.adapty.p007ui.internal.p008ui.attributes.ShapeKt;
import com.adapty.p007ui.internal.p008ui.element.AnimationBehavior;
import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.p008ui.element.BrushProvider;
import com.adapty.p007ui.internal.p008ui.element.ElementBaseKt;
import com.adapty.p007ui.internal.p008ui.event.AnimationPlayback;
import com.adapty.p007ui.internal.utils.ColorKt;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import p000.AbstractC0492HP;
import p000.AbstractC10379bz0;
import p000.AbstractC11621je0;
import p000.AbstractC1191Rq;
import p000.AbstractC12738qS1;
import p000.AbstractC14007yB2;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.C6548fC;
import p000.C8604zz;
import p000.FB1;
import p000.InterfaceC10548d02;
import p000.InterfaceC1537XB;

@Metadata(m32049d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0003\u0010\u0007\u001a!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u000e2\u0010\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0017\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "Lcom/adapty/ui/internal/ui/element/BrushProvider;", "rememberGradientProvider", "(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/BrushProvider;", "Lcom/adapty/ui/internal/ui/attributes/Animation$Role;", "role", "(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)Lcom/adapty/ui/internal/ui/element/BrushProvider;", "LRq;", "pendingAppearStartBrush", "(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)LRq;", "", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "animations", "Ld02;", "rememberAssetBasedGradientAnimation", "(Ljava/util/List;Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)Ld02;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;", "startGradient", "endGradient", "", ReactProgressBarViewManager.PROP_PROGRESS, "createInterpolatedGradientFromAssets", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;F)LRq;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class GradientProvidersKt {

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Animation.Role.values().length];
            try {
                iArr[Animation.Role.Background.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Animation.Role.Border.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC1191Rq createInterpolatedGradientFromAssets(AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> composite, AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Gradient> composite2, final float f) {
        long j;
        long j2;
        final AdaptyUI.FlowConfiguration.Asset.Gradient main = composite.getMain();
        final AdaptyUI.FlowConfiguration.Asset.Gradient main2 = composite2.getMain();
        if (main.getType() != main2.getType() || main.getValues$adapty_ui_release().size() != main2.getValues$adapty_ui_release().size()) {
            return new CrossFadeGradientBrush(composite, composite2, f);
        }
        if (main.getValues$adapty_ui_release().size() >= 2) {
            return new AbstractC12738qS1() { // from class: com.adapty.ui.internal.ui.GradientProvidersKt$createInterpolatedGradientFromAssets$1

                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[AdaptyUI.FlowConfiguration.Asset.Gradient.Type.values().length];
                        try {
                            iArr[AdaptyUI.FlowConfiguration.Asset.Gradient.Type.LINEAR.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[AdaptyUI.FlowConfiguration.Asset.Gradient.Type.RADIAL.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[AdaptyUI.FlowConfiguration.Asset.Gradient.Type.CONIC.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // p000.AbstractC12738qS1
                /* renamed from: createShader-uvyYCjk */
                public Shader mo36438createShaderuvyYCjk(long size) {
                    List<AdaptyUI.FlowConfiguration.Asset.Gradient.Value> values$adapty_ui_release = AdaptyUI.FlowConfiguration.Asset.Gradient.this.getValues$adapty_ui_release();
                    ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(values$adapty_ui_release, 10));
                    Iterator<T> it = values$adapty_ui_release.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C8604zz(AbstractC14007yB2.m36028e(((AdaptyUI.FlowConfiguration.Asset.Gradient.Value) it.next()).getColor().getValue())));
                    }
                    List<AdaptyUI.FlowConfiguration.Asset.Gradient.Value> values$adapty_ui_release2 = main2.getValues$adapty_ui_release();
                    ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(values$adapty_ui_release2, 10));
                    Iterator<T> it2 = values$adapty_ui_release2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new C8604zz(AbstractC14007yB2.m36028e(((AdaptyUI.FlowConfiguration.Asset.Gradient.Value) it2.next()).getColor().getValue())));
                    }
                    List<AdaptyUI.FlowConfiguration.Asset.Gradient.Value> values$adapty_ui_release3 = AdaptyUI.FlowConfiguration.Asset.Gradient.this.getValues$adapty_ui_release();
                    ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(values$adapty_ui_release3, 10));
                    Iterator<T> it3 = values$adapty_ui_release3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(Float.valueOf(((AdaptyUI.FlowConfiguration.Asset.Gradient.Value) it3.next()).getP()));
                    }
                    List<AdaptyUI.FlowConfiguration.Asset.Gradient.Value> values$adapty_ui_release4 = main2.getValues$adapty_ui_release();
                    ArrayList arrayList4 = new ArrayList(AbstractC8272uz.m35021t0(values$adapty_ui_release4, 10));
                    Iterator<T> it4 = values$adapty_ui_release4.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(Float.valueOf(((AdaptyUI.FlowConfiguration.Asset.Gradient.Value) it4.next()).getP()));
                    }
                    float f2 = f;
                    Iterator it5 = arrayList.iterator();
                    Iterator it6 = arrayList2.iterator();
                    ArrayList arrayList5 = new ArrayList(Math.min(AbstractC8272uz.m35021t0(arrayList, 10), AbstractC8272uz.m35021t0(arrayList2, 10)));
                    while (it5.hasNext() && it6.hasNext()) {
                        arrayList5.add(new C8604zz(AbstractC14007yB2.m36008L(((C8604zz) it5.next()).f62156a, ((C8604zz) it6.next()).f62156a, f2)));
                    }
                    float f3 = f;
                    Iterator it7 = arrayList3.iterator();
                    Iterator it8 = arrayList4.iterator();
                    ArrayList arrayList6 = new ArrayList(Math.min(AbstractC8272uz.m35021t0(arrayList3, 10), AbstractC8272uz.m35021t0(arrayList4, 10)));
                    while (it7.hasNext() && it8.hasNext()) {
                        Object next = it7.next();
                        float floatValue = ((Number) it8.next()).floatValue();
                        float floatValue2 = ((Number) next).floatValue();
                        arrayList6.add(Float.valueOf(((floatValue - floatValue2) * f3) + floatValue2));
                    }
                    AdaptyUI.FlowConfiguration.Asset.Gradient.Points points = AdaptyUI.FlowConfiguration.Asset.Gradient.this.getPoints();
                    float x0 = points.getX0();
                    float y0 = points.getY0();
                    float x1 = points.getX1();
                    float y1 = points.getY1();
                    int i = WhenMappings.$EnumSwitchMapping$0[AdaptyUI.FlowConfiguration.Asset.Gradient.this.getType().ordinal()];
                    if (i == 1) {
                        int i2 = (int) (size >> 32);
                        float intBitsToFloat = Float.intBitsToFloat(i2) * x0;
                        int i3 = (int) (size & 4294967295L);
                        float intBitsToFloat2 = Float.intBitsToFloat(i3) * y0;
                        long floatToRawIntBits = Float.floatToRawIntBits(intBitsToFloat);
                        long floatToRawIntBits2 = Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L;
                        float intBitsToFloat3 = Float.intBitsToFloat(i2) * x1;
                        float intBitsToFloat4 = Float.intBitsToFloat(i3) * y1;
                        return FB1.m2132G(floatToRawIntBits2 | (floatToRawIntBits << 32), (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), arrayList5, arrayList6);
                    }
                    if (i != 2) {
                        if (i != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        float intBitsToFloat5 = Float.intBitsToFloat((int) (size >> 32)) * x0;
                        float intBitsToFloat6 = Float.intBitsToFloat((int) (size & 4294967295L)) * y0;
                        return FB1.m2141L((Float.floatToRawIntBits(intBitsToFloat6) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat5) << 32), arrayList5, arrayList6);
                    }
                    float f4 = Resources.getSystem().getDisplayMetrics().density;
                    float intBitsToFloat7 = Float.intBitsToFloat((int) (size >> 32)) * x0;
                    float intBitsToFloat8 = Float.intBitsToFloat((int) (size & 4294967295L)) * y0;
                    long floatToRawIntBits3 = (Float.floatToRawIntBits(intBitsToFloat8) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat7) << 32);
                    Pair<Float, List<Pair<Float, C8604zz>>> adjustRadialColorStops = ShapeKt.adjustRadialColorStops((Pair[]) AbstractC8207tz.m34782A1(arrayList6, arrayList5).toArray(new Pair[0]), x1 * f4, y1 * f4);
                    float floatValue3 = ((Number) adjustRadialColorStops.f51157a).floatValue();
                    List list = (List) adjustRadialColorStops.f51158b;
                    ArrayList arrayList7 = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                    Iterator it9 = list.iterator();
                    while (it9.hasNext()) {
                        arrayList7.add(new C8604zz(((C8604zz) ((Pair) it9.next()).f51158b).f62156a));
                    }
                    ArrayList arrayList8 = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                    Iterator it10 = list.iterator();
                    while (it10.hasNext()) {
                        arrayList8.add(Float.valueOf(((Number) ((Pair) it10.next()).f51157a).floatValue()));
                    }
                    return FB1.m2139K(floatToRawIntBits3, floatValue3, arrayList7, arrayList8);
                }
            };
        }
        AdaptyUI.FlowConfiguration.Asset.Gradient.Value value = (AdaptyUI.FlowConfiguration.Asset.Gradient.Value) AbstractC8207tz.m34797S0(main.getValues$adapty_ui_release());
        if (value != null) {
            j = AbstractC14007yB2.m36028e(value.getColor().getValue());
        } else {
            int i = C8604zz.f62155h;
            j = C8604zz.f62153f;
        }
        AdaptyUI.FlowConfiguration.Asset.Gradient.Value value2 = (AdaptyUI.FlowConfiguration.Asset.Gradient.Value) AbstractC8207tz.m34797S0(main2.getValues$adapty_ui_release());
        if (value2 != null) {
            j2 = AbstractC14007yB2.m36028e(value2.getColor().getValue());
        } else {
            int i2 = C8604zz.f62155h;
            j2 = C8604zz.f62153f;
        }
        return ColorKt.m36604color4WTKRHQ(AbstractC1191Rq.Companion, AbstractC14007yB2.m36008L(j, j2, f));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final p000.AbstractC1191Rq pendingAppearStartBrush(com.adapty.p007ui.internal.p008ui.element.BaseProps r5, com.adapty.ui.internal.ui.attributes.Animation.Role r6, p000.InterfaceC1537XB r7, int r8) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.GradientProvidersKt.pendingAppearStartBrush(com.adapty.ui.internal.ui.element.BaseProps, com.adapty.ui.internal.ui.attributes.Animation$Role, XB, int):Rq");
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x050d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final p000.InterfaceC10548d02 rememberAssetBasedGradientAnimation(java.util.List<? extends com.adapty.p007ui.internal.p008ui.attributes.Animation<?>> r18, com.adapty.p007ui.internal.p008ui.element.BaseProps r19, com.adapty.ui.internal.ui.attributes.Animation.Role r20, p000.InterfaceC1537XB r21, int r22) {
        /*
            Method dump skipped, instructions count: 1311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.GradientProvidersKt.rememberAssetBasedGradientAnimation(java.util.List, com.adapty.ui.internal.ui.element.BaseProps, com.adapty.ui.internal.ui.attributes.Animation$Role, XB, int):d02");
    }

    public static final BrushProvider rememberGradientProvider(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(779338625);
        BrushProvider rememberGradientProvider = rememberGradientProvider(baseProps, Animation.Role.Background, c6548fC, 56);
        c6548fC.m29367p(false);
        return rememberGradientProvider;
    }

    public static final BrushProvider rememberGradientProvider(BaseProps baseProps, Animation.Role role, InterfaceC1537XB interfaceC1537XB, int i) {
        Object gradientBehaviour;
        BrushProvider brushProvider;
        List<Animation<?>> animations;
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        AbstractC10379bz0.m10865q(role, "role");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1640644221);
        AnimationPlayback animationPlayback = (AnimationPlayback) ((InterfaceC10548d02) c6548fC.m29357j(ElementBaseKt.getLocalActiveAnimations())).getValue();
        List list = null;
        if (animationPlayback != null && (animations = animationPlayback.getAnimations()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : animations) {
                if (((Animation) obj).getRole() == role) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                list = AbstractC8207tz.m34819o1(new Comparator() { // from class: com.adapty.ui.internal.ui.GradientProvidersKt$rememberGradientProvider$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return AbstractC0492HP.m3133q(Integer.valueOf(((Animation) t).getStartDelayMillis()), Integer.valueOf(((Animation) t2).getStartDelayMillis()));
                    }
                }, arrayList);
            }
        }
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            c6548fC.m29338Z(-1007482760);
            brushProvider = new BrushProvider(rememberAssetBasedGradientAnimation(list, baseProps, role, c6548fC, ((i << 3) & 896) | 72));
            c6548fC.m29367p(false);
        } else {
            c6548fC.m29338Z(-1007482633);
            AbstractC1191Rq pendingAppearStartBrush = pendingAppearStartBrush(baseProps, role, c6548fC, (i & 112) | 8);
            c6548fC.m29338Z(-1007482581);
            if (pendingAppearStartBrush == null) {
                c6548fC.m29367p(false);
                int i2 = WhenMappings.$EnumSwitchMapping$0[role.ordinal()];
                if (i2 == 1) {
                    c6548fC.m29338Z(-1007482390);
                    gradientBehaviour = ElementBaseKt.gradientBehaviour(baseProps, c6548fC, 8);
                    c6548fC.m29367p(false);
                } else if (i2 != 2) {
                    c6548fC.m29338Z(-1007482259);
                    c6548fC.m29367p(false);
                    gradientBehaviour = new AnimationBehavior.Static(ColorKt.m36604color4WTKRHQ(AbstractC1191Rq.Companion, C8604zz.f62153f));
                } else {
                    c6548fC.m29338Z(-1007482323);
                    gradientBehaviour = ElementBaseKt.borderGradientBehaviour(baseProps, c6548fC, 8);
                    c6548fC.m29367p(false);
                }
                if (gradientBehaviour instanceof AnimationBehavior.Static) {
                    c6548fC.m29338Z(-1007482135);
                    brushProvider = new BrushProvider(AbstractC11621je0.m31653N(((AnimationBehavior.Static) gradientBehaviour).getValue(), c6548fC));
                    c6548fC.m29367p(false);
                } else {
                    c6548fC.m29338Z(-1007481991);
                    brushProvider = new BrushProvider(AbstractC11621je0.m31653N(ColorKt.m36604color4WTKRHQ(AbstractC1191Rq.Companion, C8604zz.f62153f), c6548fC));
                    c6548fC.m29367p(false);
                }
                c6548fC.m29367p(false);
            } else {
                BrushProvider brushProvider2 = new BrushProvider(AbstractC11621je0.m31653N(pendingAppearStartBrush, c6548fC));
                c6548fC.m29367p(false);
                c6548fC.m29367p(false);
                c6548fC.m29367p(false);
                return brushProvider2;
            }
        }
        c6548fC.m29367p(false);
        return brushProvider;
    }
}
