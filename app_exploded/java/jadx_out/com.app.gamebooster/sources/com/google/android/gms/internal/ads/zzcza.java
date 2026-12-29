package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcza implements zzczb {
    private final Map zza;

    public zzcza(Map map) {
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzczb
    public final zzend zza(int i, String str) {
        return (zzend) this.zza.get(str);
    }
}
