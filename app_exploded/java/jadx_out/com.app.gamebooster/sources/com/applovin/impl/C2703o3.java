package com.applovin.impl;

import android.os.Bundle;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.C10868ey2;

/* renamed from: com.applovin.impl.o3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2703o3 {

    /* renamed from: a */
    protected final C2782l f25163a;

    /* renamed from: b */
    private final JSONObject f25164b;

    /* renamed from: d */
    protected final JSONObject f25166d;

    /* renamed from: f */
    private final Map f25168f;

    /* renamed from: g */
    private final C2648m5 f25169g;

    /* renamed from: h */
    protected final C2648m5 f25170h;

    /* renamed from: i */
    private String f25171i;

    /* renamed from: j */
    private String f25172j;

    /* renamed from: c */
    private final Object f25165c = new Object();

    /* renamed from: e */
    protected final Object f25167e = new Object();

    public C2703o3(Map map, JSONObject jSONObject, JSONObject jSONObject2, C2782l c2782l) {
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (jSONObject2 == null) {
            throw new IllegalArgumentException("No full response specified");
        }
        if (jSONObject == null) {
            throw new IllegalArgumentException("No ad object specified");
        }
        this.f25163a = c2782l;
        if (((Boolean) c2782l.m14652a(C2548c5.f23501J6)).booleanValue()) {
            this.f25169g = new C2648m5(jSONObject2);
            this.f25170h = new C2648m5(jSONObject);
            this.f25164b = null;
            this.f25166d = null;
        } else {
            this.f25164b = jSONObject2;
            this.f25166d = jSONObject;
            this.f25169g = null;
            this.f25170h = null;
        }
        this.f25168f = map;
    }

    /* renamed from: j */
    private int m13552j() {
        return m13555a("mute_state", m13565b("mute_state", ((Integer) this.f25163a.m14652a(AbstractC2833v3.f26201n8)).intValue()));
    }

    /* renamed from: a */
    public double m13553a(String str, double d) {
        double d2;
        C2648m5 c2648m5 = this.f25169g;
        if (c2648m5 != null) {
            return c2648m5.m13013a(str, d);
        }
        synchronized (this.f25165c) {
            d2 = JsonUtils.getDouble(this.f25164b, str, d);
        }
        return d2;
    }

    /* renamed from: b */
    public Boolean m13567b(String str, Boolean bool) {
        Boolean bool2;
        C2648m5 c2648m5 = this.f25169g;
        if (c2648m5 != null) {
            return c2648m5.m13017a(str, bool);
        }
        synchronized (this.f25165c) {
            bool2 = JsonUtils.getBoolean(this.f25164b, str, bool);
        }
        return bool2;
    }

    /* renamed from: c */
    public boolean m13576c(String str) {
        boolean has;
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            return c2648m5.m13027a(str);
        }
        synchronized (this.f25167e) {
            has = this.f25166d.has(str);
        }
        return has;
    }

    /* renamed from: d */
    public boolean m13578d(String str) {
        boolean has;
        C2648m5 c2648m5 = this.f25169g;
        if (c2648m5 != null) {
            return c2648m5.m13027a(str);
        }
        synchronized (this.f25165c) {
            has = this.f25164b.has(str);
        }
        return has;
    }

    /* renamed from: e */
    public Object m13579e(String str) {
        Object opt;
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            return c2648m5.m13028b(str);
        }
        synchronized (this.f25167e) {
            opt = this.f25166d.opt(str);
        }
        return opt;
    }

    /* renamed from: f */
    public Bundle m13581f() {
        return BundleUtils.getBundle("custom_parameters", new Bundle(), m13588l());
    }

    /* renamed from: g */
    public JSONObject m13583g() {
        JSONObject jSONObject;
        C2648m5 c2648m5 = this.f25169g;
        if (c2648m5 != null) {
            return c2648m5.m13022a();
        }
        synchronized (this.f25165c) {
            jSONObject = this.f25164b;
        }
        return jSONObject;
    }

    public String getAdUnitId() {
        return m13569b("ad_unit_id", "");
    }

    public String getPlacement() {
        return this.f25171i;
    }

    /* renamed from: i */
    public Map m13586i() {
        return this.f25168f;
    }

    /* renamed from: k */
    public String m13587k() {
        return m13572c().split("_")[0];
    }

    /* renamed from: l */
    public Bundle m13588l() {
        Bundle bundle;
        if (m13579e("server_parameters") instanceof JSONObject) {
            C2648m5 c2648m5 = this.f25170h;
            bundle = c2648m5 != null ? (Bundle) c2648m5.m13018a(new C10868ey2(4)) : JsonUtils.toBundle(m13562a("server_parameters", (JSONObject) null));
        } else {
            bundle = new Bundle();
        }
        int m13552j = m13552j();
        if (m13552j != -1) {
            if (m13552j == 2) {
                bundle.putBoolean("is_muted", this.f25163a.m14700p0().isMuted());
            } else {
                bundle.putBoolean("is_muted", m13552j == 0);
            }
        }
        if (!bundle.containsKey("amount")) {
            bundle.putLong("amount", m13566b("amount", 0L));
        }
        if (!bundle.containsKey("currency")) {
            bundle.putString("currency", m13569b("currency", ""));
        }
        return bundle;
    }

    /* renamed from: m */
    public long m13589m() {
        return m13556a("adapter_timeout_ms", ((Long) this.f25163a.m14652a(AbstractC2833v3.f26163J7)).longValue());
    }

    /* renamed from: n */
    public Boolean m13590n() {
        String str = this.f25163a.m14700p0().getExtraParameters().get("huc");
        return StringUtils.isValidString(str) ? Boolean.valueOf(str) : m13576c("huc") ? m13557a("huc", Boolean.FALSE) : m13567b("huc", (Boolean) null);
    }

    /* renamed from: o */
    public Boolean m13591o() {
        String str = this.f25163a.m14700p0().getExtraParameters().get("dns");
        return StringUtils.isValidString(str) ? Boolean.valueOf(str) : m13576c("dns") ? m13557a("dns", Boolean.FALSE) : m13567b("dns", (Boolean) null);
    }

    /* renamed from: p */
    public boolean m13592p() {
        return m13557a("is_testing", Boolean.FALSE).booleanValue();
    }

    /* renamed from: q */
    public boolean m13593q() {
        return m13557a("reinitialize_if_init_fails", Boolean.FALSE).booleanValue();
    }

    /* renamed from: r */
    public boolean m13594r() {
        return m13557a("run_on_ui_thread", Boolean.TRUE).booleanValue();
    }

    /* renamed from: s */
    public boolean m13595s() {
        return m13557a("eagerly_initialize", Boolean.TRUE).booleanValue();
    }

    public String toString() {
        return "MediationAdapterSpec{adapterClass='" + m13568b() + "', adapterName='" + m13572c() + "', isTesting=" + m13592p() + '}';
    }

    /* renamed from: f */
    public void m13582f(String str) {
        this.f25172j = str;
    }

    /* renamed from: h */
    public long m13585h() {
        return m13556a("init_completion_delay_ms", -1L);
    }

    /* renamed from: a */
    public JSONObject m13561a() {
        JSONObject jSONObject;
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            return c2648m5.m13022a();
        }
        synchronized (this.f25167e) {
            jSONObject = this.f25166d;
        }
        return jSONObject;
    }

    /* renamed from: b */
    public int m13565b(String str, int i) {
        int i2;
        C2648m5 c2648m5 = this.f25169g;
        if (c2648m5 != null) {
            return c2648m5.m13015a(str, i);
        }
        synchronized (this.f25165c) {
            i2 = JsonUtils.getInt(this.f25164b, str, i);
        }
        return i2;
    }

    /* renamed from: c */
    public void m13573c(String str, int i) {
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            c2648m5.m13030b(str, i);
            return;
        }
        synchronized (this.f25167e) {
            JsonUtils.putInt(this.f25166d, str, i);
        }
    }

    /* renamed from: d */
    public String m13577d() {
        if (m13576c("consent_string")) {
            return m13559a("consent_string", (String) null);
        }
        if (m13578d("consent_string")) {
            return m13569b("consent_string", (String) null);
        }
        return this.f25163a.m14708t0().m12301j();
    }

    /* renamed from: e */
    public String m13580e() {
        return this.f25172j;
    }

    /* renamed from: g */
    public void m13584g(String str) {
        this.f25171i = str;
    }

    /* renamed from: a */
    public Boolean m13557a(String str, Boolean bool) {
        Boolean bool2;
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            return c2648m5.m13017a(str, bool);
        }
        synchronized (this.f25167e) {
            bool2 = JsonUtils.getBoolean(this.f25166d, str, bool);
        }
        return bool2;
    }

    /* renamed from: b */
    public JSONArray m13571b(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        C2648m5 c2648m5 = this.f25169g;
        if (c2648m5 != null) {
            return c2648m5.m13021a(str, jSONArray);
        }
        synchronized (this.f25165c) {
            jSONArray2 = JsonUtils.getJSONArray(this.f25164b, str, jSONArray);
        }
        return jSONArray2;
    }

    /* renamed from: c */
    public void m13574c(String str, long j) {
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            c2648m5.m13031b(str, j);
            return;
        }
        synchronized (this.f25167e) {
            JsonUtils.putLong(this.f25166d, str, j);
        }
    }

    /* renamed from: a */
    public double m13554a(String str, float f) {
        double d;
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            return c2648m5.m13013a(str, f);
        }
        synchronized (this.f25167e) {
            d = JsonUtils.getDouble(this.f25166d, str, f);
        }
        return d;
    }

    /* renamed from: b */
    public long m13566b(String str, long j) {
        long j2;
        C2648m5 c2648m5 = this.f25169g;
        if (c2648m5 != null) {
            return c2648m5.m13016a(str, j);
        }
        synchronized (this.f25165c) {
            j2 = JsonUtils.getLong(this.f25164b, str, j);
        }
        return j2;
    }

    /* renamed from: c */
    public void m13575c(String str, String str2) {
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            c2648m5.m13032b(str, str2);
            return;
        }
        synchronized (this.f25167e) {
            JsonUtils.putString(this.f25166d, str, str2);
        }
    }

    /* renamed from: a */
    public int m13555a(String str, int i) {
        int i2;
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            return c2648m5.m13015a(str, i);
        }
        synchronized (this.f25167e) {
            i2 = JsonUtils.getInt(this.f25166d, str, i);
        }
        return i2;
    }

    /* renamed from: b */
    public String m13569b(String str, String str2) {
        String string;
        C2648m5 c2648m5 = this.f25169g;
        if (c2648m5 != null) {
            return c2648m5.m13019a(str, str2);
        }
        synchronized (this.f25165c) {
            string = JsonUtils.getString(this.f25164b, str, str2);
        }
        return string;
    }

    /* renamed from: c */
    public String m13572c() {
        return m13559a("name", (String) null);
    }

    /* renamed from: a */
    public JSONArray m13560a(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            return c2648m5.m13021a(str, jSONArray);
        }
        synchronized (this.f25167e) {
            jSONArray2 = JsonUtils.getJSONArray(this.f25166d, str, jSONArray);
        }
        return jSONArray2;
    }

    /* renamed from: b */
    public float m13564b(String str, float f) {
        float f2;
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            return c2648m5.m13014a(str, f);
        }
        synchronized (this.f25167e) {
            f2 = JsonUtils.getFloat(this.f25166d, str, f);
        }
        return f2;
    }

    /* renamed from: a */
    public JSONObject m13562a(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            return c2648m5.m13023a(str, jSONObject);
        }
        synchronized (this.f25167e) {
            jSONObject2 = JsonUtils.getJSONObject(this.f25166d, str, jSONObject);
        }
        return jSONObject2;
    }

    /* renamed from: b */
    public String m13568b() {
        return m13559a("class", (String) null);
    }

    /* renamed from: b */
    public List m13570b(String str) {
        List optList;
        List optList2;
        if (str != null) {
            C2648m5 c2648m5 = this.f25169g;
            if (c2648m5 != null) {
                optList = c2648m5.m13029b(str, Collections.EMPTY_LIST);
            } else {
                optList = JsonUtils.optList(m13571b(str, new JSONArray()), Collections.EMPTY_LIST);
            }
            C2648m5 c2648m52 = this.f25170h;
            if (c2648m52 != null) {
                optList2 = c2648m52.m13029b(str, Collections.EMPTY_LIST);
            } else {
                optList2 = JsonUtils.optList(m13560a(str, new JSONArray()), Collections.EMPTY_LIST);
            }
            ArrayList arrayList = new ArrayList(optList2.size() + optList.size());
            arrayList.addAll(optList);
            arrayList.addAll(optList2);
            return arrayList;
        }
        throw new IllegalArgumentException("No key specified");
    }

    /* renamed from: a */
    public long m13556a(String str, long j) {
        long j2;
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            return c2648m5.m13016a(str, j);
        }
        synchronized (this.f25167e) {
            j2 = JsonUtils.getLong(this.f25166d, str, j);
        }
        return j2;
    }

    /* renamed from: a */
    public String m13559a(String str, String str2) {
        String string;
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            return c2648m5.m13019a(str, str2);
        }
        synchronized (this.f25167e) {
            string = JsonUtils.getString(this.f25166d, str, str2);
        }
        return string;
    }

    /* renamed from: a */
    public void m13563a(String str, Object obj) {
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            c2648m5.m13025a(str, obj);
            return;
        }
        synchronized (this.f25167e) {
            JsonUtils.putObject(this.f25166d, str, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ Bundle m13550a(C2648m5 c2648m5) {
        return JsonUtils.toBundle(c2648m5.m13023a("server_parameters", (JSONObject) null));
    }

    /* renamed from: a */
    public String m13558a(String str) {
        String m13559a = m13559a(str, "");
        return StringUtils.isValidString(m13559a) ? m13559a : m13569b(str, "");
    }
}
