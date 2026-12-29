package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzmz {
    private final zzqn zza;
    private final zzaca zzb;
    private final zzmy zzf;
    private final zznu zzi;
    private final zzea zzj;
    private boolean zzk;
    private zzzp zzl = new zzzp(0);
    private final IdentityHashMap zzd = new IdentityHashMap();
    private final Map zze = new HashMap();
    private final List zzc = new ArrayList();
    private final HashMap zzg = new HashMap();
    private final Set zzh = new HashSet();

    public zzmz(zzmy zzmyVar, zznu zznuVar, zzea zzeaVar, zzqn zzqnVar, zzaca zzacaVar) {
        this.zza = zzqnVar;
        this.zzb = zzacaVar;
        this.zzf = zzmyVar;
        this.zzi = zznuVar;
        this.zzj = zzeaVar;
    }

    private final void zzr() {
        Iterator it = this.zzh.iterator();
        while (it.hasNext()) {
            zzmw zzmwVar = (zzmw) it.next();
            if (zzmwVar.zzc.isEmpty()) {
                zzs(zzmwVar);
                it.remove();
            }
        }
    }

    private final void zzs(zzmw zzmwVar) {
        zzmv zzmvVar = (zzmv) this.zzg.get(zzmwVar);
        if (zzmvVar != null) {
            zzmvVar.zza.zzs(zzmvVar.zzb);
        }
    }

    private final void zzt(int i, int i2) {
        while (true) {
            i2--;
            if (i2 < i) {
                return;
            }
            zzmw zzmwVar = (zzmw) this.zzc.remove(i2);
            this.zze.remove(zzmwVar.zzb);
            zzu(i2, -zzmwVar.zza.zzA().zza());
            zzmwVar.zze = true;
            if (this.zzk) {
                zzw(zzmwVar);
            }
        }
    }

    private final void zzu(int i, int i2) {
        while (true) {
            List list = this.zzc;
            if (i >= list.size()) {
                return;
            }
            ((zzmw) list.get(i)).zzd += i2;
            i++;
        }
    }

    private final void zzv(zzmw zzmwVar) {
        zzxo zzxoVar = zzmwVar.zza;
        zzxu zzxuVar = new zzxu() { // from class: com.google.android.gms.internal.ads.zzmx
            @Override // com.google.android.gms.internal.ads.zzxu
            public final /* synthetic */ void zza(zzxv zzxvVar, zzbf zzbfVar) {
                zzmz.this.zzi(zzxvVar, zzbfVar);
            }
        };
        zzmu zzmuVar = new zzmu(this, zzmwVar);
        this.zzg.put(zzmwVar, new zzmv(zzxoVar, zzxuVar, zzmuVar));
        zzxoVar.zzm(new Handler(zzfq.zzf(), null), zzmuVar);
        zzxoVar.zzo(new Handler(zzfq.zzf(), null), zzmuVar);
        zzxoVar.zzq(zzxuVar, this.zza, this.zzb);
    }

    private final void zzw(zzmw zzmwVar) {
        if (zzmwVar.zze && zzmwVar.zzc.isEmpty()) {
            zzmv zzmvVar = (zzmv) this.zzg.remove(zzmwVar);
            zzmvVar.getClass();
            zzxv zzxvVar = zzmvVar.zza;
            zzxvVar.zzt(zzmvVar.zzb);
            zzmu zzmuVar = zzmvVar.zzc;
            zzxvVar.zzn(zzmuVar);
            zzxvVar.zzp(zzmuVar);
            this.zzh.remove(zzmwVar);
        }
    }

    public final zzbf zza(int i, int i2, List list) {
        zzgvz.zza(i >= 0 && i <= i2 && i2 <= zzc());
        zzgvz.zza(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((zzmw) this.zzc.get(i3)).zza.zzB((zzak) list.get(i3 - i));
        }
        return zzh();
    }

    public final boolean zzb() {
        return this.zzk;
    }

    public final int zzc() {
        return this.zzc.size();
    }

    public final void zzd() {
        zzgvz.zzh(!this.zzk);
        int i = 0;
        while (true) {
            List list = this.zzc;
            if (i >= list.size()) {
                this.zzk = true;
                return;
            }
            zzmw zzmwVar = (zzmw) list.get(i);
            zzv(zzmwVar);
            this.zzh.add(zzmwVar);
            i++;
        }
    }

    public final zzxr zze(zzxt zzxtVar, zzabv zzabvVar, long j) {
        int i = zzng.zzb;
        Pair pair = (Pair) zzxtVar.zza;
        Object obj = pair.first;
        zzxt zza = zzxtVar.zza(pair.second);
        zzmw zzmwVar = (zzmw) this.zze.get(obj);
        zzmwVar.getClass();
        this.zzh.add(zzmwVar);
        zzmv zzmvVar = (zzmv) this.zzg.get(zzmwVar);
        if (zzmvVar != null) {
            zzmvVar.zza.zzr(zzmvVar.zzb);
        }
        zzmwVar.zzc.add(zza);
        zzxl zzH = zzmwVar.zza.zzH(zza, zzabvVar, j);
        this.zzd.put(zzH, zzmwVar);
        zzr();
        return zzH;
    }

    public final void zzf(zzxr zzxrVar) {
        IdentityHashMap identityHashMap = this.zzd;
        zzmw zzmwVar = (zzmw) identityHashMap.remove(zzxrVar);
        zzmwVar.getClass();
        zzmwVar.zza.zzE(zzxrVar);
        zzmwVar.zzc.remove(((zzxl) zzxrVar).zza);
        if (!identityHashMap.isEmpty()) {
            zzr();
        }
        zzw(zzmwVar);
    }

    public final void zzg() {
        for (zzmv zzmvVar : this.zzg.values()) {
            try {
                zzmvVar.zza.zzt(zzmvVar.zzb);
            } catch (RuntimeException e) {
                zzeh.zzf("MediaSourceList", "Failed to release child source.", e);
            }
            zzxv zzxvVar = zzmvVar.zza;
            zzmu zzmuVar = zzmvVar.zzc;
            zzxvVar.zzn(zzmuVar);
            zzxvVar.zzp(zzmuVar);
        }
        this.zzg.clear();
        this.zzh.clear();
        this.zzk = false;
    }

    public final zzbf zzh() {
        List list = this.zzc;
        if (list.isEmpty()) {
            return zzbf.zza;
        }
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzmw zzmwVar = (zzmw) list.get(i2);
            zzmwVar.zzd = i;
            i += zzmwVar.zza.zzA().zza();
        }
        return new zzng(list, this.zzl);
    }

    public final /* synthetic */ void zzi(zzxv zzxvVar, zzbf zzbfVar) {
        this.zzf.zzp();
    }

    public final /* synthetic */ zznu zzj() {
        return this.zzi;
    }

    public final /* synthetic */ zzea zzk() {
        return this.zzj;
    }

    public final zzbf zzl(List list, zzzp zzzpVar) {
        List list2 = this.zzc;
        zzt(0, list2.size());
        return zzm(list2.size(), list, zzzpVar);
    }

    public final zzbf zzm(int i, List list, zzzp zzzpVar) {
        if (!list.isEmpty()) {
            this.zzl = zzzpVar;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                zzmw zzmwVar = (zzmw) list.get(i2 - i);
                if (i2 > 0) {
                    zzmw zzmwVar2 = (zzmw) this.zzc.get(i2 - 1);
                    zzmwVar.zzc(zzmwVar2.zza.zzA().zza() + zzmwVar2.zzd);
                } else {
                    zzmwVar.zzc(0);
                }
                zzu(i2, zzmwVar.zza.zzA().zza());
                this.zzc.add(i2, zzmwVar);
                this.zze.put(zzmwVar.zzb, zzmwVar);
                if (this.zzk) {
                    zzv(zzmwVar);
                    if (this.zzd.isEmpty()) {
                        this.zzh.add(zzmwVar);
                    } else {
                        zzs(zzmwVar);
                    }
                }
            }
        }
        return zzh();
    }

    public final zzbf zzn(int i, int i2, zzzp zzzpVar) {
        boolean z = false;
        if (i >= 0 && i <= i2 && i2 <= zzc()) {
            z = true;
        }
        zzgvz.zza(z);
        this.zzl = zzzpVar;
        zzt(i, i2);
        return zzh();
    }

    public final zzbf zzo(int i, int i2, int i3, zzzp zzzpVar) {
        zzgvz.zza(zzc() >= 0);
        this.zzl = null;
        return zzh();
    }

    public final zzbf zzp(zzzp zzzpVar) {
        int zzc = zzc();
        if (zzzpVar.zza() != zzc) {
            zzzpVar = zzzpVar.zzg().zzf(0, zzc);
        }
        this.zzl = zzzpVar;
        return zzh();
    }

    public final zzzp zzq() {
        return this.zzl;
    }
}
