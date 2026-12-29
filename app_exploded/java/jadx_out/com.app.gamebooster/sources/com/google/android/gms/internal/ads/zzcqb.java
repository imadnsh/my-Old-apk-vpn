package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcqb extends zzfex {
    final zzipo zza;
    final zzipo zzb;
    final zzipo zzc;
    final zzipo zzd;
    final zzipo zze;
    final zzipo zzf;
    final zzipo zzg;
    final zzipo zzh;
    final zzipo zzi;
    final zzipo zzj;
    final zzipo zzk;
    final zzipo zzl;
    final zzipo zzm;
    final zzipo zzn;
    final zzipo zzo;
    final zzipo zzp;
    final zzipo zzq;
    final zzipo zzr;
    final zzipo zzs;
    final zzipo zzt;
    final zzipo zzu;
    final zzipo zzv;
    final zzipo zzw;
    private final zzfga zzx;
    private final zzcqc zzy;

    public zzcqb(zzcqc zzcqcVar, zzfga zzfgaVar) {
        this.zzy = zzcqcVar;
        this.zzx = zzfgaVar;
        zzfgb zzc = zzfgb.zzc(zzfgaVar);
        this.zza = zzc;
        this.zzb = zzffs.zzc(zzcsm.zza, zzfpl.zza(), zzc);
        zzcsp zzcspVar = zzcso.zza;
        zzipo zzipoVar = zzcqcVar.zzc;
        zzipo zzipoVar2 = zzcqcVar.zzf;
        this.zzc = zzffz.zzc(zzcspVar, zzipoVar, zzipoVar2);
        zzfgc zzc2 = zzfgc.zzc(zzfgaVar);
        this.zzd = zzc2;
        zzfgd zzc3 = zzfgd.zzc(zzfgaVar);
        this.zze = zzc3;
        zzfge zzc4 = zzfge.zzc(zzfgaVar);
        this.zzf = zzc4;
        this.zzg = zzfew.zzc(zzcsq.zza, zzipoVar2, zzipoVar, zzfpl.zza(), zzc2, zzc3, zzc4);
        this.zzh = zzfgq.zza(zzfpl.zza());
        this.zzi = zzffk.zzc(zzcsk.zza, zzfpl.zza(), zzipoVar2);
        zzcsj zzcsjVar = zzcsi.zza;
        zzipo zzipoVar3 = zzcqcVar.zzU;
        this.zzj = zzffg.zzc(zzc, zzcsjVar, zzipoVar3, zzipoVar, zzfpl.zza());
        zzfgg zzc5 = zzfgg.zzc(zzfgaVar);
        this.zzk = zzc5;
        this.zzl = zzfgm.zzc(zzipoVar3, zzc4, zzcss.zza, zzfpl.zza(), zzc, zzipoVar, zzc5);
        this.zzm = zzipe.zza(zzfru.zza(zzcqcVar.zzG));
        zzfgf zzc6 = zzfgf.zzc(zzfgaVar);
        this.zzn = zzc6;
        zzipo zza = zzipe.zza(zzdzr.zza());
        this.zzo = zza;
        zzipo zza2 = zzipe.zza(zzdzp.zza());
        this.zzp = zza2;
        zzipo zza3 = zzipe.zza(zzdzt.zza());
        this.zzq = zza3;
        zzipo zza4 = zzipe.zza(zzdzv.zza());
        this.zzr = zza4;
        zzipi zzc7 = zzipj.zzc(4);
        zzc7.zzb(zzfqp.GMS_SIGNALS, zza);
        zzc7.zzb(zzfqp.BUILD_URL, zza2);
        zzc7.zzb(zzfqp.HTTP, zza3);
        zzc7.zzb(zzfqp.PRE_PROCESS, zza4);
        zzipj zzc8 = zzc7.zzc();
        this.zzs = zzc8;
        zzipo zza5 = zzipe.zza(zzdzw.zza(zzc6, zzcqcVar.zzf, zzfpl.zza(), zzc8));
        this.zzt = zza5;
        zzipq zza6 = zzipr.zza(0, 1);
        zza6.zzb(zza5);
        zzipr zzc9 = zza6.zzc();
        this.zzu = zzc9;
        zzfqy zzc10 = zzfqy.zzc(zzc9);
        this.zzv = zzc10;
        this.zzw = zzipe.zza(zzfqx.zza(zzfpl.zza(), zzcqcVar.zzc, zzc10));
    }

    public final zzffu zza() {
        zzfga zzfgaVar = this.zzx;
        zzbjb zza = zzcsg.zza();
        zzher zzc = zzfpl.zzc();
        List zzd = zzfgaVar.zzd();
        zzipn.zzb(zzd);
        return new zzffu(zza, zzc, zzd);
    }

    public final zzffa zzb() {
        zzfga zzfgaVar = this.zzx;
        return new zzffa(zzcsr.zza(), zzfpl.zzc(), zzfgaVar.zzb(), zzfgaVar.zzc(), zzfgaVar.zzf());
    }

    @Override // com.google.android.gms.internal.ads.zzfex
    public final zzfdy zzc() {
        zzipo zzipoVar = this.zzb;
        zzcqc zzcqcVar = this.zzy;
        Context zzd = zzcox.zzd(zzcqcVar.zzI());
        zzher zzc = zzfpl.zzc();
        zzffq zzb = ((zzffs) zzipoVar).zzb();
        zzipo zzipoVar2 = zzcqcVar.zzc;
        return new zzfdy(zzd, zzc, zzgzl.zzn(new zzfch(zzb, 0L, (ScheduledExecutorService) zzipoVar2.zzb()), new zzfch(((zzffz) this.zzc).zzb(), ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzft)).longValue(), (ScheduledExecutorService) zzipoVar2.zzb()), new zzfch(((zzfew) this.zzg).zzb(), 0L, (ScheduledExecutorService) zzipoVar2.zzb()), new zzfch(zzfgq.zzc(), 0L, (ScheduledExecutorService) zzipoVar2.zzb()), ((zzffk) this.zzi).zzb(), zza(), zzb(), (zzfdv) zzcqcVar.zzbE.zzb(), ((zzffg) this.zzj).zzb(), ((zzfgm) this.zzl).zzb()), (zzfrt) this.zzm.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzfex
    public final zzfdy zzd() {
        zzipo zzipoVar = this.zzm;
        zzipo zzipoVar2 = this.zzj;
        zzipo zzipoVar3 = this.zzl;
        zzipo zzipoVar4 = this.zzh;
        zzipo zzipoVar5 = this.zzc;
        zzipo zzipoVar6 = this.zzb;
        zzipo zzipoVar7 = this.zzi;
        zzipo zzipoVar8 = this.zzg;
        zzcqc zzcqcVar = this.zzy;
        return zzfgh.zza(zzcox.zzd(zzcqcVar.zzI()), zzcsn.zza(), zzcst.zza(), zzcqcVar.zzbE.zzb(), zzb(), zza(), zzipe.zzc(zzipoVar8), zzipe.zzc(zzipoVar7), zzipe.zzc(zzipoVar6), zzipe.zzc(zzipoVar5), zzipe.zzc(zzipoVar4), zzipe.zzc(zzipoVar3), zzipe.zzc(zzipoVar2), zzfpl.zzc(), (zzfrt) zzipoVar.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzfex
    public final zzfqv zze() {
        return (zzfqv) this.zzw.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzfex
    public final zzfrt zzf() {
        return (zzfrt) this.zzm.zzb();
    }
}
