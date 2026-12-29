package com.google.android.gms.internal.ads;

import android.os.Binder;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzeio {
    private final zzher zza;
    private final zzeht zzb;
    private final zzioz zzc;

    public zzeio(zzher zzherVar, zzeht zzehtVar, zzioz zziozVar) {
        this.zza = zzherVar;
        this.zzb = zzehtVar;
        this.zzc = zziozVar;
    }

    private final ListenableFuture zzg(final zzcch zzcchVar, zzeie zzeieVar, final zzeie zzeieVar2, final zzhdo zzhdoVar) {
        ListenableFuture zzh;
        String str = zzcchVar.zzd;
        com.google.android.gms.ads.internal.zzt.zzc();
        if (com.google.android.gms.ads.internal.util.zzs.zzF(str)) {
            zzh = zzheh.zzc(new zzeic(1));
        } else {
            zzh = zzheh.zzh(zzeieVar.zza(zzcchVar), ExecutionException.class, zzein.zza, this.zza);
        }
        zzher zzherVar = this.zza;
        return (zzhdy) zzheh.zzh((zzhdy) zzheh.zzj((zzhdy) zzheh.zzj(zzhdy.zzw(zzh), zzeig.zza, zzherVar), zzhdoVar, zzherVar), zzeic.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeih
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzeio.this.zzc(zzeieVar2, zzcchVar, zzhdoVar, (zzeic) obj);
            }
        }, zzherVar);
    }

    public final ListenableFuture zza(final zzcch zzcchVar) {
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeii
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                String str = new String(zzhca.zza((InputStream) obj), StandardCharsets.UTF_8);
                zzcch zzcchVar2 = zzcch.this;
                zzcchVar2.zzj = str;
                return zzheh.zza(zzcchVar2);
            }
        };
        final zzeht zzehtVar = this.zzb;
        Objects.requireNonNull(zzehtVar);
        return zzg(zzcchVar, new zzeie() { // from class: com.google.android.gms.internal.ads.zzeif
            @Override // com.google.android.gms.internal.ads.zzeie
            public final /* synthetic */ ListenableFuture zza(zzcch zzcchVar2) {
                return zzeht.this.zza(zzcchVar2);
            }
        }, new zzeie() { // from class: com.google.android.gms.internal.ads.zzeij
            @Override // com.google.android.gms.internal.ads.zzeie
            public final /* synthetic */ ListenableFuture zza(zzcch zzcchVar2) {
                return zzeio.this.zzd(zzcchVar2);
            }
        }, zzhdoVar);
    }

    public final ListenableFuture zzb(zzcch zzcchVar) {
        return zzg(zzcchVar, new zzeie() { // from class: com.google.android.gms.internal.ads.zzeil
            @Override // com.google.android.gms.internal.ads.zzeie
            public final /* synthetic */ ListenableFuture zza(zzcch zzcchVar2) {
                return zzeio.this.zze(zzcchVar2);
            }
        }, new zzeie() { // from class: com.google.android.gms.internal.ads.zzeim
            @Override // com.google.android.gms.internal.ads.zzeie
            public final /* synthetic */ ListenableFuture zza(zzcch zzcchVar2) {
                return zzeio.this.zzf(zzcchVar2);
            }
        }, zzeik.zza);
    }

    public final /* synthetic */ ListenableFuture zzc(zzeie zzeieVar, zzcch zzcchVar, zzhdo zzhdoVar, zzeic zzeicVar) {
        return zzheh.zzj(zzeieVar.zza(zzcchVar), zzhdoVar, this.zza);
    }

    public final /* synthetic */ ListenableFuture zzd(zzcch zzcchVar) {
        return ((zzejt) this.zzc.zzb()).zzb(zzcchVar, Binder.getCallingUid());
    }

    public final /* synthetic */ ListenableFuture zze(zzcch zzcchVar) {
        return this.zzb.zzd(zzcchVar.zzh);
    }

    public final /* synthetic */ ListenableFuture zzf(zzcch zzcchVar) {
        return ((zzejt) this.zzc.zzb()).zzc(zzcchVar.zzh);
    }
}
