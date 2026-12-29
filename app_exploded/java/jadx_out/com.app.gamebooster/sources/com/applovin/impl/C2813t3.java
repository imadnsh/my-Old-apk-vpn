package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.applovin.impl.C2606i3;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2737r0;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxDebuggerActivity;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.DialogInterfaceOnClickListenerC10655di0;
import p000.LA2;

/* renamed from: com.applovin.impl.t3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2813t3 implements C2737r0.e {

    /* renamed from: l */
    private static WeakReference f25981l;

    /* renamed from: m */
    private static final AtomicBoolean f25982m = new AtomicBoolean();

    /* renamed from: a */
    private final C2782l f25983a;

    /* renamed from: b */
    private final C2803p f25984b;

    /* renamed from: c */
    private final Context f25985c;

    /* renamed from: d */
    private final C2750s3 f25986d;

    /* renamed from: g */
    private boolean f25989g;

    /* renamed from: i */
    private boolean f25991i;

    /* renamed from: j */
    private Map f25992j;

    /* renamed from: k */
    private final C2533b0 f25993k;

    /* renamed from: e */
    private final Map f25987e = new HashMap();

    /* renamed from: f */
    private final AtomicBoolean f25988f = new AtomicBoolean();

    /* renamed from: h */
    private int f25990h = 2;

    /* renamed from: com.applovin.impl.t3$a */
    public class a extends AbstractC2532b {
        public a() {
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof MaxDebuggerActivity) {
                C2803p.m15045g("AppLovinSdk", "Started mediation debugger");
                if (!C2813t3.this.m15118c() || C2813t3.f25981l.get() != activity) {
                    MaxDebuggerActivity maxDebuggerActivity = (MaxDebuggerActivity) activity;
                    WeakReference unused = C2813t3.f25981l = new WeakReference(maxDebuggerActivity);
                    maxDebuggerActivity.setListAdapter(C2813t3.this.f25986d, C2813t3.this.f25983a.m14679e());
                }
                C2813t3.f25982m.set(false);
            }
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (activity instanceof MaxDebuggerActivity) {
                C2803p.m15045g("AppLovinSdk", "Mediation debugger destroyed");
                WeakReference unused = C2813t3.f25981l = null;
            }
        }
    }

    public C2813t3(C2782l c2782l) {
        this.f25983a = c2782l;
        this.f25984b = c2782l.m14635Q();
        Context m14609p = C2782l.m14609p();
        this.f25985c = m14609p;
        C2750s3 c2750s3 = new C2750s3(m14609p);
        this.f25986d = c2750s3;
        this.f25993k = new C2533b0(c2782l, c2750s3);
    }

    /* renamed from: f */
    private void m15122f() {
        this.f25983a.m14679e().m11863a(new a());
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41162a);
        p0.startActivity(p1);
    }

    /* renamed from: g */
    public boolean m15129g() {
        return this.f25989g;
    }

    /* renamed from: h */
    public void m15130h() {
        m15126a((Map) null);
    }

    public String toString() {
        return "MediationDebuggerService{, listAdapter=" + this.f25986d + "}";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m15118c() {
        WeakReference weakReference = f25981l;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m15119d() {
        Activity m14714w0 = this.f25983a.m14714w0();
        if (m14714w0 == null || m14714w0.isFinishing()) {
            C2803p.m15046h("AppLovinSdk", "MAX Mediation Debugger has flagged several errors in your build. Make sure to resolve these before you go live.\n\nNote that this log will only be shown in your development builds. Live apps will not be affected.");
        } else {
            new AlertDialog.Builder(m14714w0).setTitle("Review Integration Errors").setMessage("Looks like MAX Mediation Debugger flagged several errors in your build. Make sure to resolve these before you go live.\n\nNote that this prompt will only be shown in your development builds. Live apps will not be affected.").setPositiveButton("Show Mediation Debugger", new DialogInterfaceOnClickListenerC10655di0(this, 2)).setNegativeButton("DISMISS", (DialogInterface.OnClickListener) null).create().show();
        }
    }

    /* renamed from: e */
    public void m15128e() {
        if (this.f25988f.compareAndSet(false, true)) {
            this.f25983a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2539b6(this, this.f25983a), C2609i6.b.OTHER);
        }
    }

    /* renamed from: a */
    public void m15127a(boolean z, int i) {
        this.f25989g = z;
        this.f25990h = i;
    }

    /* renamed from: a */
    public void m15126a(Map map) {
        this.f25992j = map;
        m15128e();
        if (!m15118c() && f25982m.compareAndSet(false, true)) {
            if (!this.f25991i) {
                m15122f();
                this.f25991i = true;
            }
            Intent intent = new Intent(this.f25985c, (Class<?>) MaxDebuggerActivity.class);
            intent.setFlags(268435456);
            C2803p.m15045g("AppLovinSdk", "Starting mediation debugger...");
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.f25985c, intent);
            return;
        }
        C2803p.m15046h("AppLovinSdk", "Mediation debugger is already showing");
    }

    /* renamed from: a */
    public List m15123a(String str) {
        Map map = this.f25992j;
        if (map == null || map.isEmpty()) {
            return null;
        }
        return (List) this.f25992j.get(str);
    }

    /* renamed from: a */
    private void m15113a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2606i3 c2606i3 = (C2606i3) it.next();
            if (c2606i3.m12609z() && c2606i3.m12600q() == C2606i3.a.INVALID_INTEGRATION) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new LA2(this, 1), TimeUnit.SECONDS.toMillis(2L));
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m15112a(DialogInterface dialogInterface, int i) {
        m15130h();
    }

    /* renamed from: a */
    private List m15110a(JSONObject jSONObject, C2782l c2782l) {
        JSONArray m34595m = AbstractC13186t92.m34595m(C4933c7.f34657S1, jSONObject);
        ArrayList arrayList = new ArrayList(m34595m.length());
        for (int i = 0; i < m34595m.length(); i++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(m34595m, i, (JSONObject) null);
            if (jSONObject2 != null) {
                C2606i3 c2606i3 = new C2606i3(jSONObject2, c2782l);
                arrayList.add(c2606i3);
                this.f25987e.put(c2606i3.m12585b(), c2606i3);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: a */
    private List m15111a(JSONObject jSONObject, List list, C2782l c2782l) {
        JSONArray m34595m = AbstractC13186t92.m34595m("ad_units", jSONObject);
        ArrayList arrayList = new ArrayList(m34595m.length());
        for (int i = 0; i < m34595m.length(); i++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(m34595m, i, (JSONObject) null);
            if (jSONObject2 != null) {
                arrayList.add(new C2689n(jSONObject2, this.f25987e, c2782l));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: a */
    private List m15108a(List list, C2782l c2782l) {
        List<String> adUnitIds = c2782l.m14629L() != null ? c2782l.m14629L().getAdUnitIds() : null;
        if (adUnitIds != null && !adUnitIds.isEmpty()) {
            ArrayList arrayList = new ArrayList(adUnitIds.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C2689n c2689n = (C2689n) it.next();
                if (adUnitIds.contains(c2689n.m13496c())) {
                    arrayList.add(c2689n);
                }
            }
            return arrayList;
        }
        return Collections.EMPTY_LIST;
    }

    /* renamed from: a */
    private List m15109a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        for (String str : JsonUtils.getList(jSONObject, "required_app_ads_txt_entries", new ArrayList())) {
            C2497a0 c2497a0 = new C2497a0(str);
            if (c2497a0.m11474h()) {
                arrayList.add(c2497a0);
            } else if (C2803p.m15039a()) {
                this.f25984b.m15053b("MediationDebuggerService", "app-ads.txt entry passed down for validation is misformatted: " + str);
            }
        }
        return arrayList;
    }

    @Override // com.applovin.impl.C2737r0.e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo11567a(String str, JSONObject jSONObject, int i) {
        List m15110a = m15110a(jSONObject, this.f25983a);
        List m15111a = m15111a(jSONObject, m15110a, this.f25983a);
        List m15108a = m15108a(m15111a, this.f25983a);
        List m15109a = m15109a(jSONObject);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "alert", (JSONObject) null);
        this.f25986d.m14088a(m15110a, m15111a, m15108a, m15109a, JsonUtils.getString(jSONObject2, C5126m4.i.f35925G0, null), JsonUtils.getString(jSONObject2, "message", null), JsonUtils.getString(jSONObject, "account_id", null), JsonUtils.getBoolean(jSONObject, "should_display_cmp_details", Boolean.TRUE).booleanValue(), this.f25983a);
        if (!m15109a.isEmpty()) {
            this.f25993k.m11798a();
        }
        if (m15129g()) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new LA2(this, 0), TimeUnit.SECONDS.toMillis(this.f25990h));
        } else {
            m15113a(m15110a);
        }
    }

    @Override // com.applovin.impl.C2737r0.e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo11565a(String str, int i, String str2, JSONObject jSONObject) {
        if (C2803p.m15039a()) {
            this.f25984b.m15053b("MediationDebuggerService", "Unable to fetch mediation debugger info: server returned " + i);
        }
        C2803p.m15046h("AppLovinSdk", "Unable to show mediation debugger.");
        this.f25983a.m14617E().m14051a("fetchMediationDebuggerInfo", str, i, str2);
        this.f25986d.m14088a(null, null, null, null, null, null, null, false, this.f25983a);
        this.f25988f.set(false);
    }
}
