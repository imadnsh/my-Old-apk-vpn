package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.ironsource.C3327C4;
import com.ironsource.C3385F8;
import com.ironsource.C5032h8;
import com.ironsource.C5048i5;
import com.ironsource.InterfaceC3417H4;
import com.ironsource.InterfaceC3435I4;
import com.ironsource.InterfaceC3453J4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.InterfaceC5312f;
import com.ironsource.sdk.controller.InterfaceC5318l;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5320n implements InterfaceC5318l {

    /* renamed from: a */
    private final C5032h8 f37514a;

    /* renamed from: b */
    private final String f37515b;

    /* renamed from: com.ironsource.sdk.controller.n$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC5318l.a f37516a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC5312f.c f37517b;

        public a(InterfaceC5318l.a aVar, InterfaceC5312f.c cVar) {
            this.f37516a = aVar;
            this.f37517b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f37516a == null) {
                    return;
                }
                JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
                jsonObjectInit.put("success", false);
                jsonObjectInit.put("reason", C5320n.this.f37515b);
                this.f37516a.mo1120a(new InterfaceC5312f.a(this.f37517b.m23869f(), jsonObjectInit));
            } catch (JSONException e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.n$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3453J4 f37519a;

        /* renamed from: b */
        final /* synthetic */ C5048i5 f37520b;

        public b(InterfaceC3453J4 interfaceC3453J4, C5048i5 c5048i5) {
            this.f37519a = interfaceC3453J4;
            this.f37520b = c5048i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37519a.mo18419a(C3385F8.e.RewardedVideo, this.f37520b.m22013h(), C5320n.this.f37515b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.n$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3453J4 f37522a;

        /* renamed from: b */
        final /* synthetic */ JSONObject f37523b;

        public c(InterfaceC3453J4 interfaceC3453J4, JSONObject jSONObject) {
            this.f37522a = interfaceC3453J4;
            this.f37523b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37522a.mo18691b(this.f37523b.optString("demandSourceName"), C5320n.this.f37515b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.n$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3435I4 f37525a;

        /* renamed from: b */
        final /* synthetic */ C5048i5 f37526b;

        public d(InterfaceC3435I4 interfaceC3435I4, C5048i5 c5048i5) {
            this.f37525a = interfaceC3435I4;
            this.f37526b = c5048i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37525a.mo18419a(C3385F8.e.Interstitial, this.f37526b.m22013h(), C5320n.this.f37515b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.n$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3435I4 f37528a;

        /* renamed from: b */
        final /* synthetic */ String f37529b;

        public e(InterfaceC3435I4 interfaceC3435I4, String str) {
            this.f37528a = interfaceC3435I4;
            this.f37529b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37528a.mo18587a(this.f37529b, C5320n.this.f37515b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.n$f */
    public class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3435I4 f37531a;

        /* renamed from: b */
        final /* synthetic */ C5048i5 f37532b;

        public f(InterfaceC3435I4 interfaceC3435I4, C5048i5 c5048i5) {
            this.f37531a = interfaceC3435I4;
            this.f37532b = c5048i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37531a.mo18587a(this.f37532b.m22013h(), C5320n.this.f37515b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.n$g */
    public class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3435I4 f37534a;

        /* renamed from: b */
        final /* synthetic */ JSONObject f37535b;

        public g(InterfaceC3435I4 interfaceC3435I4, JSONObject jSONObject) {
            this.f37534a = interfaceC3435I4;
            this.f37535b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37534a.mo18590d(this.f37535b.optString("demandSourceName"), C5320n.this.f37515b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.n$h */
    public class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3435I4 f37537a;

        /* renamed from: b */
        final /* synthetic */ C5048i5 f37538b;

        public h(InterfaceC3435I4 interfaceC3435I4, C5048i5 c5048i5) {
            this.f37537a = interfaceC3435I4;
            this.f37538b = c5048i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37537a.mo18590d(this.f37538b.m22013h(), C5320n.this.f37515b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.n$i */
    public class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3417H4 f37540a;

        /* renamed from: b */
        final /* synthetic */ Map f37541b;

        public i(InterfaceC3417H4 interfaceC3417H4, Map map) {
            this.f37540a = interfaceC3417H4;
            this.f37541b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37540a.mo18523c((String) this.f37541b.get("demandSourceName"), C5320n.this.f37515b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.n$j */
    public class j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC3417H4 f37543a;

        /* renamed from: b */
        final /* synthetic */ JSONObject f37544b;

        public j(InterfaceC3417H4 interfaceC3417H4, JSONObject jSONObject) {
            this.f37543a = interfaceC3417H4;
            this.f37544b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37543a.mo18523c(this.f37544b.optString("demandSourceName"), C5320n.this.f37515b);
        }
    }

    public C5320n(String str, C5032h8 c5032h8) {
        this.f37514a = c5032h8;
        this.f37515b = str;
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23843b() {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: e */
    public void mo23848e() {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: f */
    public void mo23849f() {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: g */
    public void mo23850g() {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: h */
    public C3385F8.c mo23851h() {
        return C3385F8.c.Native;
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23825a() {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23844b(Context context) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23826a(Activity activity) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23845b(C5048i5 c5048i5) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23827a(Context context) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23847b(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23828a(C5048i5 c5048i5) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: b */
    public void mo23846b(C5048i5 c5048i5, Map<String, String> map, InterfaceC3435I4 interfaceC3435I4) {
        if (interfaceC3435I4 != null) {
            m23896a(new f(interfaceC3435I4, c5048i5));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23838a(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public boolean mo23842a(String str) {
        return false;
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23837a(String str, String str2, C5048i5 c5048i5, InterfaceC3453J4 interfaceC3453J4) {
        if (interfaceC3453J4 != null) {
            m23896a(new b(interfaceC3453J4, c5048i5));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23841a(JSONObject jSONObject, InterfaceC3453J4 interfaceC3453J4) {
        if (interfaceC3453J4 != null) {
            m23896a(new c(interfaceC3453J4, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23836a(String str, String str2, C5048i5 c5048i5, InterfaceC3435I4 interfaceC3435I4) {
        if (interfaceC3435I4 != null) {
            m23896a(new d(interfaceC3435I4, c5048i5));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23833a(String str, InterfaceC3435I4 interfaceC3435I4) {
        if (interfaceC3435I4 != null) {
            m23896a(new e(interfaceC3435I4, str));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23840a(JSONObject jSONObject, InterfaceC3435I4 interfaceC3435I4) {
        if (interfaceC3435I4 != null) {
            m23896a(new g(interfaceC3435I4, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23830a(C5048i5 c5048i5, Map<String, String> map, InterfaceC3435I4 interfaceC3435I4) {
        if (interfaceC3435I4 != null) {
            m23896a(new h(interfaceC3435I4, c5048i5));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23835a(String str, String str2, C5048i5 c5048i5, InterfaceC3417H4 interfaceC3417H4) {
        if (interfaceC3417H4 != null) {
            interfaceC3417H4.mo18419a(C3385F8.e.Banner, c5048i5.m22013h(), this.f37515b);
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23829a(C5048i5 c5048i5, Map<String, String> map, InterfaceC3417H4 interfaceC3417H4) {
        if (interfaceC3417H4 != null) {
            m23896a(new i(interfaceC3417H4, map));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23839a(JSONObject jSONObject, InterfaceC3417H4 interfaceC3417H4) {
        if (interfaceC3417H4 != null) {
            m23896a(new j(interfaceC3417H4, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC5318l
    /* renamed from: a */
    public void mo23831a(InterfaceC5312f.c cVar, InterfaceC5318l.a aVar) {
        m23896a(new a(aVar, cVar));
    }

    /* renamed from: a */
    public void m23896a(Runnable runnable) {
        C5032h8 c5032h8 = this.f37514a;
        if (c5032h8 != null) {
            c5032h8.m21893c(runnable);
        }
    }
}
