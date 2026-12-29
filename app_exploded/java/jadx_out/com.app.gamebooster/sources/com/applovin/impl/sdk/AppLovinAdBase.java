package com.applovin.impl.sdk;

import android.graphics.Color;
import com.applovin.impl.AbstractC2627k4;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2648m5;
import com.applovin.impl.InterfaceC2617j4;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AppLovinAdBase implements InterfaceC2617j4 {
    protected final JSONObject adObject;
    private final long createdAtMillis;
    protected final JSONObject fullResponse;
    protected final C2782l sdk;
    protected final C2648m5 synchronizedAdObject;
    protected final C2648m5 synchronizedFullResponse;
    protected final Object adObjectLock = new Object();
    protected final Object fullResponseLock = new Object();

    public AppLovinAdBase(JSONObject jSONObject, JSONObject jSONObject2, C2782l c2782l) {
        if (jSONObject == null) {
            throw new IllegalArgumentException("No ad object specified");
        }
        if (jSONObject2 == null) {
            throw new IllegalArgumentException("No response specified");
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.sdk = c2782l;
        if (((Boolean) c2782l.m14652a(C2548c5.f23501J6)).booleanValue()) {
            this.synchronizedAdObject = new C2648m5(jSONObject);
            this.synchronizedFullResponse = new C2648m5(jSONObject2);
            this.adObject = null;
            this.fullResponse = null;
        } else {
            this.adObject = jSONObject;
            this.fullResponse = jSONObject2;
            this.synchronizedAdObject = null;
            this.synchronizedFullResponse = null;
        }
        this.createdAtMillis = System.currentTimeMillis();
    }

    public boolean containsKeyForAdObject(String str) {
        boolean has;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return c2648m5.m13027a(str);
        }
        synchronized (this.adObjectLock) {
            has = this.adObject.has(str);
        }
        return has;
    }

    public String getAdDomain() {
        return getStringFromFullResponse("adomain", "");
    }

    @Override // com.applovin.impl.InterfaceC2617j4
    public abstract /* synthetic */ AbstractC2627k4 getAdEventTracker();

    public abstract long getAdIdNumber();

    public boolean getBooleanFromAdObject(String str, Boolean bool) {
        boolean booleanValue;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return c2648m5.m13017a(str, bool).booleanValue();
        }
        synchronized (this.adObjectLock) {
            booleanValue = JsonUtils.getBoolean(this.adObject, str, bool).booleanValue();
        }
        return booleanValue;
    }

    public boolean getBooleanFromFullResponse(String str, boolean z) {
        boolean booleanValue;
        C2648m5 c2648m5 = this.synchronizedFullResponse;
        if (c2648m5 != null) {
            return c2648m5.m13017a(str, Boolean.valueOf(z)).booleanValue();
        }
        synchronized (this.fullResponseLock) {
            booleanValue = JsonUtils.getBoolean(this.fullResponse, str, Boolean.valueOf(z)).booleanValue();
        }
        return booleanValue;
    }

    public String getClCode() {
        String stringFromAdObject = getStringFromAdObject("clcode", "");
        return StringUtils.isValidString(stringFromAdObject) ? stringFromAdObject : getStringFromFullResponse("clcode", "");
    }

    public int getColorFromAdObject(String str, int i) {
        String stringFromAdObject = getStringFromAdObject(str, null);
        return StringUtils.isValidString(stringFromAdObject) ? Color.parseColor(stringFromAdObject) : i;
    }

    public long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    public String getDspId() {
        return getStringFromFullResponse("dsp_id", "");
    }

    public String getDspName() {
        return getStringFromFullResponse("dsp_name", "");
    }

    public long getFetchLatencyMillis() {
        return getLongFromFullResponse("ad_fetch_latency_millis", -1L);
    }

    public long getFetchResponseSize() {
        return getLongFromFullResponse("ad_fetch_response_size", -1L);
    }

    public float getFloatFromAdObject(String str, float f) {
        float f2;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return c2648m5.m13014a(str, f);
        }
        synchronized (this.adObjectLock) {
            f2 = JsonUtils.getFloat(this.adObject, str, f);
        }
        return f2;
    }

    public int getIntFromAdObject(String str, int i) {
        int i2;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return c2648m5.m13015a(str, i);
        }
        synchronized (this.adObjectLock) {
            i2 = JsonUtils.getInt(this.adObject, str, i);
        }
        return i2;
    }

    public List<Integer> getIntegerListFromAdObject(String str, List<Integer> list) {
        List<Integer> integerList;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return c2648m5.m13020a(str, (List) list);
        }
        synchronized (this.adObjectLock) {
            integerList = JsonUtils.getIntegerList(this.adObject, str, list);
        }
        return integerList;
    }

    public JSONArray getJsonArrayFromAdObject(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return c2648m5.m13021a(str, jSONArray);
        }
        synchronized (this.adObjectLock) {
            jSONArray2 = JsonUtils.getJSONArray(this.adObject, str, jSONArray);
        }
        return jSONArray2;
    }

    public JSONObject getJsonObjectFromAdObject(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return c2648m5.m13023a(str, jSONObject);
        }
        synchronized (this.adObjectLock) {
            jSONObject2 = JsonUtils.getJSONObject(this.adObject, str, jSONObject);
        }
        return jSONObject2;
    }

    public long getLongFromAdObject(String str, long j) {
        long j2;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return c2648m5.m13016a(str, j);
        }
        synchronized (this.adObjectLock) {
            j2 = JsonUtils.getLong(this.adObject, str, j);
        }
        return j2;
    }

    public long getLongFromFullResponse(String str, long j) {
        long j2;
        C2648m5 c2648m5 = this.synchronizedFullResponse;
        if (c2648m5 != null) {
            return c2648m5.m13016a(str, j);
        }
        synchronized (this.fullResponseLock) {
            j2 = JsonUtils.getLong(this.fullResponse, str, j);
        }
        return j2;
    }

    @Override // com.applovin.impl.InterfaceC2617j4
    public abstract /* synthetic */ String getOpenMeasurementContentUrl();

    @Override // com.applovin.impl.InterfaceC2617j4
    public abstract /* synthetic */ String getOpenMeasurementCustomReferenceData();

    @Override // com.applovin.impl.InterfaceC2617j4
    public abstract /* synthetic */ List getOpenMeasurementVerificationScriptResources();

    public C2782l getSdk() {
        return this.sdk;
    }

    public String getStringFromAdObject(String str, String str2) {
        String string;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return c2648m5.m13019a(str, str2);
        }
        synchronized (this.adObjectLock) {
            string = JsonUtils.getString(this.adObject, str, str2);
        }
        return string;
    }

    public String getStringFromFullResponse(String str, String str2) {
        String string;
        C2648m5 c2648m5 = this.synchronizedFullResponse;
        if (c2648m5 != null) {
            return c2648m5.m13019a(str, str2);
        }
        synchronized (this.fullResponseLock) {
            string = JsonUtils.getString(this.fullResponse, str, str2);
        }
        return string;
    }

    public List<String> getStringListFromAdObject(String str, List<String> list) {
        List<String> stringList;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return c2648m5.m13029b(str, list);
        }
        synchronized (this.adObjectLock) {
            stringList = JsonUtils.getStringList(this.adObject, str, list);
        }
        return stringList;
    }

    @Override // com.applovin.impl.InterfaceC2617j4
    public abstract /* synthetic */ boolean isOpenMeasurementEnabled();
}
