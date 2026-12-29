package com.ironsource;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8272uz;
import p000.C10987fk0;
import p000.C12994s00;
import p000.C8700Ax0;
import p000.C8754Bx0;

/* renamed from: com.ironsource.Y1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3719Y1 {

    /* renamed from: a */
    private final String f30205a;

    /* renamed from: b */
    private final boolean f30206b;

    /* renamed from: c */
    private final boolean f30207c;

    /* renamed from: d */
    private final boolean f30208d;

    /* renamed from: e */
    private final int f30209e;

    /* renamed from: f */
    private final String f30210f;

    /* renamed from: g */
    private final String f30211g;

    /* renamed from: h */
    private final int f30212h;

    /* renamed from: i */
    private final int f30213i;

    /* renamed from: j */
    private final int f30214j;

    /* renamed from: k */
    private final List<Integer> f30215k;

    /* renamed from: l */
    private final List<Integer> f30216l;

    /* renamed from: m */
    private final List<Integer> f30217m;

    /* renamed from: n */
    private final List<Integer> f30218n;

    public C3719Y1(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "applicationEvents");
        String optString = jSONObject.optString("abt");
        AbstractC10379bz0.m10862n(optString);
        this.f30205a = optString.length() <= 0 ? null : optString;
        this.f30206b = jSONObject.optBoolean(C3756a2.f30375a, false);
        this.f30207c = jSONObject.optBoolean(C3756a2.f30376b, false);
        this.f30208d = jSONObject.optBoolean(C3756a2.f30377c, false);
        this.f30209e = jSONObject.optInt(C3756a2.f30378d, -1);
        String optString2 = jSONObject.optString(C3756a2.f30379e);
        AbstractC10379bz0.m10864p(optString2, "optString(...)");
        this.f30210f = optString2;
        String optString3 = jSONObject.optString(C3756a2.f30380f);
        AbstractC10379bz0.m10864p(optString3, "optString(...)");
        this.f30211g = optString3;
        this.f30212h = jSONObject.optInt(C3756a2.f30381g, -1);
        this.f30213i = jSONObject.optInt(C3756a2.f30382h, -1);
        this.f30214j = jSONObject.optInt(C3756a2.f30383i, 5000);
        this.f30215k = m20226a(jSONObject, C3756a2.f30384j);
        this.f30216l = m20226a(jSONObject, C3756a2.f30385k);
        this.f30217m = m20226a(jSONObject, C3756a2.f30386l);
        this.f30218n = m20226a(jSONObject, C3756a2.f30387m);
    }

    /* renamed from: a */
    public final String m20227a() {
        return this.f30205a;
    }

    /* renamed from: b */
    public final int m20228b() {
        return this.f30212h;
    }

    /* renamed from: c */
    public final boolean m20229c() {
        return this.f30208d;
    }

    /* renamed from: d */
    public final int m20230d() {
        return this.f30209e;
    }

    /* renamed from: e */
    public final String m20231e() {
        return this.f30211g;
    }

    /* renamed from: f */
    public final int m20232f() {
        return this.f30214j;
    }

    /* renamed from: g */
    public final int m20233g() {
        return this.f30213i;
    }

    /* renamed from: h */
    public final List<Integer> m20234h() {
        return this.f30218n;
    }

    /* renamed from: i */
    public final List<Integer> m20235i() {
        return this.f30216l;
    }

    /* renamed from: j */
    public final List<Integer> m20236j() {
        return this.f30215k;
    }

    /* renamed from: k */
    public final boolean m20237k() {
        return this.f30207c;
    }

    /* renamed from: l */
    public final boolean m20238l() {
        return this.f30206b;
    }

    /* renamed from: m */
    public final String m20239m() {
        return this.f30210f;
    }

    /* renamed from: n */
    public final List<Integer> m20240n() {
        return this.f30217m;
    }

    /* renamed from: a */
    private final List<Integer> m20226a(JSONObject jSONObject, String str) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            return C12994s00.f56619a;
        }
        C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29598w0, 10));
        C8700Ax0 it = m29598w0.iterator();
        while (it.f700c) {
            arrayList.add(Integer.valueOf(optJSONArray.getInt(it.nextInt())));
        }
        return arrayList;
    }
}
