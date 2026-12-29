package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nonagon.devicetier.DeviceTierManager;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcts implements zzcsz {
    private final DeviceTierManager zza;

    public zzcts(DeviceTierManager deviceTierManager) {
        this.zza = deviceTierManager;
    }

    @Override // com.google.android.gms.internal.ads.zzcsz
    public final void zza(JSONObject jSONObject) {
        DeviceTierManager.AdvertisedMemoryTier fromValue;
        DeviceTierManager.AvailableProcessorTier fromValue2;
        DeviceTierManager.AvailableMemoryTier fromValue3;
        if (jSONObject.has("AvailableMemoryTier") && (fromValue3 = DeviceTierManager.AvailableMemoryTier.fromValue(jSONObject.optInt("AvailableMemoryTier", -1))) != null) {
            this.zza.setAvailableMemoryTier(fromValue3);
        }
        if (jSONObject.has("AvailableProcessorTier") && (fromValue2 = DeviceTierManager.AvailableProcessorTier.fromValue(jSONObject.optInt("AvailableProcessorTier", -1))) != null) {
            this.zza.setAvailableProcessorTier(fromValue2);
        }
        if (!jSONObject.has("AdvertisedMemoryTier") || (fromValue = DeviceTierManager.AdvertisedMemoryTier.fromValue(jSONObject.optInt("AdvertisedMemoryTier", -1))) == null) {
            return;
        }
        this.zza.setAdvertisedMemoryTier(fromValue);
    }
}
