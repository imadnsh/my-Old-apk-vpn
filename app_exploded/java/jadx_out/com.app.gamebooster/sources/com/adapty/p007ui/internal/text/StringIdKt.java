package com.adapty.p007ui.internal.text;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.text.TagValueSource;
import com.adapty.p007ui.internal.utils.Scope;
import com.adapty.p007ui.internal.utils.StringSource;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0018\u0010\u0006\u001a\u00020\u00072\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\bH\u0002\u001a\u0018\u0010\t\u001a\u00020\n2\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\bH\u0002\u001a\u000e\u0010\u000b\u001a\u0004\u0018\u00010\f*\u00020\u0003H\u0000¨\u0006\r"}, m32050d2 = {"mapStringSource", "Lcom/adapty/ui/internal/utils/StringSource;", "item", "", "mapTagValueSource", "Lcom/adapty/ui/internal/text/TagValueSource;", "parseScope", "Lcom/adapty/ui/internal/utils/Scope;", "", "parseVariable", "", "toStringId", "Lcom/adapty/ui/internal/text/StringId;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class StringIdKt {
    private static final StringSource mapStringSource(Object obj) {
        if ((obj instanceof String) && ((CharSequence) obj).length() > 0) {
            return new StringSource.Value((String) obj);
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        Map map = (Map) obj;
        String parseVariable = parseVariable(map);
        Scope parseScope = parseScope(map);
        Object obj2 = map.get("converter");
        return new StringSource.Binding(parseVariable, parseScope, obj2 instanceof String ? (String) obj2 : null, map.get("converter_params"));
    }

    private static final TagValueSource mapTagValueSource(Object obj) {
        if ((obj instanceof String) && ((CharSequence) obj).length() > 0) {
            return new TagValueSource.Literal(obj, null, 2, null);
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        Map map = (Map) obj;
        String parseVariable = parseVariable(map);
        Scope parseScope = parseScope(map);
        Object obj2 = map.get("converter");
        return new TagValueSource.Binding(parseVariable, parseScope, obj2 instanceof String ? (String) obj2 : null, map.get("converter_params"));
    }

    private static final Scope parseScope(Map<?, ?> map) {
        Object obj = map.get("scope");
        return AbstractC10379bz0.m10859k(obj instanceof String ? (String) obj : null, "global") ? Scope.Global : Scope.Screen;
    }

    private static final String parseVariable(Map<?, ?> map) {
        Object obj = map.get("var");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            return str;
        }
        throw LibraryGroupInternalsKt.adaptyError$default(null, "Couldn't find 'var' for data binding", AdaptyErrorCode.DECODING_FAILED, 1, null);
    }

    public static final StringId toStringId(Object obj) {
        TagValueSource mapTagValueSource;
        AbstractC10379bz0.m10865q(obj, "<this>");
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj2 = map.get("product");
            StringSource mapStringSource = obj2 != null ? mapStringSource(obj2) : null;
            if (mapStringSource != null) {
                Object obj3 = map.get("suffix");
                return new StringId.Product(mapStringSource, obj3 instanceof String ? (String) obj3 : null);
            }
            Object obj4 = map.get("string_id");
            if (obj4 != null) {
                StringSource mapStringSource2 = mapStringSource(obj4);
                if (mapStringSource2 != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        String str = key instanceof String ? (String) key : null;
                        if (str != null && !str.equals("string_id") && value != null && (mapTagValueSource = mapTagValueSource(value)) != null) {
                            linkedHashMap.put(str, mapTagValueSource);
                        }
                    }
                    return new StringId.Str(mapStringSource2, linkedHashMap.isEmpty() ? null : linkedHashMap);
                }
                return null;
            }
        }
        StringSource mapStringSource3 = mapStringSource(obj);
        if (mapStringSource3 != null) {
            return new StringId.Str(mapStringSource3, null);
        }
        return null;
    }
}
