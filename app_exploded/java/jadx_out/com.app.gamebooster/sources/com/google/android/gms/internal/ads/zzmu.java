package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzmu implements zzye, zzut {
    final /* synthetic */ zzmz zza;
    private final zzmw zzb;

    public zzmu(zzmz zzmzVar, zzmw zzmwVar) {
        Objects.requireNonNull(zzmzVar);
        this.zza = zzmzVar;
        this.zzb = zzmwVar;
    }

    private final Pair zzf(int i, zzxt zzxtVar) {
        zzxt zzxtVar2;
        zzxt zzxtVar3 = null;
        if (zzxtVar != null) {
            zzmw zzmwVar = this.zzb;
            int i2 = 0;
            while (true) {
                List list = zzmwVar.zzc;
                if (i2 >= list.size()) {
                    zzxtVar2 = null;
                    break;
                }
                if (((zzxt) list.get(i2)).zzd == zzxtVar.zzd) {
                    Object obj = zzxtVar.zza;
                    Object obj2 = zzmwVar.zzb;
                    int i3 = zzng.zzb;
                    zzxtVar2 = zzxtVar.zza(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (zzxtVar2 == null) {
                return null;
            }
            zzxtVar3 = zzxtVar2;
        }
        return Pair.create(Integer.valueOf(this.zzb.zzd), zzxtVar3);
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzai(int i, zzxt zzxtVar, final zzxk zzxkVar, final zzxp zzxpVar, final int i2) {
        final Pair zzf = zzf(0, zzxtVar);
        if (zzf != null) {
            zzmz zzmzVar = this.zza;
            zzmzVar.zzk().zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzmt
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = zzf;
                    zzmu.this.zza.zzj().zzai(((Integer) pair.first).intValue(), (zzxt) pair.second, zzxkVar, zzxpVar, i2);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzaj(int i, zzxt zzxtVar, final zzxk zzxkVar, final zzxp zzxpVar) {
        final Pair zzf = zzf(0, zzxtVar);
        if (zzf != null) {
            zzmz zzmzVar = this.zza;
            zzmzVar.zzk().zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzmp
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = zzf;
                    zzmu.this.zza.zzj().zzaj(((Integer) pair.first).intValue(), (zzxt) pair.second, zzxkVar, zzxpVar);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzak(int i, zzxt zzxtVar, final zzxk zzxkVar, final zzxp zzxpVar) {
        final Pair zzf = zzf(0, zzxtVar);
        if (zzf != null) {
            zzmz zzmzVar = this.zza;
            zzmzVar.zzk().zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzmq
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = zzf;
                    zzmu.this.zza.zzj().zzak(((Integer) pair.first).intValue(), (zzxt) pair.second, zzxkVar, zzxpVar);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzal(int i, zzxt zzxtVar, final zzxk zzxkVar, final zzxp zzxpVar, final IOException iOException, final boolean z) {
        final Pair zzf = zzf(0, zzxtVar);
        if (zzf != null) {
            zzmz zzmzVar = this.zza;
            zzmzVar.zzk().zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzmr
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = zzf;
                    zzmu.this.zza.zzj().zzal(((Integer) pair.first).intValue(), (zzxt) pair.second, zzxkVar, zzxpVar, iOException, z);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzye
    public final void zzam(int i, zzxt zzxtVar, final zzxp zzxpVar) {
        final Pair zzf = zzf(0, zzxtVar);
        if (zzf != null) {
            zzmz zzmzVar = this.zza;
            zzmzVar.zzk().zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzms
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = zzf;
                    zzmu.this.zza.zzj().zzam(((Integer) pair.first).intValue(), (zzxt) pair.second, zzxpVar);
                }
            });
        }
    }
}
