package com.google.android.gms.ads.nonagon.signalgeneration;

import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzcau;
import com.google.android.gms.internal.ads.zzhed;
import java.util.List;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzaa implements zzhed {
    final /* synthetic */ zzcau zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzap zzc;

    public zzaa(zzap zzapVar, zzcau zzcauVar, boolean z) {
        this.zza = zzcauVar;
        this.zzb = z;
        Objects.requireNonNull(zzapVar);
        this.zzc = zzapVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        try {
            zzcau zzcauVar = this.zza;
            String message = th.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 16);
            sb.append("Internal error: ");
            sb.append(message);
            zzcauVar.zzf(sb.toString());
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Uri zzY;
        List<Uri> list = (List) obj;
        try {
            zzap zzapVar = this.zzc;
            zzapVar.zzv(list);
            this.zza.zze(list);
            if (!zzapVar.zzC() && !this.zzb) {
                return;
            }
            for (Uri uri : list) {
                if (zzapVar.zzc(uri)) {
                    zzY = zzap.zzY(uri, zzapVar.zzL(), "1");
                    zzapVar.zzA().zzb(zzY.toString(), null, null, null);
                } else {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziJ)).booleanValue()) {
                        zzapVar.zzA().zzb(uri.toString(), null, null, null);
                    }
                }
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
        }
    }
}
