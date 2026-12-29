package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbbs extends zzbag {
    public Long zza;
    public Long zzb;
    public Long zzc;

    public zzbbs() {
    }

    @Override // com.google.android.gms.internal.ads.zzbag
    public final HashMap zza() {
        HashMap hashMap = new HashMap();
        hashMap.put(0, this.zza);
        hashMap.put(1, this.zzb);
        hashMap.put(2, this.zzc);
        return hashMap;
    }

    public zzbbs(String str) {
        HashMap zzb = zzbag.zzb(str);
        if (zzb != null) {
            this.zza = (Long) zzb.get(0);
            this.zzb = (Long) zzb.get(1);
            this.zzc = (Long) zzb.get(2);
        }
    }
}
