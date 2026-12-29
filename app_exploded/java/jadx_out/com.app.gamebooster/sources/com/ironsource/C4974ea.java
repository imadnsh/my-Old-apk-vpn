package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.ea */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C4974ea {

    /* renamed from: a */
    private String f34929a;

    /* renamed from: e */
    private String f34933e;

    /* renamed from: f */
    private Map<String, String> f34934f;

    /* renamed from: g */
    private final InterfaceC4958dd f34935g;

    /* renamed from: h */
    private boolean f34936h;

    /* renamed from: b */
    private boolean f34930b = false;

    /* renamed from: c */
    private boolean f34931c = false;

    /* renamed from: d */
    private C5364u8 f34932d = null;

    /* renamed from: i */
    protected boolean f34937i = false;

    /* renamed from: j */
    protected String f34938j = null;

    public C4974ea(String str, InterfaceC4958dd interfaceC4958dd) throws NullPointerException {
        this.f34929a = SDKUtils.requireNonEmptyOrNull(str, "Instance name can't be null");
        this.f34935g = (InterfaceC4958dd) SDKUtils.requireNonNull(interfaceC4958dd, "AdListener name can't be null");
    }

    /* renamed from: a */
    public C4974ea m21595a(boolean z) {
        this.f34931c = z;
        return this;
    }

    /* renamed from: b */
    public C4974ea m21597b(boolean z) {
        this.f34937i = z;
        return this;
    }

    /* renamed from: c */
    public C4974ea m21599c() {
        this.f34930b = true;
        return this;
    }

    /* renamed from: a */
    public C4974ea m21592a(C5364u8 c5364u8) {
        this.f34932d = c5364u8;
        return this;
    }

    /* renamed from: b */
    public C4974ea m21596b(String str) {
        this.f34938j = str;
        return this;
    }

    /* renamed from: c */
    public C4974ea m21600c(boolean z) {
        this.f34936h = z;
        return this;
    }

    /* renamed from: a */
    public C4974ea m21593a(String str) {
        this.f34933e = str;
        return this;
    }

    /* renamed from: b */
    public String m21598b() {
        String str = this.f34933e;
        if (str != null) {
            return str;
        }
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put("name", this.f34929a);
            jsonObjectInit.put("rewarded", this.f34930b);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        return (this.f34931c || this.f34936h) ? C5236pa.m23406a() : C5236pa.m23408a(jsonObjectInit);
    }

    /* renamed from: a */
    public C4974ea m21594a(Map<String, String> map) {
        this.f34934f = map;
        return this;
    }

    /* renamed from: a */
    public C4955da m21591a() {
        return new C4955da(m21598b(), this.f34929a, this.f34930b, this.f34931c, this.f34936h, this.f34937i, this.f34938j, this.f34934f, this.f34935g, this.f34932d);
    }
}
