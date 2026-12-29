package p000;

import android.os.Bundle;
import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigInfo;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigValue;
import com.unity3d.ads.BuildConfig;
import com.unity3d.services.core.p020di.ServiceProvider;
import java.util.HashMap;
import java.util.Map;

/* renamed from: dj2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10660dj2 extends AbstractC0595J2 {
    /* renamed from: m */
    public static HashMap m28866m(String str) {
        HashMap hashMap = new HashMap();
        FirebaseRemoteConfigInfo info = FirebaseRemoteConfig.getInstance(FirebaseApp.getInstance(str)).getInfo();
        FirebaseRemoteConfigSettings configSettings = info.getConfigSettings();
        Map<String, FirebaseRemoteConfigValue> all = FirebaseRemoteConfig.getInstance(FirebaseApp.getInstance(str)).getAll();
        HashMap hashMap2 = new HashMap(all.size());
        for (Map.Entry<String, FirebaseRemoteConfigValue> entry : all.entrySet()) {
            String key = entry.getKey();
            FirebaseRemoteConfigValue value = entry.getValue();
            Bundle bundle = new Bundle(2);
            bundle.putString("value", value.asString());
            int source = value.getSource();
            if (source == 1) {
                bundle.putString("source", BuildConfig.FLAVOR);
            } else if (source != 2) {
                bundle.putString("source", "static");
            } else {
                bundle.putString("source", ServiceProvider.NAMED_REMOTE);
            }
            hashMap2.put(key, bundle);
        }
        hashMap.put(AdaptyCustomAssetTypeAdapterFactory.VALUES, hashMap2);
        hashMap.put("lastFetchTime", Long.valueOf(info.getFetchTimeMillis()));
        int lastFetchStatus = info.getLastFetchStatus();
        hashMap.put("lastFetchStatus", lastFetchStatus != -1 ? lastFetchStatus != 0 ? lastFetchStatus != 1 ? lastFetchStatus != 2 ? "unknown" : "throttled" : "failure" : "no_fetch_yet" : "success");
        hashMap.put("minimumFetchInterval", Long.valueOf(configSettings.getMinimumFetchIntervalInSeconds()));
        hashMap.put("fetchTimeout", Long.valueOf(configSettings.getFetchTimeoutInSeconds()));
        return hashMap;
    }
}
