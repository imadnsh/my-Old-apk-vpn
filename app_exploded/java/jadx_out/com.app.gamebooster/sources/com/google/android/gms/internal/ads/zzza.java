package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzza implements zzxr, zzagr, zzacg, zzacl, zzzk {
    private static final Map zzb;
    private static final zzv zzc;
    private boolean zzA;
    private boolean zzB;
    private boolean zzC;
    private zzyz zzD;
    private zzahr zzE;
    private long zzF;
    private boolean zzG;
    private int zzI;
    private boolean zzJ;
    private boolean zzK;
    private final Uri zzd;
    private final zzhw zze;
    private final zzux zzf;
    private final zzyd zzg;
    private final zzus zzh;
    private final zzyr zzi;
    private final zzabv zzj;
    private final long zzk;
    private final long zzl;
    private final zzyn zzn;
    private zzxq zzu;
    private zzajv zzv;
    private boolean zzz;
    private final zzaco zzm = new zzaco("ProgressiveMediaPeriod");
    private final zzdt zzo = new zzdt(zzdp.zza);
    private final Runnable zzp = new Runnable() { // from class: com.google.android.gms.internal.ads.zzyw
        @Override // java.lang.Runnable
        public final /* synthetic */ void run() {
            zzza.this.zzE();
        }
    };
    private final Runnable zzq = new Runnable() { // from class: com.google.android.gms.internal.ads.zzyt
        @Override // java.lang.Runnable
        public final /* synthetic */ void run() {
            zzza.this.zzF();
        }
    };
    private final Handler zzr = zzfq.zzd(null);
    private zzyy[] zzy = new zzyy[0];
    private zzzl[] zzx = new zzzl[0];
    private zzyp[] zzw = new zzyp[0];
    private final List zzs = new ArrayList();
    private final zzys zzt = new zzys();
    private int zzH = 1;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        zzb = Collections.unmodifiableMap(hashMap);
        zzt zztVar = new zzt();
        zztVar.zza("icy");
        zztVar.zzo(MimeTypes.APPLICATION_ICY);
        zzc = zztVar.zzQ();
    }

    public zzza(Uri uri, zzhw zzhwVar, zzyn zzynVar, zzux zzuxVar, zzus zzusVar, zzacf zzacfVar, zzyd zzydVar, zzyr zzyrVar, zzabv zzabvVar, String str, int i, boolean z, int i2, zzv zzvVar, long j, zzacu zzacuVar) {
        this.zzd = uri;
        this.zze = zzhwVar;
        this.zzf = zzuxVar;
        this.zzh = zzusVar;
        this.zzg = zzydVar;
        this.zzi = zzyrVar;
        this.zzj = zzabvVar;
        this.zzk = i;
        this.zzn = zzynVar;
        this.zzl = j;
    }

    private final void zzS(int i) {
        zzZ();
        boolean[] zzd = this.zzD.zzd();
        if (zzd[i]) {
            return;
        }
        zzv zza = this.zzD.zza().zza(i).zza(0);
        this.zzg.zzh(new zzxp(1, zzas.zzf(zza.zzp), zza, 0, null, zzfq.zzs(this.zzt.zzi()), C1848C.TIME_UNSET));
        zzd[i] = true;
    }

    private final void zzT(int i) {
        zzZ();
        zzys zzysVar = this.zzt;
        if (zzysVar.zzd()) {
            if ((!this.zzB || this.zzD.zzb()[i]) && !this.zzx[i].zzu(false)) {
                zzysVar.zzx();
                for (zzzl zzzlVar : this.zzx) {
                    zzzlVar.zzg(false);
                }
                zzxq zzxqVar = this.zzu;
                zzxqVar.getClass();
                zzxqVar.zzt(this);
            }
        }
    }

    private final zzaia zzU(zzyy zzyyVar) {
        int length = this.zzx.length;
        for (int i = 0; i < length; i++) {
            if (zzyyVar.equals(this.zzy[i])) {
                return this.zzx[i];
            }
        }
        if (this.zzz) {
            int i2 = zzyyVar.zza;
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 55);
            sb.append("Extractor added new track (id=");
            sb.append(i2);
            sb.append(") after finishing tracks.");
            zzeh.zzc("ProgressiveMediaPeriod", sb.toString());
            return new zzagl();
        }
        zzzl zzzlVar = new zzzl(this.zzj, this.zzf, this.zzh);
        zzyp zzypVar = new zzyp(zzzlVar);
        zzzlVar.zzC(this);
        int i3 = length + 1;
        zzyy[] zzyyVarArr = (zzyy[]) Arrays.copyOf(this.zzy, i3);
        zzyyVarArr[length] = zzyyVar;
        String str = zzfq.zza;
        this.zzy = zzyyVarArr;
        zzzl[] zzzlVarArr = (zzzl[]) Arrays.copyOf(this.zzx, i3);
        zzzlVarArr[length] = zzzlVar;
        this.zzx = zzzlVarArr;
        zzyp[] zzypVarArr = (zzyp[]) Arrays.copyOf(this.zzw, i3);
        zzypVarArr[length] = zzypVar;
        this.zzw = zzypVarArr;
        return zzypVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzV, reason: merged with bridge method [inline-methods] */
    public final void zzE() {
        int i;
        if (this.zzK || this.zzA || !this.zzz || this.zzE == null) {
            return;
        }
        for (zzzl zzzlVar : this.zzx) {
            if (zzzlVar.zzq() == null) {
                return;
            }
        }
        this.zzo.zzb();
        int length = this.zzx.length;
        int i2 = -1;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            zzv zzq = this.zzx[i4].zzq();
            zzq.getClass();
            int zzf = zzas.zzf(zzq.zzp);
            int zzaa = zzaa(zzf);
            int zzaa2 = zzaa(i2);
            if (zzaa > zzaa2) {
                i2 = zzf;
            }
            if (zzaa > zzaa2) {
                i3 = i4;
            }
        }
        zzbg[] zzbgVarArr = new zzbg[length];
        boolean[] zArr = new boolean[length];
        for (int i5 = 0; i5 < length; i5++) {
            zzv zzq2 = this.zzx[i5].zzq();
            zzq2.getClass();
            String str = zzq2.zzp;
            boolean zza = zzas.zza(str);
            boolean z = zza || zzas.zzb(str);
            zArr[i5] = z;
            this.zzB = z | this.zzB;
            this.zzC = this.zzl != C1848C.TIME_UNSET && length == 1 && zzas.zzc(str);
            zzajv zzajvVar = this.zzv;
            if (zzajvVar != null) {
                if (zza || this.zzy[i5].zzb) {
                    zzap zzapVar = zzq2.zzl;
                    zzap zzapVar2 = zzapVar == null ? new zzap(C1848C.TIME_UNSET, zzajvVar) : zzapVar.zzg(zzajvVar);
                    zzt zza2 = zzq2.zza();
                    zza2.zzl(zzapVar2);
                    zzq2 = zza2.zzQ();
                }
                if (zza && zzq2.zzh == -1 && zzq2.zzi == -1 && (i = zzajvVar.zza) != -1) {
                    zzt zza3 = zzq2.zza();
                    zza3.zzi(i);
                    zzq2 = zza3.zzQ();
                }
            }
            zzv zzb2 = zzq2.zzb(this.zzf.zzb(zzq2));
            if (i5 != i3) {
                zzt zza4 = zzb2.zza();
                zza4.zzm(Integer.toString(i3));
                zzb2 = zza4.zzQ();
            }
            zzbgVarArr[i5] = new zzbg(Integer.toString(i5), zzb2);
            this.zzx[i5].zzi(Long.MIN_VALUE);
        }
        this.zzD = new zzyz(new zzzx(zzbgVarArr), zArr);
        if (this.zzC && this.zzF == C1848C.TIME_UNSET) {
            this.zzF = this.zzl;
            this.zzE = new zzyo(this, this.zzE);
        }
        this.zzi.zzb(this.zzF, this.zzE, this.zzG);
        this.zzA = true;
        zzxq zzxqVar = this.zzu;
        zzxqVar.getClass();
        zzxqVar.zzq(this);
    }

    private final void zzW() {
        zzys zzysVar = this.zzt;
        boolean zzg = zzysVar.zzg();
        long zzh = zzg ? zzysVar.zzh() : C1848C.TIME_UNSET;
        zzysVar.zzs(this.zzA, Long.MIN_VALUE, this.zzF, zzX());
        if (zzysVar.zza()) {
            return;
        }
        zzyq zzyqVar = new zzyq(this, this.zzd, this.zze, this.zzn, this, this.zzo);
        if (this.zzA) {
            int i = 0;
            if (zzg) {
                zzahr zzahrVar = this.zzE;
                zzahrVar.getClass();
                zzyqVar.zzd(zzahrVar.zzc(zzh).zza.zzc, zzh);
                zzzl[] zzzlVarArr = this.zzx;
                int length = zzzlVarArr.length;
                while (i < length) {
                    zzzlVarArr[i].zzh(zzh);
                    i++;
                }
            } else {
                zzZ();
                zzgvz.zzh(this.zzI > 0);
                int i2 = 0;
                long j = Long.MAX_VALUE;
                while (true) {
                    if (i2 < this.zzx.length) {
                        if (this.zzD.zzc()[i2] && (this.zzD.zzb()[i2] || !this.zzD.zze())) {
                            long zzr = this.zzx[i2].zzr();
                            if (zzr == Long.MIN_VALUE) {
                                j = zzysVar.zzi();
                                break;
                            }
                            j = Math.min(j, zzr);
                        }
                        i2++;
                    } else {
                        zzgvz.zzh(j != Long.MAX_VALUE);
                    }
                }
                zzahr zzahrVar2 = this.zzE;
                zzahrVar2.getClass();
                zzahs zzahsVar = zzahrVar2.zzc(j).zza;
                zzyqVar.zzd(zzahsVar.zzc, zzahsVar.zzb);
                zzzl[] zzzlVarArr2 = this.zzx;
                int length2 = zzzlVarArr2.length;
                while (i < length2) {
                    zzzlVarArr2[i].zzj();
                    i++;
                }
            }
        }
        this.zzm.zzc(zzyqVar, this, zzacf.zza(this.zzH));
    }

    private final int zzX() {
        int i = 0;
        for (zzzl zzzlVar : this.zzx) {
            i += zzzlVar.zzk();
        }
        return i;
    }

    private final long zzY(boolean z) {
        int i;
        long j = Long.MIN_VALUE;
        while (true) {
            zzzl[] zzzlVarArr = this.zzx;
            if (i >= zzzlVarArr.length) {
                return j;
            }
            if (!z) {
                zzyz zzyzVar = this.zzD;
                zzyzVar.getClass();
                i = zzyzVar.zzc()[i] ? 0 : i + 1;
            }
            j = Math.max(j, zzzlVarArr[i].zzr());
        }
    }

    private final void zzZ() {
        zzgvz.zzh(this.zzA);
        this.zzD.getClass();
        this.zzE.getClass();
    }

    private static int zzaa(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 4;
        }
        if (i != 3) {
            return i != 4 ? 0 : 2;
        }
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzacg
    public final /* synthetic */ zzaci zzA(zzack zzackVar, long j, long j2, IOException iOException, int i) {
        long min;
        zzaci zzaciVar;
        zzahr zzahrVar;
        zzyq zzyqVar = (zzyq) zzackVar;
        zzyqVar.zzf();
        zzxk zzxkVar = new zzxk(new zzxj(zzyqVar.zze(), zzyqVar.zzh(), j), null);
        zzyqVar.zzg();
        String str = zzfq.zza;
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof zzat) || (th instanceof FileNotFoundException) || (th instanceof zzik) || (th instanceof zzacn) || ((th instanceof zzhx) && ((zzhx) th).zza == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i - 1) * 1000, 5000);
        if (min == C1848C.TIME_UNSET) {
            zzys zzysVar = this.zzt;
            zzaciVar = zzaco.zzb;
            zzysVar.zzv();
        } else {
            int zzX = zzX();
            zzys zzysVar2 = this.zzt;
            boolean zzf = zzysVar2.zzf(zzX);
            boolean z = true;
            if (!this.zzJ && ((zzahrVar = this.zzE) == null || zzahrVar.zza() == C1848C.TIME_UNSET)) {
                z = false;
            }
            zzysVar2.zzw(z, this.zzA, zzX);
            if (zzysVar2.zzd()) {
                zzaciVar = zzaco.zza;
            } else {
                if (!z) {
                    for (zzzl zzzlVar : this.zzx) {
                        zzzlVar.zzg(false);
                    }
                    zzyqVar.zzd(0L, 0L);
                }
                zzaciVar = zzaco.zza(zzf, min);
            }
        }
        boolean zza = zzaciVar.zza();
        this.zzg.zzg(zzxkVar, new zzxp(1, -1, null, 0, null, zzfq.zzs(zzyqVar.zzg()), zzfq.zzs(this.zzF)), iOException, !zza);
        if (!zza) {
            zzyqVar.zze();
        }
        return zzaciVar;
    }

    @Override // com.google.android.gms.internal.ads.zzacg
    public final /* synthetic */ void zzB(zzack zzackVar, long j, long j2, boolean z) {
        zzyq zzyqVar = (zzyq) zzackVar;
        zzyqVar.zzf();
        zzxk zzxkVar = new zzxk(new zzxj(zzyqVar.zze(), zzyqVar.zzh(), j), null);
        zzyqVar.zze();
        this.zzg.zzf(zzxkVar, new zzxp(1, -1, null, 0, null, zzfq.zzs(zzyqVar.zzg()), zzfq.zzs(this.zzF)));
        zzys zzysVar = this.zzt;
        zzysVar.zzu(z, false);
        if (z) {
            return;
        }
        if (zzysVar.zzb()) {
            if (zzysVar.zzc()) {
                this.zzm.zze();
            } else if (zzysVar.zzb()) {
                for (zzzl zzzlVar : this.zzx) {
                    long zzs = zzzlVar.zzs();
                    long j3 = Long.MIN_VALUE;
                    if (zzs != Long.MIN_VALUE) {
                        j3 = 1 + zzs;
                    }
                    zzzlVar.zzl(j3);
                }
            }
        } else if (zzysVar.zzg()) {
            for (zzzl zzzlVar2 : this.zzx) {
                zzzlVar2.zzg(false);
            }
        }
        if (this.zzI <= 0 || zzysVar.zza()) {
            return;
        }
        zzxq zzxqVar = this.zzu;
        zzxqVar.getClass();
        zzxqVar.zzt(this);
    }

    @Override // com.google.android.gms.internal.ads.zzacg
    public final /* synthetic */ void zzC(zzack zzackVar, long j, long j2) {
        zzyq zzyqVar = (zzyq) zzackVar;
        if (this.zzF == C1848C.TIME_UNSET && this.zzE != null) {
            long zzY = zzY(true);
            long j3 = zzY == Long.MIN_VALUE ? 0L : zzY + 10000;
            this.zzF = j3;
            this.zzi.zzb(j3, this.zzE, this.zzG);
        }
        zzyqVar.zzf();
        zzxk zzxkVar = new zzxk(new zzxj(zzyqVar.zze(), zzyqVar.zzh(), j), null);
        zzyqVar.zze();
        this.zzg.zze(zzxkVar, new zzxp(1, -1, null, 0, null, zzfq.zzs(zzyqVar.zzg()), zzfq.zzs(this.zzF)));
        this.zzt.zzt();
        zzxq zzxqVar = this.zzu;
        zzxqVar.getClass();
        zzxqVar.zzt(this);
    }

    @Override // com.google.android.gms.internal.ads.zzacg
    public final /* synthetic */ void zzD(zzack zzackVar, long j, long j2, int i) {
        zzyq zzyqVar = (zzyq) zzackVar;
        zzyqVar.zzf();
        zzxj zzxjVar = new zzxj(zzyqVar.zze(), zzyqVar.zzh(), j);
        this.zzg.zzd(new zzxk(zzxjVar, null), new zzxp(1, -1, null, 0, null, zzfq.zzs(zzyqVar.zzg()), zzfq.zzs(this.zzF)), i == 0 ? 0 : i);
    }

    public final /* synthetic */ void zzF() {
        if (this.zzK) {
            return;
        }
        zzxq zzxqVar = this.zzu;
        zzxqVar.getClass();
        zzxqVar.zzt(this);
    }

    public final /* synthetic */ void zzG(zzahr zzahrVar) {
        this.zzE = this.zzv == null ? zzahrVar : new zzahq(C1848C.TIME_UNSET, 0L);
        this.zzF = zzahrVar.zza();
        boolean z = false;
        if (!this.zzJ && zzahrVar.zza() == C1848C.TIME_UNSET) {
            z = true;
        }
        this.zzG = z;
        this.zzH = true == z ? 7 : 1;
        if (this.zzA) {
            this.zzi.zzb(this.zzF, zzahrVar, z);
        } else {
            zzE();
        }
    }

    public final /* synthetic */ void zzH() {
        this.zzJ = true;
    }

    public final /* synthetic */ void zzI() {
        this.zzr.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyv
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzza.this.zzH();
            }
        });
    }

    public final /* synthetic */ long zzJ(boolean z) {
        return zzY(true);
    }

    public final /* synthetic */ long zzM() {
        return this.zzk;
    }

    public final /* synthetic */ Runnable zzN() {
        return this.zzq;
    }

    public final /* synthetic */ Handler zzO() {
        return this.zzr;
    }

    public final /* synthetic */ zzajv zzP() {
        return this.zzv;
    }

    public final /* synthetic */ void zzQ(zzajv zzajvVar) {
        this.zzv = zzajvVar;
    }

    public final /* synthetic */ long zzR() {
        return this.zzF;
    }

    public final void zza() {
        if (this.zzA) {
            for (zzzl zzzlVar : this.zzx) {
                zzzlVar.zzm();
            }
        }
        this.zzm.zzf(this);
        this.zzr.removeCallbacksAndMessages(null);
        this.zzu = null;
        this.zzK = true;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final long zzb() {
        long j;
        zzZ();
        zzys zzysVar = this.zzt;
        if (zzysVar.zza() || this.zzI == 0) {
            return Long.MIN_VALUE;
        }
        if (zzysVar.zzg()) {
            return zzysVar.zzh();
        }
        if (this.zzB) {
            int length = this.zzx.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                if (this.zzD.zzb()[i] && this.zzD.zzc()[i] && !this.zzx[i].zzt()) {
                    j = Math.min(j, this.zzx[i].zzr());
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = zzY(false);
        }
        return j == Long.MIN_VALUE ? zzysVar.zzi() : j;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final long zzc() {
        return zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final boolean zzd(zzmi zzmiVar) {
        if (!this.zzt.zzp(this.zzA, this.zzI)) {
            return false;
        }
        zzdt zzdtVar = this.zzo;
        zzaco zzacoVar = this.zzm;
        boolean zza = zzdtVar.zza();
        if (zzacoVar.zzd()) {
            return zza;
        }
        zzW();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final boolean zze() {
        return this.zzt.zzn() && this.zzo.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final void zzf(long j) {
    }

    @Override // com.google.android.gms.internal.ads.zzacl
    public final void zzg() {
        for (zzzl zzzlVar : this.zzx) {
            zzzlVar.zzf();
        }
        this.zzn.zzb();
    }

    public final boolean zzh(int i) {
        zzys zzysVar = this.zzt;
        return !zzysVar.zzl() && this.zzx[i].zzu(zzysVar.zza());
    }

    public final void zzi(int i) throws IOException {
        this.zzx[i].zzn();
        zzj();
    }

    public final void zzj() throws IOException {
        this.zzm.zzg(zzacf.zza(this.zzH));
    }

    public final int zzk(int i, zzme zzmeVar, zzjc zzjcVar, int i2) {
        zzys zzysVar = this.zzt;
        if (zzysVar.zzl()) {
            return -3;
        }
        zzS(i);
        int zzv = this.zzx[i].zzv(zzmeVar, zzjcVar, i2, zzysVar.zza());
        if (zzv == -3) {
            zzT(i);
        }
        return zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzl(zzxq zzxqVar, long j) {
        this.zzu = zzxqVar;
        this.zzo.zza();
        zzW();
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzm() throws IOException {
        zzj();
        if (this.zzt.zza() && !this.zzA) {
            throw zzat.zzb("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final zzzx zzn() {
        zzZ();
        return this.zzD.zza();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzo(zzabk[] zzabkVarArr, boolean[] zArr, zzzm[] zzzmVarArr, boolean[] zArr2, long j) {
        String str;
        ?? r12;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        byte[] bArr;
        String str2;
        zzabk zzabkVar;
        int i;
        zzzm zzzmVar;
        zzabk[] zzabkVarArr2 = zzabkVarArr;
        long j2 = j;
        zzZ();
        zzzx zza = this.zzD.zza();
        boolean[] zzc2 = this.zzD.zzc();
        int i2 = this.zzI;
        int i3 = 0;
        while (true) {
            str = "application/x-itut-t35";
            r12 = 1;
            if (i3 >= zzabkVarArr2.length) {
                z = false;
                break;
            }
            zzabk zzabkVar2 = zzabkVarArr2[i3];
            if (zzabkVar2 != null && Objects.equals(zza.zza(zza.zzb(zzabkVar2.zza())).zza(0).zzp, "application/x-itut-t35")) {
                z = true;
                break;
            }
            i3++;
        }
        for (int i4 = 0; i4 < zzabkVarArr2.length; i4++) {
            zzzm zzzmVar2 = zzzmVarArr[i4];
            if (zzzmVar2 != null && (zzabkVarArr2[i4] == null || !zArr[i4] || (z && (zzzmVar2 instanceof zzyl)))) {
                if (zzzmVar2 instanceof zzyl) {
                    zzyl zzylVar = (zzyl) zzzmVar2;
                    this.zzs.remove(zzylVar);
                    int zza2 = ((zzyx) zzylVar.zza()).zza();
                    zzgvz.zzh(zzc2[zza2]);
                    zzzmVar = null;
                    this.zzI--;
                    zzc2[zza2] = false;
                    int zza3 = ((zzyx) zzylVar.zzb()).zza();
                    zzgvz.zzh(zzc2[zza3]);
                    this.zzI--;
                    zzc2[zza3] = false;
                } else {
                    zzzmVar = null;
                    int zza4 = ((zzyx) zzzmVar2).zza();
                    zzgvz.zzh(zzc2[zza4]);
                    this.zzI--;
                    zzc2[zza4] = false;
                }
                zzzmVarArr[i4] = zzzmVar;
            }
        }
        byte[] bArr2 = null;
        zzys zzysVar = this.zzt;
        boolean z5 = !zzysVar.zzk() ? j2 == 0 || this.zzC : i2 != 0;
        int i5 = 0;
        boolean z6 = false;
        boolean z7 = z;
        while (i5 < zzabkVarArr2.length) {
            if (zzzmVarArr[i5] != null || (zzabkVar = zzabkVarArr2[i5]) == null) {
                z3 = z5;
                z4 = z7;
                bArr = bArr2;
                str2 = str;
            } else {
                zzgvz.zzh(zzabkVar.zze() == r12 ? r12 : false);
                zzgvz.zzh(zzabkVar.zzf(0) == 0 ? r12 : false);
                int zzb2 = zza.zzb(zzabkVar.zza());
                zzgvz.zzh(!zzc2[zzb2]);
                boolean z8 = r12;
                this.zzI++;
                zzc2[zzb2] = z8;
                z6 |= zzabkVar.zzc().zzv;
                z3 = z5;
                zzzm zzyxVar = new zzyx(this, zzb2, zzabkVar.zzc().zzv, bArr2);
                if (Build.VERSION.SDK_INT >= 37 && !z7 && zzas.zzb(zzabkVar.zzc().zzp)) {
                    int i6 = 0;
                    z7 = z7;
                    while (i6 < zza.zzb) {
                        i = zzb2;
                        zzv zza5 = zza.zza(i6).zza(0);
                        int i7 = zzdr.zza;
                        if (Objects.equals(zza5.zzp, str)) {
                            Iterator it = zza5.zzs.iterator();
                            z7 = z7;
                            while (it.hasNext()) {
                                byte[] bArr3 = (byte[]) it.next();
                                Iterator it2 = it;
                                if (zzdr.zzj(bArr3, bArr3.length)) {
                                    zzgvz.zzh(!zzc2[i6]);
                                    this.zzI++;
                                    zzc2[i6] = z8;
                                    z4 = z7;
                                    str2 = str;
                                    bArr = null;
                                    zzyl zzylVar2 = new zzyl(zzyxVar, new zzyx(this, i6, false, null), zzabkVar.zzc());
                                    this.zzs.add(zzylVar2);
                                    zzyxVar = zzylVar2;
                                    break;
                                }
                                it = it2;
                                z7 = z7;
                            }
                        }
                        i6++;
                        str = str;
                        zzb2 = i;
                        z7 = z7;
                    }
                }
                i = zzb2;
                z4 = z7;
                str2 = str;
                bArr = null;
                zzzmVarArr[i5] = zzyxVar;
                zArr2[i5] = z8;
                z4 = z4;
                if (!this.zzw[i].zzg()) {
                    z5 = z3 | zzysVar.zzk();
                } else if (!z3) {
                    zzzl zzzlVar = this.zzx[i];
                    z5 = (zzzlVar.zzp() == 0 || zzzlVar.zzx(j2, z8)) ? false : true;
                }
                i5++;
                zzabkVarArr2 = zzabkVarArr;
                str = str2;
                r12 = 1;
                bArr2 = bArr;
                z7 = z4;
            }
            z5 = z3;
            i5++;
            zzabkVarArr2 = zzabkVarArr;
            str = str2;
            r12 = 1;
            bArr2 = bArr;
            z7 = z4;
        }
        boolean z9 = z5;
        zzysVar.zzr(z6, this.zzI);
        int i8 = 0;
        while (true) {
            if (i8 >= zza.zzb) {
                z2 = false;
                break;
            }
            if (zzc2[i8] && this.zzD.zzb()[i8]) {
                z2 = true;
                break;
            }
            i8++;
        }
        this.zzD.zzf(z2);
        int length = zzc2.length;
        boolean[] zArr3 = new boolean[length];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = zza.zza(i9).zzc;
            zArr3[i9] = !(i10 == 2 || i10 == 4) || zzc2[i9];
        }
        int i11 = 0;
        while (true) {
            zzyp[] zzypVarArr = this.zzw;
            if (i11 >= zzypVarArr.length) {
                break;
            }
            zzypVarArr[i11].zzf(zArr3[i11]);
            i11++;
        }
        if (this.zzI == 0) {
            if (zzysVar.zzm()) {
                for (zzzl zzzlVar2 : this.zzx) {
                    zzzlVar2.zzB();
                }
                this.zzm.zze();
                return j2;
            }
            this.zzm.zzb();
            for (zzzl zzzlVar3 : this.zzx) {
                zzzlVar3.zzg(false);
            }
        } else if (z9) {
            j2 = zzu(j2);
            for (int i12 = 0; i12 < zzzmVarArr.length; i12++) {
                zzzm zzzmVar3 = zzzmVarArr[i12];
                if (zzzmVar3 != null) {
                    zArr2[i12] = true;
                    if (zzzmVar3 instanceof zzyl) {
                        ((zzyl) zzzmVar3).zzh();
                    }
                }
            }
        }
        return j2;
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzp(long j, boolean z) {
        if (this.zzC) {
            return;
        }
        zzZ();
        if (this.zzt.zzg()) {
            return;
        }
        boolean[] zzc2 = this.zzD.zzc();
        int length = this.zzx.length;
        for (int i = 0; i < length; i++) {
            this.zzx[i].zzA(j, false, zzc2[i]);
        }
    }

    public final int zzq(int i, long j) {
        zzys zzysVar = this.zzt;
        if (zzysVar.zzl()) {
            return 0;
        }
        zzS(i);
        zzzl zzzlVar = this.zzx[i];
        int zzy = zzzlVar.zzy(j, zzysVar.zza());
        zzzlVar.zzz(zzy);
        if (zzy != 0) {
            return zzy;
        }
        zzT(i);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzr() {
        this.zzt.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzs() {
        return this.zzt.zzq(zzX());
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final zzaia zzt(int i, int i2) {
        return zzU(new zzyy(i, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    @Override // com.google.android.gms.internal.ads.zzxr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long zzu(long r11) {
        /*
            r10 = this;
            java.util.List r0 = r10.zzs
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L16
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.ads.zzyl r1 = (com.google.android.gms.internal.ads.zzyl) r1
            r1.zzh()
            goto L6
        L16:
            r10.zzZ()
            com.google.android.gms.internal.ads.zzyz r0 = r10.zzD
            boolean[] r0 = r0.zzb()
            com.google.android.gms.internal.ads.zzahr r1 = r10.zzE
            boolean r1 = r1.zzb()
            r2 = 1
            if (r2 == r1) goto L2a
            r11 = 0
        L2a:
            com.google.android.gms.internal.ads.zzys r1 = r10.zzt
            boolean r3 = r1.zzg()
            boolean r4 = r1.zze(r11)
            int r5 = r10.zzH
            boolean r5 = r1.zzo(r5)
            r6 = 0
            if (r5 == 0) goto L79
            com.google.android.gms.internal.ads.zzzl[] r5 = r10.zzx
            int r5 = r5.length
            r7 = r6
        L41:
            if (r7 >= r5) goto L7e
            com.google.android.gms.internal.ads.zzzl[] r8 = r10.zzx
            r8 = r8[r7]
            com.google.android.gms.internal.ads.zzyp[] r9 = r10.zzw
            r9 = r9[r7]
            boolean r9 = r9.zzg()
            if (r9 != 0) goto L52
            goto L7b
        L52:
            int r9 = r8.zzp()
            if (r9 != 0) goto L5a
            if (r4 != 0) goto L7b
        L5a:
            boolean r9 = r10.zzC
            if (r9 == 0) goto L67
            int r9 = r8.zzo()
            boolean r8 = r8.zzw(r9)
            goto L6f
        L67:
            boolean r9 = r1.zza()
            boolean r8 = r8.zzx(r11, r9)
        L6f:
            if (r8 != 0) goto L7b
            boolean r8 = r0[r7]
            if (r8 != 0) goto L79
            boolean r8 = r10.zzB
            if (r8 != 0) goto L7b
        L79:
            r2 = r6
            goto L7e
        L7b:
            int r7 = r7 + 1
            goto L41
        L7e:
            r1.zzy(r11, r2)
            if (r2 != 0) goto Lb2
            if (r3 == 0) goto L86
            goto Lb2
        L86:
            boolean r0 = r1.zzm()
            if (r0 == 0) goto L9f
            com.google.android.gms.internal.ads.zzzl[] r0 = r10.zzx
            int r1 = r0.length
        L8f:
            if (r6 >= r1) goto L99
            r2 = r0[r6]
            r2.zzB()
            int r6 = r6 + 1
            goto L8f
        L99:
            com.google.android.gms.internal.ads.zzaco r0 = r10.zzm
            r0.zze()
            return r11
        L9f:
            com.google.android.gms.internal.ads.zzaco r0 = r10.zzm
            r0.zzb()
            com.google.android.gms.internal.ads.zzzl[] r0 = r10.zzx
            int r1 = r0.length
            r2 = r6
        La8:
            if (r2 >= r1) goto Lb2
            r3 = r0[r2]
            r3.zzg(r6)
            int r2 = r2 + 1
            goto La8
        Lb2:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzza.zzu(long):long");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        if (r13 == Long.MIN_VALUE) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0067  */
    @Override // com.google.android.gms.internal.ads.zzxr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long zzv(long r13, com.google.android.gms.internal.ads.zznq r15) {
        /*
            r12 = this;
            r12.zzZ()
            com.google.android.gms.internal.ads.zzahr r0 = r12.zzE
            boolean r0 = r0.zzb()
            r1 = 0
            if (r0 != 0) goto Le
            return r1
        Le:
            com.google.android.gms.internal.ads.zzahr r0 = r12.zzE
            com.google.android.gms.internal.ads.zzahp r0 = r0.zzc(r13)
            com.google.android.gms.internal.ads.zzahs r3 = r0.zza
            com.google.android.gms.internal.ads.zzahs r0 = r0.zzb
            long r4 = r15.zzd
            int r15 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r15 != 0) goto L1f
            return r13
        L1f:
            java.lang.String r15 = com.google.android.gms.internal.ads.zzfq.zza
            long r6 = r13 - r4
            long r4 = r4 ^ r13
            long r8 = r13 ^ r6
            int r15 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            r8 = 1
            r9 = 0
            if (r15 < 0) goto L2e
            r15 = r8
            goto L2f
        L2e:
            r15 = r9
        L2f:
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 < 0) goto L35
            r1 = r8
            goto L36
        L35:
            r1 = r9
        L36:
            r15 = r15 | r1
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r15 == 0) goto L40
            r4 = r6
            goto L48
        L40:
            r15 = 63
            long r4 = r6 >>> r15
            r10 = 1
            long r4 = r4 ^ r10
            long r4 = r4 + r1
        L48:
            r10 = -9223372036854775808
            int r15 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r15 != 0) goto L56
            int r15 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r15 != 0) goto L54
            r6 = r10
            goto L56
        L54:
            r4 = r10
            goto L60
        L56:
            int r15 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r15 != 0) goto L60
            int r15 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r15 == 0) goto L5f
            goto L54
        L5f:
            r4 = r1
        L60:
            int r15 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r15 != 0) goto L67
            if (r15 != 0) goto L70
            goto L68
        L67:
            r10 = r13
        L68:
            int r15 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r15 != 0) goto L6f
            int r15 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            goto L70
        L6f:
            r1 = r13
        L70:
            long r6 = r3.zzb
            int r15 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r15 > 0) goto L7c
            int r15 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r15 > 0) goto L7c
            r15 = r8
            goto L7d
        L7c:
            r15 = r9
        L7d:
            long r10 = r0.zzb
            int r0 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r0 > 0) goto L88
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 > 0) goto L88
            goto L89
        L88:
            r8 = r9
        L89:
            if (r15 == 0) goto L9e
            if (r8 == 0) goto L9e
            long r0 = r6 - r13
            long r13 = r10 - r13
            long r0 = java.lang.Math.abs(r0)
            long r13 = java.lang.Math.abs(r13)
            int r13 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r13 > 0) goto La3
            goto La0
        L9e:
            if (r15 == 0) goto La1
        La0:
            return r6
        La1:
            if (r8 == 0) goto La4
        La3:
            return r10
        La4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzza.zzv(long, com.google.android.gms.internal.ads.zznq):long");
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final void zzw() {
        this.zzz = true;
        this.zzr.post(this.zzp);
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final void zzx(final zzahr zzahrVar) {
        this.zzr.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyu
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzza.this.zzG(zzahrVar);
            }
        });
    }

    public final zzaia zzy() {
        return zzU(new zzyy(0, true));
    }

    @Override // com.google.android.gms.internal.ads.zzzk
    public final void zzz(zzv zzvVar) {
        this.zzr.post(this.zzp);
    }
}
