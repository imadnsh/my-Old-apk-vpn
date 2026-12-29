package com.safedk.android.analytics.events;

import android.os.Build;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.events.base.StatsEventWithBundle;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.Serializable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class CrashEvent extends StatsEventWithBundle implements Serializable {

    /* renamed from: a */
    protected static final String f40712a = "is_caught";

    /* renamed from: b */
    protected static final String f40713b = "is_emulator";

    /* renamed from: c */
    protected static final String f40714c = "is_debug";

    /* renamed from: d */
    protected static final String f40715d = "generic";

    /* renamed from: e */
    public static final String f40716e = "report";

    /* renamed from: f */
    public static final String f40717f = "events";

    /* renamed from: g */
    public static final String f40718g = "sdk_versions_map";

    /* renamed from: h */
    public static final String f40719h = "sdk_key";

    /* renamed from: j */
    private static final String f40720j = "CrashEvent";
    private static final long serialVersionUID = 0;

    public CrashEvent(JSONObject report) {
        super(null, StatsCollector.EventType.crash, report);
    }

    public CrashEvent(String sdk, StatsCollector.EventType eventType, JSONObject report) {
        super(sdk, eventType, report);
    }

    @Override // com.safedk.android.analytics.events.base.StatsEventWithBundle
    /* renamed from: f */
    public JSONObject mo26611f() throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put(f40716e, jSONObject2);
        JSONArray jSONArray = new JSONArray();
        jSONObject2.put("events", jSONArray);
        JSONObject mo26611f = super.mo26611f();
        mo26611f.put(StatsEvent.f40761z, mo26601a().toString());
        mo26611f.put("timestamp", this.f40766G);
        mo26611f.put(f40712a, mo26610c());
        mo26611f.put(f40713b, Build.FINGERPRINT.contains(f40715d));
        mo26611f.put(f40714c, SafeDK.getInstance().m25142o());
        String str = JsonUtils.EMPTY_JSON;
        JSONObject m25106R = SafeDK.getInstance().m25106R();
        if (m25106R != null) {
            str = m25106R.toString();
            Logger.m26788d(f40720j, "sdkVersionsJSON=", m25106R.toString());
        } else {
            Logger.m26788d(f40720j, "sdkVersionsJSON is null");
        }
        mo26611f.put(f40718g, str);
        jSONArray.put(mo26611f);
        jSONObject2.put("metadata", C5672n.m26966a(SafeDK.getInstance().m25150x().m26658b()));
        jSONObject.put("sdk_key", SafeDK.getInstance().m25150x().m26657a());
        return jSONObject;
    }

    /* renamed from: c */
    protected boolean mo26610c() {
        return false;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /* renamed from: a */
    public StatsCollector.EventType mo26601a() {
        return StatsCollector.EventType.crash;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /* renamed from: b */
    public String mo26604b() {
        return "";
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /* renamed from: a */
    public void mo26602a(StatsEvent statsEvent) {
    }
}
