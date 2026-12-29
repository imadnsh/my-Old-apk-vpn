package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzefw {
    private final zzher zza;
    private final zzher zzb;
    private final zzehg zzc;
    private final zzioz zzd;

    public zzefw(zzher zzherVar, zzher zzherVar2, zzehg zzehgVar, zzioz zziozVar) {
        this.zza = zzherVar;
        this.zzb = zzherVar2;
        this.zzc = zzehgVar;
        this.zzd = zziozVar;
    }

    public final ListenableFuture zza(final zzcch zzcchVar) {
        ListenableFuture zzh;
        String str = zzcchVar.zzd;
        com.google.android.gms.ads.internal.zzt.zzc();
        if (com.google.android.gms.ads.internal.util.zzs.zzF(str)) {
            zzh = zzheh.zzc(new zzeic(1));
        } else {
            zzh = zzheh.zzh(this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzefv
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return zzefw.this.zzb(zzcchVar);
                }
            }), ExecutionException.class, zzefs.zza, this.zzb);
        }
        final int callingUid = Binder.getCallingUid();
        return zzheh.zzh(zzh, zzeic.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeft
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzefw.this.zzc(zzcchVar, callingUid, (zzeic) obj);
            }
        }, this.zzb);
    }

    public final /* synthetic */ zzeid zzb(zzcch zzcchVar) {
        return (zzeid) this.zzc.zza(zzcchVar).get(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgQ)).intValue(), TimeUnit.SECONDS);
    }

    public final /* synthetic */ ListenableFuture zzc(final zzcch zzcchVar, int i, zzeic zzeicVar) {
        Bundle bundle;
        if (zzcchVar != null && (bundle = zzcchVar.zzm) != null) {
            bundle.putBoolean("ls", true);
        }
        return zzheh.zzj(((zzejt) this.zzd.zzb()).zza(zzcchVar, i), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzefu
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzheh.zza(new zzeid((InputStream) obj, zzcch.this));
            }
        }, this.zzb);
    }
}
