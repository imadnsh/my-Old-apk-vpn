package com.ironsource.mediationsdk.adunit.adapter.utility;

import com.ironsource.C3315Ba;
import com.ironsource.mediationsdk.C5175o;
import com.ironsource.mediationsdk.IronSource;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AdData {
    private final Map<String, Object> mAdUnitData;
    private final Map<String, Object> mConfiguration;
    private final String mServerData;

    public AdData(String str, Map<String, Object> map, Map<String, Object> map2) {
        this.mServerData = str;
        this.mConfiguration = map;
        this.mAdUnitData = map2;
    }

    public static AdData createAdDataForNetworkAdapter(JSONObject jSONObject, IronSource.EnumC5137a enumC5137a, String str) {
        return createAdDataForNetworkAdapter(jSONObject, enumC5137a, str, null);
    }

    public Map<String, Object> getAdUnitData() {
        return this.mAdUnitData;
    }

    public Boolean getBoolean(String str) {
        return (Boolean) this.mConfiguration.get(str);
    }

    public Map<String, Object> getConfiguration() {
        return this.mConfiguration;
    }

    public Integer getInt(String str) {
        return (Integer) this.mConfiguration.get(str);
    }

    public String getServerData() {
        return this.mServerData;
    }

    public String getString(String str) {
        return (String) this.mConfiguration.get(str);
    }

    public static AdData createAdDataForNetworkAdapter(JSONObject jSONObject, IronSource.EnumC5137a enumC5137a, String str, C5175o c5175o) {
        HashMap hashMap = new HashMap();
        hashMap.put("adUnit", enumC5137a);
        if (str != null) {
            hashMap.put("userId", str);
        }
        if (c5175o != null) {
            hashMap.put("bannerSize", c5175o.getSize());
        }
        return new AdData(null, C3315Ba.m17840a(jSONObject), hashMap);
    }
}
