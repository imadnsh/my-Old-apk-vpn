package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;

/* renamed from: com.ironsource.Y3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3721Y3 implements InterfaceC5068j6 {

    /* renamed from: a */
    private final JSONObject f30219a;

    /* renamed from: com.ironsource.Y3$a */
    public static final class a {

        /* renamed from: a */
        public static final a f30220a = new a();

        /* renamed from: b */
        public static final boolean f30221b = false;

        /* renamed from: c */
        public static final String f30222c = "curlError";

        private a() {
        }
    }

    public C3721Y3(JSONObject jSONObject) {
        this.f30219a = jSONObject == null ? IronSourceNetworkBridge.jsonObjectInit() : jSONObject;
    }

    @Override // com.ironsource.InterfaceC5068j6
    /* renamed from: b */
    public boolean mo20242b() {
        return this.f30219a.optBoolean("enabled", false);
    }

    /* renamed from: d */
    public final boolean m20243d() {
        return this.f30219a.optBoolean("closeActivity", true);
    }

    /* renamed from: e */
    public final boolean m20244e() {
        return this.f30219a.optBoolean("reportController", true);
    }
}
