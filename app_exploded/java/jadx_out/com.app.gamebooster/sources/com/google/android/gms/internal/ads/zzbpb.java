package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbpb extends zzbog {
    final /* synthetic */ zzbpd zza;

    public /* synthetic */ zzbpb(zzbpd zzbpdVar, byte[] bArr) {
        Objects.requireNonNull(zzbpdVar);
        this.zza = zzbpdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzboh
    public final void zze(zzbnx zzbnxVar, String str) {
        zzbpd zzbpdVar = this.zza;
        if (zzbpdVar.zzd() == null) {
            return;
        }
        zzbpdVar.zzd().zzc(zzbpdVar.zze(zzbnxVar), str);
    }
}
