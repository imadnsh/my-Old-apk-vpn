package com.adapty.p007ui.internal.mapping.attributes;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.p008ui.element.Condition;
import com.adapty.p007ui.internal.utils.ConstsKt;
import com.adapty.p007ui.internal.utils.Scope;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C13157t00;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H\u0002\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H\u0000¨\u0006\u0007"}, m32050d2 = {"extractGroupId", "", "", "toAction", "Lcom/adapty/ui/internal/ui/element/Action;", "toCondition", "Lcom/adapty/ui/internal/ui/element/Condition;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class InteractiveAttributeMappingKt {
    private static final String extractGroupId(Map<?, ?> map) {
        Object obj = map.get(FirebaseAnalytics.Param.GROUP_ID);
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? ConstsKt.DEFAULT_PRODUCT_GROUP : str;
    }

    public static final Action toAction(Map<?, ?> map) {
        AbstractC10379bz0.m10865q(map, "<this>");
        Object obj = map.get("func");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'func' for action", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj2 = map.get("params");
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 == null) {
            map2 = C13157t00.f57499a;
        }
        return new Action(str, map2, CommonAttributeMappingKt.toScope(map.get("scope"), Scope.Screen));
    }

    public static final Condition toCondition(Map<?, ?> map) {
        AbstractC10379bz0.m10865q(map, "<this>");
        Object obj = map.get("type");
        if (!AbstractC10379bz0.m10859k(obj, "selected_section")) {
            if (!AbstractC10379bz0.m10859k(obj, "selected_product")) {
                return Condition.Unknown.INSTANCE;
            }
            Object obj2 = map.get("product_id");
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (str != null) {
                return new Condition.SelectedProduct(str, extractGroupId(map));
            }
            throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'product_id' for a 'selected_product' condition", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj3 = map.get("section_id");
        String str2 = obj3 instanceof String ? (String) obj3 : null;
        if (str2 == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'section_id' for a 'selected_section' condition", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Object obj4 = map.get(FirebaseAnalytics.Param.INDEX);
        Number number = obj4 instanceof Number ? (Number) obj4 : null;
        if (number != null) {
            return new Condition.SelectedSection(str2, number.intValue());
        }
        throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'index' for a 'selected_section' condition", AdaptyErrorCode.DECODING_FAILED, 1, null);
    }
}
