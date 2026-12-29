package com.adapty.p007ui.internal.p008ui;

import android.content.Context;
import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.adapty.p007ui.internal.p008ui.element.AnimationBehavior;
import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.p008ui.element.BlurProvider;
import com.adapty.p007ui.internal.p008ui.element.BoxProvider;
import com.adapty.p007ui.internal.p008ui.element.BrushProvider;
import com.adapty.p007ui.internal.p008ui.element.ElementBaseKt;
import com.adapty.p007ui.internal.p008ui.element.InnerShadowProvider;
import com.adapty.p007ui.internal.p008ui.element.OffsetProvider;
import com.adapty.p007ui.internal.p008ui.element.OpacityProvider;
import com.adapty.p007ui.internal.p008ui.element.RotationProvider;
import com.adapty.p007ui.internal.p008ui.element.ScaleProvider;
import com.adapty.p007ui.internal.p008ui.element.ShadowProvider;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import p000.AbstractC1010P8;
import p000.AbstractC10379bz0;
import p000.AbstractC10695dv1;
import p000.AbstractC11621je0;
import p000.AbstractC13100sh0;
import p000.AbstractC13263th0;
import p000.AbstractC8207tz;
import p000.AbstractC9028Gz0;
import p000.C0432GV;
import p000.C0844Mb;
import p000.C1067Pz;
import p000.C12278nf2;
import p000.C12994s00;
import p000.C1472WB;
import p000.C1602YC;
import p000.C6548fC;
import p000.C6734i3;
import p000.C8150t7;
import p000.C8604zz;
import p000.C90;
import p000.InterfaceC10548d02;
import p000.InterfaceC12115mf2;
import p000.InterfaceC1537XB;
import p000.V31;
import p000.Z81;

@Metadata(m32049d1 = {"\u0000¦\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a?\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a?\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003H\u0003¢\u0006\u0004\b\t\u0010\b\u001aM\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u00002\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n2\u0006\u0010\r\u001a\u00028\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u001f\u0010 \u001a \u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a \u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0001ø\u0001\u0000¢\u0006\u0004\b$\u0010#\u001a \u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0001ø\u0001\u0000¢\u0006\u0004\b&\u0010#\u001a\u0017\u0010(\u001a\u00020'2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010+\u001a\u00020*2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b+\u0010,\u001a\u0017\u0010.\u001a\u00020-2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b.\u0010/\u001a\u0017\u00101\u001a\u0002002\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b1\u00102\" \u00104\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105\"#\u00106\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b6\u00105\" \u00109\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00105\" \u0010<\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020;0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00105\"\"\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006B"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/adapty/ui/internal/ui/element/AnimationBehavior;", "behavior", "Lmf2;", "Lpd;", "converter", "Ld02;", "rememberAnimatedValue", "(Lcom/adapty/ui/internal/ui/element/AnimationBehavior;Lmf2;LXB;I)Ld02;", "rememberBindableAnimatedValue", "", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "animations", "initialValue", "rememberAnimatedValueWithRunner", "(Ljava/util/List;Ljava/lang/Object;Lmf2;LXB;I)Ld02;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "Lcom/adapty/ui/internal/ui/element/OffsetProvider;", "rememberOffsetProvider", "(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/OffsetProvider;", "Lcom/adapty/ui/internal/ui/element/BoxProvider;", "rememberBoxProvider", "(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/BoxProvider;", "Lcom/adapty/ui/internal/ui/element/ScaleProvider;", "rememberScaleProvider", "(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/ScaleProvider;", "Lcom/adapty/ui/internal/ui/element/RotationProvider;", "rememberRotationProvider", "(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/RotationProvider;", "Lcom/adapty/ui/internal/ui/element/OpacityProvider;", "rememberOpacityProvider", "(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/OpacityProvider;", "Lzz;", "rememberColorProvider", "(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Ld02;", "rememberBorderColorProvider", "LGV;", "rememberBorderThicknessProvider", "Lcom/adapty/ui/internal/ui/element/BrushProvider;", "rememberBorderGradientProvider", "(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/BrushProvider;", "Lcom/adapty/ui/internal/ui/element/BlurProvider;", "rememberBlurProvider", "(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/BlurProvider;", "Lcom/adapty/ui/internal/ui/element/ShadowProvider;", "rememberShadowProvider", "(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/ShadowProvider;", "Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;", "rememberInnerShadowProvider", "(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/InnerShadowProvider;", "Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "OffsetVectorConverter", "Lmf2;", "DpVectorConverter", "Lcom/adapty/ui/internal/ui/attributes/Scale;", "Lod;", "ScaleVectorConverter", "Lcom/adapty/ui/internal/ui/attributes/Rotation;", "Lnd;", "RotationVectorConverter", "Ldv1;", "LocalOpacityProvider", "Ldv1;", "getLocalOpacityProvider", "()Ldv1;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PropProvidersKt {
    private static final InterfaceC12115mf2 OffsetVectorConverter = new C12278nf2(PropProvidersKt$OffsetVectorConverter$1.INSTANCE, PropProvidersKt$OffsetVectorConverter$2.INSTANCE);
    private static final InterfaceC12115mf2 DpVectorConverter = new C12278nf2(PropProvidersKt$DpVectorConverter$1.INSTANCE, PropProvidersKt$DpVectorConverter$2.INSTANCE);
    private static final InterfaceC12115mf2 ScaleVectorConverter = new C12278nf2(PropProvidersKt$ScaleVectorConverter$1.INSTANCE, PropProvidersKt$ScaleVectorConverter$2.INSTANCE);
    private static final InterfaceC12115mf2 RotationVectorConverter = new C12278nf2(PropProvidersKt$RotationVectorConverter$1.INSTANCE, PropProvidersKt$RotationVectorConverter$2.INSTANCE);
    private static final AbstractC10695dv1 LocalOpacityProvider = new C1602YC(PropProvidersKt$LocalOpacityProvider$1.INSTANCE);

    public static final AbstractC10695dv1 getLocalOpacityProvider() {
        return LocalOpacityProvider;
    }

    public static final <T> InterfaceC10548d02 rememberAnimatedValue(AnimationBehavior<T> animationBehavior, InterfaceC12115mf2 interfaceC12115mf2, InterfaceC1537XB interfaceC1537XB, int i) {
        Pair pair;
        Object defaultValue;
        AbstractC10379bz0.m10865q(animationBehavior, "behavior");
        AbstractC10379bz0.m10865q(interfaceC12115mf2, "converter");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-349680231);
        boolean z = animationBehavior instanceof AnimationBehavior.Static;
        C12994s00 c12994s00 = C12994s00.f56619a;
        if (z) {
            pair = new Pair(c12994s00, ((AnimationBehavior.Static) animationBehavior).getValue());
        } else if (animationBehavior instanceof AnimationBehavior.Animated) {
            AnimationBehavior.Animated animated = (AnimationBehavior.Animated) animationBehavior;
            List<Animation<T>> singleValueAnimsOrdered = animated.getSingleValueAnimsOrdered();
            Animation animation = (Animation) AbstractC8207tz.m34797S0(animated.getSingleValueAnimsOrdered());
            if (animation == null || (defaultValue = animation.getStart()) == null) {
                defaultValue = animated.getDefaultValue();
            }
            pair = new Pair(singleValueAnimsOrdered, defaultValue);
        } else {
            if (!(animationBehavior instanceof AnimationBehavior.None)) {
                throw new NoWhenBranchMatchedException();
            }
            pair = new Pair(c12994s00, ((AnimationBehavior.None) animationBehavior).getZero());
        }
        InterfaceC10548d02 rememberAnimatedValueWithRunner = rememberAnimatedValueWithRunner((List) pair.f51157a, pair.f51158b, interfaceC12115mf2, c6548fC, IronSourceError.ERROR_NO_INTERNET_CONNECTION);
        c6548fC.m29367p(false);
        return rememberAnimatedValueWithRunner;
    }

    public static final <T> InterfaceC10548d02 rememberAnimatedValueWithRunner(List<Animation<T>> list, T t, InterfaceC12115mf2 interfaceC12115mf2, InterfaceC1537XB interfaceC1537XB, int i) {
        boolean z;
        T t2;
        AbstractC10379bz0.m10865q(list, "animations");
        AbstractC10379bz0.m10865q(interfaceC12115mf2, "converter");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-1038707395);
        Animation animation = (Animation) AbstractC8207tz.m34797S0(list);
        Animation.Role role = animation != null ? animation.getRole() : null;
        c6548fC.m29338Z(824394719);
        Long l = role == null ? null : (Long) ((Map) c6548fC.m29357j(ElementBaseKt.getLocalRoleSequences())).get(role);
        c6548fC.m29367p(false);
        long longValue = l != null ? l.longValue() : -1L;
        boolean m29349f = c6548fC.m29349f(Long.valueOf(longValue)) | c6548fC.m29349f(list);
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29349f || m29325L == z81) {
            m29325L = list.isEmpty() ? null : new AnimationRunner(list);
            c6548fC.m29358j0(m29325L);
        }
        AnimationRunner animationRunner = (AnimationRunner) m29325L;
        boolean m29349f2 = c6548fC.m29349f(list);
        Object m29325L2 = c6548fC.m29325L();
        if (m29349f2 || m29325L2 == z81) {
            if (!list.isEmpty()) {
                List<Animation<T>> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        if (((Animation) it.next()).getRepeatMaxCount() != Integer.MAX_VALUE) {
                        }
                    }
                }
                z = true;
                m29325L2 = Boolean.valueOf(z);
                c6548fC.m29358j0(m29325L2);
            }
            z = false;
            m29325L2 = Boolean.valueOf(z);
            c6548fC.m29358j0(m29325L2);
        }
        boolean booleanValue = ((Boolean) m29325L2).booleanValue();
        Object m29325L3 = c6548fC.m29325L();
        if (m29325L3 == z81) {
            t2 = t;
            m29325L3 = new C0844Mb(t2, interfaceC12115mf2, null, 12);
            c6548fC.m29358j0(m29325L3);
        } else {
            t2 = t;
        }
        C0844Mb c0844Mb = (C0844Mb) m29325L3;
        Context context = (Context) c6548fC.m29357j(AbstractC1010P8.f11357b);
        boolean m29349f3 = c6548fC.m29349f(context);
        Object m29325L4 = c6548fC.m29325L();
        if (m29349f3 || m29325L4 == z81) {
            m29325L4 = Boolean.valueOf(UtilsKt.areAnimationsDisabled(context));
            c6548fC.m29358j0(m29325L4);
        }
        Boolean bool = (Boolean) m29325L4;
        AbstractC9028Gz0.m2884i(animationRunner, bool, new PropProvidersKt$rememberAnimatedValueWithRunner$1(animationRunner, longValue, (Set) C90.m1072X(new Object[0], AbstractC13263th0.m34688H(C2260x4480dfa3.INSTANCE, C2261x4480dfa4.INSTANCE), C2262x4480dfa5.INSTANCE, c6548fC, 3144, 4), booleanValue, list, t2, c0844Mb, bool.booleanValue(), null), c6548fC);
        Object m29325L5 = c6548fC.m29325L();
        if (m29325L5 == z81) {
            m29325L5 = AbstractC11621je0.m31691t(new PropProvidersKt$rememberAnimatedValueWithRunner$2$1(c0844Mb));
            c6548fC.m29358j0(m29325L5);
        }
        InterfaceC10548d02 interfaceC10548d02 = (InterfaceC10548d02) m29325L5;
        c6548fC.m29367p(false);
        return interfaceC10548d02;
    }

    private static final <T> InterfaceC10548d02 rememberBindableAnimatedValue(AnimationBehavior<T> animationBehavior, InterfaceC12115mf2 interfaceC12115mf2, InterfaceC1537XB interfaceC1537XB, int i) {
        Object zero;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(360842050);
        InterfaceC10548d02 rememberAnimatedValue = rememberAnimatedValue(animationBehavior, interfaceC12115mf2, c6548fC, (i & 14) | 64);
        Object m29325L = c6548fC.m29325L();
        if (m29325L == C1472WB.f16785a) {
            m29325L = AbstractC11621je0.m31648I(Boolean.FALSE);
            c6548fC.m29358j0(m29325L);
        }
        V31 v31 = (V31) m29325L;
        boolean z = animationBehavior instanceof AnimationBehavior.Animated;
        boolean z2 = z && !((AnimationBehavior.Animated) animationBehavior).getSingleValueAnimsOrdered().isEmpty();
        if (animationBehavior instanceof AnimationBehavior.Static) {
            zero = ((AnimationBehavior.Static) animationBehavior).getValue();
        } else if (z) {
            zero = ((AnimationBehavior.Animated) animationBehavior).getDefaultValue();
        } else {
            if (!(animationBehavior instanceof AnimationBehavior.None)) {
                throw new NoWhenBranchMatchedException();
            }
            zero = ((AnimationBehavior.None) animationBehavior).getZero();
        }
        V31 m31653N = AbstractC11621je0.m31653N(zero, c6548fC);
        if (z2 && !((Boolean) v31.getValue()).booleanValue()) {
            v31.setValue(Boolean.TRUE);
        }
        if (!((Boolean) v31.getValue()).booleanValue() && !z2) {
            rememberAnimatedValue = m31653N;
        }
        c6548fC.m29367p(false);
        return rememberAnimatedValue;
    }

    public static final BlurProvider rememberBlurProvider(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(554324150);
        BlurProvider blurProvider = new BlurProvider(rememberBindableAnimatedValue(ElementBaseKt.getBlurBehaviour(baseProps, c6548fC, 8), AbstractC13100sh0.f57139b, c6548fC, 64));
        c6548fC.m29367p(false);
        return blurProvider;
    }

    public static final InterfaceC10548d02 rememberBorderColorProvider(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-477026037);
        AnimationBehavior<C8604zz> borderColorBehaviour = ElementBaseKt.borderColorBehaviour(baseProps, c6548fC, 8);
        int i2 = C8604zz.f62155h;
        InterfaceC10548d02 rememberBindableAnimatedValue = rememberBindableAnimatedValue(borderColorBehaviour, new C12278nf2(C6734i3.f46791E, new C8150t7(C1067Pz.f12092e, 12)), c6548fC, 64);
        c6548fC.m29367p(false);
        return rememberBindableAnimatedValue;
    }

    public static final BrushProvider rememberBorderGradientProvider(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-2112958656);
        BrushProvider rememberGradientProvider = GradientProvidersKt.rememberGradientProvider(baseProps, Animation.Role.Border, c6548fC, 56);
        c6548fC.m29367p(false);
        return rememberGradientProvider;
    }

    public static final InterfaceC10548d02 rememberBorderThicknessProvider(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1238557468);
        InterfaceC10548d02 rememberBindableAnimatedValue = rememberBindableAnimatedValue(ElementBaseKt.borderThicknessBehaviour(baseProps, c6548fC, 8), DpVectorConverter, c6548fC, 64);
        c6548fC.m29367p(false);
        return rememberBindableAnimatedValue;
    }

    public static final BoxProvider rememberBoxProvider(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-802893622);
        AnimationBehavior<C0432GV> widthBehaviour = ElementBaseKt.widthBehaviour(baseProps, c6548fC, 8);
        InterfaceC12115mf2 interfaceC12115mf2 = DpVectorConverter;
        BoxProvider boxProvider = new BoxProvider(rememberBindableAnimatedValue(widthBehaviour, interfaceC12115mf2, c6548fC, 64), rememberBindableAnimatedValue(ElementBaseKt.heightBehaviour(baseProps, c6548fC, 8), interfaceC12115mf2, c6548fC, 64));
        c6548fC.m29367p(false);
        return boxProvider;
    }

    public static final InterfaceC10548d02 rememberColorProvider(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(581799831);
        AnimationBehavior<C8604zz> colorBehaviour = ElementBaseKt.colorBehaviour(baseProps, c6548fC, 8);
        int i2 = C8604zz.f62155h;
        InterfaceC10548d02 rememberBindableAnimatedValue = rememberBindableAnimatedValue(colorBehaviour, new C12278nf2(C6734i3.f46791E, new C8150t7(C1067Pz.f12092e, 12)), c6548fC, 64);
        c6548fC.m29367p(false);
        return rememberBindableAnimatedValue;
    }

    public static final InnerShadowProvider rememberInnerShadowProvider(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-1032155872);
        AnimationBehavior<C8604zz> innerShadowColorBehaviour = ElementBaseKt.innerShadowColorBehaviour(baseProps, c6548fC, 8);
        int i2 = C8604zz.f62155h;
        InnerShadowProvider innerShadowProvider = new InnerShadowProvider(rememberBindableAnimatedValue(innerShadowColorBehaviour, new C12278nf2(C6734i3.f46791E, new C8150t7(C1067Pz.f12092e, 12)), c6548fC, 64), rememberBindableAnimatedValue(ElementBaseKt.innerShadowBlurRadiusBehaviour(baseProps, c6548fC, 8), AbstractC13100sh0.f57139b, c6548fC, 64), rememberBindableAnimatedValue(ElementBaseKt.innerShadowOffsetBehaviour(baseProps, c6548fC, 8), OffsetVectorConverter, c6548fC, 64));
        c6548fC.m29367p(false);
        return innerShadowProvider;
    }

    public static final OffsetProvider rememberOffsetProvider(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1355665718);
        OffsetProvider offsetProvider = new OffsetProvider(rememberBindableAnimatedValue(ElementBaseKt.getOffsetBehaviour(baseProps, c6548fC, 8), OffsetVectorConverter, c6548fC, 64), false, 2, null);
        c6548fC.m29367p(false);
        return offsetProvider;
    }

    public static final OpacityProvider rememberOpacityProvider(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(480643914);
        OpacityProvider opacityProvider = new OpacityProvider(rememberBindableAnimatedValue(ElementBaseKt.getOpacityBehaviour(baseProps, c6548fC, 8), AbstractC13100sh0.f57139b, c6548fC, 64));
        c6548fC.m29367p(false);
        return opacityProvider;
    }

    public static final RotationProvider rememberRotationProvider(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(791033942);
        RotationProvider rotationProvider = new RotationProvider(rememberBindableAnimatedValue(ElementBaseKt.getRotationBehaviour(baseProps, c6548fC, 8), RotationVectorConverter, c6548fC, 64));
        c6548fC.m29367p(false);
        return rotationProvider;
    }

    public static final ScaleProvider rememberScaleProvider(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-1215359800);
        ScaleProvider scaleProvider = new ScaleProvider(rememberBindableAnimatedValue(ElementBaseKt.getScaleBehaviour(baseProps, c6548fC, 8), ScaleVectorConverter, c6548fC, 64));
        c6548fC.m29367p(false);
        return scaleProvider;
    }

    public static final ShadowProvider rememberShadowProvider(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(734489046);
        AnimationBehavior<C8604zz> shadowColorBehaviour = ElementBaseKt.shadowColorBehaviour(baseProps, c6548fC, 8);
        int i2 = C8604zz.f62155h;
        ShadowProvider shadowProvider = new ShadowProvider(rememberBindableAnimatedValue(shadowColorBehaviour, new C12278nf2(C6734i3.f46791E, new C8150t7(C1067Pz.f12092e, 12)), c6548fC, 64), rememberBindableAnimatedValue(ElementBaseKt.shadowBlurRadiusBehaviour(baseProps, c6548fC, 8), AbstractC13100sh0.f57139b, c6548fC, 64), rememberBindableAnimatedValue(ElementBaseKt.shadowOffsetBehaviour(baseProps, c6548fC, 8), OffsetVectorConverter, c6548fC, 64));
        c6548fC.m29367p(false);
        return shadowProvider;
    }
}
