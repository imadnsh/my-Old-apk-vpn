package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.Handler;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3871p {

    /* renamed from: ﺙ */
    public static final String f30872 = StringFog.decrypt("RLoDXrZK10pggBdVplbESH66FF63\n", "ENNuO8U+tic=\n");

    /* renamed from: ﻏ */
    public final int f30873;

    /* renamed from: ﻐ */
    public long f30874;

    /* renamed from: ﻛ */
    public long f30875;

    /* renamed from: ｋ */
    public long f30876;

    /* renamed from: ﾇ */
    public long f30877;

    /* renamed from: ﾒ */
    public Boolean f30878 = null;

    public C3871p(int i) {
        this.f30873 = i;
        AbstractC4622 m20895 = AbstractC4622.m20895();
        C3868o c3868o = new C3868o(this);
        C4623 c4623 = (C4623) m20895;
        Handler handler = c4623.f33580;
        if (handler != null) {
            handler.post(new C4676(c4623, c3868o));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0085 A[Catch: JSONException -> 0x0096, TryCatch #0 {JSONException -> 0x0096, blocks: (B:2:0x0000, B:4:0x0012, B:7:0x003c, B:8:0x0078, B:10:0x0085, B:11:0x0090, B:15:0x005a), top: B:1:0x0000 }] */
    /* renamed from: ﾇ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m20556(org.json.JSONObject r11) {
        /*
            r10 = this;
            java.lang.String r0 = "Uo8r\n"
            java.lang.String r1 = "IeZPG2J5QH4=\n"
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r0, r1)     // Catch: org.json.JSONException -> L96
            r1 = 1
            int r0 = r11.optInt(r0, r1)     // Catch: org.json.JSONException -> L96
            int r2 = r10.f30873     // Catch: org.json.JSONException -> L96
            r3 = 0
            if (r0 == r2) goto L5a
            long r4 = r10.f30876     // Catch: org.json.JSONException -> L96
            long r6 = r10.f30877     // Catch: org.json.JSONException -> L96
            long r4 = r4 - r6
            java.lang.String r0 = "6OGy\n"
            java.lang.String r2 = "jJXBzx3DzTg=\n"
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r0, r2)     // Catch: org.json.JSONException -> L96
            long r6 = r11.optLong(r0)     // Catch: org.json.JSONException -> L96
            java.lang.String r0 = "Lxc=\n"
            java.lang.String r2 = "WmOPnbXEBzE=\n"
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r0, r2)     // Catch: org.json.JSONException -> L96
            long r8 = r11.optLong(r0)     // Catch: org.json.JSONException -> L96
            long r6 = r6 - r8
            long r4 = r4 - r6
            long r4 = java.lang.Math.abs(r4)     // Catch: org.json.JSONException -> L96
            r6 = 10
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 > 0) goto L3c
            goto L5a
        L3c:
            java.lang.String r0 = "xYYm\n"
            java.lang.String r1 = "ofJVL5FbRkQ=\n"
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r0, r1)     // Catch: org.json.JSONException -> L96
            long r0 = r11.optLong(r0)     // Catch: org.json.JSONException -> L96
            long r4 = r10.f30874     // Catch: org.json.JSONException -> L96
            long r0 = r0 + r4
            java.lang.String r2 = "XGvr\n"
            java.lang.String r4 = "KBiEMd7eXFE=\n"
            java.lang.String r2 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r2, r4)     // Catch: org.json.JSONException -> L96
            long r4 = r10.f30874     // Catch: org.json.JSONException -> L96
            r11.put(r2, r4)     // Catch: org.json.JSONException -> L96
            r2 = r3
            goto L78
        L5a:
            java.lang.String r0 = "2DI=\n"
            java.lang.String r2 = "rUZ1TTer0uA=\n"
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r0, r2)     // Catch: org.json.JSONException -> L96
            long r4 = r11.optLong(r0)     // Catch: org.json.JSONException -> L96
            long r6 = r10.f30875     // Catch: org.json.JSONException -> L96
            long r4 = r4 + r6
            java.lang.String r0 = "Q8pL\n"
            java.lang.String r2 = "Nr4k1DkJ+ew=\n"
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r0, r2)     // Catch: org.json.JSONException -> L96
            long r6 = r10.f30875     // Catch: org.json.JSONException -> L96
            r11.put(r0, r6)     // Catch: org.json.JSONException -> L96
            r2 = r1
            r0 = r4
        L78:
            java.lang.String r4 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4760.f34159     // Catch: org.json.JSONException -> L96
            r11.put(r4, r0)     // Catch: org.json.JSONException -> L96
            java.lang.Boolean r0 = r10.f30878     // Catch: org.json.JSONException -> L96
            boolean r0 = r0.booleanValue()     // Catch: org.json.JSONException -> L96
            if (r0 != 0) goto L90
            java.lang.String r0 = "h29/\n"
            java.lang.String r1 = "8xwMtVyJQfc=\n"
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r0, r1)     // Catch: org.json.JSONException -> L96
            r11.put(r0, r3)     // Catch: org.json.JSONException -> L96
        L90:
            r10.m20557(r11, r2)     // Catch: org.json.JSONException -> L96
            r10.m20558(r11, r2)     // Catch: org.json.JSONException -> L96
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.C3871p.m20556(org.json.JSONObject):void");
    }

    /* renamed from: ﾒ */
    public final boolean m20559(JSONObject jSONObject) {
        if (!jSONObject.has(StringFog.decrypt("VgR1\n", "I3AaxsxMtdk=\n")) && !jSONObject.has(StringFog.decrypt("D6eA\n", "e9Tvk2lTXcs=\n")) && this.f30878 != null) {
            try {
                m20556(jSONObject);
                return true;
            } catch (Exception e) {
                AbstractC4831.m21035(f30872, StringFog.decrypt("jmc4j7KEfR2ldiKSr8pnHqJ7LcCl0msKvw==\n", "yxVK4MCkDmQ=\n"), (Throwable) e, false);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0045 A[Catch: JSONException -> 0x0050, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0050, blocks: (B:2:0x0000, B:6:0x0012, B:8:0x0022, B:10:0x0045, B:16:0x002a, B:18:0x003a), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m20558(org.json.JSONObject r5, boolean r6) {
        /*
            r4 = this;
            java.lang.String r0 = "VzPxg3b6X+VT\n"
            java.lang.String r1 = "O1KC9yKVKoY=\n"
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r0, r1)     // Catch: org.json.JSONException -> L50
            org.json.JSONObject r5 = r5.optJSONObject(r0)     // Catch: org.json.JSONException -> L50
            if (r5 == 0) goto L50
            r0 = 0
            if (r6 == 0) goto L2a
            java.lang.String r6 = "/A==\n"
            java.lang.String r2 = "icX9cVeI7tc=\n"
            java.lang.String r6 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r6, r2)     // Catch: org.json.JSONException -> L50
            long r2 = r5.optLong(r6)     // Catch: org.json.JSONException -> L50
            int r6 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r6 <= 0) goto L42
            long r0 = r4.f30875     // Catch: org.json.JSONException -> L50
            long r2 = r2 + r0
            java.lang.Long r6 = java.lang.Long.valueOf(r2)     // Catch: org.json.JSONException -> L50
            goto L43
        L2a:
            java.lang.String r6 = "qw==\n"
            java.lang.String r2 = "38B1iOMK448=\n"
            java.lang.String r6 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r6, r2)     // Catch: org.json.JSONException -> L50
            long r2 = r5.optLong(r6)     // Catch: org.json.JSONException -> L50
            int r6 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r6 <= 0) goto L42
            long r0 = r4.f30874     // Catch: org.json.JSONException -> L50
            long r2 = r2 + r0
            java.lang.Long r6 = java.lang.Long.valueOf(r2)     // Catch: org.json.JSONException -> L50
            goto L43
        L42:
            r6 = 0
        L43:
            if (r6 == 0) goto L50
            java.lang.String r0 = "Tg==\n"
            java.lang.String r1 = "Or4WXlTSPRM=\n"
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r0, r1)     // Catch: org.json.JSONException -> L50
            r5.put(r0, r6)     // Catch: org.json.JSONException -> L50
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.C3871p.m20558(org.json.JSONObject, boolean):void");
    }

    /* renamed from: ﾇ */
    public final void m20557(JSONObject jSONObject, boolean z) {
        long optLong;
        long j;
        if (jSONObject.has(StringFog.decrypt("bKc2\n", "H9NFrmBWWRo=\n"))) {
            if (z) {
                optLong = jSONObject.optLong(StringFog.decrypt("4SqY\n", "kl/sRum39gU=\n"));
                j = this.f30875;
            } else {
                optLong = jSONObject.optLong(StringFog.decrypt("mD2o\n", "60nbItk6lpo=\n"));
                j = this.f30874;
            }
            try {
                jSONObject.put(StringFog.decrypt("xyoL\n", "tF54XyDVMUk=\n"), optLong + j);
            } catch (JSONException unused) {
            }
        }
    }
}
