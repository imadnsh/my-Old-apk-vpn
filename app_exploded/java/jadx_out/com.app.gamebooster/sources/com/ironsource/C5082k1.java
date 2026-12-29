package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* renamed from: com.ironsource.k1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5082k1 {

    /* renamed from: a */
    private NetworkSettings f35355a;

    /* renamed from: b */
    private JSONObject f35356b;

    /* renamed from: c */
    private IronSource.EnumC5137a f35357c;

    /* renamed from: d */
    private boolean f35358d;

    /* renamed from: e */
    private boolean f35359e;

    /* renamed from: f */
    private int f35360f;

    /* renamed from: g */
    private int f35361g;

    public C5082k1(NetworkSettings networkSettings, JSONObject jSONObject, IronSource.EnumC5137a enumC5137a) {
        this.f35355a = networkSettings;
        this.f35356b = jSONObject;
        int optInt = jSONObject.optInt("instanceType");
        this.f35360f = optInt;
        this.f35358d = optInt == 2;
        this.f35359e = jSONObject.optBoolean(IronSourceConstants.EARLY_INIT_FIELD);
        this.f35361g = jSONObject.optInt("maxAdsPerSession", 99);
        this.f35357c = enumC5137a;
    }

    /* renamed from: a */
    public String m22138a() {
        return this.f35355a.getAdSourceNameForEvents();
    }

    /* renamed from: b */
    public IronSource.EnumC5137a m22139b() {
        return this.f35357c;
    }

    /* renamed from: c */
    public JSONObject m22140c() {
        return this.f35356b;
    }

    /* renamed from: d */
    public int m22141d() {
        return this.f35360f;
    }

    /* renamed from: e */
    public int m22142e() {
        return this.f35361g;
    }

    /* renamed from: f */
    public String m22143f() {
        return this.f35355a.getProviderName();
    }

    /* renamed from: g */
    public String m22144g() {
        return this.f35355a.getProviderTypeForReflection();
    }

    /* renamed from: h */
    public NetworkSettings m22145h() {
        return this.f35355a;
    }

    /* renamed from: i */
    public String m22146i() {
        return this.f35355a.getSubProviderId();
    }

    /* renamed from: j */
    public boolean m22147j() {
        return this.f35358d;
    }

    /* renamed from: k */
    public boolean m22148k() {
        return this.f35359e;
    }
}
