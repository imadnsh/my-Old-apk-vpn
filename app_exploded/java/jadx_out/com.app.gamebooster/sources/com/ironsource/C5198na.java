package com.ironsource;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.mediationsdk.metadata.C5173a;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.na */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5198na {

    /* renamed from: a */
    C5012g7 f36701a = new C5012g7();

    /* renamed from: com.ironsource.na$a */
    public class a extends AbstractRunnableC4983a {

        /* renamed from: b */
        final /* synthetic */ EnumC3571Pe f36702b;

        public a(EnumC3571Pe enumC3571Pe) {
            this.f36702b = enumC3571Pe;
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20287a() {
            C5198na.this.f36701a.m21804a(C4933c7.f34694g0, new JSONArray().put(this.f36702b.m19361c()));
        }
    }

    /* renamed from: a */
    public void m23131a(JSONObject jSONObject) {
        this.f36701a.m21802a(C4933c7.f34735u, (Object) jSONObject);
    }

    /* renamed from: b */
    public void m23133b() {
        this.f36701a.m21800a(C4933c7.f34698h1);
    }

    /* renamed from: c */
    public void m23139c(String str) {
        this.f36701a.m21802a(C4933c7.f34674Z0, str);
    }

    /* renamed from: d */
    public void m23140d(String str) {
        this.f36701a.m21802a(C4933c7.f34680b1, str);
    }

    /* renamed from: e */
    public void m23141e(String str) {
        this.f36701a.m21802a(C5173a.f36473j, str);
    }

    /* renamed from: f */
    public void m23142f(String str) {
        this.f36701a.m21802a(C4933c7.f34722p1, str);
    }

    /* renamed from: g */
    public void m23143g(String str) {
        this.f36701a.m21802a(C4933c7.f34601A, str);
    }

    /* renamed from: h */
    public void m23144h(String str) {
        this.f36701a.m21802a(C4933c7.f34731s1, str);
    }

    /* renamed from: i */
    public void m23145i(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f36701a.m21802a(C4933c7.f34688e0, str);
    }

    /* renamed from: a */
    public void m23132a(boolean z) {
        this.f36701a.m21802a(C4933c7.f34695g1, Boolean.valueOf(z));
    }

    /* renamed from: b */
    public void m23137b(JSONObject jSONObject) {
        this.f36701a.m21802a(C4933c7.f34734t1, (Object) jSONObject);
    }

    /* renamed from: c */
    public void m23138c(int i) {
        this.f36701a.m21802a(C4933c7.f34691f0, Integer.valueOf(i));
    }

    /* renamed from: a */
    public void m23130a(List<String> list) {
        if (list != null) {
            this.f36701a.m21802a(C4933c7.f34698h1, (Object) new JSONArray((Collection) list));
        }
    }

    /* renamed from: b */
    public void m23134b(int i) {
        if (i >= 0) {
            this.f36701a.m21802a(C4933c7.f34704j1, Integer.valueOf(i));
        }
    }

    /* renamed from: a */
    public void m23123a() {
        this.f36701a.m21800a(C4933c7.f34695g1);
    }

    /* renamed from: b */
    public void m23136b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f36701a.m21802a(C4933c7.f34654R1, str);
    }

    /* renamed from: a */
    public void m23125a(Context context) {
        this.f36701a.m21799a(context);
    }

    /* renamed from: a */
    public void m23128a(Boolean bool) {
        this.f36701a.m21802a(C4933c7.f34707k1, bool);
    }

    /* renamed from: b */
    public void m23135b(Context context) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        ActivityManager.MemoryInfo mo19158o = mo20255a.mo19158o(context);
        this.f36701a.m21802a(C4933c7.f34741w, mo20255a.mo19133c(mo19158o));
        this.f36701a.m21802a(C4933c7.f34744x, mo20255a.mo19130b(mo19158o));
    }

    /* renamed from: a */
    public void m23126a(EnumC3571Pe enumC3571Pe) {
        new Thread(new a(enumC3571Pe)).start();
    }

    /* renamed from: a */
    public void m23127a(C5013g8 c5013g8) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(C4933c7.f34613E, c5013g8.m21807a());
            hashMap.put(C4933c7.f34610D, c5013g8.m21808b());
            hashMap.put(C4933c7.f34664V, c5013g8.m21809c());
            this.f36701a.m21806a(hashMap);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
        }
    }

    /* renamed from: a */
    public void m23129a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f36701a.m21802a("abt", str);
    }

    /* renamed from: a */
    public void m23124a(int i) {
        this.f36701a.m21802a(C4933c7.f34703j0, Integer.valueOf(i));
    }
}
