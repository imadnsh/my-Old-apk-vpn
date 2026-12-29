package com.facebook.react.bridge;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.YM0;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\nH\u0007¨\u0006\u0011"}, m32050d2 = {"Lcom/facebook/react/bridge/JSONArguments;", "", "<init>", "()V", "fromJSONObject", "Lcom/facebook/react/bridge/ReadableMap;", "obj", "Lorg/json/JSONObject;", "fromJSONObjectString", "objStr", "", "fromJSONArray", "Lcom/facebook/react/bridge/ReadableArray;", "arr", "Lorg/json/JSONArray;", "fromJSONArrayString", "arrStr", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class JSONArguments {
    public static final JSONArguments INSTANCE = new JSONArguments();

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    private JSONArguments() {
    }

    public static final ReadableArray fromJSONArray(JSONArray arr) throws JSONException {
        AbstractC10379bz0.m10865q(arr, "arr");
        WritableArray createArray = Arguments.createArray();
        AbstractC10379bz0.m10864p(createArray, "createArray(...)");
        ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(createArray);
        int length = arr.length();
        for (int i = 0; i < length; i++) {
            Object obj = arr.get(i);
            if (obj instanceof JSONObject) {
                readableArrayBuilder.add(fromJSONObject((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                readableArrayBuilder.add(fromJSONArray((JSONArray) obj));
            } else if (obj instanceof String) {
                readableArrayBuilder.add((String) obj);
            } else if (obj instanceof Boolean) {
                readableArrayBuilder.add(((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                readableArrayBuilder.add(((Number) obj).intValue());
            } else if (obj instanceof Double) {
                readableArrayBuilder.add(((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                readableArrayBuilder.add((int) ((Number) obj).longValue());
            } else {
                if (!arr.isNull(i)) {
                    throw new JSONException(AbstractC9327Mm1.m4805l(i, "Unexpected value when parsing JSON array. index: "));
                }
                readableArrayBuilder.addNull();
            }
        }
        return createArray;
    }

    public static final ReadableArray fromJSONArrayString(String arrStr) throws JSONException {
        AbstractC10379bz0.m10865q(arrStr, "arrStr");
        return fromJSONArray(new JSONArray(arrStr));
    }

    public static final ReadableMap fromJSONObject(JSONObject obj) throws JSONException {
        AbstractC10379bz0.m10865q(obj, "obj");
        Iterator<String> keys = obj.keys();
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj2 = obj.get(next);
            if (obj2 instanceof JSONObject) {
                AbstractC10379bz0.m10862n(next);
                readableMapBuilder.put(next, fromJSONObject((JSONObject) obj2));
            } else if (obj2 instanceof JSONArray) {
                AbstractC10379bz0.m10862n(next);
                readableMapBuilder.put(next, fromJSONArray((JSONArray) obj2));
            } else if (obj2 instanceof String) {
                AbstractC10379bz0.m10862n(next);
                readableMapBuilder.put(next, (String) obj2);
            } else if (obj2 instanceof Boolean) {
                AbstractC10379bz0.m10862n(next);
                readableMapBuilder.put(next, ((Boolean) obj2).booleanValue());
            } else if (obj2 instanceof Integer) {
                AbstractC10379bz0.m10862n(next);
                readableMapBuilder.put(next, ((Number) obj2).intValue());
            } else if (obj2 instanceof Double) {
                AbstractC10379bz0.m10862n(next);
                readableMapBuilder.put(next, ((Number) obj2).doubleValue());
            } else if (obj2 instanceof Long) {
                AbstractC10379bz0.m10862n(next);
                readableMapBuilder.put(next, (int) ((Number) obj2).longValue());
            } else {
                if (!obj.isNull(next)) {
                    throw new JSONException(AbstractC8323vk.m35202m("Unexpected value when parsing JSON object. key: ", next));
                }
                AbstractC10379bz0.m10862n(next);
                readableMapBuilder.putNull(next);
            }
        }
        return createMap;
    }

    public static final ReadableMap fromJSONObjectString(String objStr) throws JSONException {
        AbstractC10379bz0.m10865q(objStr, "objStr");
        return fromJSONObject(new JSONObject(objStr));
    }
}
