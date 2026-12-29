package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzeol extends zzbxs {
    final /* synthetic */ zzeom zza;
    private final zzeng zzb;

    public /* synthetic */ zzeol(zzeom zzeomVar, zzeng zzengVar, byte[] bArr) {
        Objects.requireNonNull(zzeomVar);
        this.zza = zzeomVar;
        this.zzb = zzengVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbxt
    public final void zze(IObjectWrapper iObjectWrapper) throws RemoteException {
        this.zza.zzd((View) ObjectWrapper.unwrap(iObjectWrapper));
        ((zzeos) this.zzb.zzc).zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbxt
    public final void zzf(String str) throws RemoteException {
        ((zzeos) this.zzb.zzc).zzw(0, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbxt
    public final void zzg(com.google.android.gms.ads.internal.client.zze zzeVar) throws RemoteException {
        ((zzeos) this.zzb.zzc).zzx(zzeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbxt
    public final void zzh(zzbwp zzbwpVar) throws RemoteException {
        this.zza.zze(zzbwpVar);
        ((zzeos) this.zzb.zzc).zzj();
    }
}
