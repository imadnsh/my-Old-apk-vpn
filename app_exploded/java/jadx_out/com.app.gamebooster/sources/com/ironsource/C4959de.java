package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.ironsource.de */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C4959de {

    /* renamed from: b */
    private static C4959de f34898b;

    /* renamed from: a */
    private final ConcurrentHashMap<String, NetworkSettings> f34899a = new ConcurrentHashMap<>();

    private C4959de() {
    }

    /* renamed from: c */
    public static synchronized C4959de m21538c() {
        C4959de c4959de;
        synchronized (C4959de.class) {
            try {
                if (f34898b == null) {
                    f34898b = new C4959de();
                }
                c4959de = f34898b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4959de;
    }

    /* renamed from: a */
    public void m21541a(NetworkSettings networkSettings) {
        if (networkSettings == null || TextUtils.isEmpty(networkSettings.getProviderName())) {
            return;
        }
        this.f34899a.put(networkSettings.getProviderName(), networkSettings);
    }

    /* renamed from: b */
    public NetworkSettings m21543b(String str) {
        NetworkSettings networkSettings = this.f34899a.get(str);
        if (networkSettings != null) {
            return networkSettings;
        }
        NetworkSettings networkSettings2 = new NetworkSettings(str);
        m21541a(networkSettings2);
        return networkSettings2;
    }

    /* renamed from: d */
    public ConcurrentHashMap<String, NetworkSettings> m21546d() {
        return this.f34899a;
    }

    /* renamed from: a */
    public void m21540a() {
        this.f34899a.clear();
    }

    /* renamed from: c */
    public NetworkSettings m21545c(String str) {
        for (NetworkSettings networkSettings : this.f34899a.values()) {
            if ("IronSource".equals(networkSettings.getProviderTypeForReflection()) && str.equalsIgnoreCase(networkSettings.getSubProviderId())) {
                return networkSettings;
            }
        }
        return new NetworkSettings(str);
    }

    /* renamed from: a */
    public HashSet<String> m21539a(String str, String str2) {
        HashSet<String> hashSet = new HashSet<>();
        try {
            for (NetworkSettings networkSettings : this.f34899a.values()) {
                if (networkSettings.getProviderTypeForReflection().equals(str)) {
                    if (networkSettings.getRewardedVideoSettings() != null && networkSettings.getRewardedVideoSettings().length() > 0 && !TextUtils.isEmpty(networkSettings.getRewardedVideoSettings().optString(str2))) {
                        hashSet.add(networkSettings.getRewardedVideoSettings().optString(str2));
                    }
                    if (networkSettings.getInterstitialSettings() != null && networkSettings.getInterstitialSettings().length() > 0 && !TextUtils.isEmpty(networkSettings.getInterstitialSettings().optString(str2))) {
                        hashSet.add(networkSettings.getInterstitialSettings().optString(str2));
                    }
                    if (networkSettings.getBannerSettings() != null && networkSettings.getBannerSettings().length() > 0 && !TextUtils.isEmpty(networkSettings.getBannerSettings().optString(str2))) {
                        hashSet.add(networkSettings.getBannerSettings().optString(str2));
                    }
                    if (networkSettings.getNativeAdSettings() != null && networkSettings.getNativeAdSettings().length() > 0 && !TextUtils.isEmpty(networkSettings.getNativeAdSettings().optString(str2))) {
                        hashSet.add(networkSettings.getNativeAdSettings().optString(str2));
                    }
                }
            }
            return hashSet;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return hashSet;
        }
    }

    /* renamed from: b */
    public void m21544b() {
        for (NetworkSettings networkSettings : this.f34899a.values()) {
            if (networkSettings.isMultipleInstances() && !TextUtils.isEmpty(networkSettings.getProviderTypeForReflection())) {
                NetworkSettings m21543b = m21543b(networkSettings.getProviderDefaultInstance());
                networkSettings.setApplicationSettings(IronSourceUtils.m23042b(networkSettings.getApplicationSettings(), m21543b.getApplicationSettings()));
                networkSettings.setInterstitialSettings(IronSourceUtils.m23042b(networkSettings.getInterstitialSettings(), m21543b.getInterstitialSettings()));
                networkSettings.setRewardedVideoSettings(IronSourceUtils.m23042b(networkSettings.getRewardedVideoSettings(), m21543b.getRewardedVideoSettings()));
                networkSettings.setBannerSettings(IronSourceUtils.m23042b(networkSettings.getBannerSettings(), m21543b.getBannerSettings()));
                networkSettings.setNativeAdSettings(IronSourceUtils.m23042b(networkSettings.getNativeAdSettings(), m21543b.getNativeAdSettings()));
            }
        }
    }

    /* renamed from: a */
    public boolean m21542a(String str) {
        return this.f34899a.containsKey(str);
    }
}
