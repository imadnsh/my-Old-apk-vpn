package com.applovin.impl;

import android.content.Context;
import android.util.Log;
import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C2912R;
import com.iab.omid.library.applovin.Omid;
import com.iab.omid.library.applovin.ScriptInjector;
import com.iab.omid.library.applovin.adsession.Partner;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Map;
import p000.AbstractC13186t92;
import p000.RunnableC14166zA2;

/* renamed from: com.applovin.impl.o4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2704o4 {

    /* renamed from: a */
    private final C2782l f25173a;

    /* renamed from: b */
    private final Context f25174b = C2782l.m14609p();

    /* renamed from: c */
    private String f25175c;

    public C2704o4(C2782l c2782l) {
        this.f25173a = c2782l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m13598f() {
        if (this.f25175c != null) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f25174b.getResources().openRawResource(C2912R.raw.omsdk_v1_6_2)));
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            this.f25175c = sb.toString();
                            bufferedReader.close();
                            return;
                        }
                        sb.append(readLine);
                    }
                } catch (IOException e) {
                    Log.e("OpenMeasurementService", "Failed to close the BufferReader for reading JavaScript Open Measurement SDK", e);
                }
            } catch (Throwable th) {
                try {
                    Log.e("OpenMeasurementService", "Failed to load JavaScript Open Measurement SDK", th);
                    bufferedReader.close();
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e2) {
                        Log.e("OpenMeasurementService", "Failed to close the BufferReader for reading JavaScript Open Measurement SDK", e2);
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.f25173a.m14635Q();
            if (C2803p.m15039a()) {
                this.f25173a.m14635Q().m15051a("OpenMeasurementService", "Failed to retrieve resource omsdk_v1_6_2.js", th3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ void m13599g() {
        long currentTimeMillis = System.currentTimeMillis();
        Omid.activate(this.f25174b);
        this.f25173a.m14635Q();
        if (C2803p.m15039a()) {
            C2803p m14635Q = this.f25173a.m14635Q();
            StringBuilder sb = new StringBuilder("Init ");
            sb.append(m13605d() ? "succeeded" : "failed");
            sb.append(" and took ");
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            AbstractC13186t92.m34601s(sb, "ms", m14635Q, "OpenMeasurementService");
        }
        m13600h();
    }

    /* renamed from: h */
    private void m13600h() {
        this.f25173a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25173a, "OpenMeasurementService", new RunnableC14166zA2(this, 1)), C2609i6.b.OTHER);
    }

    /* renamed from: c */
    public String m13604c() {
        return Omid.getVersion();
    }

    /* renamed from: d */
    public boolean m13605d() {
        return Omid.isActive();
    }

    /* renamed from: e */
    public boolean m13606e() {
        String str = this.f25173a.m14700p0().getExtraParameters().get("enable_omsdk_testing");
        if (StringUtils.isValidString(str)) {
            return Boolean.parseBoolean(str);
        }
        return false;
    }

    /* renamed from: i */
    public void m13607i() {
        if (((Boolean) this.f25173a.m14652a(C2548c5.f23630a0)).booleanValue()) {
            this.f25173a.m14635Q();
            if (C2803p.m15039a()) {
                this.f25173a.m14635Q().m15050a("OpenMeasurementService", "Initializing Open Measurement SDK v" + m13604c() + "...");
            }
            AppLovinSdkUtils.runOnUiThread(new RunnableC14166zA2(this, 0));
        }
    }

    /* renamed from: a */
    public String m13601a() {
        return this.f25175c;
    }

    /* renamed from: b */
    public Partner m13603b() {
        return Partner.createPartner((String) this.f25173a.m14652a(C2548c5.f23638b0), AppLovinSdk.VERSION);
    }

    /* renamed from: a */
    public String m13602a(String str, Map map) {
        String str2;
        try {
            if (m13606e()) {
                String m13698a = AbstractC2714p4.m13698a(this.f25173a, map);
                if (StringUtils.isValidString(m13698a)) {
                    str2 = ScriptInjector.injectScriptContentIntoHtml(m13698a, str);
                    return ScriptInjector.injectScriptContentIntoHtml(this.f25175c, str2);
                }
            }
            str2 = str;
            return ScriptInjector.injectScriptContentIntoHtml(this.f25175c, str2);
        } catch (Throwable th) {
            this.f25173a.m14635Q();
            if (C2803p.m15039a()) {
                this.f25173a.m14635Q().m15051a("OpenMeasurementService", "Failed to inject JavaScript SDK into HTML", th);
            }
            return str;
        }
    }
}
