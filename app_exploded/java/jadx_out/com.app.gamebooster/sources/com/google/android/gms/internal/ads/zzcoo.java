package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.nonagon.devicetier.DeviceTierManager;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class zzcoo implements zzcsv {
    private static zzcoo zza;

    private static synchronized zzcoo zzH(Context context, zzbwg zzbwgVar, int i, boolean z, int i2, zzcpy zzcpyVar) {
        synchronized (zzcoo.class) {
            try {
                zzcoo zzcooVar = zza;
                if (zzcooVar != null) {
                    return zzcooVar;
                }
                long currentTimeMillis = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
                zzbjr.zza(context);
                if (((Boolean) zzblk.zze.zze()).booleanValue()) {
                    zzbjc.zza(context);
                }
                zzfnf zza2 = zzfnf.zza(context);
                VersionInfoParcel zzb = zza2.zzb(ModuleDescriptor.MODULE_VERSION, false, i2);
                zza2.zzc(zzbwgVar);
                zzcqn zzcqnVar = new zzcqn(null);
                zzcop zzcopVar = new zzcop();
                zzcopVar.zza(zzb);
                zzcopVar.zzb(context);
                zzcopVar.zzc(currentTimeMillis);
                zzcqnVar.zza(new zzcoq(zzcopVar, null));
                zzcqnVar.zzb(new zzcrk(zzcpyVar));
                zzcoo zzc = zzcqnVar.zzc();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpO)).booleanValue()) {
                    com.google.android.gms.ads.internal.zzt.zze().zza(zzfpl.zzc(), zzc.zzD(), context);
                    com.google.android.gms.ads.internal.zzt.zze().zzb();
                }
                ((zzefm) ((zzcqc) zzc).zzs.zzb()).zza();
                ((zzcoh) ((zzcqc) zzc).zzr.zzb()).zza(context, zzb);
                com.google.android.gms.ads.internal.zzt.zzh().zzf(context, zzb, zzc.zzD());
                com.google.android.gms.ads.internal.zzt.zzj().zza(context);
                com.google.android.gms.ads.internal.zzt.zzc().zzc(context);
                com.google.android.gms.ads.internal.zzt.zzc().zzd(context);
                com.google.android.gms.ads.internal.util.zzd.zza(context);
                com.google.android.gms.ads.internal.zzt.zzg().zza(context);
                com.google.android.gms.ads.internal.zzt.zzA().zza(context);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqk)).booleanValue()) {
                    String str = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzql);
                    if (!str.isEmpty()) {
                        if (Arrays.asList(str.split(",")).contains(context.getPackageName())) {
                            zzc.zzE().zza(com.google.android.gms.ads.internal.zzt.zzg());
                        }
                    }
                } else {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqj)).booleanValue()) {
                        zzc.zzE().zza(com.google.android.gms.ads.internal.zzt.zzg());
                    }
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqu)).booleanValue()) {
                    ((DeviceTierManager) ((zzcqc) zzc).zzm.zzb()).initialize();
                }
                ((com.google.android.gms.ads.internal.util.zzbz) ((zzcqc) zzc).zzaz.zzb()).zza();
                zzcfe.zzb(context);
                com.google.android.gms.ads.internal.zzt.zzD().zza(zzc.zzD());
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhu)).booleanValue()) {
                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbp)).booleanValue()) {
                        new zzelf(context, zzb, new zzbiq(new zzbiv(context)), new zzekk(new zzekg(context), (zzher) ((zzcqc) zzc).zzd.zzb())).zza(com.google.android.gms.ads.internal.zzt.zzh().zzp().zzx());
                    }
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqd)).booleanValue()) {
                    zzc.zzg().zza();
                }
                zza = zzc;
                return zzc;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static zzcoo zza(Context context, zzbwg zzbwgVar, int i) {
        return zzH(context, zzbwgVar, ModuleDescriptor.MODULE_VERSION, false, i, new zzcpy());
    }

    public abstract zzecn zzA();

    public abstract zzfmz zzB();

    public abstract zzeez zzC();

    public abstract zzeaw zzD();

    public abstract zzdyf zzE();

    @Override // com.google.android.gms.internal.ads.zzcsv
    public final zzcfx zzF() {
        return zzG();
    }

    public abstract zzcfx zzG();

    public abstract Executor zzb();

    public abstract ScheduledExecutorService zzc();

    public abstract zzdhd zzd();

    public abstract zzcrw zze();

    public abstract zzfuw zzf();

    public abstract zzeir zzg();

    public abstract zzeit zzh();

    public abstract zzcxu zzi();

    public abstract zzfif zzj();

    public abstract zzcwd zzk();

    public abstract zzfgr zzl();

    public abstract zzdoq zzm();

    public abstract zzfjv zzn();

    public abstract zzdpm zzo();

    public abstract zzdxb zzp();

    public abstract zzflj zzq();

    public abstract com.google.android.gms.ads.nonagon.signalgeneration.zzw zzr();

    public abstract com.google.android.gms.ads.nonagon.signalgeneration.zzap zzs();

    public abstract com.google.android.gms.ads.nonagon.signalgeneration.zzq zzt();

    public abstract zzemc zzu();

    public abstract zzfni zzv();

    public abstract zzeec zzw();

    public abstract zzfrw zzx();

    @Override // com.google.android.gms.internal.ads.zzcsv
    public final zzfex zzy(zzcch zzcchVar, int i) {
        return zzz(new zzfga(zzcchVar, i));
    }

    public abstract zzfex zzz(zzfga zzfgaVar);
}
