package com.ironsource;

import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Zb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3747Zb {

    /* renamed from: a */
    private final int f30341a;

    /* renamed from: b */
    private final int f30342b;

    /* renamed from: c */
    private final int f30343c;

    /* renamed from: d */
    private final boolean f30344d;

    public C3747Zb(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "applicationLogger");
        this.f30341a = jSONObject.optInt(C3766ac.f30452a, 3);
        this.f30342b = jSONObject.optInt(C3766ac.f30453b, 3);
        this.f30343c = jSONObject.optInt("console", 3);
        this.f30344d = jSONObject.optBoolean(C3766ac.f30455d, false);
    }

    /* renamed from: a */
    public final int m20354a() {
        return this.f30343c;
    }

    /* renamed from: b */
    public final int m20355b() {
        return this.f30342b;
    }

    /* renamed from: c */
    public final int m20356c() {
        return this.f30341a;
    }

    /* renamed from: d */
    public final boolean m20357d() {
        return this.f30344d;
    }
}
