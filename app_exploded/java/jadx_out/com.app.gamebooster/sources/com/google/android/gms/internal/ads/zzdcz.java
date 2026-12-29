package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzdcz extends IHsdpPrewarmServiceCallback.Stub {
    final /* synthetic */ String zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzdda zzc;

    public zzdcz(zzdda zzddaVar, String str, long j) {
        this.zza = str;
        this.zzb = j;
        Objects.requireNonNull(zzddaVar);
        this.zzc = zzddaVar;
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback
    public final void onError(Bundle bundle) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoR)).booleanValue()) {
            this.zzc.zzd(this.zza, this.zzb, "0", bundle);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback
    public final void onPrewarmCompleted(Bundle bundle) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoR)).booleanValue()) {
            this.zzc.zzd(this.zza, this.zzb, "1", bundle);
        }
    }
}
