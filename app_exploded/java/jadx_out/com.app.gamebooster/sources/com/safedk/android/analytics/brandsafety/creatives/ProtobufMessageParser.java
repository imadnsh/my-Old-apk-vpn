package com.safedk.android.analytics.brandsafety.creatives;

import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class ProtobufMessageParser {

    /* renamed from: a */
    private static final String f39425a = "ProtobufMessageParser";

    /* renamed from: b */
    private static final String f39426b = "array";

    /* renamed from: c */
    private static final String f39427c = "string";

    /* renamed from: d */
    private static final String f39428d = "undefined_key";

    /* renamed from: f */
    private byte[] f39430f = null;

    /* renamed from: e */
    private int f39429e = 0;

    public static class ProtobufParserException extends Exception {
    }

    private ProtobufMessageParser() {
    }

    /* renamed from: a */
    public static JSONObject m25947a(byte[] bArr, String str) {
        return new ProtobufMessageParser().m25955b(bArr, str);
    }

    /* renamed from: b */
    private JSONObject m25955b(byte[] bArr, String str) {
        if (bArr == null || bArr.length == 0 || str == null || str.isEmpty()) {
            Logger.m26788d(f39425a, "parse protobuf message - invalid input");
            return new JSONObject();
        }
        this.f39429e = 0;
        this.f39430f = bArr;
        JSONObject jSONObject = new JSONObject();
        try {
            m25951a(new JSONObject(str), jSONObject, bArr.length);
            return jSONObject;
        } catch (ProtobufParserException | JSONException e) {
            Logger.m26788d(f39425a, "parse protobuf message - invalid json template: ", str);
            return jSONObject;
        }
    }

    /* renamed from: a */
    private void m25951a(JSONObject jSONObject, JSONObject jSONObject2, int i) throws ProtobufParserException {
        while (this.f39429e != i) {
            int m25958c = m25958c();
            String valueOf = String.valueOf(m25953b(m25958c));
            int m25959c = m25959c(m25958c);
            Object opt = jSONObject.opt(valueOf);
            if (m25959c != 5) {
                switch (m25959c) {
                    case 0:
                        m25957b(jSONObject2, opt);
                        break;
                    case 1:
                        m25956b();
                        break;
                    case 2:
                        m25949a(jSONObject2, opt);
                        break;
                }
            } else {
                m25948a();
            }
        }
    }

    /* renamed from: a */
    private String m25945a(JSONArray jSONArray) {
        String optString = jSONArray.optString(0);
        if (optString == null || optString.isEmpty()) {
            return f39428d;
        }
        return optString;
    }

    /* renamed from: b */
    private String m25954b(JSONArray jSONArray) {
        return jSONArray.optString(1, "");
    }

    /* renamed from: c */
    private Object m25960c(JSONArray jSONArray) {
        return jSONArray.opt(2);
    }

    /* renamed from: a */
    private String m25944a(int i) {
        if (this.f39429e + i <= this.f39430f.length) {
            return new String(this.f39430f, this.f39429e, i);
        }
        return "";
    }

    /* renamed from: a */
    private JSONArray m25946a(JSONObject jSONObject, String str) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        m25950a(jSONObject, str, optJSONArray);
        return optJSONArray;
    }

    /* renamed from: a */
    private void m25950a(JSONObject jSONObject, String str, Object obj) {
        if (jSONObject != null) {
            try {
                jSONObject.put(str, obj);
            } catch (JSONException e) {
            }
        }
    }

    /* renamed from: a */
    private void m25949a(JSONObject jSONObject, Object obj) throws ProtobufParserException {
        JSONObject jSONObject2;
        String str;
        int m25958c = m25958c();
        JSONArray jSONArray = null;
        if (obj instanceof JSONArray) {
            JSONArray jSONArray2 = (JSONArray) obj;
            str = m25945a(jSONArray2);
            String m25954b = m25954b(jSONArray2);
            if (m25954b.equals(f39426b)) {
                jSONArray = m25946a(jSONObject, str);
                obj = m25960c(jSONArray2);
                jSONObject2 = new JSONObject();
            } else {
                if (m25954b.equals(f39427c)) {
                    obj = "";
                }
                jSONObject2 = jSONObject;
            }
        } else {
            jSONObject2 = jSONObject;
            str = null;
        }
        if (obj instanceof JSONObject) {
            if (jSONArray != null) {
                jSONArray.put(jSONObject2);
            }
            m25951a((JSONObject) obj, jSONObject2, this.f39429e + m25958c);
            return;
        }
        if (obj instanceof String) {
            String m25944a = m25944a(m25958c);
            if (jSONArray != null) {
                jSONArray.put(m25944a);
            } else if (str != null) {
                m25950a(jSONObject, str, m25944a);
            }
        }
        this.f39429e += m25958c;
    }

    /* renamed from: b */
    private void m25957b(JSONObject jSONObject, Object obj) throws ProtobufParserException {
        int m25958c = m25958c();
        if (obj instanceof JSONArray) {
            m25950a(jSONObject, m25945a((JSONArray) obj), Integer.valueOf(m25958c));
        }
    }

    /* renamed from: a */
    private void m25948a() {
        this.f39429e += 4;
    }

    /* renamed from: b */
    private void m25956b() {
        this.f39429e += 8;
    }

    /* renamed from: c */
    private int m25958c() throws ProtobufParserException {
        byte m25961d;
        ArrayList arrayList = new ArrayList();
        do {
            m25961d = m25961d();
            arrayList.add(Byte.valueOf(m25961d));
        } while (!m25952a(m25961d));
        Collections.reverse(arrayList);
        int i = 0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i = (i << 7) | ((byte) (((Byte) it.next()).byteValue() & Byte.MAX_VALUE));
        }
        return i;
    }

    /* renamed from: d */
    private byte m25961d() throws ProtobufParserException {
        if (this.f39429e < 0 || this.f39429e >= this.f39430f.length) {
            throw new ProtobufParserException();
        }
        byte[] bArr = this.f39430f;
        int i = this.f39429e;
        this.f39429e = i + 1;
        return bArr[i];
    }

    /* renamed from: a */
    private boolean m25952a(byte b) {
        return (b & 128) == 0;
    }

    /* renamed from: b */
    private int m25953b(int i) {
        return i >> 3;
    }

    /* renamed from: c */
    private int m25959c(int i) {
        return i & 7;
    }
}
