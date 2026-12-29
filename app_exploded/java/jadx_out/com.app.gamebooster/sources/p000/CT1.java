package p000;

import android.util.Log;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.safedk.android.utils.C5672n;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class CT1 {
    /* renamed from: a */
    public static WritableMap m1192a(Exception exc) {
        WritableMap createMap = Arguments.createMap();
        String message = exc.getMessage();
        createMap.putString(BackendInternalErrorDeserializer.CODE, "unknown");
        createMap.putString("nativeErrorCode", "unknown");
        createMap.putString("message", message);
        createMap.putString("nativeErrorMessage", message);
        return createMap;
    }

    /* renamed from: b */
    public static WritableArray m1193b(JSONArray jSONArray) {
        WritableArray createArray = Arguments.createArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if ((obj instanceof Float) || (obj instanceof Double)) {
                createArray.pushDouble(jSONArray.getDouble(i));
            } else if (obj instanceof Number) {
                createArray.pushInt(jSONArray.getInt(i));
            } else if (obj instanceof String) {
                createArray.pushString(jSONArray.getString(i));
            } else if (obj instanceof JSONObject) {
                createArray.pushMap(m1194c(jSONArray.getJSONObject(i)));
            } else if (obj instanceof JSONArray) {
                createArray.pushArray(m1193b(jSONArray.getJSONArray(i)));
            } else if (obj == JSONObject.NULL) {
                createArray.pushNull();
            }
        }
        return createArray;
    }

    /* renamed from: c */
    public static WritableMap m1194c(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        WritableMap createMap = Arguments.createMap();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            if ((obj instanceof Float) || (obj instanceof Double)) {
                createMap.putDouble(next, jSONObject.getDouble(next));
            } else if (obj instanceof Number) {
                createMap.putInt(next, jSONObject.getInt(next));
            } else if (obj instanceof String) {
                createMap.putString(next, jSONObject.getString(next));
            } else if (obj instanceof JSONObject) {
                createMap.putMap(next, m1194c(jSONObject.getJSONObject(next)));
            } else if (obj instanceof JSONArray) {
                createMap.putArray(next, m1193b(jSONObject.getJSONArray(next)));
            } else if (obj == JSONObject.NULL) {
                createMap.putNull(next);
            }
        }
        return createMap;
    }

    /* renamed from: d */
    public static WritableArray m1195d(List list) {
        WritableArray createArray = Arguments.createArray();
        for (Object obj : list) {
            if (obj == null || obj == JSONObject.NULL) {
                createArray.pushNull();
            } else {
                String name = obj.getClass().getName();
                if (name.equals("java.lang.Integer")) {
                    createArray.pushInt(((Integer) obj).intValue());
                } else if (name.equals("java.lang.Float")) {
                    createArray.pushDouble(((Float) obj).floatValue());
                } else if (name.equals("org.json.JSONArray$1")) {
                    try {
                        createArray.pushArray(m1193b((JSONArray) obj));
                    } catch (JSONException unused) {
                        createArray.pushNull();
                    }
                } else if (name.equals("java.lang.Boolean")) {
                    createArray.pushBoolean(((Boolean) obj).booleanValue());
                } else if (name.equals("java.lang.Long")) {
                    createArray.pushDouble(((Long) obj).longValue());
                } else if (name.equals("java.lang.Double")) {
                    createArray.pushDouble(((Double) obj).doubleValue());
                } else if (name.equals(C5672n.f41225f)) {
                    createArray.pushString((String) obj);
                } else if (name.equals("org.json.JSONObject$1")) {
                    try {
                        createArray.pushMap(m1194c((JSONObject) obj));
                    } catch (JSONException unused2) {
                        createArray.pushNull();
                    }
                } else if (List.class.isAssignableFrom(obj.getClass())) {
                    createArray.pushArray(m1195d((List) obj));
                } else if (Map.class.isAssignableFrom(obj.getClass())) {
                    createArray.pushMap(m1197f((Map) obj));
                } else {
                    Log.d("Utils", "utils:arrayPushValue:unknownType:".concat(name));
                    createArray.pushNull();
                }
            }
        }
        return createArray;
    }

    /* renamed from: e */
    public static void m1196e(WritableMap writableMap, String str, Object obj) {
        if (obj == null || obj == JSONObject.NULL) {
            writableMap.putNull(str);
            return;
        }
        String name = obj.getClass().getName();
        if (name.equals("java.lang.Integer")) {
            writableMap.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (name.equals("java.lang.Float")) {
            writableMap.putDouble(str, ((Float) obj).floatValue());
            return;
        }
        if (name.equals("org.json.JSONArray$1")) {
            try {
                writableMap.putArray(str, m1193b((JSONArray) obj));
                return;
            } catch (JSONException unused) {
                writableMap.putNull(str);
                return;
            }
        }
        if (name.equals("java.lang.Boolean")) {
            writableMap.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (name.equals("java.lang.Long")) {
            writableMap.putDouble(str, ((Long) obj).longValue());
            return;
        }
        if (name.equals("java.lang.Double")) {
            writableMap.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (name.equals(C5672n.f41225f)) {
            writableMap.putString(str, (String) obj);
            return;
        }
        if (name.equals("org.json.JSONObject$1")) {
            try {
                writableMap.putMap(str, m1194c((JSONObject) obj));
            } catch (JSONException unused2) {
                writableMap.putNull(str);
            }
        } else if (List.class.isAssignableFrom(obj.getClass())) {
            writableMap.putArray(str, m1195d((List) obj));
        } else if (Map.class.isAssignableFrom(obj.getClass())) {
            writableMap.putMap(str, m1197f((Map) obj));
        } else {
            Log.d("Utils", "utils:mapPutValue:unknownType:".concat(name));
            writableMap.putNull(str);
        }
    }

    /* renamed from: f */
    public static WritableMap m1197f(Map map) {
        WritableMap createMap = Arguments.createMap();
        for (Map.Entry entry : map.entrySet()) {
            m1196e(createMap, (String) entry.getKey(), entry.getValue());
        }
        return createMap;
    }
}
