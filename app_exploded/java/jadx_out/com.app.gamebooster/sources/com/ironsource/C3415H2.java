package com.ironsource;

import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.H2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3415H2 {

    /* renamed from: A */
    public static final String f28553A = "nurl";

    /* renamed from: o */
    public static final String f28554o = "adMarkup";

    /* renamed from: p */
    public static final String f28555p = "instance";

    /* renamed from: q */
    public static final String f28556q = "adData";

    /* renamed from: r */
    public static final String f28557r = "price";

    /* renamed from: s */
    public static final String f28558s = "serverData";

    /* renamed from: t */
    public static final String f28559t = "loadTimeout";

    /* renamed from: u */
    public static final String f28560u = "order";

    /* renamed from: v */
    public static final String f28561v = "show";

    /* renamed from: w */
    public static final String f28562w = "price";

    /* renamed from: x */
    public static final String f28563x = "notifications";

    /* renamed from: y */
    public static final String f28564y = "burl";

    /* renamed from: z */
    public static final String f28565z = "lurl";

    /* renamed from: a */
    private String f28566a;

    /* renamed from: b */
    private String f28567b;

    /* renamed from: c */
    private JSONObject f28568c;

    /* renamed from: d */
    private String f28569d;

    /* renamed from: e */
    private Integer f28570e;

    /* renamed from: f */
    private int f28571f;

    /* renamed from: g */
    private int f28572g;

    /* renamed from: h */
    private int f28573h;

    /* renamed from: i */
    private final List<String> f28574i;

    /* renamed from: j */
    private final List<String> f28575j;

    /* renamed from: k */
    private final List<String> f28576k;

    /* renamed from: l */
    private JSONObject f28577l;

    /* renamed from: m */
    private C3586Qb f28578m;

    /* renamed from: n */
    private boolean f28579n;

    public C3415H2(String str) {
        this.f28566a = null;
        this.f28567b = "";
        this.f28568c = null;
        this.f28569d = "";
        this.f28570e = null;
        this.f28571f = -1;
        this.f28572g = -1;
        this.f28573h = -1;
        this.f28574i = new ArrayList();
        this.f28575j = new ArrayList();
        this.f28576k = new ArrayList();
        this.f28577l = null;
        this.f28578m = null;
        this.f28579n = true;
        this.f28566a = str;
    }

    /* renamed from: a */
    public C5216o9 m18505a(String str) {
        return null;
    }

    /* renamed from: b */
    public List<String> m18507b() {
        return this.f28574i;
    }

    /* renamed from: c */
    public String m18508c() {
        return this.f28566a;
    }

    /* renamed from: d */
    public C3586Qb m18509d() {
        return this.f28578m;
    }

    /* renamed from: e */
    public int m18510e() {
        return this.f28571f;
    }

    /* renamed from: f */
    public Integer m18511f() {
        return this.f28570e;
    }

    /* renamed from: g */
    public List<String> m18512g() {
        return this.f28575j;
    }

    /* renamed from: h */
    public List<String> m18513h() {
        return this.f28576k;
    }

    /* renamed from: i */
    public String m18514i() {
        return this.f28569d;
    }

    /* renamed from: j */
    public int m18515j() {
        return this.f28573h;
    }

    /* renamed from: k */
    public String m18516k() {
        return this.f28567b;
    }

    /* renamed from: l */
    public int m18517l() {
        return this.f28572g;
    }

    /* renamed from: m */
    public JSONObject m18518m() {
        return this.f28577l;
    }

    /* renamed from: n */
    public boolean m18519n() {
        return this.f28579n;
    }

    /* renamed from: a */
    private void m18503a(JSONObject jSONObject, int i) {
        this.f28571f = i;
        this.f28572g = i;
        this.f28573h = i;
        if (jSONObject != null) {
            int optInt = jSONObject.optInt("show", i);
            this.f28572g = optInt;
            this.f28573h = jSONObject.optInt("price", optInt);
        }
    }

    /* renamed from: a */
    public JSONObject m18506a() {
        return this.f28568c;
    }

    /* renamed from: a */
    private void m18504a(JSONObject jSONObject, String str, List<String> list) throws JSONException {
        if (jSONObject.has(str)) {
            list.addAll(C3315Ba.m17845b(jSONObject.getJSONArray(str)));
        }
    }

    public C3415H2(JSONObject jSONObject) {
        this(jSONObject, -1, null);
    }

    public C3415H2(JSONObject jSONObject, int i, JSONObject jSONObject2) {
        this.f28566a = null;
        this.f28567b = "";
        this.f28568c = null;
        this.f28569d = "";
        this.f28570e = null;
        this.f28571f = -1;
        this.f28572g = -1;
        this.f28573h = -1;
        ArrayList arrayList = new ArrayList();
        this.f28574i = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f28575j = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f28576k = arrayList3;
        this.f28577l = null;
        this.f28578m = null;
        this.f28579n = true;
        try {
            if (jSONObject.has(f28555p)) {
                this.f28566a = jSONObject.getString(f28555p);
            }
            if (jSONObject.has("adMarkup")) {
                this.f28567b = jSONObject.getString("adMarkup");
            } else if (jSONObject.has(f28558s)) {
                this.f28567b = jSONObject.getJSONObject(f28558s).toString();
            }
            this.f28568c = jSONObject.optJSONObject("adData");
            this.f28569d = jSONObject.optString("price", "0");
            if (jSONObject.has(f28563x)) {
                JSONObject jSONObject3 = jSONObject.getJSONObject(f28563x);
                m18504a(jSONObject3, f28564y, arrayList);
                m18504a(jSONObject3, f28565z, arrayList2);
                m18504a(jSONObject3, f28553A, arrayList3);
            }
            this.f28577l = C3315Ba.m17842a(jSONObject2, jSONObject.optJSONObject(C5142d.f36186d));
            this.f28578m = jSONObject.has(C5142d.f36187e) ? C3586Qb.m19402a(jSONObject.getJSONObject(C5142d.f36187e)) : null;
            this.f28570e = jSONObject.has(f28559t) ? Integer.valueOf((int) TimeUnit.MILLISECONDS.toSeconds(jSONObject.getLong(f28559t))) : null;
            m18503a(jSONObject.optJSONObject(f28560u), i);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            this.f28579n = false;
            IronLog.INTERNAL.error("exception " + e.getMessage());
        }
    }
}
