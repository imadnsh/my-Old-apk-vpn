package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.adapty.p007ui.internal.p008ui.attributes.DpOffset;
import com.adapty.p007ui.internal.p008ui.attributes.Offset;
import com.adapty.p007ui.internal.p008ui.attributes.OffsetKt;
import com.adapty.p007ui.internal.p008ui.attributes.Rotation;
import com.adapty.p007ui.internal.p008ui.attributes.RotationKt;
import com.adapty.p007ui.internal.p008ui.attributes.Scale;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10075a61;
import p000.AbstractC10379bz0;
import p000.AbstractC11621je0;
import p000.AbstractC1277TC;
import p000.AbstractC13100sh0;
import p000.AbstractC8207tz;
import p000.C12278nf2;
import p000.C1472WB;
import p000.C6548fC;
import p000.Cg2;
import p000.EnumC10270bJ0;
import p000.InterfaceC10548d02;
import p000.InterfaceC11202h11;
import p000.InterfaceC12115mf2;
import p000.InterfaceC1537XB;

@Metadata(m32049d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u000e\u001a\u00020\r2\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0010\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u0012\u001a:\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001\"\u0006\b\u0000\u0010\u0013\u0018\u0001*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0014H\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00020\u0001H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001aM\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00132\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u001c\u001a\u00028\u00002\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u001e0\u001dH\u0003¢\u0006\u0004\b \u0010!\" \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\" \u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010#\" \u0010)\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006*"}, m32050d2 = {"Lh11;", "", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "animations", "applyAnimations", "(Lh11;Ljava/util/List;LXB;I)Lh11;", "animation", "Lzz;", "staticColor", "Ld02;", "animateBackgroundColor-RPmYEkk", "(Lcom/adapty/ui/internal/ui/attributes/Animation;JLXB;I)Ld02;", "animateBackgroundColor", "", "totalDurationMillis", "(Ljava/util/List;)J", "bgAnim", "contentAnims", "(Lcom/adapty/ui/internal/ui/attributes/Animation;Ljava/util/List;)J", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/adapty/ui/internal/ui/attributes/Animation$Role;", "role", "filterByRole", "(Ljava/util/List;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;)Ljava/util/List;", "Lcom/adapty/ui/internal/ui/attributes/Offset;", "Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "mapToDpOffset", "(Ljava/util/List;LXB;I)Ljava/util/List;", "initialValue", "Lmf2;", "Lpd;", "converter", "rememberAnimatedNavigatorValue", "(Ljava/util/List;Ljava/lang/Object;Lmf2;LXB;I)Ld02;", "OffsetVectorConverter", "Lmf2;", "Lcom/adapty/ui/internal/ui/attributes/Scale;", "Lod;", "ScaleVectorConverter", "Lcom/adapty/ui/internal/ui/attributes/Rotation;", "Lnd;", "RotationVectorConverter", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class NavigatorAnimationsKt {
    private static final InterfaceC12115mf2 OffsetVectorConverter = new C12278nf2(NavigatorAnimationsKt$OffsetVectorConverter$1.INSTANCE, NavigatorAnimationsKt$OffsetVectorConverter$2.INSTANCE);
    private static final InterfaceC12115mf2 ScaleVectorConverter = new C12278nf2(NavigatorAnimationsKt$ScaleVectorConverter$1.INSTANCE, NavigatorAnimationsKt$ScaleVectorConverter$2.INSTANCE);
    private static final InterfaceC12115mf2 RotationVectorConverter = new C12278nf2(NavigatorAnimationsKt$RotationVectorConverter$1.INSTANCE, NavigatorAnimationsKt$RotationVectorConverter$2.INSTANCE);

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Animation.Role.values().length];
            try {
                iArr[Animation.Role.Opacity.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Animation.Role.Background.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a6  */
    /* JADX WARN: Type inference failed for: r8v15, types: [zz] */
    /* renamed from: animateBackgroundColor-RPmYEkk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.InterfaceC10548d02 m36512animateBackgroundColorRPmYEkk(com.adapty.p007ui.internal.p008ui.attributes.Animation<?> r18, long r19, p000.InterfaceC1537XB r21, int r22) {
        /*
            Method dump skipped, instructions count: 969
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.NavigatorAnimationsKt.m36512animateBackgroundColorRPmYEkk(com.adapty.ui.internal.ui.attributes.Animation, long, XB, int):d02");
    }

    public static final InterfaceC11202h11 applyAnimations(InterfaceC11202h11 interfaceC11202h11, List<? extends Animation<?>> list, InterfaceC1537XB interfaceC1537XB, int i) {
        DpOffset dpOffset;
        Scale scale;
        Rotation rotation;
        Offset offset;
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        AbstractC10379bz0.m10865q(list, "animations");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(883933510);
        if (list.isEmpty()) {
            c6548fC.m29367p(false);
            return interfaceC11202h11;
        }
        Animation.Role role = Animation.Role.Opacity;
        List<? extends Animation<?>> list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            Animation animation = (Animation) obj;
            if (animation.getRole() == role && (animation.getStart() instanceof Float) && (animation.getEnd() instanceof Float)) {
                arrayList.add(obj);
            }
        }
        Animation.Role role2 = Animation.Role.Offset;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            Animation animation2 = (Animation) obj2;
            if (animation2.getRole() == role2 && (animation2.getStart() instanceof Offset) && (animation2.getEnd() instanceof Offset)) {
                arrayList2.add(obj2);
            }
        }
        Animation.Role role3 = Animation.Role.Scale;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            Animation animation3 = (Animation) obj3;
            if (animation3.getRole() == role3 && (animation3.getStart() instanceof Scale) && (animation3.getEnd() instanceof Scale)) {
                arrayList3.add(obj3);
            }
        }
        Animation.Role role4 = Animation.Role.Rotation;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list2) {
            Animation animation4 = (Animation) obj4;
            if (animation4.getRole() == role4 && (animation4.getStart() instanceof Rotation) && (animation4.getEnd() instanceof Rotation)) {
                arrayList4.add(obj4);
            }
        }
        Animation animation5 = (Animation) AbstractC8207tz.m34797S0(arrayList);
        InterfaceC10548d02 rememberAnimatedNavigatorValue = rememberAnimatedNavigatorValue(arrayList, Float.valueOf(animation5 != null ? ((Number) animation5.getStart()).floatValue() : 1.0f), AbstractC13100sh0.f57139b, c6548fC, IronSourceError.ERROR_NO_INTERNET_CONNECTION);
        List<Animation<DpOffset>> mapToDpOffset = mapToDpOffset(arrayList2, c6548fC, 8);
        Animation animation6 = (Animation) AbstractC8207tz.m34797S0(arrayList2);
        if (animation6 == null || (offset = (Offset) animation6.getStart()) == null || (dpOffset = OffsetKt.asDpOffset(offset, c6548fC, 8)) == null) {
            dpOffset = new DpOffset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        InterfaceC10548d02 rememberAnimatedNavigatorValue2 = rememberAnimatedNavigatorValue(mapToDpOffset, dpOffset, OffsetVectorConverter, c6548fC, IronSourceError.ERROR_NO_INTERNET_CONNECTION);
        Animation animation7 = (Animation) AbstractC8207tz.m34797S0(arrayList3);
        if (animation7 == null || (scale = (Scale) animation7.getStart()) == null) {
            scale = Scale.INSTANCE.getDefault();
        }
        InterfaceC10548d02 rememberAnimatedNavigatorValue3 = rememberAnimatedNavigatorValue(arrayList3, scale, ScaleVectorConverter, c6548fC, IronSourceError.ERROR_NO_INTERNET_CONNECTION);
        Animation animation8 = (Animation) AbstractC8207tz.m34797S0(arrayList4);
        if (animation8 == null || (rotation = (Rotation) animation8.getStart()) == null) {
            rotation = Rotation.INSTANCE.getDefault();
        }
        Rotation rotation2 = (Rotation) rememberAnimatedNavigatorValue(arrayList4, rotation, RotationVectorConverter, c6548fC, IronSourceError.ERROR_NO_INTERNET_CONNECTION).getValue();
        Scale scale2 = (Scale) rememberAnimatedNavigatorValue3.getValue();
        float floatValue = ((Number) rememberAnimatedNavigatorValue.getValue()).floatValue();
        EnumC10270bJ0 enumC10270bJ0 = (EnumC10270bJ0) c6548fC.m29357j(AbstractC1277TC.f14557n);
        InterfaceC11202h11 m1308X = (AbstractC10379bz0.m10859k(rotation2.getAnchor(), scale2.getAnchor()) && scale2.getX() == scale2.getY()) ? Cg2.m1308X(interfaceC11202h11, scale2.getX(), scale2.getY(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, RotationKt.degreesIn(rotation2, enumC10270bJ0), RotationKt.asTransformOrigin(rotation2.getAnchor(), enumC10270bJ0), null, 129788) : Cg2.m1308X(Cg2.m1308X(interfaceC11202h11, scale2.getX(), scale2.getY(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, RotationKt.asTransformOrigin(scale2.getAnchor(), enumC10270bJ0), null, 130044), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, RotationKt.degreesIn(rotation2, enumC10270bJ0), RotationKt.asTransformOrigin(rotation2.getAnchor(), enumC10270bJ0), null, 129791);
        boolean m29349f = c6548fC.m29349f(rememberAnimatedNavigatorValue2);
        Object m29325L = c6548fC.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            m29325L = new NavigatorAnimationsKt$applyAnimations$2$1(rememberAnimatedNavigatorValue2);
            c6548fC.m29358j0(m29325L);
        }
        InterfaceC11202h11 m9206v0 = AbstractC10075a61.m9206v0(m1308X, (Function1) m29325L);
        if (floatValue != 1.0f) {
            m9206v0 = Cg2.m1308X(m9206v0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, floatValue, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0L, null, 131067);
        }
        c6548fC.m29367p(false);
        return m9206v0;
    }

    private static final <T> List<Animation<T>> filterByRole(List<? extends Animation<?>> list, Animation.Role role) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Animation animation = (Animation) it.next();
            if (animation.getRole() == role) {
                animation.getStart();
                AbstractC10379bz0.m10849c0();
                throw null;
            }
        }
        return arrayList;
    }

    private static final List<Animation<DpOffset>> mapToDpOffset(List<Animation<Offset>> list, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(71291755);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Animation animation = (Animation) it.next();
            arrayList.add(new Animation(OffsetKt.asDpOffset((Offset) animation.getStart(), c6548fC, 8), OffsetKt.asDpOffset((Offset) animation.getEnd(), c6548fC, 8), animation.getDurationMillis(), animation.getStartDelayMillis(), animation.getRepeatDelayMillis(), animation.getPingPongDelayMillis(), animation.getInterpolator$adapty_ui_release(), animation.getRepeatMode(), animation.getRepeatMaxCount(), animation.getRole()));
        }
        c6548fC.m29367p(false);
        return arrayList;
    }

    private static final <T> InterfaceC10548d02 rememberAnimatedNavigatorValue(List<Animation<T>> list, T t, InterfaceC12115mf2 interfaceC12115mf2, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(434726887);
        c6548fC.m29338Z(278946824);
        if (!list.isEmpty()) {
            c6548fC.m29367p(false);
            InterfaceC10548d02 rememberAnimatedValueWithRunner = PropProvidersKt.rememberAnimatedValueWithRunner(list, t, interfaceC12115mf2, c6548fC, (i & 112) | (((i >> 3) & 8) << 3) | IronSourceError.ERROR_NO_INTERNET_CONNECTION);
            c6548fC.m29367p(false);
            return rememberAnimatedValueWithRunner;
        }
        boolean m29349f = c6548fC.m29349f(t);
        Object m29325L = c6548fC.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            m29325L = AbstractC11621je0.m31691t(new NavigatorAnimationsKt$rememberAnimatedNavigatorValue$1$1(t));
            c6548fC.m29358j0(m29325L);
        }
        InterfaceC10548d02 interfaceC10548d02 = (InterfaceC10548d02) m29325L;
        c6548fC.m29367p(false);
        c6548fC.m29367p(false);
        return interfaceC10548d02;
    }

    public static final long totalDurationMillis(List<? extends Animation<?>> list) {
        AbstractC10379bz0.m10865q(list, "animations");
        if (list.isEmpty()) {
            return 0L;
        }
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Animation animation = (Animation) it.next();
        long startDelayMillis = animation.getStartDelayMillis() + animation.getDurationMillis();
        while (it.hasNext()) {
            Animation animation2 = (Animation) it.next();
            long startDelayMillis2 = animation2.getStartDelayMillis() + animation2.getDurationMillis();
            if (startDelayMillis < startDelayMillis2) {
                startDelayMillis = startDelayMillis2;
            }
        }
        return startDelayMillis;
    }

    public static final long totalDurationMillis(Animation<?> animation, List<? extends Animation<?>> list) {
        AbstractC10379bz0.m10865q(list, "contentAnims");
        return Math.max(animation != null ? animation.getStartDelayMillis() + animation.getDurationMillis() : 0L, totalDurationMillis(list));
    }
}
