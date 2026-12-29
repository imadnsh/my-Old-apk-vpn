package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;

/* renamed from: com.ironsource.W */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface InterfaceC3681W {

    /* renamed from: com.ironsource.W$a */
    public static final class a implements InterfaceC3681W {

        /* renamed from: a */
        private final JSONObject f30082a;

        /* renamed from: b */
        private final InterfaceC3564P7 f30083b;

        public a(JSONObject jSONObject, InterfaceC3564P7 interfaceC3564P7) {
            AbstractC10379bz0.m10865q(jSONObject, "applicationConfig");
            AbstractC10379bz0.m10865q(interfaceC3564P7, "epService");
            this.f30082a = jSONObject;
            this.f30083b = interfaceC3564P7;
        }

        @Override // com.ironsource.InterfaceC3681W
        /* renamed from: a */
        public String mo19998a() {
            String mo18078a = this.f30083b.mo18078a();
            if (AbstractC13814x12.m35599K0(mo18078a)) {
                mo18078a = null;
            }
            if (mo18078a != null) {
                return mo18078a;
            }
            String optString = this.f30082a.optString("controllerUrl");
            AbstractC10379bz0.m10862n(optString);
            String str = AbstractC13814x12.m35599K0(optString) ? null : optString;
            return str == null ? "" : str;
        }

        @Override // com.ironsource.InterfaceC3681W
        /* renamed from: b */
        public JSONObject mo19999b() {
            JSONObject optJSONObject = this.f30082a.optJSONObject("controllerConfig");
            return optJSONObject == null ? IronSourceNetworkBridge.jsonObjectInit() : optJSONObject;
        }

        @Override // com.ironsource.InterfaceC3681W
        /* renamed from: c */
        public int mo20000c() {
            int optInt = this.f30082a.optInt("debugMode", 0);
            if (this.f30082a.optBoolean(b.f30088e, false)) {
                return 3;
            }
            return optInt;
        }
    }

    /* renamed from: com.ironsource.W$b */
    public static final class b {

        /* renamed from: a */
        public static final b f30084a = new b();

        /* renamed from: b */
        public static final String f30085b = "controllerUrl";

        /* renamed from: c */
        public static final String f30086c = "controllerConfig";

        /* renamed from: d */
        public static final String f30087d = "debugMode";

        /* renamed from: e */
        public static final String f30088e = "adptDebugMode";

        private b() {
        }
    }

    /* renamed from: a */
    String mo19998a();

    /* renamed from: b */
    JSONObject mo19999b();

    /* renamed from: c */
    int mo20000c();
}
