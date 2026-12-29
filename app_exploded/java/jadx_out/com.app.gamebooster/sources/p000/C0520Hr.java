package p000;

import com.ironsource.C3597R5;
import com.ironsource.C5126m4;
import java.io.File;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.Response;
import okio.Buffer;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: Hr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0520Hr {

    /* renamed from: a */
    public final /* synthetic */ Response f6008a;

    /* renamed from: b */
    public final /* synthetic */ C0583Ir f6009b;

    /* renamed from: c */
    public final /* synthetic */ String f6010c;

    /* renamed from: d */
    public final /* synthetic */ File f6011d;

    /* renamed from: e */
    public final /* synthetic */ C0383Fr f6012e;

    /* renamed from: f */
    public final /* synthetic */ C0495HS f6013f;

    public C0520Hr(Response response, C0583Ir c0583Ir, String str, File file, C0383Fr c0383Fr, C0495HS c0495hs) {
        this.f6008a = response;
        this.f6009b = c0583Ir;
        this.f6010c = str;
        this.f6011d = file;
        this.f6012e = c0383Fr;
        this.f6013f = c0495hs;
    }

    /* renamed from: a */
    public final void m3324a(Map map, Buffer buffer, boolean z) {
        C0495HS c0495hs = this.f6013f;
        if (z) {
            int code = this.f6008a.getCode();
            if (map.containsKey("X-Http-Status")) {
                code = Integer.parseInt((String) map.getOrDefault("X-Http-Status", "0"));
            }
            C0583Ir.m3680a(this.f6009b, this.f6010c, code, Headers.INSTANCE.m36931deprecated_of((Map<String, String>) map), buffer, this.f6011d, this.f6012e, c0495hs);
            return;
        }
        if (map.containsKey("Content-Type") && AbstractC10379bz0.m10859k(map.get("Content-Type"), C3597R5.f29669M)) {
            try {
                JSONObject jSONObject = new JSONObject(buffer.readUtf8());
                c0495hs.m3164M(jSONObject.has("status") ? jSONObject.getString("status") : "Bundling", jSONObject.has("done") ? Integer.valueOf(jSONObject.getInt("done")) : null, jSONObject.has(C5126m4.i.f35975l) ? Integer.valueOf(jSONObject.getInt(C5126m4.i.f35975l)) : null);
            } catch (JSONException e) {
                AbstractC13498v50.m35062h("ReactNative", "Error parsing progress JSON. " + e);
            }
        }
    }
}
