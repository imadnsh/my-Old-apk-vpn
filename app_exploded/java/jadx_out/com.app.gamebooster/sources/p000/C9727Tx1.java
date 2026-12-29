package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C5126m4;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.H91;

/* renamed from: Tx1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C9727Tx1 {
    /* renamed from: a */
    public static WritableMap m7182a(HashMap hashMap) {
        WritableMap createMap = Arguments.createMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                createMap.putString(str, (String) value);
            } else if (value instanceof Boolean) {
                createMap.putBoolean(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Integer) {
                createMap.putInt(str, ((Integer) value).intValue());
            } else if (value instanceof Double) {
                createMap.putDouble(str, ((Double) value).doubleValue());
            } else if (value instanceof Float) {
                createMap.putDouble(str, ((Float) value).doubleValue());
            } else if (value instanceof Long) {
                createMap.putDouble(str, ((Long) value).doubleValue());
            } else if (value instanceof HashMap) {
                createMap.putMap(str, m7182a((HashMap) value));
            } else if (value instanceof List) {
                createMap.putArray(str, m7187f((List) value));
            } else {
                createMap.putNull(str);
            }
        }
        return createMap;
    }

    /* renamed from: b */
    public static HashMap m7183b(C10198at0 c10198at0) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        C10361bt0 c10361bt0 = c10198at0.f21557b;
        hashMap.put("actionId", c10361bt0.f22079b);
        hashMap.put("urlTarget", c10361bt0.f22080c);
        hashMap.put("url", c10361bt0.f22081d);
        hashMap.put("closingMessage", Boolean.valueOf(c10361bt0.f22086i));
        hashMap2.put("result", hashMap);
        hashMap2.put("message", m7184c(c10198at0.f21556a));
        return hashMap2;
    }

    /* renamed from: c */
    public static HashMap m7184c(InterfaceC8948Fm0 interfaceC8948Fm0) {
        HashMap hashMap = new HashMap();
        hashMap.put("messageId", ((C9986Ys0) interfaceC8948Fm0).f18865a);
        return hashMap;
    }

    /* renamed from: d */
    public static ArrayList m7185d(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof JSONArray) {
                obj = m7185d((JSONArray) obj);
            } else if (obj instanceof JSONObject) {
                obj = m7186e((JSONObject) obj);
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    /* renamed from: e */
    public static HashMap m7186e(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        if (jSONObject != null && jSONObject != JSONObject.NULL) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof JSONArray) {
                    obj = m7185d((JSONArray) obj);
                } else if (obj instanceof JSONObject) {
                    obj = m7186e((JSONObject) obj);
                }
                hashMap.put(next, obj);
            }
        }
        return hashMap;
    }

    /* renamed from: f */
    public static WritableArray m7187f(List list) {
        WritableArray createArray = Arguments.createArray();
        for (Object obj : list) {
            if (obj instanceof String) {
                createArray.pushString((String) obj);
            } else if (obj instanceof Boolean) {
                createArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                createArray.pushInt(((Integer) obj).intValue());
            } else if (obj instanceof Double) {
                createArray.pushDouble(((Double) obj).doubleValue());
            } else if (obj instanceof Float) {
                createArray.pushDouble(((Float) obj).doubleValue());
            } else if (obj instanceof Long) {
                createArray.pushDouble(((Long) obj).doubleValue());
            } else if (obj instanceof HashMap) {
                createArray.pushMap(m7182a((HashMap) obj));
            } else if (obj instanceof List) {
                createArray.pushArray(m7187f((List) obj));
            } else {
                createArray.pushNull();
            }
        }
        return createArray;
    }

    /* renamed from: g */
    public static HashMap m7188g(N91 n91) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap m7189h = m7189h(n91.f9947a);
        O91 o91 = n91.f9948b;
        hashMap.put("actionId", o91.f10695a);
        hashMap.put("url", o91.f10696b);
        hashMap2.put("notification", m7189h);
        hashMap2.put("result", hashMap);
        return hashMap2;
    }

    /* renamed from: h */
    public static HashMap m7189h(InterfaceC13281tn0 interfaceC13281tn0) {
        HashMap hashMap;
        HashMap hashMap2 = new HashMap();
        H91 h91 = (H91) interfaceC13281tn0;
        hashMap2.put("androidNotificationId", Integer.valueOf(h91.f5511c));
        if (h91.f5510b != null) {
            hashMap2.put("groupKey", h91.f5526r);
            hashMap2.put("groupMessage", h91.f5527s);
            ArrayList arrayList = new ArrayList();
            Iterator it = h91.f5510b.iterator();
            while (it.hasNext()) {
                arrayList.add(m7189h((InterfaceC13281tn0) it.next()));
            }
            hashMap2.put("groupedNotifications", arrayList);
        }
        hashMap2.put("notificationId", h91.f5512d);
        hashMap2.put(C5126m4.i.f35925G0, h91.f5515g);
        String str = h91.f5516h;
        if (str != null) {
            hashMap2.put("body", str);
        }
        String str2 = h91.f5518j;
        if (str2 != null) {
            hashMap2.put("smallIcon", str2);
        }
        String str3 = h91.f5519k;
        if (str3 != null) {
            hashMap2.put("largeIcon", str3);
        }
        String str4 = h91.f5520l;
        if (str4 != null) {
            hashMap2.put("bigPicture", str4);
        }
        String str5 = h91.f5521m;
        if (str5 != null) {
            hashMap2.put("smallIconAccentColor", str5);
        }
        String str6 = h91.f5522n;
        if (str6 != null) {
            hashMap2.put("launchURL", str6);
        }
        String str7 = h91.f5523o;
        if (str7 != null) {
            hashMap2.put("sound", str7);
        }
        String str8 = h91.f5524p;
        if (str8 != null) {
            hashMap2.put("ledColor", str8);
        }
        hashMap2.put("lockScreenVisibility", Integer.valueOf(h91.f5525q));
        String str9 = h91.f5526r;
        if (str9 != null) {
            hashMap2.put("groupKey", str9);
        }
        String str10 = h91.f5527s;
        if (str10 != null) {
            hashMap2.put("groupMessage", str10);
        }
        String str11 = h91.f5529u;
        if (str11 != null) {
            hashMap2.put("fromProjectNumber", str11);
        }
        String str12 = h91.f5531w;
        if (str12 != null) {
            hashMap2.put("collapseId", str12);
        }
        hashMap2.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, Integer.valueOf(h91.f5532x));
        JSONObject jSONObject = h91.f5517i;
        if (jSONObject != null && jSONObject.length() > 0) {
            hashMap2.put("additionalData", m7186e(h91.f5517i));
        }
        if (h91.f5528t != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = h91.f5528t.iterator();
            while (it2.hasNext()) {
                InterfaceC9648Sl0 interfaceC9648Sl0 = (InterfaceC9648Sl0) it2.next();
                HashMap hashMap3 = new HashMap();
                H91.C0474a c0474a = (H91.C0474a) interfaceC9648Sl0;
                hashMap3.put("id", c0474a.f5535a);
                hashMap3.put("text", c0474a.f5536b);
                hashMap3.put(C5126m4.i.f35933K0, c0474a.f5537c);
                arrayList2.add(hashMap3);
            }
            hashMap2.put("actionButtons", arrayList2);
        }
        String str13 = h91.f5508A;
        if (str13 == null || str13.trim().isEmpty()) {
            hashMap = new HashMap();
        } else {
            try {
                hashMap = m7186e(new JSONObject(str13));
            } catch (JSONException e) {
                PS0.m5635b("Failed to parse notification raw payload", e);
                hashMap = new HashMap();
            }
        }
        hashMap2.put("rawPayload", hashMap);
        return hashMap2;
    }

    /* renamed from: i */
    public static HashMap m7190i(C8805Cv1 c8805Cv1) {
        HashMap hashMap = new HashMap();
        String str = c8805Cv1.f2303b;
        String str2 = c8805Cv1.f2302a;
        if (str.isEmpty()) {
            hashMap.put("token", JSONObject.NULL);
        } else {
            hashMap.put("token", str);
        }
        if (str2.isEmpty()) {
            hashMap.put("id", JSONObject.NULL);
        } else {
            hashMap.put("id", str2);
        }
        hashMap.put("optedIn", Boolean.valueOf(c8805Cv1.f2304c));
        return hashMap;
    }

    /* renamed from: j */
    public static ArrayList m7191j(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList();
        Iterator<Object> it = readableArray.toArrayList().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof String) {
                arrayList.add((String) next);
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    public static HashMap m7192k(ReadableMap readableMap) {
        HashMap hashMap = new HashMap();
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            if (readableMap.getType(nextKey) == ReadableType.String) {
                hashMap.put(nextKey, readableMap.getString(nextKey));
            }
        }
        return hashMap;
    }

    /* renamed from: l */
    public static HashMap m7193l(Kk2 kk2) {
        HashMap hashMap = new HashMap();
        Qk2 qk2 = kk2.f8179a;
        HashMap hashMap2 = new HashMap();
        String str = qk2.f12645b;
        String str2 = qk2.f12644a;
        if (str == null || str.isEmpty()) {
            hashMap2.put("externalId", JSONObject.NULL);
        } else {
            hashMap2.put("externalId", qk2.f12645b);
        }
        if (str2 == null || str2.isEmpty()) {
            hashMap2.put("onesignalId", JSONObject.NULL);
        } else {
            hashMap2.put("onesignalId", str2);
        }
        hashMap.put("current", hashMap2);
        return hashMap;
    }
}
