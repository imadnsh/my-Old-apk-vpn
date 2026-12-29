package com.safedk.android.analytics.events.base;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.internal.C5649b;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistableBase;
import com.safedk.android.utils.SdksMapping;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class StatsEvent extends PersistableBase implements Comparable<StatsEvent> {

    /* renamed from: A */
    public static final String f40754A = "timestamp";

    /* renamed from: B */
    public static final String f40755B = "application";

    /* renamed from: a */
    private static final String f40756a = "StatsEvent";

    /* renamed from: ax */
    protected static final String f40757ax = "sdk";
    private static final long serialVersionUID = 0;

    /* renamed from: w */
    protected static final String f40758w = "sdk_version";

    /* renamed from: x */
    public static final String f40759x = "sdk_uuid";

    /* renamed from: y */
    protected static final String f40760y = "isBackground";

    /* renamed from: z */
    public static final String f40761z = "event_type";

    /* renamed from: C */
    protected String f40762C;

    /* renamed from: D */
    protected String f40763D;

    /* renamed from: E */
    protected StatsCollector.EventType f40764E;

    /* renamed from: F */
    protected boolean f40765F;

    /* renamed from: G */
    protected long f40766G;

    /* renamed from: H */
    protected int f40767H;

    /* renamed from: I */
    protected boolean f40768I;

    /* renamed from: J */
    protected boolean f40769J;

    /* renamed from: K */
    String f40770K;

    /* renamed from: az */
    protected transient boolean f40771az;

    /* renamed from: a */
    public abstract StatsCollector.EventType mo26601a();

    /* renamed from: a */
    public abstract void mo26602a(StatsEvent statsEvent);

    /* renamed from: b */
    public abstract String mo26604b();

    public StatsEvent() {
        this.f40768I = true;
        this.f40769J = false;
        this.f40770K = null;
        this.f40771az = false;
    }

    public StatsEvent(String sdk, StatsCollector.EventType eventType) {
        this.f40768I = true;
        this.f40769J = false;
        this.f40770K = null;
        this.f40771az = false;
        this.f40764E = eventType;
        this.f40762C = sdk;
        this.f40765F = C5649b.getInstance().isInBackground();
        this.f40766G = C5672n.m26980b(System.currentTimeMillis());
        this.f40767H = SafeDK.m25087l();
        this.f40770K = SdksMapping.getSdkUUIDByPackage(sdk);
        if (this.f40770K == null) {
            Logger.m26788d(f40756a, "sdk_null_check StatsEvent sdk = ", sdk);
        }
        Logger.m26788d(f40756a, "StatsEvent ctor sdk=", sdk);
    }

    /* renamed from: j */
    public boolean m26636j() {
        return this.f40771az;
    }

    /* renamed from: a */
    public void m26631a(boolean z) {
        this.f40771az = z;
    }

    /* renamed from: k */
    public String m26637k() {
        return this.f40762C;
    }

    /* renamed from: l */
    public long m26638l() {
        return this.f40766G;
    }

    /* renamed from: a */
    public void m26630a(long j) {
        this.f40766G = j;
    }

    /* renamed from: d */
    public Bundle mo26606d() {
        String str;
        Bundle bundle = new Bundle();
        if (this.f40762C != null && this.f40770K == null) {
            this.f40770K = SdksMapping.getSdkUUIDByPackage(this.f40762C);
            if (this.f40770K == null) {
                this.f40770K = this.f40762C;
            }
        }
        if (this.f40770K != null) {
            bundle.putString("sdk_uuid", this.f40770K);
        }
        if (this.f40770K != null && this.f40763D == null && (str = SdksMapping.getAllSdkVersionsMap().get(this.f40770K)) != null) {
            bundle.putString("sdk_version", str);
        }
        bundle.putString(f40761z, mo26601a().toString());
        bundle.putLong("timestamp", this.f40766G);
        if (!TextUtils.isEmpty(this.f40763D)) {
            bundle.putString("sdk_version", this.f40763D);
        }
        return bundle;
    }

    /* renamed from: b */
    public void m26632b(StatsEvent statsEvent) {
        if (mo26601a() == statsEvent.mo26601a()) {
            this.f40768I |= statsEvent.f40768I;
            mo26602a(statsEvent);
        } else {
            Logger.m26790e(f40756a, "Cannot aggregate events of different types");
        }
    }

    /* renamed from: m */
    protected long m26639m() {
        return C5672n.m26992c(this.f40766G);
    }

    /* renamed from: a_ */
    public boolean mo26618a_() {
        return this.f40768I;
    }

    /* renamed from: b */
    public void m26633b(boolean z) {
        this.f40768I = z;
    }

    /* renamed from: n */
    public boolean m26640n() {
        return this.f40769J;
    }

    /* renamed from: c */
    public void m26635c(boolean z) {
        this.f40769J = z;
    }

    /* renamed from: e */
    public Set<String> mo26607e() {
        return null;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(StatsEvent statsEvent) {
        if (statsEvent == null) {
            throw new NullPointerException();
        }
        if (this.f40766G == statsEvent.f40766G) {
            return 0;
        }
        if (this.f40766G < statsEvent.f40766G) {
            return -1;
        }
        return 1;
    }

    public String toString() {
        return mo26606d().toString();
    }

    /* renamed from: a */
    public Bundle mo26600a(Bundle bundle) {
        return bundle;
    }

    @Override // com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sdk", this.f40762C);
        jSONObject.put("sdkVersion", this.f40763D);
        jSONObject.put("type", this.f40764E != null ? this.f40764E.name() : null);
        jSONObject.put(f40760y, this.f40765F);
        jSONObject.put("timestamp", this.f40766G);
        jSONObject.put("appVersionCode", this.f40767H);
        jSONObject.put("isMature", this.f40768I);
        jSONObject.put("isNextSession", this.f40769J);
        jSONObject.put("sdkUid", this.f40770K);
        jSONObject.put("isFirstSession", this.f40771az);
        return jSONObject;
    }

    @Override // com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            this.f40762C = jSONObject.optString("sdk", "");
            this.f40763D = jSONObject.optString("sdkVersion", "");
            this.f40764E = StatsCollector.EventType.valueOf(jSONObject.optString("type", ""));
            this.f40765F = jSONObject.optBoolean(f40760y, false);
            this.f40766G = jSONObject.optLong("timestamp", 0L);
            this.f40767H = jSONObject.optInt("appVersionCode", 0);
            this.f40768I = jSONObject.optBoolean("isMature", true);
            this.f40769J = jSONObject.optBoolean("isNextSession", false);
            this.f40770K = jSONObject.optString("sdkUid", "");
            this.f40771az = jSONObject.optBoolean("isFirstSession", false);
        }
    }
}
