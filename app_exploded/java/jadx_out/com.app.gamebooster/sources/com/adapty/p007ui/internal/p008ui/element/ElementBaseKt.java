package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.Rotation;
import com.adapty.p007ui.internal.p008ui.attributes.Scale;
import com.adapty.p007ui.internal.p008ui.attributes.Shape;
import com.adapty.p007ui.internal.p008ui.element.AnimationBehavior;
import com.adapty.p007ui.internal.p008ui.event.AnimationPlayback;
import com.adapty.p007ui.internal.p008ui.event.EventDispatcher;
import com.adapty.p007ui.internal.p008ui.event.EventDispatcherKt;
import com.adapty.p007ui.internal.p008ui.event.EventHandler;
import com.adapty.p007ui.internal.p008ui.event.EventHandlerKt;
import com.adapty.p007ui.internal.p008ui.event.EventHandlerSubscriptionKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC10695dv1;
import p000.AbstractC8207tz;
import p000.AbstractC9028Gz0;
import p000.C11021fv1;
import p000.C13157t00;
import p000.C1602YC;
import p000.C6415dA;
import p000.C6548fC;
import p000.D02;
import p000.FB1;
import p000.InterfaceC10548d02;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC13254te0;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;
import p000.ND1;

@Metadata(m32049d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0004\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\u0007\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u0002*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\u000e\u001a\u00020\f*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u000e\u001a\u00020\f*\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\nH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0015\u001a\u00020\u0012*\u00020\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0014\u001a\u0013\u0010\u0016\u001a\u00020\u0012*\u00020\nH\u0000¢\u0006\u0004\b\u0016\u0010\u0014\u001a\u0013\u0010\u0017\u001a\u00020\u0012*\u00020\nH\u0000¢\u0006\u0004\b\u0017\u0010\u0014\u001a\u0013\u0010\u0018\u001a\u00020\u0012*\u00020\nH\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010 \u001a\u00020\u001c*\u00020\n2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001eH\u0001¢\u0006\u0004\b \u0010!\u001a9\u0010 \u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u00062\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001eH\u0001¢\u0006\u0004\b \u0010#\u001a\u0013\u0010$\u001a\u00020\u0012*\u00020\u0006H\u0000¢\u0006\u0004\b$\u0010%\u001a'\u0010&\u001a\u00020\u001c*\u00020\n2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aH\u0001¢\u0006\u0004\b&\u0010'\u001a/\u0010&\u001a\u00020\u001c*\u00020\n2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b&\u0010(\u001a!\u0010&\u001a\u00020\u001c*\u00020\n2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001eH\u0001¢\u0006\u0004\b&\u0010*\u001a\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+*\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001a\u0019\u00100\u001a\b\u0012\u0004\u0012\u00020/0+*\u00020\u0006H\u0001¢\u0006\u0004\b0\u0010.\u001a\u001c\u00101\u001a\b\u0012\u0004\u0012\u00020,0+*\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b1\u0010.\u001a\u0019\u00102\u001a\b\u0012\u0004\u0012\u00020/0+*\u00020\u0006H\u0001¢\u0006\u0004\b2\u0010.\u001a\u001c\u00104\u001a\b\u0012\u0004\u0012\u0002030+*\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b4\u0010.\u001a\u001c\u00105\u001a\b\u0012\u0004\u0012\u0002030+*\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b5\u0010.\u001a\u001c\u00106\u001a\b\u0012\u0004\u0012\u0002030+*\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b6\u0010.\u001a\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020,0+*\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b7\u0010.\u001a\u0019\u00109\u001a\b\u0012\u0004\u0012\u0002080+*\u00020\u0006H\u0001¢\u0006\u0004\b9\u0010.\u001a\u0019\u0010;\u001a\b\u0012\u0004\u0012\u00020:0+*\u00020\u0006H\u0001¢\u0006\u0004\b;\u0010.\u001a\u001c\u0010<\u001a\b\u0012\u0004\u0012\u00020,0+*\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b<\u0010.\u001a\u0019\u0010=\u001a\b\u0012\u0004\u0012\u0002080+*\u00020\u0006H\u0001¢\u0006\u0004\b=\u0010.\u001a\u0019\u0010>\u001a\b\u0012\u0004\u0012\u00020:0+*\u00020\u0006H\u0001¢\u0006\u0004\b>\u0010.\u001a2\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000+\"\u0006\b\u0000\u0010?\u0018\u0001*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010@\u001a\u00028\u0000H\u0083\b¢\u0006\u0004\bA\u0010B\u001ab\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000+\"\u0006\b\u0000\u0010?\u0018\u0001*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000+0\u001e2\"\u0010E\u001a\u001e\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030D\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000+0\u001aH\u0083\b¢\u0006\u0004\bA\u0010F\"(\u0010J\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010I0H0G8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\",\u0010P\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020O0N0G8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010K\u001a\u0004\bQ\u0010M\"\u001e\u0010S\u001a\b\u0012\u0004\u0012\u0002080+*\u00020\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010.\"\u001e\u0010U\u001a\b\u0012\u0004\u0012\u0002080+*\u00020\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bT\u0010.\"\u001e\u0010X\u001a\b\u0012\u0004\u0012\u00020V0+*\u00020\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bW\u0010.\"\u001e\u0010Z\u001a\b\u0012\u0004\u0012\u00020:0+*\u00020\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bY\u0010.\"\u001e\u0010]\u001a\b\u0012\u0004\u0012\u00020[0+*\u00020\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010.*&\u0010a\"\b\u0012\u0004\u0012\u0002`^0\u001e2\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020`0Nj\u0002`^0\u001e*\u0016\u0010c\"\b\u0012\u0004\u0012\u00020b0\u001e2\b\u0012\u0004\u0012\u00020b0\u001e*6\u0010h\"\u0018\u0012\u0004\u0012\u00020e\u0012\u0006\u0012\u0004\u0018\u00010f\u0012\u0006\u0012\u0004\u0018\u00010g0d2\u0018\u0012\u0004\u0012\u00020e\u0012\u0006\u0012\u0004\u0018\u00010f\u0012\u0006\u0012\u0004\u0018\u00010g0d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006i"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/Animation$Role;", "role", "", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "activeAnimationsFor", "(Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)Ljava/util/List;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "pendingAppearAnimationsFor", "(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;LXB;I)Ljava/util/List;", "LkK1;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "element", "Lh11;", "modifier", "fillModifierWithScopedParams", "(LkK1;Lcom/adapty/ui/internal/ui/element/UIElement;Lh11;LXB;I)Lh11;", "LbA;", "(LbA;Lcom/adapty/ui/internal/ui/element/UIElement;Lh11;LXB;I)Lh11;", "", "explicitlyFillsRowHeight", "(Lcom/adapty/ui/internal/ui/element/UIElement;)Z", "isVerticallyFlexible", "hugBoxChainEndsInText", "fillsColumnMainAxis", "fillsColumnMainAxisResolved", "(Lcom/adapty/ui/internal/ui/element/UIElement;LXB;I)Z", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Lkotlin/Function0;", "content", "withActiveAnimations", "(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V", "baseProps", "(Lcom/adapty/ui/internal/ui/element/BaseProps;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;I)V", "hasOpacityAnimation", "(Lcom/adapty/ui/internal/ui/element/BaseProps;)Z", "render", "(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;LXB;I)V", "(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V", "toComposable", "(Lcom/adapty/ui/internal/ui/element/UIElement;Lkotlin/jvm/functions/Function2;LXB;I)V", "Lcom/adapty/ui/internal/ui/element/AnimationBehavior;", "Lzz;", "colorBehaviour", "(Lcom/adapty/ui/internal/ui/element/BaseProps;LXB;I)Lcom/adapty/ui/internal/ui/element/AnimationBehavior;", "LRq;", "gradientBehaviour", "borderColorBehaviour", "borderGradientBehaviour", "LGV;", "borderThicknessBehaviour", "widthBehaviour", "heightBehaviour", "shadowColorBehaviour", "", "shadowBlurRadiusBehaviour", "Lcom/adapty/ui/internal/ui/attributes/DpOffset;", "shadowOffsetBehaviour", "innerShadowColorBehaviour", "innerShadowBlurRadiusBehaviour", "innerShadowOffsetBehaviour", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "defaultValue", "findAnimationBehaviour", "(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;Ljava/lang/Object;LXB;I)Lcom/adapty/ui/internal/ui/element/AnimationBehavior;", "createDefaultValue", "", "createAnimatedValue", "(Lcom/adapty/ui/internal/ui/element/BaseProps;Lcom/adapty/ui/internal/ui/attributes/Animation$Role;Lte0;Lkotlin/jvm/functions/Function1;LXB;I)Lcom/adapty/ui/internal/ui/element/AnimationBehavior;", "Ldv1;", "Ld02;", "Lcom/adapty/ui/internal/ui/event/AnimationPlayback;", "LocalActiveAnimations", "Ldv1;", "getLocalActiveAnimations", "()Ldv1;", "", "", "LocalRoleSequences", "getLocalRoleSequences", "getOpacityBehaviour", "opacityBehaviour", "getBlurBehaviour", "blurBehaviour", "Lcom/adapty/ui/internal/ui/attributes/Rotation;", "getRotationBehaviour", "rotationBehaviour", "getOffsetBehaviour", "offsetBehaviour", "Lcom/adapty/ui/internal/ui/attributes/Scale;", "getScaleBehaviour", "scaleBehaviour", "Lcom/adapty/ui/internal/mapping/element/Assets;", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "ResolveAssets", "Lcom/adapty/ui/internal/script/StateAccessor;", "ResolveState", "Lkotlin/Function2;", "Lcom/adapty/ui/internal/text/StringId;", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "Lcom/adapty/ui/internal/text/StringWrapper;", "ResolveText", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ElementBaseKt {
    private static final AbstractC10695dv1 LocalActiveAnimations = new D02(ElementBaseKt$LocalActiveAnimations$1.INSTANCE);
    private static final AbstractC10695dv1 LocalRoleSequences = new C1602YC(ElementBaseKt$LocalRoleSequences$1.INSTANCE);

    public static final List<Animation<?>> activeAnimationsFor(Animation.Role role, InterfaceC1537XB interfaceC1537XB, int i) {
        List<Animation<?>> animations;
        AbstractC10379bz0.m10865q(role, "role");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(147537646);
        AnimationPlayback animationPlayback = (AnimationPlayback) ((InterfaceC10548d02) c6548fC.m29357j(LocalActiveAnimations)).getValue();
        ArrayList arrayList = null;
        if (animationPlayback != null && (animations = animationPlayback.getAnimations()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : animations) {
                if (((Animation) obj).getRole() == role) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        c6548fC.m29367p(false);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05f5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0286 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.AnimationBehavior<p000.C8604zz> borderColorBehaviour(com.adapty.p007ui.internal.p008ui.element.BaseProps r30, p000.InterfaceC1537XB r31, int r32) {
        /*
            Method dump skipped, instructions count: 2117
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.borderColorBehaviour(com.adapty.ui.internal.ui.element.BaseProps, XB, int):com.adapty.ui.internal.ui.element.AnimationBehavior");
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x03dc, code lost:
    
        if (r11 != null) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x079f, code lost:
    
        if (r2 != null) goto L497;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0767  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x08ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.AnimationBehavior<p000.AbstractC1191Rq> borderGradientBehaviour(com.adapty.p007ui.internal.p008ui.element.BaseProps r29, p000.InterfaceC1537XB r30, int r31) {
        /*
            Method dump skipped, instructions count: 2361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.borderGradientBehaviour(com.adapty.ui.internal.ui.element.BaseProps, XB, int):com.adapty.ui.internal.ui.element.AnimationBehavior");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00df A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.AnimationBehavior<p000.C0432GV> borderThicknessBehaviour(com.adapty.p007ui.internal.p008ui.element.BaseProps r20, p000.InterfaceC1537XB r21, int r22) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.borderThicknessBehaviour(com.adapty.ui.internal.ui.element.BaseProps, XB, int):com.adapty.ui.internal.ui.element.AnimationBehavior");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03a5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x027a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0807  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x080a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.AnimationBehavior<p000.C8604zz> colorBehaviour(com.adapty.p007ui.internal.p008ui.element.BaseProps r30, p000.InterfaceC1537XB r31, int r32) {
        /*
            Method dump skipped, instructions count: 2075
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.colorBehaviour(com.adapty.ui.internal.ui.element.BaseProps, XB, int):com.adapty.ui.internal.ui.element.AnimationBehavior");
    }

    public static final boolean explicitlyFillsRowHeight(UIElement uIElement) {
        AbstractC10379bz0.m10865q(uIElement, "<this>");
        return uIElement.getLayoutRelevantProps().getHeightSpec$adapty_ui_release() instanceof DimSpec.FillMax;
    }

    public static final InterfaceC11202h11 fillModifierWithScopedParams(InterfaceC11741kK1 interfaceC11741kK1, UIElement uIElement, InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC11741kK1, "<this>");
        AbstractC10379bz0.m10865q(uIElement, "element");
        AbstractC10379bz0.m10865q(interfaceC11202h11, "modifier");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1602438904);
        BaseProps layoutRelevantPropsResolved = uIElement.layoutRelevantPropsResolved(c6548fC, (i >> 3) & 14);
        Float weight$adapty_ui_release = layoutRelevantPropsResolved.getWeight$adapty_ui_release();
        if (weight$adapty_ui_release != null) {
            interfaceC11202h11 = interfaceC11741kK1.mo690a(interfaceC11202h11, weight$adapty_ui_release.floatValue());
        } else if (layoutRelevantPropsResolved.getWidthSpec$adapty_ui_release() instanceof DimSpec.FillMax) {
            interfaceC11202h11 = interfaceC11741kK1.mo690a(interfaceC11202h11, 1.0f);
        }
        c6548fC.m29367p(false);
        return interfaceC11202h11;
    }

    public static final boolean fillsColumnMainAxis(UIElement uIElement) {
        AbstractC10379bz0.m10865q(uIElement, "<this>");
        DimSpec heightSpec$adapty_ui_release = uIElement.getLayoutRelevantProps().getHeightSpec$adapty_ui_release();
        if (heightSpec$adapty_ui_release instanceof DimSpec.Specified ? true : heightSpec$adapty_ui_release instanceof DimSpec.Shrink ? true : heightSpec$adapty_ui_release instanceof DimSpec.Min) {
            return false;
        }
        if ((heightSpec$adapty_ui_release instanceof DimSpec.FillMax) || (uIElement instanceof BoxWithoutContentElement)) {
            return true;
        }
        if (uIElement instanceof SingleContainer) {
            return fillsColumnMainAxis(((SingleContainer) uIElement).getContent());
        }
        return false;
    }

    public static final boolean fillsColumnMainAxisResolved(UIElement uIElement, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(uIElement, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-1220438974);
        DimSpec heightSpec$adapty_ui_release = uIElement.layoutRelevantPropsResolved(c6548fC, i & 14).getHeightSpec$adapty_ui_release();
        boolean z = true;
        if (heightSpec$adapty_ui_release instanceof DimSpec.Specified ? true : heightSpec$adapty_ui_release instanceof DimSpec.Shrink ? true : heightSpec$adapty_ui_release instanceof DimSpec.Min) {
            c6548fC.m29367p(false);
            return false;
        }
        if (heightSpec$adapty_ui_release instanceof DimSpec.FillMax) {
            c6548fC.m29367p(false);
            return true;
        }
        if (uIElement instanceof BoxWithoutContentElement) {
            c6548fC.m29338Z(-1101767959);
            c6548fC.m29367p(false);
        } else if (uIElement instanceof SectionElement) {
            c6548fC.m29338Z(-451182904);
            UIElement activeSlotOrNull$adapty_ui_release = ((SectionElement) uIElement).activeSlotOrNull$adapty_ui_release(c6548fC, 0);
            Boolean valueOf = activeSlotOrNull$adapty_ui_release == null ? null : Boolean.valueOf(fillsColumnMainAxisResolved(activeSlotOrNull$adapty_ui_release, c6548fC, 0));
            z = valueOf != null ? valueOf.booleanValue() : false;
            c6548fC.m29367p(false);
        } else if (uIElement instanceof SingleContainer) {
            c6548fC.m29338Z(-451182807);
            z = fillsColumnMainAxisResolved(((SingleContainer) uIElement).getContent(), c6548fC, 0);
            c6548fC.m29367p(false);
        } else {
            c6548fC.m29338Z(-1101762466);
            c6548fC.m29367p(false);
            z = false;
        }
        c6548fC.m29367p(false);
        return z;
    }

    private static final <T> AnimationBehavior<T> findAnimationBehaviour(BaseProps baseProps, Animation.Role role, T t, InterfaceC1537XB interfaceC1537XB, int i) {
        AnimationBehavior<T> animationBehavior;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1267772195);
        int i2 = (i & 112) | 8;
        c6548fC.m29338Z(733255764);
        List<Animation<?>> activeAnimationsFor = activeAnimationsFor(role, c6548fC, (i2 >> 3) & 14);
        if (activeAnimationsFor != null) {
            List m34819o1 = AbstractC8207tz.m34819o1(new ElementBaseKt$findAnimationBehaviour$$inlined$sortedBy$1(), activeAnimationsFor);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = m34819o1.iterator();
            if (it.hasNext()) {
                ((Animation) it.next()).getStart();
                AbstractC10379bz0.m10849c0();
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (T t2 : arrayList) {
                if (t2 instanceof Animation) {
                    arrayList2.add(t2);
                }
            }
            animationBehavior = new AnimationBehavior.Animated<>(arrayList2, t);
            c6548fC.m29367p(false);
        } else {
            List<Animation<?>> pendingAppearAnimationsFor = pendingAppearAnimationsFor(baseProps, role, c6548fC, (i2 & 112) | 8);
            if (pendingAppearAnimationsFor != null) {
                ArrayList arrayList3 = new ArrayList();
                Iterator<T> it2 = pendingAppearAnimationsFor.iterator();
                if (it2.hasNext()) {
                    ((Animation) it2.next()).getStart();
                    AbstractC10379bz0.m10849c0();
                    throw null;
                }
                ArrayList arrayList4 = new ArrayList();
                for (T t3 : arrayList3) {
                    if (t3 instanceof Animation) {
                        arrayList4.add(t3);
                    }
                }
                AnimationBehavior.Animated animated = new AnimationBehavior.Animated(arrayList4, t);
                if (!animated.getSingleValueAnimsOrdered().isEmpty()) {
                    AnimationBehavior.Static r3 = new AnimationBehavior.Static(((Animation) AbstractC8207tz.m34795Q0(animated.getSingleValueAnimsOrdered())).getStart());
                    c6548fC.m29367p(false);
                    animationBehavior = r3;
                }
            }
            animationBehavior = new AnimationBehavior.Static<>(t);
            c6548fC.m29367p(false);
        }
        c6548fC.m29367p(false);
        return animationBehavior;
    }

    public static final AnimationBehavior<Float> getBlurBehaviour(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AnimationBehavior<Float> animationBehavior;
        Float blurRadius;
        AbstractC10379bz0.m10865q(baseProps, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-1935218006);
        Animation.Role role = Animation.Role.Blur;
        Shape shape$adapty_ui_release = baseProps.getShape$adapty_ui_release();
        Float valueOf = Float.valueOf((shape$adapty_ui_release == null || (blurRadius = shape$adapty_ui_release.getBlurRadius()) == null) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : blurRadius.floatValue());
        c6548fC.m29338Z(1267772195);
        c6548fC.m29338Z(733255764);
        List<Animation<?>> activeAnimationsFor = activeAnimationsFor(role, c6548fC, 6);
        if (activeAnimationsFor != null) {
            List<Animation> m34819o1 = AbstractC8207tz.m34819o1(new ElementBaseKt$findAnimationBehaviour$$inlined$sortedBy$1(), activeAnimationsFor);
            ArrayList arrayList = new ArrayList();
            for (Animation animation : m34819o1) {
                if (!(animation.getStart() instanceof Float) || !(animation.getEnd() instanceof Float)) {
                    animation = null;
                }
                if (animation != null) {
                    arrayList.add(animation);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof Animation) {
                    arrayList2.add(obj);
                }
            }
            animationBehavior = new AnimationBehavior.Animated<>(arrayList2, valueOf);
            c6548fC.m29367p(false);
        } else {
            List<Animation<?>> pendingAppearAnimationsFor = pendingAppearAnimationsFor(baseProps, role, c6548fC, 56);
            if (pendingAppearAnimationsFor != null) {
                ArrayList arrayList3 = new ArrayList();
                Iterator<T> it = pendingAppearAnimationsFor.iterator();
                while (it.hasNext()) {
                    Animation animation2 = (Animation) it.next();
                    if (!(animation2.getStart() instanceof Float) || !(animation2.getEnd() instanceof Float)) {
                        animation2 = null;
                    }
                    if (animation2 != null) {
                        arrayList3.add(animation2);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (obj2 instanceof Animation) {
                        arrayList4.add(obj2);
                    }
                }
                AnimationBehavior.Animated animated = new AnimationBehavior.Animated(arrayList4, valueOf);
                if (!animated.getSingleValueAnimsOrdered().isEmpty()) {
                    AnimationBehavior.Static r5 = new AnimationBehavior.Static(((Animation) AbstractC8207tz.m34795Q0(animated.getSingleValueAnimsOrdered())).getStart());
                    c6548fC.m29367p(false);
                    animationBehavior = r5;
                }
            }
            animationBehavior = new AnimationBehavior.Static<>(valueOf);
            c6548fC.m29367p(false);
        }
        c6548fC.m29367p(false);
        c6548fC.m29367p(false);
        return animationBehavior;
    }

    public static final AbstractC10695dv1 getLocalActiveAnimations() {
        return LocalActiveAnimations;
    }

    public static final AbstractC10695dv1 getLocalRoleSequences() {
        return LocalRoleSequences;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.AnimationBehavior<com.adapty.p007ui.internal.p008ui.attributes.DpOffset> getOffsetBehaviour(com.adapty.p007ui.internal.p008ui.element.BaseProps r22, p000.InterfaceC1537XB r23, int r24) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.getOffsetBehaviour(com.adapty.ui.internal.ui.element.BaseProps, XB, int):com.adapty.ui.internal.ui.element.AnimationBehavior");
    }

    public static final AnimationBehavior<Float> getOpacityBehaviour(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AnimationBehavior<Float> animationBehavior;
        AbstractC10379bz0.m10865q(baseProps, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1325276900);
        Animation.Role role = Animation.Role.Opacity;
        Float valueOf = Float.valueOf(baseProps.getOpacity$adapty_ui_release());
        c6548fC.m29338Z(1267772195);
        c6548fC.m29338Z(733255764);
        List<Animation<?>> activeAnimationsFor = activeAnimationsFor(role, c6548fC, 6);
        if (activeAnimationsFor != null) {
            List<Animation> m34819o1 = AbstractC8207tz.m34819o1(new ElementBaseKt$findAnimationBehaviour$$inlined$sortedBy$1(), activeAnimationsFor);
            ArrayList arrayList = new ArrayList();
            for (Animation animation : m34819o1) {
                if (!(animation.getStart() instanceof Float) || !(animation.getEnd() instanceof Float)) {
                    animation = null;
                }
                if (animation != null) {
                    arrayList.add(animation);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof Animation) {
                    arrayList2.add(obj);
                }
            }
            animationBehavior = new AnimationBehavior.Animated<>(arrayList2, valueOf);
            c6548fC.m29367p(false);
        } else {
            List<Animation<?>> pendingAppearAnimationsFor = pendingAppearAnimationsFor(baseProps, role, c6548fC, 56);
            if (pendingAppearAnimationsFor != null) {
                ArrayList arrayList3 = new ArrayList();
                Iterator<T> it = pendingAppearAnimationsFor.iterator();
                while (it.hasNext()) {
                    Animation animation2 = (Animation) it.next();
                    if (!(animation2.getStart() instanceof Float) || !(animation2.getEnd() instanceof Float)) {
                        animation2 = null;
                    }
                    if (animation2 != null) {
                        arrayList3.add(animation2);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (obj2 instanceof Animation) {
                        arrayList4.add(obj2);
                    }
                }
                AnimationBehavior.Animated animated = new AnimationBehavior.Animated(arrayList4, valueOf);
                if (!animated.getSingleValueAnimsOrdered().isEmpty()) {
                    AnimationBehavior.Static r5 = new AnimationBehavior.Static(((Animation) AbstractC8207tz.m34795Q0(animated.getSingleValueAnimsOrdered())).getStart());
                    c6548fC.m29367p(false);
                    animationBehavior = r5;
                }
            }
            animationBehavior = new AnimationBehavior.Static<>(valueOf);
            c6548fC.m29367p(false);
        }
        c6548fC.m29367p(false);
        c6548fC.m29367p(false);
        return animationBehavior;
    }

    public static final AnimationBehavior<Rotation> getRotationBehaviour(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AnimationBehavior<Rotation> animationBehavior;
        AbstractC10379bz0.m10865q(baseProps, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1412262524);
        Animation.Role role = Animation.Role.Rotation;
        Rotation rotation$adapty_ui_release = baseProps.getRotation$adapty_ui_release();
        if (rotation$adapty_ui_release == null) {
            rotation$adapty_ui_release = Rotation.INSTANCE.getDefault();
        }
        c6548fC.m29338Z(1267772195);
        c6548fC.m29338Z(733255764);
        List<Animation<?>> activeAnimationsFor = activeAnimationsFor(role, c6548fC, 6);
        if (activeAnimationsFor != null) {
            List<Animation> m34819o1 = AbstractC8207tz.m34819o1(new ElementBaseKt$findAnimationBehaviour$$inlined$sortedBy$1(), activeAnimationsFor);
            ArrayList arrayList = new ArrayList();
            for (Animation animation : m34819o1) {
                if (!(animation.getStart() instanceof Rotation) || !(animation.getEnd() instanceof Rotation)) {
                    animation = null;
                }
                if (animation != null) {
                    arrayList.add(animation);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof Animation) {
                    arrayList2.add(obj);
                }
            }
            animationBehavior = new AnimationBehavior.Animated<>(arrayList2, rotation$adapty_ui_release);
            c6548fC.m29367p(false);
        } else {
            List<Animation<?>> pendingAppearAnimationsFor = pendingAppearAnimationsFor(baseProps, role, c6548fC, 56);
            if (pendingAppearAnimationsFor != null) {
                ArrayList arrayList3 = new ArrayList();
                Iterator<T> it = pendingAppearAnimationsFor.iterator();
                while (it.hasNext()) {
                    Animation animation2 = (Animation) it.next();
                    if (!(animation2.getStart() instanceof Rotation) || !(animation2.getEnd() instanceof Rotation)) {
                        animation2 = null;
                    }
                    if (animation2 != null) {
                        arrayList3.add(animation2);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (obj2 instanceof Animation) {
                        arrayList4.add(obj2);
                    }
                }
                AnimationBehavior.Animated animated = new AnimationBehavior.Animated(arrayList4, rotation$adapty_ui_release);
                if (!animated.getSingleValueAnimsOrdered().isEmpty()) {
                    AnimationBehavior.Static r5 = new AnimationBehavior.Static(((Animation) AbstractC8207tz.m34795Q0(animated.getSingleValueAnimsOrdered())).getStart());
                    c6548fC.m29367p(false);
                    animationBehavior = r5;
                }
            }
            animationBehavior = new AnimationBehavior.Static<>(rotation$adapty_ui_release);
            c6548fC.m29367p(false);
        }
        c6548fC.m29367p(false);
        c6548fC.m29367p(false);
        return animationBehavior;
    }

    public static final AnimationBehavior<Scale> getScaleBehaviour(BaseProps baseProps, InterfaceC1537XB interfaceC1537XB, int i) {
        AnimationBehavior<Scale> animationBehavior;
        AbstractC10379bz0.m10865q(baseProps, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-1165951612);
        Animation.Role role = Animation.Role.Scale;
        Scale scale$adapty_ui_release = baseProps.getScale$adapty_ui_release();
        if (scale$adapty_ui_release == null) {
            scale$adapty_ui_release = Scale.INSTANCE.getDefault();
        }
        c6548fC.m29338Z(1267772195);
        c6548fC.m29338Z(733255764);
        List<Animation<?>> activeAnimationsFor = activeAnimationsFor(role, c6548fC, 6);
        if (activeAnimationsFor != null) {
            List<Animation> m34819o1 = AbstractC8207tz.m34819o1(new ElementBaseKt$findAnimationBehaviour$$inlined$sortedBy$1(), activeAnimationsFor);
            ArrayList arrayList = new ArrayList();
            for (Animation animation : m34819o1) {
                if (!(animation.getStart() instanceof Scale) || !(animation.getEnd() instanceof Scale)) {
                    animation = null;
                }
                if (animation != null) {
                    arrayList.add(animation);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof Animation) {
                    arrayList2.add(obj);
                }
            }
            animationBehavior = new AnimationBehavior.Animated<>(arrayList2, scale$adapty_ui_release);
            c6548fC.m29367p(false);
        } else {
            List<Animation<?>> pendingAppearAnimationsFor = pendingAppearAnimationsFor(baseProps, role, c6548fC, 56);
            if (pendingAppearAnimationsFor != null) {
                ArrayList arrayList3 = new ArrayList();
                Iterator<T> it = pendingAppearAnimationsFor.iterator();
                while (it.hasNext()) {
                    Animation animation2 = (Animation) it.next();
                    if (!(animation2.getStart() instanceof Scale) || !(animation2.getEnd() instanceof Scale)) {
                        animation2 = null;
                    }
                    if (animation2 != null) {
                        arrayList3.add(animation2);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (obj2 instanceof Animation) {
                        arrayList4.add(obj2);
                    }
                }
                AnimationBehavior.Animated animated = new AnimationBehavior.Animated(arrayList4, scale$adapty_ui_release);
                if (!animated.getSingleValueAnimsOrdered().isEmpty()) {
                    AnimationBehavior.Static r5 = new AnimationBehavior.Static(((Animation) AbstractC8207tz.m34795Q0(animated.getSingleValueAnimsOrdered())).getStart());
                    c6548fC.m29367p(false);
                    animationBehavior = r5;
                }
            }
            animationBehavior = new AnimationBehavior.Static<>(scale$adapty_ui_release);
            c6548fC.m29367p(false);
        }
        c6548fC.m29367p(false);
        c6548fC.m29367p(false);
        return animationBehavior;
    }

    /* JADX WARN: Code restructure failed: missing block: B:182:0x03c6, code lost:
    
        if (r11 != null) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0773, code lost:
    
        if (r2 != null) goto L481;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x08bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.AnimationBehavior<p000.AbstractC1191Rq> gradientBehaviour(com.adapty.p007ui.internal.p008ui.element.BaseProps r29, p000.InterfaceC1537XB r30, int r31) {
        /*
            Method dump skipped, instructions count: 2311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.gradientBehaviour(com.adapty.ui.internal.ui.element.BaseProps, XB, int):com.adapty.ui.internal.ui.element.AnimationBehavior");
    }

    public static final boolean hasOpacityAnimation(BaseProps baseProps) {
        AbstractC10379bz0.m10865q(baseProps, "<this>");
        List<EventHandler> eventHandlers$adapty_ui_release = baseProps.getEventHandlers$adapty_ui_release();
        if (eventHandlers$adapty_ui_release != null) {
            List<EventHandler> list = eventHandlers$adapty_ui_release;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<Animation<?>> animations$adapty_ui_release = ((EventHandler) it.next()).getAnimations$adapty_ui_release();
                if (!(animations$adapty_ui_release instanceof Collection) || !animations$adapty_ui_release.isEmpty()) {
                    Iterator<T> it2 = animations$adapty_ui_release.iterator();
                    while (it2.hasNext()) {
                        if (((Animation) it2.next()).getRole() == Animation.Role.Opacity) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ed A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.AnimationBehavior<p000.C0432GV> heightBehaviour(com.adapty.p007ui.internal.p008ui.element.BaseProps r22, p000.InterfaceC1537XB r23, int r24) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.heightBehaviour(com.adapty.ui.internal.ui.element.BaseProps, XB, int):com.adapty.ui.internal.ui.element.AnimationBehavior");
    }

    public static final boolean hugBoxChainEndsInText(UIElement uIElement) {
        DimSpec heightSpec$adapty_ui_release;
        AbstractC10379bz0.m10865q(uIElement, "<this>");
        return uIElement instanceof TextElement ? ((TextElement) uIElement).getOnOverflow() == null : uIElement instanceof TimerElement ? ((TimerElement) uIElement).getOnOverflowMode() == null : (uIElement instanceof BoxElement) && ((heightSpec$adapty_ui_release = uIElement.getBaseProps().getHeightSpec$adapty_ui_release()) == null || (heightSpec$adapty_ui_release instanceof DimSpec.Min) || (heightSpec$adapty_ui_release instanceof DimSpec.Shrink)) && hugBoxChainEndsInText(((BoxElement) uIElement).getContent());
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.AnimationBehavior<java.lang.Float> innerShadowBlurRadiusBehaviour(com.adapty.p007ui.internal.p008ui.element.BaseProps r20, p000.InterfaceC1537XB r21, int r22) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.innerShadowBlurRadiusBehaviour(com.adapty.ui.internal.ui.element.BaseProps, XB, int):com.adapty.ui.internal.ui.element.AnimationBehavior");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05f5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0286 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.AnimationBehavior<p000.C8604zz> innerShadowColorBehaviour(com.adapty.p007ui.internal.p008ui.element.BaseProps r30, p000.InterfaceC1537XB r31, int r32) {
        /*
            Method dump skipped, instructions count: 2117
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.innerShadowColorBehaviour(com.adapty.ui.internal.ui.element.BaseProps, XB, int):com.adapty.ui.internal.ui.element.AnimationBehavior");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.AnimationBehavior<com.adapty.p007ui.internal.p008ui.attributes.DpOffset> innerShadowOffsetBehaviour(com.adapty.p007ui.internal.p008ui.element.BaseProps r22, p000.InterfaceC1537XB r23, int r24) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.innerShadowOffsetBehaviour(com.adapty.ui.internal.ui.element.BaseProps, XB, int):com.adapty.ui.internal.ui.element.AnimationBehavior");
    }

    public static final boolean isVerticallyFlexible(UIElement uIElement) {
        AbstractC10379bz0.m10865q(uIElement, "<this>");
        DimSpec heightSpec$adapty_ui_release = uIElement.getLayoutRelevantProps().getHeightSpec$adapty_ui_release();
        if (heightSpec$adapty_ui_release instanceof DimSpec.Specified ? true : heightSpec$adapty_ui_release instanceof DimSpec.Shrink ? true : heightSpec$adapty_ui_release instanceof DimSpec.Min) {
            return false;
        }
        if ((heightSpec$adapty_ui_release instanceof DimSpec.FillMax) || (uIElement instanceof BoxWithoutContentElement)) {
            return true;
        }
        if (uIElement instanceof SingleContainer) {
            return isVerticallyFlexible(((SingleContainer) uIElement).getContent());
        }
        if (uIElement instanceof MultiContainer) {
            List<? extends UIElement> content = ((MultiContainer) uIElement).getContent();
            if ((content instanceof Collection) && content.isEmpty()) {
                return false;
            }
            Iterator<T> it = content.iterator();
            while (it.hasNext()) {
                if (isVerticallyFlexible((UIElement) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final List<Animation<?>> pendingAppearAnimationsFor(BaseProps baseProps, Animation.Role role, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "<this>");
        AbstractC10379bz0.m10865q(role, "role");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(911768147);
        if (((InterfaceC10548d02) c6548fC.m29357j(LocalActiveAnimations)).getValue() != null) {
            c6548fC.m29367p(false);
            return null;
        }
        List<EventHandler> eventHandlers$adapty_ui_release = baseProps.getEventHandlers$adapty_ui_release();
        if (eventHandlers$adapty_ui_release == null) {
            c6548fC.m29367p(false);
            return null;
        }
        EventDispatcher eventDispatcher = (EventDispatcher) c6548fC.m29357j(EventDispatcherKt.getLocalEventDispatcher());
        NavigationEntry navigationEntry = (NavigationEntry) c6548fC.m29357j(CompositionLocalUtilsKt.getLocalScreenInstance());
        List<Animation<?>> appearAnimations = EventHandlerKt.appearAnimations(eventHandlers$adapty_ui_release, new ElementBaseKt$pendingAppearAnimationsFor$1(eventDispatcher, navigationEntry.getScreenInstanceId()), navigationEntry.getTransitionId());
        ArrayList arrayList = new ArrayList();
        for (Object obj : appearAnimations) {
            if (((Animation) obj).getRole() == role) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList.isEmpty() ? null : arrayList;
        c6548fC.m29367p(false);
        return arrayList2;
    }

    public static final void render(UIElement uIElement, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        AbstractC10379bz0.m10865q(uIElement, "<this>");
        AbstractC10379bz0.m10865q(function1, "dispatch");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1240812623);
        if ((i & 14) == 0) {
            i2 = (c6548fC.m29349f(uIElement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            withActiveAnimations(uIElement, function1, FB1.m2147S(c6548fC, -1388046822, new ElementBaseKt$render$1(uIElement, function1, i2)), c6548fC, (i2 & 112) | (i2 & 14) | 384);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new ElementBaseKt$render$2(uIElement, function1, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.AnimationBehavior<java.lang.Float> shadowBlurRadiusBehaviour(com.adapty.p007ui.internal.p008ui.element.BaseProps r20, p000.InterfaceC1537XB r21, int r22) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.shadowBlurRadiusBehaviour(com.adapty.ui.internal.ui.element.BaseProps, XB, int):com.adapty.ui.internal.ui.element.AnimationBehavior");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05f5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0286 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.AnimationBehavior<p000.C8604zz> shadowColorBehaviour(com.adapty.p007ui.internal.p008ui.element.BaseProps r30, p000.InterfaceC1537XB r31, int r32) {
        /*
            Method dump skipped, instructions count: 2117
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.shadowColorBehaviour(com.adapty.ui.internal.ui.element.BaseProps, XB, int):com.adapty.ui.internal.ui.element.AnimationBehavior");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.AnimationBehavior<com.adapty.p007ui.internal.p008ui.attributes.DpOffset> shadowOffsetBehaviour(com.adapty.p007ui.internal.p008ui.element.BaseProps r22, p000.InterfaceC1537XB r23, int r24) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.shadowOffsetBehaviour(com.adapty.ui.internal.ui.element.BaseProps, XB, int):com.adapty.ui.internal.ui.element.AnimationBehavior");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ed A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.AnimationBehavior<p000.C0432GV> widthBehaviour(com.adapty.p007ui.internal.p008ui.element.BaseProps r22, p000.InterfaceC1537XB r23, int r24) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.widthBehaviour(com.adapty.ui.internal.ui.element.BaseProps, XB, int):com.adapty.ui.internal.ui.element.AnimationBehavior");
    }

    public static final void withActiveAnimations(UIElement uIElement, Function1 function1, Function2 function2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        AbstractC10379bz0.m10865q(uIElement, "<this>");
        AbstractC10379bz0.m10865q(function1, "dispatch");
        AbstractC10379bz0.m10865q(function2, "content");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(680814048);
        if ((i & 14) == 0) {
            i2 = (c6548fC.m29349f(uIElement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c6548fC.m29353h(function2) ? 256 : 128;
        }
        if ((i2 & 731) == 146 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            withActiveAnimations(uIElement.getBaseProps(), function1, function2, c6548fC, (i2 & 896) | (i2 & 112) | 8);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new ElementBaseKt$withActiveAnimations$1(uIElement, function1, function2, i);
    }

    public static final void render(UIElement uIElement, Function1 function1, InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        AbstractC10379bz0.m10865q(uIElement, "<this>");
        AbstractC10379bz0.m10865q(function1, "dispatch");
        AbstractC10379bz0.m10865q(interfaceC11202h11, "modifier");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(909197764);
        if ((i & 14) == 0) {
            i2 = (c6548fC.m29349f(uIElement) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 256 : 128;
        }
        if ((i2 & 731) == 146 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            render(uIElement, uIElement.toComposable(function1, interfaceC11202h11), c6548fC, i2 & 14);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new ElementBaseKt$render$3(uIElement, function1, interfaceC11202h11, i);
    }

    public static final void withActiveAnimations(BaseProps baseProps, Function1 function1, Function2 function2, InterfaceC1537XB interfaceC1537XB, int i) {
        Map<Animation.Role, Long> map;
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        AbstractC10379bz0.m10865q(function1, "dispatch");
        AbstractC10379bz0.m10865q(function2, "content");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1576803731);
        InterfaceC10548d02 rememberActiveAnimations = EventHandlerSubscriptionKt.rememberActiveAnimations(baseProps, function1, c6548fC, (i & 112) | 8);
        C11021fv1 mo1432a = LocalActiveAnimations.mo1432a(rememberActiveAnimations);
        AbstractC10695dv1 abstractC10695dv1 = LocalRoleSequences;
        AnimationPlayback animationPlayback = (AnimationPlayback) rememberActiveAnimations.getValue();
        if (animationPlayback == null || (map = animationPlayback.getSequenceByRole()) == null) {
            map = C13157t00.f57499a;
        }
        AbstractC9028Gz0.m2873c(new C11021fv1[]{mo1432a, abstractC10695dv1.mo1432a(map)}, FB1.m2147S(c6548fC, -1385860525, new ElementBaseKt$withActiveAnimations$2(baseProps, function2, i)), c6548fC, 56);
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new ElementBaseKt$withActiveAnimations$3(baseProps, function1, function2, i);
    }

    public static final InterfaceC11202h11 fillModifierWithScopedParams(InterfaceC1934bA interfaceC1934bA, UIElement uIElement, InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC1934bA, "<this>");
        AbstractC10379bz0.m10865q(uIElement, "element");
        AbstractC10379bz0.m10865q(interfaceC11202h11, "modifier");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(919286288);
        BaseProps layoutRelevantPropsResolved = uIElement.layoutRelevantPropsResolved(c6548fC, (i >> 3) & 14);
        Float weight$adapty_ui_release = layoutRelevantPropsResolved.getWeight$adapty_ui_release();
        if (weight$adapty_ui_release != null) {
            interfaceC11202h11 = ((C6415dA) interfaceC1934bA).m28785b(interfaceC11202h11, weight$adapty_ui_release.floatValue(), true);
        } else if (layoutRelevantPropsResolved.getHeightSpec$adapty_ui_release() instanceof DimSpec.FillMax) {
            interfaceC11202h11 = ((C6415dA) interfaceC1934bA).m28785b(interfaceC11202h11, 1.0f, true);
        }
        c6548fC.m29367p(false);
        return interfaceC11202h11;
    }

    public static final void render(UIElement uIElement, Function2 function2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        AbstractC10379bz0.m10865q(uIElement, "<this>");
        AbstractC10379bz0.m10865q(function2, "toComposable");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(933867474);
        if ((i & 112) == 0) {
            i2 = (c6548fC.m29353h(function2) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 81) == 16 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            function2.invoke(c6548fC, Integer.valueOf((i2 >> 3) & 14));
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new ElementBaseKt$render$4(uIElement, function2, i);
    }

    private static final <T> AnimationBehavior<T> findAnimationBehaviour(BaseProps baseProps, Animation.Role role, InterfaceC13254te0 interfaceC13254te0, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(733255764);
        List<Animation<?>> activeAnimationsFor = activeAnimationsFor(role, c6548fC, (i >> 3) & 14);
        if (activeAnimationsFor != null) {
            AnimationBehavior<T> animationBehavior = (AnimationBehavior) function1.invoke(AbstractC8207tz.m34819o1(new ElementBaseKt$findAnimationBehaviour$$inlined$sortedBy$1(), activeAnimationsFor));
            c6548fC.m29367p(false);
            return animationBehavior;
        }
        List<Animation<?>> pendingAppearAnimationsFor = pendingAppearAnimationsFor(baseProps, role, c6548fC, (i & 112) | 8);
        if (pendingAppearAnimationsFor != null) {
            AnimationBehavior animationBehavior2 = (AnimationBehavior) function1.invoke(pendingAppearAnimationsFor);
            if (animationBehavior2 instanceof AnimationBehavior.Animated) {
                AnimationBehavior.Animated animated = (AnimationBehavior.Animated) animationBehavior2;
                if (!animated.getSingleValueAnimsOrdered().isEmpty()) {
                    AnimationBehavior.Static r3 = new AnimationBehavior.Static(((Animation) AbstractC8207tz.m34795Q0(animated.getSingleValueAnimsOrdered())).getStart());
                    c6548fC.m29367p(false);
                    return r3;
                }
            }
        }
        AnimationBehavior<T> animationBehavior3 = (AnimationBehavior) interfaceC13254te0.invoke();
        c6548fC.m29367p(false);
        return animationBehavior3;
    }
}
