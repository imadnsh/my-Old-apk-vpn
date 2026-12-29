package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzecq implements zzecf {
    private final long zza;
    private final zzeuv zzb;

    public zzecq(long j, Context context, zzecj zzecjVar, zzcoo zzcooVar, String str) {
        this.zza = j;
        zzfjv zzn = zzcooVar.zzn();
        zzn.zzd(context);
        zzn.zzb(new com.google.android.gms.ads.internal.client.zzr());
        zzn.zzc(str);
        zzeuv zza = zzn.zza().zza();
        this.zzb = zza;
        zza.zzg(new zzecp(this, zzecjVar));
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final void zza(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        this.zzb.zzd(zzmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final void zzb() {
        this.zzb.zzQ(ObjectWrapper.wrap(null));
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final void zzc() {
        this.zzb.zzb();
    }

    public final /* synthetic */ long zzd() {
        return this.zza;
    }
}
