package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.SortedSet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzpy {
    private final zzbd zza;
    private zzgzb zzb = zzgzb.zzi();
    private zzgze zzc = zzgze.zza();
    private zzxt zzd;
    private zzxt zze;
    private zzxt zzf;

    public zzpy(zzbd zzbdVar) {
        this.zza = zzbdVar;
    }

    private final void zzj(zzbf zzbfVar) {
        zzgzd zzgzdVar = new zzgzd();
        if (this.zzb.isEmpty()) {
            zzk(zzgzdVar, this.zze, zzbfVar);
            if (!Objects.equals(this.zzf, this.zze)) {
                zzk(zzgzdVar, this.zzf, zzbfVar);
            }
            if (!Objects.equals(this.zzd, this.zze) && !Objects.equals(this.zzd, this.zzf)) {
                zzk(zzgzdVar, this.zzd, zzbfVar);
            }
        } else {
            for (int i = 0; i < this.zzb.size(); i++) {
                zzk(zzgzdVar, (zzxt) this.zzb.get(i), zzbfVar);
            }
            if (!this.zzb.contains(this.zzd)) {
                zzk(zzgzdVar, this.zzd, zzbfVar);
            }
        }
        this.zzc = zzgzdVar.zzc();
    }

    private final void zzk(zzgzd zzgzdVar, zzxt zzxtVar, zzbf zzbfVar) {
        if (zzxtVar == null) {
            return;
        }
        if (zzbfVar.zze(zzxtVar.zza) != -1) {
            zzgzdVar.zza(zzxtVar, zzbfVar);
            return;
        }
        zzbf zzbfVar2 = (zzbf) this.zzc.get(zzxtVar);
        if (zzbfVar2 != null) {
            zzgzdVar.zza(zzxtVar, zzbfVar2);
        }
    }

    private static zzxt zzl(zzbb zzbbVar, zzgzb zzgzbVar, zzxt zzxtVar, zzbd zzbdVar) {
        zzbf zzq = zzbbVar.zzq();
        int zzr = zzbbVar.zzr();
        Object zzf = zzq.zzg() ? null : zzq.zzf(zzr);
        int i = -1;
        if (!zzbbVar.zzx() && !zzq.zzg()) {
            i = zzq.zzd(zzr, zzbdVar, false).zzf(zzfq.zzt(zzbbVar.zzu()));
        }
        int i2 = i;
        for (int i3 = 0; i3 < zzgzbVar.size(); i3++) {
            zzxt zzxtVar2 = (zzxt) zzgzbVar.get(i3);
            if (zzm(zzxtVar2, zzf, zzbbVar.zzx(), zzbbVar.zzy(), zzbbVar.zzz(), i2)) {
                return zzxtVar2;
            }
        }
        if (zzgzbVar.isEmpty() && zzxtVar != null && zzm(zzxtVar, zzf, zzbbVar.zzx(), zzbbVar.zzy(), zzbbVar.zzz(), i2)) {
            return zzxtVar;
        }
        return null;
    }

    private static boolean zzm(zzxt zzxtVar, Object obj, boolean z, int i, int i2, int i3) {
        if (zzxtVar.zza.equals(obj)) {
            return z ? zzxtVar.zzb == i && zzxtVar.zzc == i2 : zzxtVar.zzb == -1 && zzxtVar.zze == i3;
        }
        return false;
    }

    public final zzxt zza() {
        return this.zzd;
    }

    public final zzxt zzb() {
        return this.zze;
    }

    public final zzxt zzc() {
        return this.zzf;
    }

    public final zzxt zzd() {
        Object next;
        Object obj;
        if (this.zzb.isEmpty()) {
            return null;
        }
        List list = this.zzb;
        if (list != null) {
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            obj = list.get(list.size() - 1);
        } else if (list instanceof SortedSet) {
            obj = ((SortedSet) list).last();
        } else {
            Iterator it = list.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            obj = next;
        }
        return (zzxt) obj;
    }

    public final zzbf zze(zzxt zzxtVar) {
        return (zzbf) this.zzc.get(zzxtVar);
    }

    public final void zzf(zzbb zzbbVar) {
        this.zzd = zzl(zzbbVar, this.zzb, this.zze, this.zza);
    }

    public final void zzg(zzbb zzbbVar) {
        this.zzd = zzl(zzbbVar, this.zzb, this.zze, this.zza);
        zzj(zzbbVar.zzq());
    }

    public final void zzh(List list, zzxt zzxtVar, zzbb zzbbVar) {
        this.zzb = zzgzb.zzp(list);
        if (!list.isEmpty()) {
            this.zze = (zzxt) list.get(0);
            zzxtVar.getClass();
            this.zzf = zzxtVar;
        }
        if (this.zzd == null) {
            this.zzd = zzl(zzbbVar, this.zzb, this.zze, this.zza);
        }
        zzj(zzbbVar.zzq());
    }

    public final /* synthetic */ zzgzb zzi() {
        return this.zzb;
    }
}
