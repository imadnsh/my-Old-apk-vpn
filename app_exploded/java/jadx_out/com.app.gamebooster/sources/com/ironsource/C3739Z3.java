package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;

/* renamed from: com.ironsource.Z3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3739Z3 implements InterfaceC5068j6 {

    /* renamed from: a */
    private final JSONObject f30320a;

    /* renamed from: com.ironsource.Z3$a */
    public static final class a {

        /* renamed from: a */
        public static final a f30321a = new a();

        /* renamed from: b */
        public static final boolean f30322b = false;

        private a() {
        }
    }

    public C3739Z3(JSONObject jSONObject) {
        this.f30320a = jSONObject == null ? IronSourceNetworkBridge.jsonObjectInit() : jSONObject;
    }

    @Override // com.ironsource.InterfaceC5068j6
    /* renamed from: b */
    public boolean mo20242b() {
        return this.f30320a.optBoolean("clickCheck", false);
    }
}
