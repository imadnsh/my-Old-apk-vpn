package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.Looper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzka {
    public static final /* synthetic */ int zzB = 0;
    zzjk zzA;
    final Context zza;
    zzdp zzb;
    zzgwr zzc;
    zzgwr zzd;
    zzgwr zze;
    zzgwr zzf;
    zzgwr zzg;
    zzgvq zzh;
    Looper zzi;
    int zzj;
    zzd zzk;
    int zzl;
    boolean zzm;
    zznq zzn;
    zznp zzo;
    long zzp;
    long zzq;
    int zzr;
    int zzs;
    int zzt;
    int zzu;
    boolean zzv;
    boolean zzw;
    String zzx;
    boolean zzy;
    boolean zzz;

    static {
        String str = zzfq.zza;
        String zza = zzgvh.zza(Build.DEVICE);
        if (zza.contains("emulator") || zza.contains("emu64a") || zza.contains("emu64x") || zza.contains("generic")) {
            return;
        }
        zza.contains("vsoc");
    }

    public zzka(final Context context, final zznn zznnVar) {
        zzgwr zzgwrVar = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzjz
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                int i = zzka.zzB;
                return zznn.this;
            }
        };
        zzgwr zzgwrVar2 = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzju
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                int i = zzka.zzB;
                return new zzxf(context, new zzagk());
            }
        };
        zzgwr zzgwrVar3 = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzjv
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                int i = zzka.zzB;
                return new zzabi(context);
            }
        };
        zzjt zzjtVar = zzjt.zza;
        zzgwr zzgwrVar4 = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzjw
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                int i = zzka.zzB;
                return zzace.zzh(context);
            }
        };
        zzjs zzjsVar = zzjs.zza;
        context.getClass();
        this.zza = context;
        this.zzc = zzgwrVar;
        this.zzd = zzgwrVar2;
        this.zze = zzgwrVar3;
        this.zzf = zzjtVar;
        this.zzg = zzgwrVar4;
        this.zzh = zzjsVar;
        this.zzi = zzfq.zzf();
        this.zzk = zzd.zza;
        this.zzl = 1;
        this.zzm = true;
        this.zzn = zznq.zzc;
        this.zzo = zznp.zza;
        this.zzA = new zzjk(0.97f, 1.03f, 1000L, 1.0E-7f, zzfq.zzt(20L), zzfq.zzt(500L), 0.999f, null);
        this.zzb = zzdp.zza;
        this.zzp = 500L;
        this.zzq = 2000L;
        this.zzr = 600000;
        this.zzs = Integer.MAX_VALUE;
        this.zzt = Integer.MAX_VALUE;
        this.zzu = 600000;
        this.zzv = true;
        this.zzx = "";
        this.zzj = -1000;
        if (Build.VERSION.SDK_INT >= 35) {
            int i = zzjq.zza;
        }
        this.zzy = true;
        this.zzz = true;
    }
}
