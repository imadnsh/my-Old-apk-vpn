package com.ironsource.adqualitysdk.sdk;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.p016i.AbstractC4050;
import com.ironsource.adqualitysdk.sdk.p016i.AbstractC4074;
import com.ironsource.adqualitysdk.sdk.p016i.AbstractC4334;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

@Deprecated
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class ISAdQualityConfig {

    /* renamed from: ﮌ */
    public final HashMap f30462;

    /* renamed from: ﮐ */
    public final ISAdQualityDeviceIdType f30463;

    /* renamed from: ﱟ */
    public final boolean f30464;

    /* renamed from: ﱡ */
    public final boolean f30465;

    /* renamed from: ﺙ */
    public final String f30466;

    /* renamed from: ﻏ */
    public final ISAdQualityLogLevel f30467;

    /* renamed from: ﻐ */
    public final HashSet f30468;

    /* renamed from: ﻛ */
    public final boolean f30469;

    /* renamed from: ｋ */
    public final boolean f30470;

    /* renamed from: ﾇ */
    public final boolean f30471;

    /* renamed from: ﾒ */
    public final String f30472;

    public ISAdQualityConfig(String str, boolean z, boolean z2, boolean z3, ISAdQualityLogLevel iSAdQualityLogLevel, HashSet hashSet, String str2, boolean z4, boolean z5, ISAdQualityDeviceIdType iSAdQualityDeviceIdType, HashMap hashMap) {
        this.f30472 = str;
        this.f30471 = z;
        this.f30470 = z2;
        this.f30469 = z3;
        this.f30467 = iSAdQualityLogLevel;
        this.f30468 = hashSet;
        this.f30466 = str2;
        this.f30465 = z4;
        this.f30464 = z5;
        this.f30463 = iSAdQualityDeviceIdType;
        this.f30462 = hashMap;
    }

    @Deprecated
    public static ISAdQualityConfig merge(ISAdQualityConfig iSAdQualityConfig, ISAdQualityConfig iSAdQualityConfig2) {
        Builder builder = new Builder();
        if (iSAdQualityConfig.f30471) {
            builder.setUserId(iSAdQualityConfig.f30472);
        } else if (iSAdQualityConfig2.f30471) {
            builder.setUserId(iSAdQualityConfig2.f30472);
        }
        if (iSAdQualityConfig.f30469) {
            builder.setTestMode(iSAdQualityConfig.f30470);
        } else if (iSAdQualityConfig2.f30469) {
            builder.setTestMode(iSAdQualityConfig2.f30470);
        }
        if (iSAdQualityConfig.f30464) {
            builder.setCoppa(iSAdQualityConfig.f30465);
        } else if (iSAdQualityConfig2.f30464) {
            builder.setCoppa(iSAdQualityConfig2.f30465);
        }
        ISAdQualityLogLevel iSAdQualityLogLevel = iSAdQualityConfig.f30467;
        if (iSAdQualityLogLevel == null) {
            iSAdQualityLogLevel = iSAdQualityConfig2.f30467;
        }
        builder.setLogLevel(iSAdQualityLogLevel);
        Iterator it = iSAdQualityConfig.f30468.iterator();
        while (it.hasNext()) {
            builder.addAdQualityInitListener((ISAdQualityInitListener) it.next());
        }
        Iterator it2 = iSAdQualityConfig2.f30468.iterator();
        while (it2.hasNext()) {
            builder.addAdQualityInitListener((ISAdQualityInitListener) it2.next());
        }
        String str = iSAdQualityConfig.f30466;
        if (str != null) {
            builder.setInitializationSource(str);
        } else {
            String str2 = iSAdQualityConfig2.f30466;
            if (str2 != null) {
                builder.setInitializationSource(str2);
            }
        }
        ISAdQualityDeviceIdType iSAdQualityDeviceIdType = iSAdQualityConfig.f30463;
        if (iSAdQualityDeviceIdType == null) {
            iSAdQualityDeviceIdType = iSAdQualityConfig2.f30463;
        }
        builder.setDeviceIdType(iSAdQualityDeviceIdType);
        HashMap hashMap = new HashMap(iSAdQualityConfig2.f30462);
        hashMap.putAll(iSAdQualityConfig.f30462);
        for (Map.Entry entry : hashMap.entrySet()) {
            builder.setMetaData((String) entry.getKey(), (String) entry.getValue());
        }
        return builder.build();
    }

    @Deprecated
    public Set<ISAdQualityInitListener> getAdQualityInitListeners() {
        return this.f30468;
    }

    @Deprecated
    public boolean getCoppa() {
        return this.f30465;
    }

    @Deprecated
    public ISAdQualityDeviceIdType getDeviceIdType() {
        return this.f30463;
    }

    @Deprecated
    public String getInitializationSource() {
        return this.f30466;
    }

    @Deprecated
    public ISAdQualityLogLevel getLogLevel() {
        return this.f30467;
    }

    @Deprecated
    public Map<String, String> getMetaData() {
        return this.f30462;
    }

    @Deprecated
    public String getUserId() {
        return this.f30472;
    }

    @Deprecated
    public boolean isTestMode() {
        return this.f30470;
    }

    @Deprecated
    public boolean isUserIdSet() {
        return this.f30471;
    }

    @Deprecated
    public static class Builder {

        /* renamed from: ﾒ */
        public String f30483 = null;

        /* renamed from: ﾇ */
        public boolean f30482 = false;

        /* renamed from: ｋ */
        public boolean f30481 = false;

        /* renamed from: ﻛ */
        public boolean f30480 = false;

        /* renamed from: ﻐ */
        public ISAdQualityLogLevel f30479 = ISAdQualityLogLevel.INFO;

        /* renamed from: ﻏ */
        public final HashSet f30478 = new HashSet();

        /* renamed from: ﺙ */
        public String f30477 = null;

        /* renamed from: ﱡ */
        public boolean f30476 = false;

        /* renamed from: ﱟ */
        public boolean f30475 = false;

        /* renamed from: ﮐ */
        public ISAdQualityDeviceIdType f30474 = ISAdQualityDeviceIdType.NONE;

        /* renamed from: ﮌ */
        public final HashMap f30473 = new HashMap();

        @Deprecated
        public Builder() {
        }

        @Deprecated
        public Builder addAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            this.f30478.add(iSAdQualityInitListener);
            return this;
        }

        @Deprecated
        public ISAdQualityConfig build() {
            return new ISAdQualityConfig(this.f30483, this.f30482, this.f30481, this.f30480, this.f30479, this.f30478, this.f30477, this.f30476, this.f30475, this.f30474, this.f30473);
        }

        @Deprecated
        public Builder removeAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            this.f30478.remove(iSAdQualityInitListener);
            return this;
        }

        @Deprecated
        public Builder setAdQualityInitListener(ISAdQualityInitListener iSAdQualityInitListener) {
            return addAdQualityInitListener(iSAdQualityInitListener);
        }

        @Deprecated
        public Builder setCoppa(boolean z) {
            this.f30476 = z;
            this.f30475 = true;
            return this;
        }

        @Deprecated
        public Builder setDeviceIdType(ISAdQualityDeviceIdType iSAdQualityDeviceIdType) {
            this.f30474 = iSAdQualityDeviceIdType;
            return this;
        }

        @Deprecated
        public Builder setInitializationSource(String str) {
            if (AbstractC4334.m20742(str, 20)) {
                this.f30477 = str;
                return this;
            }
            AbstractC4050.m20620("ISAdQualityConfig", "setInitializationSource( " + str + " ) init source must have length of 1-20");
            return this;
        }

        @Deprecated
        public Builder setLogLevel(ISAdQualityLogLevel iSAdQualityLogLevel) {
            this.f30479 = iSAdQualityLogLevel;
            return this;
        }

        @Deprecated
        public Builder setMetaData(JSONObject jSONObject) {
            if (jSONObject != null) {
                for (int i = 0; i < jSONObject.names().length(); i++) {
                    try {
                        String string = jSONObject.names().getString(i);
                        Object opt = jSONObject.opt(string);
                        if (opt instanceof String) {
                            setMetaData(string, (String) opt);
                        } else {
                            AbstractC4050.m20620("ISAdQualityConfig", "setMetaData( " + string + " , " + opt + " ) value must be a string");
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            return this;
        }

        @Deprecated
        public Builder setTestMode(boolean z) {
            this.f30481 = z;
            this.f30480 = true;
            return this;
        }

        @Deprecated
        public Builder setUserId(String str) {
            this.f30483 = str;
            this.f30482 = true;
            return this;
        }

        @Deprecated
        public Builder setMetaData(String str, String str2) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    if (!AbstractC4074.f31731.contains(str)) {
                        if (AbstractC4074.m20646(this.f30473, str)) {
                            AbstractC4050.m20620("ISAdQualityConfig", "setMetaData( " + str + " , " + str2 + " ) limited to 5 meta data values. Ignoring meta data value.");
                            return this;
                        }
                        if (!AbstractC4334.m20742(str, 64) || !AbstractC4334.m20742(str2, 64)) {
                            AbstractC4050.m20620("ISAdQualityConfig", "setMetaData( " + str + " , " + str2 + " ) the length of both the key and the value should be between 1 and 64 characters.");
                            return this;
                        }
                    }
                    this.f30473.put(str, str2);
                }
            } catch (Exception unused) {
            }
            return this;
        }
    }
}
