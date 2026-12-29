package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbrd extends IHsdpServiceCallback.Stub {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbrg zzb;

    public zzbrd(zzbrg zzbrgVar, String str) {
        this.zza = str;
        Objects.requireNonNull(zzbrgVar);
        this.zzb = zzbrgVar;
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback
    public final void onDismissed(Bundle bundle) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoR)).booleanValue()) {
            this.zzb.zzg("hsdp_on_dismissed", this.zza, bundle);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback
    public final void onError(Bundle bundle) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoR)).booleanValue()) {
            this.zzb.zzg("hsdp_on_error", this.zza, bundle);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback
    public final void onShown(Bundle bundle) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoR)).booleanValue()) {
            this.zzb.zzg("hsdp_on_shown", this.zza, bundle);
        }
    }
}
