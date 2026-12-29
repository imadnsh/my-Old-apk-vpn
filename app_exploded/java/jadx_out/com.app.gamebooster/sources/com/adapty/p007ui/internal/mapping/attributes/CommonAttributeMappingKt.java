package com.adapty.p007ui.internal.mapping.attributes;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.internal.p008ui.attributes.Align;
import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.adapty.p007ui.internal.p008ui.attributes.AspectRatio;
import com.adapty.p007ui.internal.p008ui.attributes.Border;
import com.adapty.p007ui.internal.p008ui.attributes.Box;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.DimUnit;
import com.adapty.p007ui.internal.p008ui.attributes.EdgeEntities;
import com.adapty.p007ui.internal.p008ui.attributes.HorizontalAlign;
import com.adapty.p007ui.internal.p008ui.attributes.Interpolator;
import com.adapty.p007ui.internal.p008ui.attributes.Offset;
import com.adapty.p007ui.internal.p008ui.attributes.Point;
import com.adapty.p007ui.internal.p008ui.attributes.Rotation;
import com.adapty.p007ui.internal.p008ui.attributes.Scale;
import com.adapty.p007ui.internal.p008ui.attributes.Shadow;
import com.adapty.p007ui.internal.p008ui.attributes.Shape;
import com.adapty.p007ui.internal.p008ui.attributes.Transition;
import com.adapty.p007ui.internal.p008ui.attributes.VerticalAlign;
import com.adapty.p007ui.internal.utils.OneWayBinding;
import com.adapty.p007ui.internal.utils.Scope;
import com.adapty.p007ui.internal.utils.StringSource;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.adjust.sdk.Constants;
import com.applovin.sdk.AppLovinMediationProvider;
import com.facebook.react.modules.appstate.AppStateModule;
import com.ironsource.C5126m4;
import com.safedk.android.internal.C5651d;
import com.unity3d.ads.BuildConfig;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC8207tz;
import p000.AbstractC9327Mm1;
import p000.GD0;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000\u0094\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H\u0000\u001a\u001a\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H\u0000\u001a\u000e\u0010\u0005\u001a\u00020\u0006*\u0004\u0018\u00010\u0007H\u0007\u001a\u000e\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\u0007H\u0007\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\u0007H\u0000\u001a\u0014\u0010\f\u001a\u00020\r*\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a\f\u0010\u0010\u001a\u00020\u0011*\u00020\u0007H\u0000\u001a\u000e\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u00020\u0007H\u0000\u001a\u0018\u0010\u0014\u001a\u00020\u0015*\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0000\u001a\u000e\u0010\u0017\u001a\u00020\u0018*\u0004\u0018\u00010\u0007H\u0000\u001a\u000e\u0010\u0019\u001a\u0004\u0018\u00010\u001a*\u00020\u0007H\u0000\u001a\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u001c*\u00020\u0007H\u0000\u001a\u000e\u0010\u001d\u001a\u0004\u0018\u00010\u001e*\u00020\u0007H\u0002\u001a\f\u0010\u001f\u001a\u00020\u001e*\u00020\u0007H\u0002\u001a\u0016\u0010 \u001a\u00020!*\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020!H\u0000\u001a\u000e\u0010\"\u001a\u0004\u0018\u00010#*\u00020\u0007H\u0000\u001a\u0014\u0010\"\u001a\u00020#*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H\u0002\u001a\u000e\u0010$\u001a\u0004\u0018\u00010%*\u00020\u0007H\u0000\u001a\u000e\u0010&\u001a\u0004\u0018\u00010'*\u00020\u0007H\u0000\u001a\u000e\u0010(\u001a\u0004\u0018\u00010)*\u00020\u0007H\u0002\u001a\u0014\u0010*\u001a\u00020+*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H\u0000\u001a\u000e\u0010,\u001a\u0004\u0018\u00010-*\u00020\u0007H\u0000\u001a\u0018\u0010.\u001a\u00020/*\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0016\u001a\u00020/H\u0000\u001a\u000e\u00100\u001a\u0004\u0018\u00010\t*\u00020\u0007H\u0000¨\u00061"}, m32050d2 = {"toAlign", "Lcom/adapty/ui/internal/ui/attributes/Align;", "", "toAnimation", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "toAspectRatio", "Lcom/adapty/ui/internal/ui/attributes/AspectRatio;", "", "toAssetVisualValue", "Lcom/adapty/ui/internal/utils/VisualValue;", "toCornerRadius", "Lcom/adapty/ui/internal/ui/attributes/Shape$CornerRadius;", "toDimSpec", "Lcom/adapty/ui/internal/ui/attributes/DimSpec;", "dimAxis", "Lcom/adapty/ui/internal/ui/attributes/DimSpec$Axis;", "toDimUnit", "Lcom/adapty/ui/internal/ui/attributes/DimUnit;", "toEdgeEntities", "Lcom/adapty/ui/internal/ui/attributes/EdgeEntities;", "toHorizontalAlign", "Lcom/adapty/ui/internal/ui/attributes/HorizontalAlign;", BuildConfig.FLAVOR, "toInterpolator", "Lcom/adapty/ui/internal/ui/attributes/Interpolator;", "toOffset", "Lcom/adapty/ui/internal/ui/attributes/Offset;", "toOneWayBinding", "Lcom/adapty/ui/internal/utils/OneWayBinding;", "toPoint", "Lcom/adapty/ui/internal/ui/attributes/Point;", "toScalePoint", "toScope", "Lcom/adapty/ui/internal/utils/Scope;", "toShape", "Lcom/adapty/ui/internal/ui/attributes/Shape;", "toStaticRotation", "Lcom/adapty/ui/internal/ui/attributes/Rotation;", "toStaticScale", "Lcom/adapty/ui/internal/ui/attributes/Scale;", "toStringSource", "Lcom/adapty/ui/internal/utils/StringSource;", "toTransition", "Lcom/adapty/ui/internal/ui/attributes/Transition;", "toTwoWayBinding", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "toVerticalAlign", "Lcom/adapty/ui/internal/ui/attributes/VerticalAlign;", "toVisualValue", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class CommonAttributeMappingKt {
    public static final Align toAlign(Map<?, ?> map) {
        AbstractC10379bz0.m10865q(map, "<this>");
        return AlignKt.plus(toHorizontalAlign$default(map.get("h_align"), null, 1, null), toVerticalAlign$default(map.get("v_align"), null, 1, null));
    }

    public static final Animation<?> toAnimation(Map<?, ?> map) {
        Animation.RepeatMode repeatMode;
        int intValue;
        VisualValue visualValue;
        Float f;
        Offset offset;
        VisualValue visualValue2;
        Float f2;
        Offset offset2;
        VisualValue visualValue3;
        Float f3;
        Offset offset3;
        VisualValue visualValue4;
        Float f4;
        Offset offset4;
        float f5;
        float f6;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        VisualValue visualValue5;
        VisualValue visualValue6;
        Point normalizedCenter;
        Point normalizedCenter2;
        Point scalePoint;
        Point scalePoint2;
        Offset offset5;
        Offset offset6;
        float f7;
        AbstractC10379bz0.m10865q(map, "<this>");
        Object obj7 = map.get("start_delay");
        Offset offset7 = null;
        r3 = null;
        DimUnit dimUnit = null;
        Offset offset8 = null;
        Number number = obj7 instanceof Number ? (Number) obj7 : null;
        int intValue2 = number != null ? number.intValue() : 0;
        Object obj8 = map.get("loop_delay");
        Number number2 = obj8 instanceof Number ? (Number) obj8 : null;
        int intValue3 = number2 != null ? number2.intValue() : 0;
        Object obj9 = map.get("ping_pong_delay");
        Number number3 = obj9 instanceof Number ? (Number) obj9 : null;
        int intValue4 = number3 != null ? number3.intValue() : 0;
        Object obj10 = map.get("duration");
        Number number4 = obj10 instanceof Number ? (Number) obj10 : null;
        int intValue5 = number4 != null ? number4.intValue() : C5651d.f40912a;
        Interpolator interpolator = toInterpolator(map.get("interpolator"));
        Object obj11 = map.get("loop");
        String str = obj11 instanceof String ? (String) obj11 : null;
        if (str != null) {
            repeatMode = str.equals(Constants.NORMAL) ? Animation.RepeatMode.Normal : str.equals("ping_pong") ? Animation.RepeatMode.PingPong : null;
        } else {
            repeatMode = null;
        }
        if (repeatMode == null) {
            intValue = 1;
        } else {
            Object obj12 = map.get("loop_count");
            Number number5 = obj12 instanceof Number ? (Number) obj12 : null;
            intValue = number5 != null ? number5.intValue() : Integer.MAX_VALUE;
        }
        Object obj13 = map.get("type");
        if (AbstractC10379bz0.m10859k(obj13, "opacity")) {
            Object obj14 = map.get("opacity");
            Map map2 = obj14 instanceof Map ? (Map) obj14 : null;
            float f8 = 1.0f;
            if (map2 != null) {
                Object obj15 = map2.get("start");
                Number number6 = obj15 instanceof Number ? (Number) obj15 : null;
                f7 = number6 != null ? number6.floatValue() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                Object obj16 = map2.get("end");
                Number number7 = obj16 instanceof Number ? (Number) obj16 : null;
                if (number7 != null) {
                    f8 = number7.floatValue();
                }
            } else {
                f7 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            return new Animation<>(Float.valueOf(f7), Float.valueOf(f8), intValue5, intValue2, intValue3, intValue4, interpolator, repeatMode, intValue, Animation.Role.Opacity);
        }
        if (AbstractC10379bz0.m10859k(obj13, "offset")) {
            Object obj17 = map.get("offset");
            Map map3 = obj17 instanceof Map ? (Map) obj17 : null;
            if (map3 == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'offset' spec for 'offset' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            Object obj18 = map3.get("start");
            if (obj18 == null || (offset5 = toOffset(obj18)) == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'start' for 'offset' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            Object obj19 = map3.get("end");
            if (obj19 == null || (offset6 = toOffset(obj19)) == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'end' for 'offset' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            return new Animation<>(offset5, offset6, intValue5, intValue2, intValue3, intValue4, interpolator, repeatMode, intValue, Animation.Role.Offset);
        }
        if (AbstractC10379bz0.m10859k(obj13, "scale")) {
            Object obj20 = map.get("anchor");
            if (obj20 == null || (normalizedCenter2 = toPoint(obj20)) == null) {
                normalizedCenter2 = Point.INSTANCE.getNormalizedCenter();
            }
            Object obj21 = map.get("scale");
            Map map4 = obj21 instanceof Map ? (Map) obj21 : null;
            if (map4 == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'scale' spec for 'scale' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            Object obj22 = map4.get("start");
            if (obj22 == null || (scalePoint = toScalePoint(obj22)) == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'start' for 'scale' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            Object obj23 = map4.get("end");
            if (obj23 == null || (scalePoint2 = toScalePoint(obj23)) == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'end' for 'scale' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            return new Animation<>(new Scale(scalePoint, normalizedCenter2), new Scale(scalePoint2, normalizedCenter2), intValue5, intValue2, intValue3, intValue4, interpolator, repeatMode, intValue, Animation.Role.Scale);
        }
        if (AbstractC10379bz0.m10859k(obj13, "rotation")) {
            Object obj24 = map.get("anchor");
            if (obj24 == null || (normalizedCenter = toPoint(obj24)) == null) {
                normalizedCenter = Point.INSTANCE.getNormalizedCenter();
            }
            Object obj25 = map.get("angle");
            Map map5 = obj25 instanceof Map ? (Map) obj25 : null;
            if (map5 == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'angle' spec for 'rotation' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            Object obj26 = map5.get("start");
            Number number8 = obj26 instanceof Number ? (Number) obj26 : null;
            if (number8 == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'start' for 'rotation' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            float floatValue = number8.floatValue();
            Object obj27 = map5.get("end");
            Number number9 = obj27 instanceof Number ? (Number) obj27 : null;
            if (number9 != null) {
                return new Animation<>(new Rotation(floatValue, normalizedCenter), new Rotation(number9.floatValue(), normalizedCenter), intValue5, intValue2, intValue3, intValue4, interpolator, repeatMode, intValue, Animation.Role.Rotation);
            }
            throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'end' for 'rotation' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        if (AbstractC10379bz0.m10859k(obj13, AppStateModule.APP_STATE_BACKGROUND)) {
            Object obj28 = map.get(C5126m4.i.f35949V);
            Map map6 = obj28 instanceof Map ? (Map) obj28 : null;
            if (map6 == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'color' spec for 'background' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            Object obj29 = map6.get("start");
            if (obj29 == null || (visualValue5 = toVisualValue(obj29)) == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'start' for 'background' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            Object obj30 = map6.get("end");
            if (obj30 == null || (visualValue6 = toVisualValue(obj30)) == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'end' for 'background' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            return new Animation<>(visualValue5, visualValue6, intValue5, intValue2, intValue3, intValue4, interpolator, repeatMode, intValue, Animation.Role.Background);
        }
        if (AbstractC10379bz0.m10859k(obj13, "border")) {
            Object obj31 = map.get(C5126m4.i.f35949V);
            Map map7 = obj31 instanceof Map ? (Map) obj31 : null;
            Object obj32 = map.get("thickness");
            Map map8 = obj32 instanceof Map ? (Map) obj32 : null;
            VisualValue visualValue7 = (map7 == null || (obj6 = map7.get("start")) == null) ? null : toVisualValue(obj6);
            Object obj33 = map8 != null ? map8.get("start") : null;
            Number number10 = obj33 instanceof Number ? (Number) obj33 : null;
            Border border = new Border(visualValue7, number10 != null ? Float.valueOf(number10.floatValue()) : null);
            VisualValue visualValue8 = (map7 == null || (obj5 = map7.get("end")) == null) ? null : toVisualValue(obj5);
            Object obj34 = map8 != null ? map8.get("end") : null;
            Number number11 = obj34 instanceof Number ? (Number) obj34 : null;
            return new Animation<>(border, new Border(visualValue8, number11 != null ? Float.valueOf(number11.floatValue()) : null), intValue5, intValue2, intValue3, intValue4, interpolator, repeatMode, intValue, Animation.Role.Border);
        }
        if (AbstractC10379bz0.m10859k(obj13, "box")) {
            Object obj35 = map.get("width");
            Map map9 = obj35 instanceof Map ? (Map) obj35 : null;
            Object obj36 = map.get("height");
            Map map10 = obj36 instanceof Map ? (Map) obj36 : null;
            Box box = new Box((map9 == null || (obj4 = map9.get("start")) == null) ? null : toDimUnit(obj4), (map10 == null || (obj3 = map10.get("start")) == null) ? null : toDimUnit(obj3));
            DimUnit dimUnit2 = (map9 == null || (obj2 = map9.get("end")) == null) ? null : toDimUnit(obj2);
            if (map10 != null && (obj = map10.get("end")) != null) {
                dimUnit = toDimUnit(obj);
            }
            return new Animation<>(box, new Box(dimUnit2, dimUnit), intValue5, intValue2, intValue3, intValue4, interpolator, repeatMode, intValue, Animation.Role.Box);
        }
        if (AbstractC10379bz0.m10859k(obj13, "blur")) {
            Object obj37 = map.get("blur_radius");
            Map map11 = obj37 instanceof Map ? (Map) obj37 : null;
            if (map11 != null) {
                Object obj38 = map11.get("start");
                Number number12 = obj38 instanceof Number ? (Number) obj38 : null;
                float floatValue2 = number12 != null ? number12.floatValue() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                Object obj39 = map11.get("end");
                Number number13 = obj39 instanceof Number ? (Number) obj39 : null;
                f6 = number13 != null ? number13.floatValue() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                f5 = floatValue2;
            } else {
                f5 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                f6 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            return new Animation<>(Float.valueOf(f5), Float.valueOf(f6), intValue5, intValue2, intValue3, intValue4, interpolator, repeatMode, intValue, Animation.Role.Blur);
        }
        if (AbstractC10379bz0.m10859k(obj13, "shadow")) {
            Object obj40 = map.get(C5126m4.i.f35949V);
            Map map12 = obj40 instanceof Map ? (Map) obj40 : null;
            Object obj41 = map.get("blur_radius");
            Map map13 = obj41 instanceof Map ? (Map) obj41 : null;
            Object obj42 = map.get("offset");
            Map map14 = obj42 instanceof Map ? (Map) obj42 : null;
            if (map12 != null) {
                Object obj43 = map12.get("start");
                if (obj43 == null || (visualValue3 = toVisualValue(obj43)) == null) {
                    throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'start' for 'shadow color' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
                }
            } else {
                visualValue3 = null;
            }
            if (map13 != null) {
                Object obj44 = map13.get("start");
                Number number14 = obj44 instanceof Number ? (Number) obj44 : null;
                if (number14 == null) {
                    throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'start' for 'shadow blur radius' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
                }
                f3 = Float.valueOf(number14.floatValue());
            } else {
                f3 = null;
            }
            if (map14 != null) {
                Object obj45 = map14.get("start");
                if (obj45 == null || (offset3 = toOffset(obj45)) == null) {
                    throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'start' for 'shadow offset' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
                }
            } else {
                offset3 = null;
            }
            Shadow shadow = new Shadow(visualValue3, f3, offset3);
            if (map12 != null) {
                Object obj46 = map12.get("end");
                if (obj46 == null || (visualValue4 = toVisualValue(obj46)) == null) {
                    throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'end' for 'shadow color' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
                }
            } else {
                visualValue4 = null;
            }
            if (map13 != null) {
                Object obj47 = map13.get("end");
                Number number15 = obj47 instanceof Number ? (Number) obj47 : null;
                if (number15 == null) {
                    throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'end' for 'shadow blur radius' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
                }
                f4 = Float.valueOf(number15.floatValue());
            } else {
                f4 = null;
            }
            if (map14 != null) {
                Object obj48 = map14.get("end");
                if (obj48 == null || (offset4 = toOffset(obj48)) == null) {
                    throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'end' for 'shadow offset' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
                }
                offset8 = offset4;
            }
            return new Animation<>(shadow, new Shadow(visualValue4, f4, offset8), intValue5, intValue2, intValue3, intValue4, interpolator, repeatMode, intValue, Animation.Role.Shadow);
        }
        if (!AbstractC10379bz0.m10859k(obj13, "inner_shadow")) {
            return null;
        }
        Object obj49 = map.get(C5126m4.i.f35949V);
        Map map15 = obj49 instanceof Map ? (Map) obj49 : null;
        Object obj50 = map.get("blur_radius");
        Map map16 = obj50 instanceof Map ? (Map) obj50 : null;
        Object obj51 = map.get("offset");
        Map map17 = obj51 instanceof Map ? (Map) obj51 : null;
        if (map15 != null) {
            Object obj52 = map15.get("start");
            if (obj52 == null || (visualValue = toVisualValue(obj52)) == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'start' for 'inner_shadow color' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
        } else {
            visualValue = null;
        }
        if (map16 != null) {
            Object obj53 = map16.get("start");
            Number number16 = obj53 instanceof Number ? (Number) obj53 : null;
            if (number16 == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'start' for 'inner_shadow blur radius' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            f = Float.valueOf(number16.floatValue());
        } else {
            f = null;
        }
        if (map17 != null) {
            Object obj54 = map17.get("start");
            if (obj54 == null || (offset = toOffset(obj54)) == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'start' for 'inner_shadow offset' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
        } else {
            offset = null;
        }
        Shadow shadow2 = new Shadow(visualValue, f, offset);
        if (map15 != null) {
            Object obj55 = map15.get("end");
            if (obj55 == null || (visualValue2 = toVisualValue(obj55)) == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'end' for 'inner_shadow color' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
        } else {
            visualValue2 = null;
        }
        if (map16 != null) {
            Object obj56 = map16.get("end");
            Number number17 = obj56 instanceof Number ? (Number) obj56 : null;
            if (number17 == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'end' for 'inner_shadow blur radius' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            f2 = Float.valueOf(number17.floatValue());
        } else {
            f2 = null;
        }
        if (map17 != null) {
            Object obj57 = map17.get("end");
            if (obj57 == null || (offset2 = toOffset(obj57)) == null) {
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'end' for 'inner_shadow offset' animation", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            offset7 = offset2;
        }
        return new Animation<>(shadow2, new Shadow(visualValue2, f2, offset7), intValue5, intValue2, intValue3, intValue4, interpolator, repeatMode, intValue, Animation.Role.InnerShadow);
    }

    @InternalAdaptyApi
    public static final AspectRatio toAspectRatio(Object obj) {
        return AbstractC10379bz0.m10859k(obj, "fill") ? AspectRatio.FILL : AbstractC10379bz0.m10859k(obj, "stretch") ? AspectRatio.STRETCH : AspectRatio.FIT;
    }

    @InternalAdaptyApi
    public static final VisualValue toAssetVisualValue(Object obj) {
        AbstractC10379bz0.m10865q(obj, "<this>");
        StringSource stringSource = toStringSource(obj);
        if (stringSource != null) {
            return VisualValue.INSTANCE.assetId(stringSource);
        }
        return null;
    }

    public static final Shape.CornerRadius toCornerRadius(Object obj) {
        AbstractC10379bz0.m10865q(obj, "<this>");
        if (obj instanceof Number) {
            return new Shape.CornerRadius(((Number) obj).floatValue());
        }
        boolean z = obj instanceof Map;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (z) {
            Map map = (Map) obj;
            Object obj2 = map.get("top_leading");
            Number number = obj2 instanceof Number ? (Number) obj2 : null;
            float floatValue = number != null ? number.floatValue() : 0.0f;
            Object obj3 = map.get("top_trailing");
            Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
            float floatValue2 = number2 != null ? number2.floatValue() : 0.0f;
            Object obj4 = map.get("bottom_trailing");
            Number number3 = obj4 instanceof Number ? (Number) obj4 : null;
            float floatValue3 = number3 != null ? number3.floatValue() : 0.0f;
            Object obj5 = map.get("bottom_leading");
            Number number4 = obj5 instanceof Number ? (Number) obj5 : null;
            if (number4 != null) {
                f = number4.floatValue();
            }
            return new Shape.CornerRadius(floatValue, floatValue2, floatValue3, f);
        }
        if (!(obj instanceof Collection)) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, AbstractC9327Mm1.m4811r("Unknown corner radius format (", ")", obj.getClass()), AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj6 : (Iterable) obj) {
            Number number5 = obj6 instanceof Number ? (Number) obj6 : null;
            Float valueOf = number5 != null ? Float.valueOf(number5.floatValue()) : null;
            if (valueOf != null) {
                arrayList.add(valueOf);
            }
        }
        if (arrayList.size() == 1) {
            return new Shape.CornerRadius(((Number) arrayList.get(0)).floatValue());
        }
        Float f2 = (Float) AbstractC8207tz.m34798T0(0, arrayList);
        float floatValue4 = f2 != null ? f2.floatValue() : 0.0f;
        Float f3 = (Float) AbstractC8207tz.m34798T0(1, arrayList);
        float floatValue5 = f3 != null ? f3.floatValue() : 0.0f;
        Float f4 = (Float) AbstractC8207tz.m34798T0(2, arrayList);
        float floatValue6 = f4 != null ? f4.floatValue() : 0.0f;
        Float f5 = (Float) AbstractC8207tz.m34798T0(3, arrayList);
        if (f5 != null) {
            f = f5.floatValue();
        }
        return new Shape.CornerRadius(floatValue4, floatValue5, floatValue6, f);
    }

    public static final DimSpec toDimSpec(Object obj, DimSpec.Axis axis) {
        AbstractC10379bz0.m10865q(obj, "<this>");
        AbstractC10379bz0.m10865q(axis, "dimAxis");
        if (!(obj instanceof Map)) {
            return new DimSpec.Specified(toDimUnit(obj), axis);
        }
        Map map = (Map) obj;
        Object obj2 = map.get("min");
        Object obj3 = map.get(AppLovinMediationProvider.MAX);
        Object obj4 = map.get("shrink");
        if (AbstractC10379bz0.m10859k(map.get("fill_max"), Boolean.TRUE)) {
            return new DimSpec.FillMax(axis);
        }
        if (obj2 != null) {
            return new DimSpec.Min(toDimUnit(obj2), obj3 != null ? toDimUnit(obj3) : null, axis);
        }
        if (obj4 != null) {
            return new DimSpec.Shrink(toDimUnit(obj4), obj3 != null ? toDimUnit(obj3) : null, axis);
        }
        return new DimSpec.Specified(toDimUnit(obj), axis);
    }

    public static final DimUnit toDimUnit(Object obj) {
        AbstractC10379bz0.m10865q(obj, "<this>");
        if (obj instanceof Number) {
            return new DimUnit.Exact(((Number) obj).floatValue());
        }
        if (!(obj instanceof Map)) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, AbstractC9327Mm1.m4811r("Unknown dimension format (", ")", obj.getClass()), AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Map map = (Map) obj;
        if (AbstractC10379bz0.m10859k(map.get("safe_area"), "start")) {
            return new DimUnit.SafeArea(DimUnit.SafeArea.Side.START);
        }
        if (AbstractC10379bz0.m10859k(map.get("safe_area"), "end")) {
            return new DimUnit.SafeArea(DimUnit.SafeArea.Side.END);
        }
        Object obj2 = map.get("point");
        Number number = obj2 instanceof Number ? (Number) obj2 : null;
        if (number != null) {
            return new DimUnit.Exact(number.floatValue());
        }
        Object obj3 = map.get("screen");
        Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
        if (number2 != null) {
            return new DimUnit.ScreenFraction(number2.floatValue());
        }
        Object obj4 = map.get("unit");
        if (AbstractC10379bz0.m10859k(obj4, "safe_area")) {
            Object obj5 = map.get("value");
            if (AbstractC10379bz0.m10859k(obj5, "start")) {
                return new DimUnit.SafeArea(DimUnit.SafeArea.Side.START);
            }
            if (AbstractC10379bz0.m10859k(obj5, "end")) {
                return new DimUnit.SafeArea(DimUnit.SafeArea.Side.END);
            }
            throw LibraryGroupInternalsKt.adaptyError$default(null, AbstractC9327Mm1.m4810q(map.get("value"), "Unknown safe_area value (", ")"), AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj6 = map.get("value");
        Number number3 = obj6 instanceof Number ? (Number) obj6 : null;
        if (number3 != null) {
            return AbstractC10379bz0.m10859k(obj4, "screen") ? new DimUnit.ScreenFraction(number3.floatValue()) : new DimUnit.Exact(number3.floatValue());
        }
        Object obj7 = map.get("value");
        throw LibraryGroupInternalsKt.adaptyError$default(null, AbstractC9327Mm1.m4811r("Unknown dimension format (", ")", obj7 != null ? obj7.getClass() : null), AdaptyErrorCode.DECODING_FAILED, 1, null);
    }

    public static final EdgeEntities toEdgeEntities(Object obj) {
        DimUnit exact;
        DimUnit exact2;
        DimUnit exact3;
        DimUnit exact4;
        AbstractC10379bz0.m10865q(obj, "<this>");
        if (obj instanceof Number) {
            return new EdgeEntities(new DimUnit.Exact(((Number) obj).floatValue()));
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (!map.containsKey("leading") && !map.containsKey("top") && !map.containsKey("trailing") && !map.containsKey("bottom")) {
                return new EdgeEntities(toDimUnit(obj));
            }
            Object obj2 = map.get("leading");
            if (obj2 == null || (exact = toDimUnit(obj2)) == null) {
                exact = new DimUnit.Exact(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
            Object obj3 = map.get("top");
            if (obj3 == null || (exact2 = toDimUnit(obj3)) == null) {
                exact2 = new DimUnit.Exact(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
            Object obj4 = map.get("trailing");
            if (obj4 == null || (exact3 = toDimUnit(obj4)) == null) {
                exact3 = new DimUnit.Exact(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
            Object obj5 = map.get("bottom");
            if (obj5 == null || (exact4 = toDimUnit(obj5)) == null) {
                exact4 = new DimUnit.Exact(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
            return new EdgeEntities(exact, exact2, exact3, exact4);
        }
        if (!(obj instanceof Collection)) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, AbstractC9327Mm1.m4811r("Unknown padding format (", ")", obj.getClass()), AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        ArrayList<DimUnit> arrayList = new ArrayList();
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            DimUnit dimUnit = next != null ? toDimUnit(next) : null;
            if (dimUnit != null) {
                arrayList.add(dimUnit);
            }
        }
        if (!arrayList.isEmpty()) {
            for (DimUnit dimUnit2 : arrayList) {
                DimUnit.Exact exact5 = dimUnit2 instanceof DimUnit.Exact ? (DimUnit.Exact) dimUnit2 : null;
                if (!AbstractC10379bz0.m10858j(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, exact5 != null ? Float.valueOf(exact5.getValue$adapty_ui_release()) : null)) {
                    break;
                }
            }
        }
        arrayList = null;
        if (arrayList == null) {
            return null;
        }
        if (arrayList.size() == 1) {
            return new EdgeEntities((DimUnit) arrayList.get(0));
        }
        if (arrayList.size() == 2) {
            return new EdgeEntities((DimUnit) arrayList.get(0), (DimUnit) arrayList.get(1));
        }
        DimUnit dimUnit3 = (DimUnit) AbstractC8207tz.m34798T0(0, arrayList);
        if (dimUnit3 == null) {
            dimUnit3 = new DimUnit.Exact(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        DimUnit dimUnit4 = (DimUnit) AbstractC8207tz.m34798T0(1, arrayList);
        if (dimUnit4 == null) {
            dimUnit4 = new DimUnit.Exact(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        DimUnit dimUnit5 = (DimUnit) AbstractC8207tz.m34798T0(2, arrayList);
        if (dimUnit5 == null) {
            dimUnit5 = new DimUnit.Exact(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        DimUnit dimUnit6 = (DimUnit) AbstractC8207tz.m34798T0(3, arrayList);
        if (dimUnit6 == null) {
            dimUnit6 = new DimUnit.Exact(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        return new EdgeEntities(dimUnit3, dimUnit4, dimUnit5, dimUnit6);
    }

    public static final HorizontalAlign toHorizontalAlign(Object obj, HorizontalAlign horizontalAlign) {
        AbstractC10379bz0.m10865q(horizontalAlign, BuildConfig.FLAVOR);
        return AbstractC10379bz0.m10859k(obj, "leading") ? HorizontalAlign.START : AbstractC10379bz0.m10859k(obj, "left") ? HorizontalAlign.LEFT : AbstractC10379bz0.m10859k(obj, "trailing") ? HorizontalAlign.END : AbstractC10379bz0.m10859k(obj, "right") ? HorizontalAlign.RIGHT : AbstractC10379bz0.m10859k(obj, "center") ? HorizontalAlign.CENTER : horizontalAlign;
    }

    public static /* synthetic */ HorizontalAlign toHorizontalAlign$default(Object obj, HorizontalAlign horizontalAlign, int i, Object obj2) {
        if ((i & 1) != 0) {
            horizontalAlign = HorizontalAlign.CENTER;
        }
        return toHorizontalAlign(obj, horizontalAlign);
    }

    public static final Interpolator toInterpolator(Object obj) {
        if (obj instanceof String) {
            return new Interpolator.Named((String) obj);
        }
        if (!(obj instanceof Collection)) {
            return new Interpolator.Named("ease_in_out");
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) obj).iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                if (arrayList.size() >= 4) {
                    return new Interpolator.CubicBezier(((Number) arrayList.get(0)).floatValue(), ((Number) arrayList.get(1)).floatValue(), ((Number) arrayList.get(2)).floatValue(), ((Number) arrayList.get(3)).floatValue());
                }
                throw LibraryGroupInternalsKt.adaptyError$default(null, "Cubic Bezier values less than 4", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            Number number = next instanceof Number ? (Number) next : null;
            Float valueOf = number != null ? Float.valueOf(number.floatValue()) : null;
            if (valueOf != null) {
                arrayList.add(valueOf);
            }
            i = i2;
        }
    }

    public static final Offset toOffset(Object obj) {
        DimUnit exact;
        DimUnit exact2;
        AbstractC10379bz0.m10865q(obj, "<this>");
        if (obj instanceof Number) {
            return new Offset(toDimUnit(obj));
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (!map.containsKey("y") && !map.containsKey("x")) {
                return map.isEmpty() ? new Offset(new DimUnit.Exact(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) : new Offset(toDimUnit(obj));
            }
            Object obj2 = map.get("y");
            if (obj2 == null || (exact = toDimUnit(obj2)) == null) {
                exact = new DimUnit.Exact(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
            Object obj3 = map.get("x");
            if (obj3 == null || (exact2 = toDimUnit(obj3)) == null) {
                exact2 = new DimUnit.Exact(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
            return new Offset(exact, exact2);
        }
        if (!(obj instanceof Collection)) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, AbstractC9327Mm1.m4811r("Unknown offset format (", ")", obj.getClass()), AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) obj).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            DimUnit dimUnit = next != null ? toDimUnit(next) : null;
            if (dimUnit != null) {
                arrayList.add(dimUnit);
            }
            i = i2;
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return new Offset((DimUnit) arrayList.get(0));
        }
        if (size == 2) {
            return new Offset((DimUnit) arrayList.get(0), (DimUnit) arrayList.get(1));
        }
        throw LibraryGroupInternalsKt.adaptyError$default(null, GD0.m2526h(arrayList.size(), "Offset array size (", ") exceeds 2!"), AdaptyErrorCode.DECODING_FAILED, 1, null);
    }

    public static final OneWayBinding toOneWayBinding(Object obj) {
        AbstractC10379bz0.m10865q(obj, "<this>");
        if (!(obj instanceof Map)) {
            return null;
        }
        Map map = (Map) obj;
        Object obj2 = map.get("var");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'var' for data binding", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Scope scope = toScope(map.get("scope"), Scope.Screen);
        Object obj3 = map.get("converter");
        return new OneWayBinding(str, scope, obj3 instanceof String ? (String) obj3 : null, map.get("converter_params"));
    }

    private static final Point toPoint(Object obj) {
        if (obj instanceof Number) {
            return new Point(((Number) obj).floatValue());
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj2 = map.get("y");
            Number number = obj2 instanceof Number ? (Number) obj2 : null;
            float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            float floatValue = number != null ? number.floatValue() : 0.0f;
            Object obj3 = map.get("x");
            Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
            if (number2 != null) {
                f = number2.floatValue();
            }
            return new Point(floatValue, f);
        }
        if (!(obj instanceof Collection)) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, AbstractC9327Mm1.m4811r("Unknown point format (", ")", obj.getClass()), AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : (Iterable) obj) {
            Number number3 = obj4 instanceof Number ? (Number) obj4 : null;
            Float valueOf = number3 != null ? Float.valueOf(number3.floatValue()) : null;
            if (valueOf != null) {
                arrayList.add(valueOf);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return new Point(((Number) arrayList.get(0)).floatValue());
        }
        if (size == 2) {
            return new Point(((Number) arrayList.get(0)).floatValue(), ((Number) arrayList.get(1)).floatValue());
        }
        throw LibraryGroupInternalsKt.adaptyError$default(null, GD0.m2526h(arrayList.size(), "Point array size (", ") exceeds 2!"), AdaptyErrorCode.DECODING_FAILED, 1, null);
    }

    private static final Point toScalePoint(Object obj) {
        if (obj instanceof Number) {
            Number number = (Number) obj;
            return new Point(number.floatValue(), number.floatValue());
        }
        boolean z = obj instanceof Map;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (z) {
            Map map = (Map) obj;
            Object obj2 = map.get("y");
            Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
            float floatValue = number2 != null ? number2.floatValue() : 0.0f;
            Object obj3 = map.get("x");
            Number number3 = obj3 instanceof Number ? (Number) obj3 : null;
            if (number3 != null) {
                f = number3.floatValue();
            }
            return new Point(floatValue, f);
        }
        if (!(obj instanceof Collection)) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, AbstractC9327Mm1.m4811r("Unknown scale point format (", ")", obj.getClass()), AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : (Iterable) obj) {
            Number number4 = obj4 instanceof Number ? (Number) obj4 : null;
            Float valueOf = number4 != null ? Float.valueOf(number4.floatValue()) : null;
            if (valueOf != null) {
                arrayList.add(valueOf);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return new Point(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        if (size == 1) {
            return new Point(((Number) arrayList.get(0)).floatValue(), ((Number) arrayList.get(0)).floatValue());
        }
        if (size == 2) {
            return new Point(((Number) arrayList.get(0)).floatValue(), ((Number) arrayList.get(1)).floatValue());
        }
        throw LibraryGroupInternalsKt.adaptyError$default(null, GD0.m2526h(arrayList.size(), "Scale point array size (", ") exceeds 2!"), AdaptyErrorCode.DECODING_FAILED, 1, null);
    }

    public static final Scope toScope(Object obj, Scope scope) {
        AbstractC10379bz0.m10865q(scope, BuildConfig.FLAVOR);
        String str = obj instanceof String ? (String) obj : null;
        return AbstractC10379bz0.m10859k(str, "global") ? Scope.Global : AbstractC10379bz0.m10859k(str, "screen") ? Scope.Screen : scope;
    }

    public static final Shape toShape(Object obj) {
        AbstractC10379bz0.m10865q(obj, "<this>");
        if (obj instanceof Map) {
            return toShape((Map<?, ?>) obj);
        }
        if (obj instanceof String) {
            return toShape((Map<?, ?>) AbstractC10949fW0.m29437j0(new Pair(AppStateModule.APP_STATE_BACKGROUND, obj), new Pair("type", "rect")));
        }
        return null;
    }

    public static final Rotation toStaticRotation(Object obj) {
        Point normalizedCenter;
        AbstractC10379bz0.m10865q(obj, "<this>");
        if (!(obj instanceof Map)) {
            if (obj instanceof Number) {
                return new Rotation(((Number) obj).floatValue(), Point.INSTANCE.getNormalizedCenter());
            }
            return null;
        }
        Map map = (Map) obj;
        Object obj2 = map.get("angle");
        Number number = obj2 instanceof Number ? (Number) obj2 : null;
        if (number == null) {
            return null;
        }
        float floatValue = number.floatValue();
        Object obj3 = map.get("anchor");
        if (obj3 == null || (normalizedCenter = toPoint(obj3)) == null) {
            normalizedCenter = Point.INSTANCE.getNormalizedCenter();
        }
        return new Rotation(floatValue, normalizedCenter);
    }

    public static final Scale toStaticScale(Object obj) {
        Point scalePoint;
        Point normalizedCenter;
        AbstractC10379bz0.m10865q(obj, "<this>");
        if (!(obj instanceof Map)) {
            if (!(obj instanceof Number)) {
                return null;
            }
            Number number = (Number) obj;
            return new Scale(new Point(number.floatValue(), number.floatValue()), Point.INSTANCE.getNormalizedCenter());
        }
        Map map = (Map) obj;
        Object obj2 = map.get("scale");
        if (obj2 == null || (scalePoint = toScalePoint(obj2)) == null) {
            return null;
        }
        Object obj3 = map.get("anchor");
        if (obj3 == null || (normalizedCenter = toPoint(obj3)) == null) {
            normalizedCenter = Point.INSTANCE.getNormalizedCenter();
        }
        return new Scale(scalePoint, normalizedCenter);
    }

    private static final StringSource toStringSource(Object obj) {
        if ((obj instanceof String) && ((CharSequence) obj).length() > 0) {
            return new StringSource.Value((String) obj);
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        Map map = (Map) obj;
        Object obj2 = map.get("var");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'var' for data binding", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Scope scope = toScope(map.get("scope"), Scope.Screen);
        Object obj3 = map.get("converter");
        return new StringSource.Binding(str, scope, obj3 instanceof String ? (String) obj3 : null, map.get("converter_params"));
    }

    public static final Transition toTransition(Map<?, ?> map) {
        AbstractC10379bz0.m10865q(map, "<this>");
        Object obj = map.get("start_delay");
        Number number = obj instanceof Number ? (Number) obj : null;
        float floatValue = number != null ? number.floatValue() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        Object obj2 = map.get("duration");
        Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
        return new Transition(number2 != null ? number2.floatValue() : 300.0f, floatValue, toInterpolator(map.get("interpolator")));
    }

    public static final TwoWayBinding toTwoWayBinding(Object obj) {
        AbstractC10379bz0.m10865q(obj, "<this>");
        if (!(obj instanceof Map)) {
            return null;
        }
        Map map = (Map) obj;
        Object obj2 = map.get("var");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'var' for data binding", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Scope scope = toScope(map.get("scope"), Scope.Screen);
        Object obj3 = map.get("setter");
        String str2 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = map.get("converter");
        return new TwoWayBinding(str, scope, str2, obj4 instanceof String ? (String) obj4 : null, map.get("converter_params"));
    }

    public static final VerticalAlign toVerticalAlign(Object obj, VerticalAlign verticalAlign) {
        AbstractC10379bz0.m10865q(verticalAlign, BuildConfig.FLAVOR);
        return AbstractC10379bz0.m10859k(obj, "top") ? VerticalAlign.TOP : AbstractC10379bz0.m10859k(obj, "bottom") ? VerticalAlign.BOTTOM : AbstractC10379bz0.m10859k(obj, "center") ? VerticalAlign.CENTER : verticalAlign;
    }

    public static /* synthetic */ VerticalAlign toVerticalAlign$default(Object obj, VerticalAlign verticalAlign, int i, Object obj2) {
        if ((i & 1) != 0) {
            verticalAlign = VerticalAlign.CENTER;
        }
        return toVerticalAlign(obj, verticalAlign);
    }

    public static final VisualValue toVisualValue(Object obj) {
        AbstractC10379bz0.m10865q(obj, "<this>");
        StringSource stringSource = toStringSource(obj);
        if (stringSource != null) {
            return VisualValue.INSTANCE.any(stringSource);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final com.adapty.p007ui.internal.p008ui.attributes.Shape toShape(java.util.Map<?, ?> r12) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt.toShape(java.util.Map):com.adapty.ui.internal.ui.attributes.Shape");
    }
}
