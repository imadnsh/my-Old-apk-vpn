package com.ironsource.sdk.controller;

import com.ironsource.C3327C4;
import com.ironsource.C3721Y3;
import com.ironsource.C3739Z3;
import com.ironsource.C4957dc;
import com.ironsource.C5126m4;
import com.ironsource.C5129m7;
import com.ironsource.C5352tf;
import com.ironsource.InterfaceC3349D8;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class FeaturesManager {

    /* renamed from: d */
    private static volatile FeaturesManager f37320d = null;

    /* renamed from: e */
    private static final String f37321e = "debugMode";

    /* renamed from: a */
    private Map<String, ?> f37322a;

    /* renamed from: b */
    private final ArrayList<String> f37323b = new C5301a();

    /* renamed from: c */
    private InterfaceC3349D8 f37324c = C4957dc.m21521o0().mo20266t();

    /* renamed from: com.ironsource.sdk.controller.FeaturesManager$a */
    public class C5301a extends ArrayList<String> {
        public C5301a() {
            add(C5126m4.d.f35824f);
            add(C5126m4.d.f35823e);
            add(C5126m4.d.f35825g);
            add(C5126m4.d.f35826h);
            add(C5126m4.d.f35827i);
            add(C5126m4.d.f35828j);
            add(C5126m4.d.f35829k);
            add(C5126m4.d.f35830l);
            add(C5126m4.d.f35831m);
        }
    }

    private FeaturesManager() {
        if (f37320d != null) {
            throw new RuntimeException("Use getInstance() method to get the single instance of this class.");
        }
        this.f37322a = new HashMap();
    }

    public static FeaturesManager getInstance() {
        if (f37320d == null) {
            synchronized (FeaturesManager.class) {
                try {
                    if (f37320d == null) {
                        f37320d = new FeaturesManager();
                    }
                } finally {
                }
            }
        }
        return f37320d;
    }

    /* renamed from: a */
    public ArrayList<String> m23742a() {
        return new ArrayList<>(this.f37323b);
    }

    public JSONObject getDataManagerConfig() {
        JSONObject networkConfiguration = SDKUtils.getNetworkConfiguration();
        return networkConfiguration.has(C5126m4.a.f35763d) ? networkConfiguration.optJSONObject(C5126m4.a.f35763d) : IronSourceNetworkBridge.jsonObjectInit();
    }

    public int getDebugMode() {
        Integer num = 0;
        try {
            if (this.f37322a.containsKey("debugMode")) {
                num = (Integer) this.f37322a.get("debugMode");
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public C3721Y3 getFeatureFlagCatchUrlError() {
        return new C3721Y3(SDKUtils.getNetworkConfiguration().optJSONObject(C3721Y3.a.f30222c));
    }

    public C3739Z3 getFeatureFlagClickCheck() {
        return new C3739Z3(SDKUtils.getNetworkConfiguration());
    }

    public C5129m7 getFeatureFlagHealthCheck() {
        JSONObject mo18112a = this.f37324c.mo18112a(C5126m4.a.f35777r);
        return mo18112a != null ? new C5129m7(mo18112a) : new C5129m7(null);
    }

    public boolean getFeatureFlagLoadControllerAndPlayerFromBundle() {
        return SDKUtils.getNetworkFeatureConfiguration().optBoolean(C5126m4.a.f35782w, false);
    }

    public int getInitRecoverTrials() {
        JSONObject optJSONObject = SDKUtils.getNetworkConfiguration().optJSONObject("init");
        if (optJSONObject != null) {
            return optJSONObject.optInt(C5126m4.a.f35764e, 0);
        }
        return 0;
    }

    public C5352tf getSessionHistoryConfig() {
        JSONObject networkConfiguration = SDKUtils.getNetworkConfiguration();
        return new C5352tf(networkConfiguration.has(C5126m4.a.f35778s) ? networkConfiguration.optJSONObject(C5126m4.a.f35778s) : IronSourceNetworkBridge.jsonObjectInit());
    }

    public boolean getStopUseOnResumeAndPause() {
        return Boolean.TRUE.equals(this.f37324c.mo18114c(C5126m4.a.f35780u));
    }

    public void updateDebugConfigurations(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.f37322a = map;
    }
}
