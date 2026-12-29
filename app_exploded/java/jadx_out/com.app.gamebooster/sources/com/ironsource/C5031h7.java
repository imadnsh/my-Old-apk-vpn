package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.metadata.C5173a;
import java.util.ArrayList;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.h7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5031h7 {

    /* renamed from: a */
    private final C5198na f35159a;

    public C5031h7(C5198na c5198na) {
        AbstractC10379bz0.m10865q(c5198na, "globalDataWriter");
        this.f35159a = c5198na;
    }

    /* renamed from: a */
    public final void m21875a(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "metaDataJson");
        if (jSONObject.has(C5173a.f36473j)) {
            try {
                Object remove = jSONObject.remove(C5173a.f36473j);
                AbstractC10379bz0.m10863o(remove, "null cannot be cast to non-null type java.util.ArrayList<*>");
                ArrayList arrayList = (ArrayList) remove;
                if (arrayList.isEmpty()) {
                    return;
                }
                Object obj = arrayList.get(0);
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.String");
                this.f35159a.m23141e((String) obj);
            } catch (ClassCastException e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error("got the following error " + e.getMessage());
            }
        }
    }
}
