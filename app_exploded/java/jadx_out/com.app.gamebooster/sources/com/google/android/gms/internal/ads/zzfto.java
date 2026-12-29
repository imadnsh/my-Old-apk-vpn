package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfto {
    private final com.google.android.gms.ads.internal.util.client.zzx zza;
    private final com.google.android.gms.ads.internal.util.client.zzu zzb;
    private final zzhes zzc;
    private final zzftp zzd;
    private final zzcol zze;

    public zzfto(com.google.android.gms.ads.internal.util.client.zzx zzxVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, zzhes zzhesVar, zzftp zzftpVar, zzcol zzcolVar) {
        this.zza = zzxVar;
        this.zzb = zzuVar;
        this.zzc = zzhesVar;
        this.zzd = zzftpVar;
        this.zze = zzcolVar;
    }

    private final ListenableFuture zze(final String str, final long j, final int i) {
        final String str2;
        com.google.android.gms.ads.internal.util.client.zzx zzxVar = this.zza;
        if (i > zzxVar.zza()) {
            zzftp zzftpVar = this.zzd;
            if (zzftpVar == null || !zzxVar.zzd()) {
                return zzheh.zza(com.google.android.gms.ads.internal.util.client.zzt.RETRIABLE_FAILURE);
            }
            zzftpVar.zza(str, "", 2);
            return zzheh.zza(com.google.android.gms.ads.internal.util.client.zzt.BUFFERED);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkd)).booleanValue()) {
            Uri parse = Uri.parse(str);
            String encodedQuery = parse.getEncodedQuery();
            Uri.Builder clearQuery = parse.buildUpon().clearQuery();
            clearQuery.appendQueryParameter("pa", Integer.toString(i));
            String valueOf = String.valueOf(clearQuery.build());
            str2 = GD0.m2530l(valueOf, C5126m4.j.f36035c, new StringBuilder(valueOf.length() + 1 + String.valueOf(encodedQuery).length()), encodedQuery);
        } else {
            str2 = str;
        }
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzftn
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzfto.this.zzb(i, j, str, (com.google.android.gms.ads.internal.util.client.zzt) obj);
            }
        };
        if (j == 0) {
            zzhes zzhesVar = this.zzc;
            return zzheh.zzj(zzhesVar.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzftm
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return zzfto.this.zzd(str2);
                }
            }), zzhdoVar, zzhesVar);
        }
        zzhes zzhesVar2 = this.zzc;
        return zzheh.zzj(zzhesVar2.schedule(new Callable() { // from class: com.google.android.gms.internal.ads.zzftl
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzfto.this.zzc(str2);
            }
        }, j, TimeUnit.MILLISECONDS), zzhdoVar, zzhesVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzf, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final com.google.android.gms.ads.internal.util.client.zzt zzd(String str) {
        zzcol zzcolVar;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkv)).booleanValue() || (zzcolVar = this.zze) == null || (!com.google.android.gms.ads.internal.zzt.zzc().zzh(str) && !com.google.android.gms.ads.internal.zzt.zzc().zzi(str))) {
            return this.zzb.zzc(str, null);
        }
        String zzb = zzcolVar.zzb();
        HashMap hashMap = new HashMap();
        if (zzb != null) {
            hashMap.put((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkw), zzb);
        }
        return this.zzb.zzc(str, hashMap);
    }

    public final ListenableFuture zza(String str) {
        if (str != null) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzg)).booleanValue() || !str.isEmpty()) {
                try {
                    return zze(str, 0L, 1);
                } catch (NullPointerException | RejectedExecutionException unused) {
                    return zzheh.zza(com.google.android.gms.ads.internal.util.client.zzt.PERMANENT_FAILURE);
                }
            }
        }
        return zzheh.zza(com.google.android.gms.ads.internal.util.client.zzt.PERMANENT_FAILURE);
    }

    public final /* synthetic */ ListenableFuture zzb(int i, long j, String str, com.google.android.gms.ads.internal.util.client.zzt zztVar) {
        if (zztVar != com.google.android.gms.ads.internal.util.client.zzt.RETRIABLE_FAILURE) {
            return zzheh.zza(zztVar);
        }
        com.google.android.gms.ads.internal.util.client.zzx zzxVar = this.zza;
        long zzb = zzxVar.zzb();
        if (i != 1) {
            zzb = (long) (zzxVar.zzc() * j);
        }
        return zze(str, zzb, i + 1);
    }
}
