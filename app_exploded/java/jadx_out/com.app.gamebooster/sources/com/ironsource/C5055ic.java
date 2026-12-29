package com.ironsource;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.ironsource.ic */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5055ic {

    /* renamed from: a */
    private String f35290a;

    public C5055ic(String str) {
        this.f35290a = str;
    }

    /* renamed from: a */
    private C3565P8 m22050a() throws Exception {
        C3565P8 c3565p8 = new C3565P8(this.f35290a, "metadata.json");
        if (!c3565p8.exists()) {
            m22051a(c3565p8);
        }
        return c3565p8;
    }

    /* renamed from: b */
    public synchronized JSONObject m22056b() throws Exception {
        return IronSourceNetworkBridge.jsonObjectInit(IronSourceStorageUtils.readFile(m22050a()));
    }

    /* renamed from: a */
    private void m22051a(C3565P8 c3565p8) throws Exception {
        IronSourceStorageUtils.saveFile(IronSourceNetworkBridge.jsonObjectInit().toString().getBytes(), c3565p8.getPath());
    }

    /* renamed from: b */
    public synchronized boolean m22057b(String str, JSONObject jSONObject) throws Exception {
        JSONObject m22056b;
        try {
            m22056b = m22056b();
            JSONObject optJSONObject = m22056b.optJSONObject(str);
            if (optJSONObject != null) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    optJSONObject.putOpt(next, jSONObject.opt(next));
                }
            } else {
                m22056b.putOpt(str, jSONObject);
            }
        } catch (Throwable th) {
            throw th;
        }
        return m22052a(m22056b);
    }

    /* renamed from: a */
    private boolean m22052a(JSONObject jSONObject) throws Exception {
        return IronSourceStorageUtils.saveFile(jSONObject.toString().getBytes(), m22050a().getPath()) != 0;
    }

    /* renamed from: a */
    public synchronized boolean m22054a(String str, JSONObject jSONObject) throws Exception {
        JSONObject m22056b;
        m22056b = m22056b();
        m22056b.put(str, jSONObject);
        return m22052a(m22056b);
    }

    /* renamed from: a */
    public synchronized boolean m22053a(String str) throws Exception {
        JSONObject m22056b = m22056b();
        if (!m22056b.has(str)) {
            return true;
        }
        m22056b.remove(str);
        return m22052a(m22056b);
    }

    /* renamed from: a */
    public boolean m22055a(ArrayList<C3565P8> arrayList) throws Exception {
        Iterator<C3565P8> it = arrayList.iterator();
        boolean z = true;
        while (it.hasNext()) {
            if (!m22053a(it.next().getName())) {
                z = false;
            }
        }
        return z;
    }
}
