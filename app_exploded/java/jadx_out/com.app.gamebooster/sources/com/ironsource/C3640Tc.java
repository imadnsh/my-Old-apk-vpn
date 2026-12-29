package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC13019s81;
import p000.AbstractC8272uz;
import p000.EnumC12072mN0;
import p000.KN1;

/* renamed from: com.ironsource.Tc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3640Tc {

    /* renamed from: a */
    private final String f29941a;

    /* renamed from: b */
    private final String f29942b;

    /* renamed from: c */
    private final String f29943c;

    /* renamed from: d */
    private final String f29944d;

    /* renamed from: e */
    private final String f29945e;

    /* renamed from: f */
    private final JSONObject f29946f;

    /* renamed from: g */
    private final Map<String, JSONObject> f29947g;

    /* renamed from: h */
    private final String f29948h;

    /* renamed from: i */
    private final String f29949i;

    /* renamed from: j */
    private final boolean f29950j;

    /* renamed from: k */
    private C3640Tc f29951k;

    /* renamed from: l */
    private final Lazy f29952l;

    public C3640Tc(String str, JSONObject jSONObject) {
        JSONObject jsonObjectInit;
        AbstractC10379bz0.m10865q(str, "providerName");
        AbstractC10379bz0.m10865q(jSONObject, "networkSettings");
        this.f29941a = str;
        this.f29942b = str;
        String optString = jSONObject.optString(C3658Uc.f29982d, str);
        AbstractC10379bz0.m10864p(optString, "optString(...)");
        this.f29943c = optString;
        String optString2 = jSONObject.optString(C3658Uc.f29984f, optString);
        AbstractC10379bz0.m10864p(optString2, "optString(...)");
        this.f29944d = optString2;
        Object opt = jSONObject.opt("providerNetworkKey");
        this.f29945e = opt instanceof String ? (String) opt : null;
        this.f29946f = jSONObject.optJSONObject("application");
        EnumC12072mN0[] values = EnumC12072mN0.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (EnumC12072mN0 enumC12072mN0 : values) {
            arrayList.add(C3751Zf.m20365a(enumC12072mN0));
        }
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(arrayList, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0 < 16 ? 16 : m29786e0);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str2 = (String) next;
            JSONObject optJSONObject = jSONObject.optJSONObject("adFormats");
            if (optJSONObject == null || (jsonObjectInit = optJSONObject.optJSONObject(str2)) == null) {
                jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            }
            linkedHashMap.put(next, jsonObjectInit);
        }
        this.f29947g = linkedHashMap;
        String optString3 = jSONObject.optString("spId", "0");
        AbstractC10379bz0.m10864p(optString3, "optString(...)");
        this.f29948h = optString3;
        String optString4 = jSONObject.optString(C3658Uc.f29979a);
        AbstractC10379bz0.m10864p(optString4, "optString(...)");
        this.f29949i = optString4;
        this.f29950j = jSONObject.optBoolean(C3658Uc.f29981c, false);
        this.f29952l = AbstractC13019s81.m34078U(new KN1(this, 6));
    }

    /* renamed from: a */
    public final Map<String, JSONObject> m19794a() {
        return this.f29947g;
    }

    /* renamed from: b */
    public final String m19795b() {
        return this.f29949i;
    }

    /* renamed from: d */
    public final JSONObject m19798d() {
        JSONObject m23042b = IronSourceUtils.m23042b(this.f29947g.get("banner"), this.f29946f);
        AbstractC10379bz0.m10864p(m23042b, "mergeJsons(...)");
        return m23042b;
    }

    /* renamed from: e */
    public final JSONObject m19799e() {
        JSONObject m23042b = IronSourceUtils.m23042b(this.f29947g.get("interstitial"), this.f29946f);
        AbstractC10379bz0.m10864p(m23042b, "mergeJsons(...)");
        return m23042b;
    }

    /* renamed from: f */
    public final NetworkSettings m19800f() {
        return (NetworkSettings) this.f29952l.getValue();
    }

    /* renamed from: g */
    public final JSONObject m19801g() {
        JSONObject m23042b = IronSourceUtils.m23042b(this.f29947g.get("nativeAd"), this.f29946f);
        AbstractC10379bz0.m10864p(m23042b, "mergeJsons(...)");
        return m23042b;
    }

    /* renamed from: h */
    public final String m19802h() {
        return this.f29944d;
    }

    /* renamed from: i */
    public final String m19803i() {
        return this.f29942b;
    }

    /* renamed from: j */
    public final String m19804j() {
        return this.f29941a;
    }

    /* renamed from: k */
    public final String m19805k() {
        return this.f29945e;
    }

    /* renamed from: l */
    public final String m19806l() {
        return this.f29943c;
    }

    /* renamed from: m */
    public final JSONObject m19807m() {
        JSONObject m23042b = IronSourceUtils.m23042b(this.f29947g.get("rewarded"), this.f29946f);
        AbstractC10379bz0.m10864p(m23042b, "mergeJsons(...)");
        return m23042b;
    }

    /* renamed from: n */
    public final String m19808n() {
        return this.f29948h;
    }

    /* renamed from: o */
    public final boolean m19809o() {
        return this.f29950j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final NetworkSettings m19792a(C3640Tc c3640Tc) {
        String str = c3640Tc.f29941a;
        String str2 = c3640Tc.f29943c;
        String str3 = c3640Tc.f29944d;
        String str4 = c3640Tc.f29945e;
        JSONObject jSONObject = c3640Tc.f29946f;
        C3640Tc c3640Tc2 = c3640Tc.f29951k;
        JSONObject m23042b = IronSourceUtils.m23042b(jSONObject, c3640Tc2 != null ? c3640Tc2.f29946f : null);
        JSONObject m19807m = c3640Tc.m19807m();
        C3640Tc c3640Tc3 = c3640Tc.f29951k;
        JSONObject m23042b2 = IronSourceUtils.m23042b(m19807m, c3640Tc3 != null ? c3640Tc3.m19807m() : null);
        JSONObject m19799e = c3640Tc.m19799e();
        C3640Tc c3640Tc4 = c3640Tc.f29951k;
        JSONObject m23042b3 = IronSourceUtils.m23042b(m19799e, c3640Tc4 != null ? c3640Tc4.m19799e() : null);
        JSONObject m19798d = c3640Tc.m19798d();
        C3640Tc c3640Tc5 = c3640Tc.f29951k;
        JSONObject m23042b4 = IronSourceUtils.m23042b(m19798d, c3640Tc5 != null ? c3640Tc5.m19798d() : null);
        JSONObject m19801g = c3640Tc.m19801g();
        C3640Tc c3640Tc6 = c3640Tc.f29951k;
        NetworkSettings networkSettings = new NetworkSettings(str, str2, str3, str4, m23042b, m23042b2, m23042b3, m23042b4, IronSourceUtils.m23042b(m19801g, c3640Tc6 != null ? c3640Tc6.m19801g() : null));
        networkSettings.setIsMultipleInstances(c3640Tc.f29950j);
        networkSettings.setSubProviderId(c3640Tc.f29948h);
        networkSettings.setAdSourceNameForEvents(c3640Tc.f29949i);
        return networkSettings;
    }

    /* renamed from: b */
    public final void m19796b(C3640Tc c3640Tc) {
        this.f29951k = c3640Tc;
    }

    /* renamed from: c */
    public final JSONObject m19797c() {
        return this.f29946f;
    }
}
