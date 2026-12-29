package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC8207tz;
import p000.C10987fk0;
import p000.C8700Ax0;
import p000.C8754Bx0;

/* renamed from: com.ironsource.O8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3547O8 {

    /* renamed from: a */
    public static final C3547O8 f29510a = new C3547O8();

    private C3547O8() {
    }

    /* renamed from: a */
    public static final String m19237a() {
        Object opt;
        JSONObject optJSONObject = SDKUtils.getControllerConfigAsJSONObject().optJSONObject(C5126m4.a.f35762c);
        if (optJSONObject == null || (opt = optJSONObject.opt(C3597R5.f29667K)) == null || !(opt instanceof JSONArray)) {
            return null;
        }
        JSONArray jSONArray = (JSONArray) opt;
        C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        C8700Ax0 it = m29598w0.iterator();
        while (it.f700c) {
            Object opt2 = jSONArray.opt(it.nextInt());
            if (opt2 != null) {
                arrayList.add(opt2);
            }
        }
        return AbstractC8207tz.m34802X0(arrayList, ",", null, null, null, 62);
    }
}
