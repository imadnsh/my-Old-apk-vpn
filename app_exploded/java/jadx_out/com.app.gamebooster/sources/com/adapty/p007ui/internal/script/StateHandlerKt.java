package com.adapty.p007ui.internal.script;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.utils.Binding;
import com.adapty.p007ui.internal.utils.Scope;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC8323vk;
import p000.C6548fC;
import p000.D12;
import p000.InterfaceC1537XB;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\u001a\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0081\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\b\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u0019\u001a\u00020\u0006*\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m32050d2 = {"Lcom/adapty/ui/internal/script/StateAccessor;", "Lcom/adapty/ui/internal/utils/Binding;", "binding", "", "get", "(Lcom/adapty/ui/internal/script/StateAccessor;Lcom/adapty/ui/internal/utils/Binding;LXB;I)Ljava/lang/Object;", "", "toJsInt", "(Ljava/lang/Object;)Ljava/lang/Integer;", "", "toJsFloat", "(Ljava/lang/Object;)Ljava/lang/Float;", "", "toJsLong", "(Ljava/lang/Object;)Ljava/lang/Long;", "value", "", "converter", "params", "applyConverter", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "toJsInt32", "", "jsToNumber", "(Ljava/lang/String;)D", "jsToInt32", "(D)I", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StateHandlerKt {
    private static final Object applyConverter(Object obj, String str, Object obj2) {
        Integer jsInt32;
        if (AbstractC10379bz0.m10859k(str, "is_equal")) {
            if (obj2 instanceof Map) {
                obj2 = ((Map) obj2).get("value");
            }
            return Boolean.valueOf(((obj instanceof Number) && (obj2 instanceof Number)) ? ((Number) obj).doubleValue() == ((Number) obj2).doubleValue() : AbstractC10379bz0.m10859k(obj, obj2));
        }
        if (!AbstractC10379bz0.m10859k(str, AdaptyImmutableMapTypeAdapterFactory.MAP)) {
            return obj;
        }
        List list = obj2 instanceof List ? (List) obj2 : null;
        if (list != null && (jsInt32 = toJsInt32(obj)) != null) {
            int intValue = jsInt32.intValue();
            if (intValue >= 0 && intValue < list.size()) {
                return list.get(intValue);
            }
            UtilsKt.log(AdaptyLogLevel.ERROR, new StateHandlerKt$applyConverter$1(intValue, list));
        }
        return null;
    }

    public static final Object get(StateAccessor stateAccessor, Binding binding, InterfaceC1537XB interfaceC1537XB, int i) {
        String variable;
        AbstractC10379bz0.m10865q(stateAccessor, "<this>");
        AbstractC10379bz0.m10865q(binding, "binding");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(185439886);
        Scope scope = binding.getScope();
        if (scope == Scope.Global) {
            variable = binding.getVariable();
        } else {
            if (scope != Scope.Screen) {
                throw new NoWhenBranchMatchedException();
            }
            String contextPath = ((NavigationEntry) c6548fC.m29357j(CompositionLocalUtilsKt.getLocalScreenInstance())).getContextPath();
            variable = (contextPath == null || contextPath.length() == 0) ? binding.getVariable() : AbstractC8323vk.m35212w(contextPath, ".", binding.getVariable());
        }
        Object obj = stateAccessor.get(variable);
        String converter = binding.getConverter();
        if (converter == null) {
            c6548fC.m29367p(false);
            return obj;
        }
        Object applyConverter = applyConverter(obj, converter, binding.getConverterParams());
        c6548fC.m29367p(false);
        return applyConverter;
    }

    private static final int jsToInt32(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            return 0;
        }
        return (int) d;
    }

    private static final double jsToNumber(String str) {
        String obj = AbstractC13814x12.m35628n1(str).toString();
        if (obj.length() == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        Double m1439h0 = D12.m1439h0(obj);
        if (m1439h0 != null) {
            return m1439h0.doubleValue();
        }
        return Double.NaN;
    }

    public static final Float toJsFloat(Object obj) {
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (obj instanceof Boolean) {
            return Float.valueOf(((Boolean) obj).booleanValue() ? 1.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        return null;
    }

    public static final Integer toJsInt(Object obj) {
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof Boolean) {
            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        return null;
    }

    private static final Integer toJsInt32(Object obj) {
        if (obj instanceof Number) {
            return Integer.valueOf(jsToInt32(((Number) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        if (obj instanceof String) {
            return Integer.valueOf(jsToInt32(jsToNumber((String) obj)));
        }
        return null;
    }

    public static final Long toJsLong(Object obj) {
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        }
        return null;
    }
}
