package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzmw implements zzmo {
    public final zzxo zza;
    public int zzd;
    public boolean zze;
    public final List zzc = new ArrayList();
    public final Object zzb = new Object();

    public zzmw(zzxv zzxvVar, boolean z) {
        this.zza = new zzxo(zzxvVar, z);
    }

    @Override // com.google.android.gms.internal.ads.zzmo
    public final Object zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzmo
    public final zzbf zzb() {
        return this.zza.zzA();
    }

    public final void zzc(int i) {
        this.zzd = i;
        this.zze = false;
        this.zzc.clear();
    }
}
