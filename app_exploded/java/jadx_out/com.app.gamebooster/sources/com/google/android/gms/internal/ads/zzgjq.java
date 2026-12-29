package com.google.android.gms.internal.ads;

import android.util.Base64;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgjq {
    private final zzher zza;
    private final zzgjv zzb;
    private final Set zzc;
    private final String zzd;
    private final zzayj zze;
    private final zzgko zzf;
    private final zzgsw zzg;

    public zzgjq(zzher zzherVar, zzgjv zzgjvVar, zzgko zzgkoVar, zzggx zzggxVar, String str, zzayj zzayjVar, zzipu zzipuVar, zzipu zzipuVar2, zzipu zzipuVar3, zzgsw zzgswVar) {
        this.zza = zzherVar;
        this.zzb = zzgjvVar;
        this.zzd = str;
        this.zzf = zzgkoVar;
        this.zze = zzayjVar;
        this.zzg = zzgswVar;
        int ordinal = zzggxVar.ordinal();
        if (ordinal == 0) {
            this.zzc = ((zzipr) zzipuVar).zzb();
        } else if (ordinal == 1) {
            this.zzc = ((zzipr) zzipuVar2).zzb();
        } else {
            if (ordinal != 2) {
                throw new IllegalStateException();
            }
            this.zzc = ((zzipr) zzipuVar3).zzb();
        }
    }

    public final ListenableFuture zza() {
        if (!this.zzb.zzc()) {
            return zzheh.zza(Integer.toString(7));
        }
        if (!this.zzf.zzb()) {
            return zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgjp
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return zzgjq.this.zzb();
                }
            }, this.zza);
        }
        Set set = this.zzc;
        ArrayList arrayList = new ArrayList(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(this.zza.submit((zzglv) it.next()));
        }
        return zzheh.zzn(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzgjn
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzgjq.this.zzc();
            }
        }, zzhey.zza());
    }

    public final /* synthetic */ String zzb() {
        return this.zzb.zzg(16384, this.zzd);
    }

    public final /* synthetic */ String zzc() {
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.zzgjo
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzgjq.this.zzd();
            }
        };
        zzgsu zza = this.zzg.zza(101);
        try {
            zza.zza();
            Object call = callable.call();
            zza.zzc();
            return (String) call;
        } finally {
        }
    }

    public final /* synthetic */ String zzd() {
        zzazk zzazkVar = (zzazk) this.zze.zzbu();
        String str = this.zzd;
        zzgjv zzgjvVar = this.zzb;
        try {
            return Base64.encodeToString(((zzbae) zzgjvVar.zzf(zzazkVar.zzaN(), str).zzbu()).zzaN(), 11);
        } catch (IllegalArgumentException unused) {
            return zzgjvVar.zzg(4096, str);
        }
    }
}
