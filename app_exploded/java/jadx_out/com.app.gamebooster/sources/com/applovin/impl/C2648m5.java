package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.InterfaceC0082BE;
import p000.InterfaceC9418Oe0;

/* renamed from: com.applovin.impl.m5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2648m5 {

    /* renamed from: a */
    private final JSONObject f24769a;

    /* renamed from: b */
    private final Object f24770b = new Object();

    public C2648m5(JSONObject jSONObject) {
        this.f24769a = jSONObject;
    }

    /* renamed from: a */
    public JSONObject m13022a() {
        JSONObject deepCopy;
        synchronized (this.f24770b) {
            deepCopy = JsonUtils.deepCopy(this.f24769a);
        }
        return deepCopy;
    }

    /* renamed from: b */
    public List m13029b(String str, List list) {
        List<String> stringList;
        synchronized (this.f24770b) {
            stringList = JsonUtils.getStringList(this.f24769a, str, list);
        }
        return stringList;
    }

    /* renamed from: c */
    public void m13033c(String str) {
        synchronized (this.f24770b) {
            this.f24769a.remove(str);
        }
    }

    public String toString() {
        String jSONObject;
        synchronized (this.f24770b) {
            jSONObject = this.f24769a.toString();
        }
        return jSONObject;
    }

    /* renamed from: a */
    public boolean m13027a(String str) {
        boolean has;
        synchronized (this.f24770b) {
            has = this.f24769a.has(str);
        }
        return has;
    }

    /* renamed from: b */
    public Object m13028b(String str) {
        Object opt;
        synchronized (this.f24770b) {
            opt = this.f24769a.opt(str);
        }
        return opt;
    }

    /* renamed from: a */
    public void m13024a(InterfaceC0082BE interfaceC0082BE) {
        synchronized (this.f24770b) {
            interfaceC0082BE.accept(this);
        }
    }

    /* renamed from: b */
    public void m13030b(String str, int i) {
        synchronized (this.f24770b) {
            JsonUtils.putInt(this.f24769a, str, i);
        }
    }

    /* renamed from: a */
    public Object m13018a(InterfaceC9418Oe0 interfaceC9418Oe0) {
        Object apply;
        synchronized (this.f24770b) {
            apply = interfaceC9418Oe0.apply(this);
        }
        return apply;
    }

    /* renamed from: b */
    public void m13031b(String str, long j) {
        synchronized (this.f24770b) {
            JsonUtils.putLong(this.f24769a, str, j);
        }
    }

    /* renamed from: a */
    public Boolean m13017a(String str, Boolean bool) {
        Boolean bool2;
        synchronized (this.f24770b) {
            bool2 = JsonUtils.getBoolean(this.f24769a, str, bool);
        }
        return bool2;
    }

    /* renamed from: b */
    public void m13032b(String str, String str2) {
        synchronized (this.f24770b) {
            JsonUtils.putString(this.f24769a, str, str2);
        }
    }

    /* renamed from: a */
    public float m13014a(String str, float f) {
        float f2;
        synchronized (this.f24770b) {
            f2 = JsonUtils.getFloat(this.f24769a, str, f);
        }
        return f2;
    }

    /* renamed from: a */
    public double m13013a(String str, double d) {
        double d2;
        synchronized (this.f24770b) {
            d2 = JsonUtils.getDouble(this.f24769a, str, d);
        }
        return d2;
    }

    /* renamed from: a */
    public int m13015a(String str, int i) {
        int i2;
        synchronized (this.f24770b) {
            i2 = JsonUtils.getInt(this.f24769a, str, i);
        }
        return i2;
    }

    /* renamed from: a */
    public JSONArray m13021a(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        synchronized (this.f24770b) {
            jSONArray2 = JsonUtils.getJSONArray(this.f24769a, str, jSONArray);
        }
        return jSONArray2;
    }

    /* renamed from: a */
    public JSONObject m13023a(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        synchronized (this.f24770b) {
            jSONObject2 = JsonUtils.getJSONObject(this.f24769a, str, jSONObject);
        }
        return jSONObject2;
    }

    /* renamed from: a */
    public long m13016a(String str, long j) {
        long j2;
        synchronized (this.f24770b) {
            j2 = JsonUtils.getLong(this.f24769a, str, j);
        }
        return j2;
    }

    /* renamed from: a */
    public String m13019a(String str, String str2) {
        String string;
        synchronized (this.f24770b) {
            string = JsonUtils.getString(this.f24769a, str, str2);
        }
        return string;
    }

    /* renamed from: a */
    public List m13020a(String str, List list) {
        List<Integer> integerList;
        synchronized (this.f24770b) {
            integerList = JsonUtils.getIntegerList(this.f24769a, str, list);
        }
        return integerList;
    }

    /* renamed from: a */
    public void m13026a(String str, boolean z) {
        synchronized (this.f24770b) {
            JsonUtils.putBoolean(this.f24769a, str, z);
        }
    }

    /* renamed from: a */
    public void m13025a(String str, Object obj) {
        synchronized (this.f24770b) {
            JsonUtils.putObject(this.f24769a, str, obj);
        }
    }
}
