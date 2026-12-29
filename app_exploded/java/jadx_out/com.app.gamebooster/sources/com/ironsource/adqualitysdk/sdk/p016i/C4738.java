package com.ironsource.adqualitysdk.sdk.p016i;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.כֿ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4738 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4662 f34052;

    /* renamed from: ｋ */
    public final /* synthetic */ JSONObject f34053;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f34054;

    public C4738(C4662 c4662, String str, JSONObject jSONObject) {
        this.f34052 = c4662;
        this.f34054 = str;
        this.f34053 = jSONObject;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4662 c4662 = this.f34052;
        String str = this.f34054;
        JSONObject jSONObject = this.f34053;
        c4662.getClass();
        Iterator it = new HashSet(c4662.f33707).iterator();
        while (it.hasNext()) {
            JSONObject mo20714 = ((InterfaceC4379) it.next()).mo20714(str, jSONObject);
            if (mo20714 != null) {
                AbstractC4666.m20965(jSONObject, mo20714, false);
            }
        }
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            String str2 = AbstractC4760.f34164;
            jsonObjectInit.put(str2, jSONObject.remove(str2));
            String str3 = AbstractC4760.f34118;
            jsonObjectInit.put(str3, jSONObject.remove(str3));
        } catch (JSONException unused) {
        }
        c4662.f33708.m20859(str, jSONObject, jsonObjectInit, new C4707(c4662, str));
    }
}
