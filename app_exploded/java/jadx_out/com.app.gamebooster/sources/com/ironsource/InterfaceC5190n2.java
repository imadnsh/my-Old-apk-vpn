package com.ironsource;

import com.ironsource.mediationsdk.demandOnly.InterfaceC5159p;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.n2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface InterfaceC5190n2 {

    /* renamed from: com.ironsource.n2$a */
    public static final class a implements InterfaceC5190n2 {

        /* renamed from: a */
        private final JSONObject f36670a;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // com.ironsource.InterfaceC5190n2
        /* renamed from: a */
        public InterfaceC5159p mo23092a(String str) {
            AbstractC10379bz0.m10865q(str, "instanceId");
            JSONObject jSONObject = this.f36670a;
            JSONObject optJSONObject = jSONObject != null ? jSONObject.optJSONObject(str) : null;
            String optString = optJSONObject != null ? optJSONObject.optString("plumbus") : null;
            return optString != null ? new InterfaceC5159p.a(optString) : new InterfaceC5159p.b();
        }

        public a(JSONObject jSONObject) {
            this.f36670a = jSONObject;
        }

        public /* synthetic */ a(JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? IronSourceNetworkBridge.jsonObjectInit() : jSONObject);
        }
    }

    /* renamed from: a */
    InterfaceC5159p mo23092a(String str);
}
