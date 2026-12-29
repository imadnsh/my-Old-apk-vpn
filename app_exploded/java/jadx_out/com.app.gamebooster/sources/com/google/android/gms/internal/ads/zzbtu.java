package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbtu implements zzbqs {
    final /* synthetic */ zzbub zza;
    private final zzbqs zzb;

    public zzbtu(zzbub zzbubVar, zzbqs zzbqsVar) {
        Objects.requireNonNull(zzbubVar);
        this.zza = zzbubVar;
        this.zzb = zzbqsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        this.zzb.zza(this.zza, map);
    }

    public final /* synthetic */ zzbqs zzb() {
        return this.zzb;
    }
}
