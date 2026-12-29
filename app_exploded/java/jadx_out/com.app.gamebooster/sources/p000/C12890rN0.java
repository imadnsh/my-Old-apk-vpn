package p000;

import com.ironsource.C5216o9;
import java.text.DecimalFormat;
import org.json.JSONObject;

/* renamed from: rN0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12890rN0 {

    /* renamed from: a */
    public final JSONObject f56099a;

    /* renamed from: b */
    public final DecimalFormat f56100b;

    public C12890rN0(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "allData");
        this.f56099a = jSONObject;
        this.f56100b = new DecimalFormat("#.#####");
    }

    /* renamed from: a */
    public final String m33807a() {
        String optString = this.f56099a.optString("auctionId", "");
        AbstractC10379bz0.m10862n(optString);
        if (optString.length() > 0) {
            return optString;
        }
        return null;
    }

    /* renamed from: b */
    public final Double m33808b() {
        double optDouble = this.f56099a.optDouble("revenue");
        Double valueOf = Double.valueOf(optDouble);
        if (Double.isNaN(optDouble)) {
            return null;
        }
        return valueOf;
    }

    public final String toString() {
        String m33807a = m33807a();
        JSONObject jSONObject = this.f56099a;
        String optString = jSONObject.optString(C5216o9.f36908g, "");
        AbstractC10379bz0.m10862n(optString);
        if (optString.length() <= 0) {
            optString = null;
        }
        String optString2 = jSONObject.optString("mediationAdUnitId", "");
        AbstractC10379bz0.m10862n(optString2);
        if (optString2.length() <= 0) {
            optString2 = null;
        }
        String optString3 = jSONObject.optString(C5216o9.f36907f, "");
        AbstractC10379bz0.m10862n(optString3);
        if (optString3.length() <= 0) {
            optString3 = null;
        }
        String optString4 = jSONObject.optString(C5216o9.f36910i, "");
        AbstractC10379bz0.m10862n(optString4);
        if (optString4.length() <= 0) {
            optString4 = null;
        }
        String optString5 = jSONObject.optString(C5216o9.f36911j, "");
        AbstractC10379bz0.m10862n(optString5);
        if (optString5.length() <= 0) {
            optString5 = null;
        }
        String optString6 = jSONObject.optString(C5216o9.f36912k, "");
        AbstractC10379bz0.m10862n(optString6);
        if (optString6.length() <= 0) {
            optString6 = null;
        }
        String optString7 = jSONObject.optString("placement", "");
        AbstractC10379bz0.m10862n(optString7);
        if (optString7.length() <= 0) {
            optString7 = null;
        }
        String optString8 = jSONObject.optString(C5216o9.f36914m, "");
        AbstractC10379bz0.m10862n(optString8);
        if (optString8.length() <= 0) {
            optString8 = null;
        }
        String optString9 = jSONObject.optString("instanceName", "");
        AbstractC10379bz0.m10862n(optString9);
        if (optString9.length() <= 0) {
            optString9 = null;
        }
        String optString10 = jSONObject.optString("instanceId", "");
        AbstractC10379bz0.m10862n(optString10);
        if (optString10.length() <= 0) {
            optString10 = null;
        }
        String format = m33808b() == null ? null : this.f56100b.format(m33808b());
        String optString11 = jSONObject.optString("precision", "");
        AbstractC10379bz0.m10862n(optString11);
        if (optString11.length() <= 0) {
            optString11 = null;
        }
        String optString12 = jSONObject.optString(C5216o9.f36919r, "");
        AbstractC10379bz0.m10862n(optString12);
        String str = optString12.length() > 0 ? optString12 : null;
        String optString13 = jSONObject.optString(C5216o9.f36920s, "");
        AbstractC10379bz0.m10862n(optString13);
        if (optString13.length() <= 0) {
            optString13 = null;
        }
        String str2 = optString13;
        StringBuilder m34593k = AbstractC13186t92.m34593k("auctionId: '", m33807a, "', mediationAdUnitName: '", optString, "', mediationAdUnitId: '");
        AbstractC8323vk.m35210u(m34593k, optString2, "', adFormat: '", optString3, "', country: '");
        AbstractC8323vk.m35210u(m34593k, optString4, "', ab: '", optString5, "', segmentName: '");
        AbstractC8323vk.m35210u(m34593k, optString6, "', placement: '", optString7, "', adNetwork: '");
        AbstractC8323vk.m35210u(m34593k, optString8, "', instanceName: '", optString9, "', instanceId: '");
        AbstractC8323vk.m35210u(m34593k, optString10, "', revenue: ", format, ", precision: '");
        AbstractC8323vk.m35210u(m34593k, optString11, "', encryptedCPM: '", str, "', creativeId: '");
        return AbstractC0804Lz.m4595l(str2, "'", m34593k);
    }
}
