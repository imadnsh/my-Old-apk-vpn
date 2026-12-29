package com.adapty.p007ui.internal.mapping.element;

import android.os.Build;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.utils.ConstsKt;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000>\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a{\u0010\u000f\u001a\u00020\f*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000j\u0002`\u00032\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0006\u0010\n\u001a\u00020\t2&\u0010\u000e\u001a\"\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bj\u0002`\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\"\"\u0010\u0017\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m32050d2 = {"", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", ViewConfigurationMapper.ASSETS, "", "", "Lcom/adapty/ui/internal/mapping/element/StateMap;", "stateMap", "", "inheritShrink", "Lkotlin/Function2;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/mapping/element/ChildMapperShrinkable;", "childMapper", "toIfElement", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/functions/Function2;)Lcom/adapty/ui/internal/ui/element/UIElement;", "minVersion", "", "isAndroidOsAtLeast", "(Ljava/lang/String;)Z", "androidMinOsVersion", "(Ljava/util/Map;)Ljava/lang/String;", "hasVideoSupport", "Z", "getHasVideoSupport", "()Z", "setHasVideoSupport", "(Z)V", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class IfElementMappingKt {
    private static boolean hasVideoSupport;

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[LOOP:0: B:8:0x0018->B:26:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.lang.String androidMinOsVersion(java.util.Map<?, ?> r4) {
        /*
            java.lang.String r0 = "available"
            java.lang.Object r4 = r4.get(r0)
            boolean r0 = r4 instanceof java.util.List
            r1 = 0
            if (r0 == 0) goto Le
            java.util.List r4 = (java.util.List) r4
            goto Lf
        Le:
            r4 = r1
        Lf:
            if (r4 != 0) goto L12
            return r1
        L12:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L18:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r4.next()
            boolean r2 = r0 instanceof java.util.Map
            if (r2 == 0) goto L29
            java.util.Map r0 = (java.util.Map) r0
            goto L2a
        L29:
            r0 = r1
        L2a:
            if (r0 == 0) goto L45
            java.lang.String r2 = "os_name"
            java.lang.Object r2 = r0.get(r2)
            java.lang.String r3 = "Android"
            boolean r2 = p000.AbstractC10379bz0.m10859k(r2, r3)
            if (r2 == 0) goto L3b
            goto L3c
        L3b:
            r0 = r1
        L3c:
            if (r0 == 0) goto L45
            java.lang.String r2 = "os_version"
            java.lang.Object r0 = r0.get(r2)
            goto L46
        L45:
            r0 = r1
        L46:
            boolean r2 = r0 instanceof java.lang.String
            if (r2 == 0) goto L4d
            java.lang.String r0 = (java.lang.String) r0
            goto L4e
        L4d:
            r0 = r1
        L4e:
            if (r0 == 0) goto L18
            return r0
        L51:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.element.IfElementMappingKt.androidMinOsVersion(java.util.Map):java.lang.String");
    }

    public static final boolean getHasVideoSupport() {
        return hasVideoSupport;
    }

    private static final boolean isAndroidOsAtLeast(String str) {
        String str2 = Build.VERSION.RELEASE;
        AbstractC10379bz0.m10864p(str2, "release");
        if (str2.length() != 0 && Character.isDigit(str2.charAt(0))) {
            return ConstsKt.isSameOrNewerVersionThan(str2, str);
        }
        return true;
    }

    public static final void setHasVideoSupport(boolean z) {
        hasVideoSupport = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    public static final UIElement toIfElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2, Map<String, Object> map3, int i, Function2 function2) {
        String str;
        UIElement uIElement;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        AbstractC10379bz0.m10865q(map3, "stateMap");
        AbstractC10379bz0.m10865q(function2, "childMapper");
        Object obj = map.get("platform");
        Object obj2 = map.get("version");
        Object obj3 = map.get("to_version");
        String androidMinOsVersion = androidMinOsVersion(map);
        String str2 = "else";
        if ((obj == null || obj.equals("android")) && ((!(obj2 instanceof String) || ConstsKt.isSameOrNewerVersionThan("5.0.0", (String) obj2)) && ((!(obj3 instanceof String) || !ConstsKt.isSameOrNewerVersionThan("5.0.0", (String) obj3)) && (androidMinOsVersion == null || isAndroidOsAtLeast(androidMinOsVersion))))) {
            Iterator it = Uv2.m7484S("then", "else").iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = 0;
                    break;
                }
                str = it.next();
                String str3 = (String) str;
                if (hasVideoSupport) {
                    break;
                }
                Object obj4 = map.get(str3);
                Map map4 = obj4 instanceof Map ? (Map) obj4 : null;
                if (!AbstractC10379bz0.m10859k(map4 != null ? map4.get("type") : null, "video")) {
                    break;
                }
            }
            str2 = str;
            if (str2 == null) {
                str2 = "then";
            }
        }
        Object obj5 = map.get(str2);
        Map map5 = obj5 instanceof Map ? (Map) obj5 : null;
        if (map5 == null || (uIElement = (UIElement) function2.invoke(map5, Integer.valueOf(i))) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, str2.concat(" in If must not be empty"), AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        return uIElement;
    }
}
