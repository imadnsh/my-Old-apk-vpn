package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.metadata.C5173a;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;

/* renamed from: com.ironsource.m7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5129m7 implements InterfaceC5050i7 {

    /* renamed from: a */
    private final JSONObject f36085a;

    /* renamed from: com.ironsource.m7$a */
    public static final class a {

        /* renamed from: b */
        public static final boolean f36087b = false;

        /* renamed from: d */
        public static final int f36089d = 24;

        /* renamed from: a */
        public static final a f36086a = new a();

        /* renamed from: c */
        private static final int f36088c = EnumC5195n7.f36692c.m23116c();

        private a() {
        }

        /* renamed from: a */
        public final int m22414a() {
            return f36088c;
        }
    }

    public C5129m7(JSONObject jSONObject) {
        this.f36085a = jSONObject == null ? IronSourceNetworkBridge.jsonObjectInit() : jSONObject;
    }

    @Override // com.ironsource.InterfaceC5050i7
    /* renamed from: a */
    public long mo22017a() {
        return this.f36085a.optInt("timeout", 24) * 1000;
    }

    @Override // com.ironsource.InterfaceC5068j6
    /* renamed from: b */
    public boolean mo20242b() {
        return this.f36085a.optBoolean(C5173a.f36474k, false);
    }

    @Override // com.ironsource.InterfaceC5050i7
    /* renamed from: c */
    public EnumC5195n7 mo22018c() {
        return EnumC5195n7.f36691b.m23117a(this.f36085a.optInt(C5126m4.f.f35843e, a.f36086a.m22414a()));
    }
}
