package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.C1848C;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzlo extends zzf implements zzkc {
    public static final /* synthetic */ int zzd = 0;
    private final long zzA;
    private final zzdn zzB;
    private final zzfh zzC;
    private final zzln zzD;
    private final zzke zzE;
    private final zzke zzF;
    private int zzG;
    private int zzH;
    private boolean zzI;
    private zznp zzJ;
    private zznq zzK;
    private zzkb zzL;
    private zzax zzM;
    private zzan zzN;
    private Object zzO;
    private Surface zzP;
    private int zzQ;
    private zzez zzR;
    private zzd zzS;
    private float zzT;
    private boolean zzU;
    private boolean zzV;
    private boolean zzW;
    private int zzX;
    private boolean zzY;
    private zzan zzZ;
    private zzna zzaa;
    private int zzab;
    private long zzac;
    private long zzad;
    private zzzp zzae;
    final zzabs zzb;
    final zzax zzc;
    private final zzdt zze = new zzdt(zzdp.zza);
    private final Context zzf;
    private final zzbb zzg;
    private final zzni[] zzh;
    private final zzni[] zzi;
    private final zzabr zzj;
    private final zzea zzk;
    private final zzma zzl;
    private final zzmc zzm;
    private final zzeg zzn;
    private final CopyOnWriteArraySet zzo;
    private final zzbd zzp;
    private final List zzq;
    private final boolean zzr;
    private final zznu zzs;
    private final Looper zzt;
    private final zzaca zzu;
    private final zzdp zzv;
    private final zzkk zzw;
    private final zzlj zzx;
    private final zzfw zzy;
    private final zzfy zzz;

    static {
        zzal.zzb("media3.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public zzlo(zzka zzkaVar, zzbb zzbbVar) {
        try {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            String str = zzfq.zza;
            StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 31 + String.valueOf(str).length() + 1);
            sb.append("Init ");
            sb.append(hexString);
            sb.append(" [AndroidXMedia3/1.11.0] [");
            sb.append(str);
            sb.append(C5126m4.j.f36039e);
            zzeh.zzb("ExoPlayerImpl", sb.toString());
            this.zzf = zzkaVar.zza.getApplicationContext();
            this.zzs = (zznu) zzkaVar.zzh.apply(zzkaVar.zzb);
            this.zzX = zzkaVar.zzj;
            this.zzS = zzkaVar.zzk;
            this.zzQ = zzkaVar.zzl;
            this.zzU = false;
            this.zzA = zzkaVar.zzq;
            zzkk zzkkVar = new zzkk(this, null);
            this.zzw = zzkkVar;
            this.zzx = new zzlj(null);
            zzni[] zza = ((zznn) zzkaVar.zzc.zza()).zza(new Handler(zzkaVar.zzi), zzkkVar, zzkkVar, zzkkVar, zzkkVar);
            this.zzh = zza;
            int length = zza.length;
            this.zzi = new zzni[2];
            int i = 0;
            while (true) {
                zzni[] zzniVarArr = this.zzi;
                int length2 = zzniVarArr.length;
                if (i >= 2) {
                    break;
                }
                zzni zzniVar = this.zzh[i];
                zzniVarArr[i] = null;
                i++;
            }
            zzabr zzabrVar = (zzabr) zzkaVar.zze.zza();
            this.zzj = zzabrVar;
            zzaca zzacaVar = (zzaca) zzkaVar.zzg.zza();
            this.zzu = zzacaVar;
            this.zzr = zzkaVar.zzm;
            this.zzK = zzkaVar.zzn;
            this.zzJ = zzkaVar.zzo;
            Looper looper = zzkaVar.zzi;
            this.zzt = looper;
            zzdp zzdpVar = zzkaVar.zzb;
            this.zzv = zzdpVar;
            this.zzg = zzbbVar;
            this.zzad = C1848C.TIME_UNSET;
            this.zzn = new zzeg(looper, zzdpVar, new zzec() { // from class: com.google.android.gms.internal.ads.zzli
                @Override // com.google.android.gms.internal.ads.zzec
                public final /* synthetic */ void zza(Object obj, zzs zzsVar) {
                    zzlo.this.zzJ((zzaz) obj, zzsVar);
                }
            });
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.zzo = copyOnWriteArraySet;
            this.zzq = new ArrayList();
            this.zzae = new zzzp(0);
            this.zzL = zzkb.zza;
            int length3 = this.zzh.length;
            zzabs zzabsVar = new zzabs(new zznl[2], new zzabk[2], zzbn.zza, null);
            this.zzb = zzabsVar;
            this.zzp = new zzbd();
            zzaw zzawVar = new zzaw();
            zzawVar.zzc(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            zzabrVar.zzf();
            zzawVar.zzb(29, true);
            zzawVar.zzb(23, false);
            zzawVar.zzb(25, false);
            zzawVar.zzb(33, false);
            zzawVar.zzb(26, false);
            zzawVar.zzb(34, false);
            zzax zze = zzawVar.zze();
            this.zzc = zze;
            zzaw zzawVar2 = new zzaw();
            zzawVar2.zzd(zze);
            zzawVar2.zza(4);
            zzawVar2.zza(10);
            this.zzM = zzawVar2.zze();
            this.zzk = zzdpVar.zzd(looper, null);
            zzma zzmaVar = new zzma() { // from class: com.google.android.gms.internal.ads.zzkl
                @Override // com.google.android.gms.internal.ads.zzma
                public final /* synthetic */ void zza(zzlz zzlzVar) {
                    zzlo.this.zzK(zzlzVar);
                }
            };
            this.zzl = zzmaVar;
            this.zzaa = zzna.zza(zzabsVar);
            this.zzs.zzx(zzbbVar, looper);
            final zzqn zzqnVar = new zzqn(zzkaVar.zzx);
            zzmc zzmcVar = new zzmc(this.zzf, this.zzh, this.zzi, zzabrVar, zzabsVar, (zzmg) zzkaVar.zzf.zza(), zzacaVar, 0, false, this.zzs, this.zzK, zzkaVar.zzA, zzkaVar.zzp, false, zzkaVar.zzy, false, looper, zzdpVar, zzmaVar, zzqnVar, null, this.zzL, this.zzx, zzkaVar.zzz);
            this.zzm = zzmcVar;
            Looper zzo = zzmcVar.zzo();
            this.zzT = 1.0f;
            zzan zzanVar = zzan.zza;
            this.zzN = zzanVar;
            this.zzZ = zzanVar;
            this.zzab = -1;
            int i2 = zzda.zza;
            this.zzV = true;
            zze(this.zzs);
            zzacaVar.zzf(new Handler(looper), this.zzs);
            copyOnWriteArraySet.add(this.zzw);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                final Context context = this.zzf;
                final boolean z = zzkaVar.zzv;
                zzdpVar.zzd(zzmcVar.zzo(), null).zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzkd
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzqj zza2 = zzqj.zza(context);
                        if (zza2 == null) {
                            zzeh.zzc("ExoPlayerImpl", "MediaMetricsService unavailable.");
                            return;
                        }
                        if (z) {
                            this.zzD(zza2);
                        }
                        zzqnVar.zzb(zza2.zzb());
                    }
                });
            }
            zzdn zzdnVar = new zzdn(0, zzo, looper, zzdpVar, new zzdm() { // from class: com.google.android.gms.internal.ads.zzkw
                @Override // com.google.android.gms.internal.ads.zzdm
                public final /* synthetic */ void zza(Object obj, Object obj2) {
                    int intValue = ((Integer) obj2).intValue();
                    zzlo.this.zzL(((Integer) obj).intValue(), intValue);
                }
            });
            this.zzB = zzdnVar;
            zzdnVar.zzd(new Runnable() { // from class: com.google.android.gms.internal.ads.zzlb
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzlo.this.zzM();
                }
            });
            new zzbz(zzkaVar.zza, zzo, zzkaVar.zzi, this.zzw, zzdpVar);
            boolean z2 = (zzkaVar.zzs == Integer.MAX_VALUE || zzkaVar.zzt == Integer.MAX_VALUE) ? false : true;
            zzfw zzfwVar = new zzfw(zzkaVar.zza, zzo, zzdpVar);
            this.zzy = zzfwVar;
            zzfwVar.zza(z2);
            this.zzz = new zzfy(zzkaVar.zza, zzo, zzdpVar);
            int i4 = zzm.zza;
            zzbv zzbvVar = zzbv.zza;
            this.zzR = zzez.zza;
            this.zzD = i3 >= 34 ? new zzln(this, zzkaVar.zza, null) : null;
            this.zzE = new zzke(this, 1, null);
            this.zzF = new zzke(this, 2, null);
            this.zzC = new zzfh(this, this.zzw, zzdpVar, zzkaVar.zzr, zzkaVar.zzs, zzkaVar.zzt, zzkaVar.zzu);
            zzmcVar.zzg(this.zzJ);
            zzmcVar.zzi(this.zzS, false);
            zzav(1, 3, this.zzS);
            zzav(2, 4, Integer.valueOf(this.zzQ));
            zzav(2, 5, 0);
            zzav(1, 9, Boolean.valueOf(this.zzU));
            zzav(6, 8, this.zzx);
            zzav(-1, 16, Integer.valueOf(this.zzX));
            this.zze.zza();
        } catch (Throwable th) {
            this.zze.zza();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzaf, reason: merged with bridge method [inline-methods] */
    public final void zzP(zzjr zzjrVar) {
        zzna zznaVar = this.zzaa;
        zzna zzam = zzam(zznaVar.zzh(zznaVar.zzb), SystemClock.elapsedRealtime());
        zzam.zzr = zzam.zzt;
        zzam.zzs = 0L;
        zzna zzan = zzan(zzam, 1);
        if (zzjrVar != null) {
            zzan = zzan.zzf(zzjrVar);
        }
        this.zzG++;
        this.zzm.zzh();
        zzaj(zzan, 0, false, 5, C1848C.TIME_UNSET, -1, false);
    }

    private final int zzag(zzna zznaVar) {
        zzbf zzbfVar = zznaVar.zza;
        return zzbfVar.zzg() ? this.zzab : zzbfVar.zzo(zznaVar.zzb.zza, this.zzp).zzc;
    }

    private final long zzah(zzna zznaVar) {
        zzxt zzxtVar = zznaVar.zzb;
        if (!zzxtVar.zzb()) {
            return zzfq.zzs(zzai(zznaVar));
        }
        zzbf zzbfVar = zznaVar.zza;
        zzbfVar.zzo(zzxtVar.zza, this.zzp);
        long j = zznaVar.zzc;
        if (j == C1848C.TIME_UNSET) {
            long j2 = zzbfVar.zzb(zzag(zznaVar), this.zza, 0L).zzl;
            return zzfq.zzs(0L);
        }
        return zzfq.zzs(j) + zzfq.zzs(0L);
    }

    private final long zzai(zzna zznaVar) {
        zzbf zzbfVar = zznaVar.zza;
        if (zzbfVar.zzg()) {
            return zzfq.zzt(this.zzac);
        }
        long zzl = zznaVar.zzq ? zznaVar.zzl(SystemClock.elapsedRealtime()) : zznaVar.zzt;
        if (zznaVar == this.zzaa) {
            long j = this.zzad;
            if (j == C1848C.TIME_UNSET || zzl >= j) {
                this.zzad = zzl;
            } else {
                zzl = j;
            }
        }
        zzxt zzxtVar = zznaVar.zzb;
        if (zzxtVar.zzb()) {
            return zzl;
        }
        zzap(zzbfVar, zzxtVar, zzl);
        return zzl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
    
        if (r7 == false) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04bd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x04c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x04d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0506 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0514 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x040c  */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzaj(final com.google.android.gms.internal.ads.zzna r34, final int r35, boolean r36, int r37, long r38, int r40, boolean r41) {
        /*
            Method dump skipped, instructions count: 1342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzlo.zzaj(com.google.android.gms.internal.ads.zzna, int, boolean, int, long, int, boolean):void");
    }

    private static long zzak(zzna zznaVar) {
        zzbe zzbeVar = new zzbe();
        zzbd zzbdVar = new zzbd();
        zzbf zzbfVar = zznaVar.zza;
        zzbfVar.zzo(zznaVar.zzb.zza, zzbdVar);
        long j = zznaVar.zzc;
        if (j != C1848C.TIME_UNSET) {
            return j;
        }
        long j2 = zzbfVar.zzb(zzbdVar.zzc, zzbeVar, 0L).zzl;
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.android.gms.internal.ads.zzna zzal(com.google.android.gms.internal.ads.zzna r25, com.google.android.gms.internal.ads.zzbf r26, android.util.Pair r27) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzlo.zzal(com.google.android.gms.internal.ads.zzna, com.google.android.gms.internal.ads.zzbf, android.util.Pair):com.google.android.gms.internal.ads.zzna");
    }

    private static zzna zzam(zzna zznaVar, long j) {
        return zznaVar.zzq ? zznaVar.zzj(j) : zznaVar;
    }

    private static zzna zzan(zzna zznaVar, int i) {
        zzna zze = zznaVar.zze(i);
        return (i == 1 || i == 4) ? zze.zzg(false) : zze;
    }

    private final Pair zzao(zzbf zzbfVar, int i, long j) {
        if (zzbfVar.zzg()) {
            this.zzab = i;
            if (j == C1848C.TIME_UNSET) {
                j = 0;
            }
            this.zzac = j;
            return null;
        }
        if (i == -1 || i >= zzbfVar.zza()) {
            i = zzbfVar.zzk(false);
            long j2 = zzbfVar.zzb(i, this.zza, 0L).zzl;
            j = zzfq.zzs(0L);
        }
        return zzbfVar.zzm(this.zza, this.zzp, i, zzfq.zzt(j));
    }

    private final long zzap(zzbf zzbfVar, zzxt zzxtVar, long j) {
        zzbfVar.zzo(zzxtVar.zza, this.zzp);
        return j;
    }

    private final zzne zzaq(zznd zzndVar) {
        int zzag = zzag(this.zzaa);
        zzbf zzbfVar = this.zzaa.zza;
        if (zzag == -1) {
            zzag = 0;
        }
        zzdp zzdpVar = this.zzv;
        zzmc zzmcVar = this.zzm;
        return new zzne(zzmcVar, zzndVar, zzbfVar, zzag, zzdpVar, zzmcVar.zzo());
    }

    private final void zzar(Object obj) {
        Object obj2 = this.zzO;
        boolean z = false;
        if (obj2 != null && obj2 != obj) {
            z = true;
        }
        boolean zzm = this.zzm.zzm(obj, z ? this.zzA : C1848C.TIME_UNSET);
        if (z) {
            Object obj3 = this.zzO;
            Surface surface = this.zzP;
            if (obj3 == surface) {
                surface.release();
                this.zzP = null;
            }
        }
        this.zzO = obj;
        if (zzm) {
            return;
        }
        zzP(zzjr.zzc(new zzmd(3), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzas, reason: merged with bridge method [inline-methods] */
    public final void zzS(final int i, final int i2) {
        if (i == this.zzR.zza() && i2 == this.zzR.zzb()) {
            return;
        }
        this.zzR = new zzez(i, i2);
        zzeg zzegVar = this.zzn;
        zzegVar.zze(24, new zzeb() { // from class: com.google.android.gms.internal.ads.zzky
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                int i3 = zzlo.zzd;
                ((zzaz) obj).zzu(i, i2);
            }
        });
        zzegVar.zzf();
        zzav(2, 14, new zzez(i, i2));
    }

    private final void zzat() {
        int zzh = zzh();
        if (zzh != 2 && zzh != 3) {
            this.zzy.zzb(false);
            this.zzz.zza(false);
        } else {
            zzau();
            boolean z = this.zzaa.zzp;
            this.zzy.zzb(zzk());
            this.zzz.zza(zzk());
        }
    }

    private final void zzau() {
        this.zze.zzd();
        Looper looper = this.zzt;
        if (Thread.currentThread() != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = zzfq.zza;
            Locale locale = Locale.US;
            String m4594k = AbstractC0804Lz.m4594k("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.zzV) {
                throw new IllegalStateException(m4594k);
            }
            zzeh.zzd("ExoPlayerImpl", m4594k, this.zzW ? null : new IllegalStateException());
            this.zzW = true;
        }
    }

    private final void zzav(int i, int i2, Object obj) {
        zzni[] zzniVarArr = this.zzh;
        int length = zzniVarArr.length;
        for (int i3 = 0; i3 < 2; i3++) {
            zzni zzniVar = zzniVarArr[i3];
            if (i == -1 || zzniVar.zza() == i) {
                zzne zzaq = zzaq(zzniVar);
                zzaq.zzb(i2);
                zzaq.zzd(obj);
                zzaq.zzg();
            }
        }
        zzni[] zzniVarArr2 = this.zzi;
        int length2 = zzniVarArr2.length;
        for (int i4 = 0; i4 < 2; i4++) {
            zzni zzniVar2 = zzniVarArr2[i4];
            if (zzniVar2 != null && (i == -1 || zzniVar2.zza() == i)) {
                zzne zzaq2 = zzaq(zzniVar2);
                zzaq2.zzb(i2);
                zzaq2.zzd(obj);
                zzaq2.zzg();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzA() {
        zzau();
        return zzah(this.zzaa);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzB(float f) {
        zzau();
        String str = zzfq.zza;
        final float max = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(f, 1.0f));
        if (this.zzT == max) {
            return;
        }
        this.zzT = max;
        this.zzm.zzj(max);
        zzeg zzegVar = this.zzn;
        zzegVar.zze(22, new zzeb() { // from class: com.google.android.gms.internal.ads.zzld
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                int i = zzlo.zzd;
                ((zzaz) obj).zzr(max);
            }
        });
        zzegVar.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzC(Surface surface) {
        zzau();
        zzar(surface);
        int i = surface == null ? 0 : -1;
        zzS(i, i);
    }

    @Override // com.google.android.gms.internal.ads.zzkc
    public final void zzD(zznx zznxVar) {
        this.zzs.zzv(zznxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzkc
    public final void zzE(zznx zznxVar) {
        zzau();
        this.zzs.zzw(zznxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzkc
    public final int zzF() {
        zzau();
        int length = this.zzh.length;
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzkc
    public final void zzG(zzxv zzxvVar) {
        zzau();
        List singletonList = Collections.singletonList(zzxvVar);
        zzau();
        zzau();
        zzag(this.zzaa);
        zzu();
        this.zzG++;
        List list = this.zzq;
        list.clear();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < singletonList.size(); i++) {
            zzmw zzmwVar = new zzmw((zzxv) singletonList.get(i), this.zzr);
            arrayList.add(zzmwVar);
            list.add(i, new zzlk(zzmwVar.zzb, zzmwVar.zza));
        }
        this.zzae = this.zzae.zzg().zzf(0, arrayList.size());
        zzng zzngVar = new zzng(list, this.zzae);
        if (!zzngVar.zzg() && zzngVar.zza() < 0) {
            throw new zzw(zzngVar, -1, C1848C.TIME_UNSET);
        }
        int zzk = zzngVar.zzk(false);
        zzna zzal = zzal(this.zzaa, zzngVar, zzao(zzngVar, zzk, C1848C.TIME_UNSET));
        int i2 = zzal.zze;
        if (i2 == 1) {
            i2 = 1;
        } else {
            if (!zzngVar.zzg()) {
                if (zzk != -1) {
                    if (zzk < zzngVar.zza()) {
                        i2 = 2;
                    }
                }
            }
            i2 = 4;
        }
        zzna zzan = zzan(zzal, i2);
        this.zzm.zzz(arrayList, zzk, zzfq.zzt(C1848C.TIME_UNSET), this.zzae);
        zzaj(zzan, 0, (this.zzaa.zzb.zza.equals(zzan.zzb.zza) || this.zzaa.zza.zzg()) ? false : true, 4, zzai(zzan), -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzkc
    public final void zzH() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = zzfq.zza;
        String zza = zzal.zza();
        StringBuilder sb = new StringBuilder(MA2.m4672u(String.valueOf(hexString).length(), 34, String.valueOf(str).length(), 3, String.valueOf(zza).length()) + 1);
        AbstractC8323vk.m35210u(sb, "Release ", hexString, " [AndroidXMedia3/1.11.0] [", str);
        sb.append("] [");
        sb.append(zza);
        sb.append(C5126m4.j.f36039e);
        zzeh.zzb("ExoPlayerImpl", sb.toString());
        zzau();
        this.zzy.zzb(false);
        this.zzz.zza(false);
        zzln zzlnVar = this.zzD;
        if (zzlnVar != null && Build.VERSION.SDK_INT >= 34) {
            zzlnVar.zza();
        }
        this.zzC.zza();
        if (!this.zzm.zzn()) {
            zzeg zzegVar = this.zzn;
            zzegVar.zze(10, zzlc.zza);
            zzegVar.zzf();
        }
        this.zzn.zzg();
        this.zzk.zzl(null);
        zzaca zzacaVar = this.zzu;
        zznu zznuVar = this.zzs;
        zzacaVar.zzg(zznuVar);
        zzna zzam = zzam(this.zzaa, SystemClock.elapsedRealtime());
        this.zzaa = zzam;
        zzna zzan = zzan(zzam, 1);
        this.zzaa = zzan;
        zzna zzh = zzan.zzh(zzan.zzb);
        this.zzaa = zzh;
        zzh.zzr = zzh.zzt;
        this.zzaa.zzs = 0L;
        zznuVar.zzy();
        Surface surface = this.zzP;
        if (surface != null) {
            surface.release();
            this.zzP = null;
        }
        int i = zzda.zza;
        this.zzY = true;
        if (this.zzaa.zza.zzg()) {
            return;
        }
        zzna zznaVar = this.zzaa;
        boolean z = zznaVar.zza.zze(zznaVar.zzb.zza) != -1;
        Locale locale = Locale.US;
        zzna zznaVar2 = this.zzaa;
        zzgvz.zzi(z, String.format(locale, "periodUid %s not found in timeline %s with size %d", zznaVar2.zzb.zza, zznaVar2.zza.getClass().getName(), Integer.valueOf(this.zzaa.zza.zza())));
    }

    public final zzjr zzI() {
        zzau();
        return this.zzaa.zzf;
    }

    public final /* synthetic */ void zzJ(zzaz zzazVar, zzs zzsVar) {
        zzazVar.zza(this.zzg, new zzay(zzsVar));
    }

    public final /* synthetic */ void zzK(final zzlz zzlzVar) {
        this.zzk.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzla
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzlo.this.zzO(zzlzVar);
            }
        });
    }

    public final /* synthetic */ void zzL(int i, final int i2) {
        zzau();
        this.zzm.zzk(i2, false);
        zzeb zzebVar = new zzeb() { // from class: com.google.android.gms.internal.ads.zzkz
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                int i3 = zzlo.zzd;
                ((zzaz) obj).zzq(i2);
            }
        };
        zzeg zzegVar = this.zzn;
        zzegVar.zze(21, zzebVar);
        zzegVar.zzf();
    }

    public final /* synthetic */ void zzM() {
        String str = zzfq.zza;
        int generateAudioSessionId = zzcj.zza(this.zzf).generateAudioSessionId();
        if (generateAudioSessionId == -1) {
            generateAudioSessionId = 0;
        }
        zzdn zzdnVar = this.zzB;
        if (((Integer) zzdnVar.zza()).intValue() != generateAudioSessionId) {
            zzdnVar.zzc(Integer.valueOf(generateAudioSessionId));
            this.zzm.zzk(generateAudioSessionId, true);
        }
    }

    public final /* synthetic */ void zzN(zzaz zzazVar) {
        zzazVar.zzg(this.zzM);
    }

    public final /* synthetic */ void zzO(zzlz zzlzVar) {
        int i;
        long j;
        boolean z;
        int i2 = this.zzG - zzlzVar.zzb;
        this.zzG = i2;
        boolean z2 = true;
        if (zzlzVar.zzc) {
            this.zzH = zzlzVar.zzd;
            this.zzI = true;
        }
        if (i2 == 0) {
            zzbf zzbfVar = zzlzVar.zza.zza;
            int i3 = -1;
            if (!this.zzaa.zza.zzg() && zzbfVar.zzg()) {
                this.zzab = -1;
                this.zzac = 0L;
            }
            if (!zzbfVar.zzg()) {
                List zzw = ((zzng) zzbfVar).zzw();
                int size = zzw.size();
                List list = this.zzq;
                zzgvz.zzh(size == list.size());
                for (int i4 = 0; i4 < zzw.size(); i4++) {
                    ((zzlk) list.get(i4)).zzc((zzbf) zzw.get(i4));
                }
            }
            boolean z3 = this.zzI;
            long j2 = C1848C.TIME_UNSET;
            if (z3) {
                boolean z4 = zzlzVar.zza.zza.zzg() && this.zzaa.zza.zzg();
                boolean zzc = zzlzVar.zza.zzb.zzc(this.zzaa.zzb);
                long j3 = zzlzVar.zza.zzd;
                long j4 = this.zzaa.zzt;
                if (z4 || (zzc && j3 == j4)) {
                    z2 = false;
                }
                if (z2) {
                    i3 = zzs();
                    if (zzbfVar.zzg() || zzlzVar.zza.zzb.zzb()) {
                        j2 = zzlzVar.zza.zzd;
                    } else {
                        zzna zznaVar = zzlzVar.zza;
                        zzxt zzxtVar = zznaVar.zzb;
                        long j5 = zznaVar.zzd;
                        zzap(zzbfVar, zzxtVar, j5);
                        j2 = j5;
                    }
                }
                z = z2;
                long j6 = j2;
                i = i3;
                j = j6;
            } else {
                i = -1;
                j = -9223372036854775807L;
                z = false;
            }
            this.zzI = false;
            zzaj(zzlzVar.zza, 1, z, this.zzH, j, i, false);
        }
    }

    public final /* synthetic */ void zzQ(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        zzar(surface);
        this.zzP = surface;
    }

    public final /* synthetic */ void zzR(Object obj) {
        zzar(null);
    }

    public final /* synthetic */ void zzT(int i, int i2, Object obj) {
        zzav(1, 19, obj);
    }

    public final /* synthetic */ zzeg zzU() {
        return this.zzn;
    }

    public final /* synthetic */ zznu zzV() {
        return this.zzs;
    }

    public final /* synthetic */ Looper zzW() {
        return this.zzt;
    }

    public final /* synthetic */ zzdp zzX() {
        return this.zzv;
    }

    public final /* synthetic */ zzdn zzY() {
        return this.zzB;
    }

    public final /* synthetic */ zzke zzZ() {
        return this.zzE;
    }

    public final /* synthetic */ zzke zzaa() {
        return this.zzF;
    }

    public final /* synthetic */ Object zzab() {
        return this.zzO;
    }

    public final /* synthetic */ boolean zzac() {
        return this.zzU;
    }

    public final /* synthetic */ void zzad(boolean z) {
        this.zzU = z;
    }

    public final /* synthetic */ boolean zzae() {
        return this.zzY;
    }

    @Override // com.google.android.gms.internal.ads.zzf
    public final void zzc(int i, long j, int i2, boolean z) {
        zzau();
        if (i == -1) {
            return;
        }
        zzgvz.zza(i >= 0);
        zzbf zzbfVar = this.zzaa.zza;
        if (zzbfVar.zzg() || i < zzbfVar.zza()) {
            this.zzs.zzA();
            this.zzG++;
            if (zzx()) {
                zzeh.zzc("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                zzlz zzlzVar = new zzlz(this.zzaa);
                zzlzVar.zza(1);
                this.zzl.zza(zzlzVar);
                return;
            }
            zzna zznaVar = this.zzaa;
            int i3 = zznaVar.zze;
            if (i3 == 3 || (i3 == 4 && !zzbfVar.zzg())) {
                zznaVar = zzan(this.zzaa, 2);
            }
            int zzs = zzs();
            zzna zzal = zzal(zznaVar, zzbfVar, zzao(zzbfVar, i, j));
            this.zzm.zzf(zzbfVar, i, zzfq.zzt(j));
            zzaj(zzal, 0, true, 1, zzai(zzal), zzs, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final Looper zzd() {
        return this.zzt;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zze(zzaz zzazVar) {
        zzazVar.getClass();
        this.zzn.zzc(zzazVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzf(zzaz zzazVar) {
        zzau();
        zzazVar.getClass();
        this.zzn.zzd(zzazVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzg() {
        zzau();
        zzna zznaVar = this.zzaa;
        if (zznaVar.zze != 1) {
            return;
        }
        zzna zzf = zznaVar.zzf(null);
        zzna zzan = zzan(zzf, true != zzf.zza.zzg() ? 2 : 4);
        this.zzG++;
        this.zzm.zzd();
        zzaj(zzan, 1, false, 5, C1848C.TIME_UNSET, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzh() {
        zzau();
        return this.zzaa.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzi() {
        zzau();
        return this.zzaa.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzj(boolean z) {
        zzau();
        zzna zznaVar = this.zzaa;
        int i = zznaVar.zzn;
        int i2 = 0;
        if (i == 1) {
            if (z) {
                i = 1;
            } else {
                i = 1;
                i2 = 1;
            }
        }
        if (zznaVar.zzl == z && i == i2 && zznaVar.zzm == 1) {
            return;
        }
        this.zzG++;
        zzna zzi = zzam(zznaVar, SystemClock.elapsedRealtime()).zzi(z, 1, i2);
        this.zzm.zze(z, 1, i2);
        zzaj(zzi, 0, false, 5, C1848C.TIME_UNSET, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final boolean zzk() {
        zzau();
        return this.zzaa.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzl() {
        zzau();
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final boolean zzm() {
        zzau();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final zzav zzn() {
        zzau();
        return this.zzaa.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzo() {
        zzau();
        zzP(null);
        new zzda(zzgzb.zzi(), this.zzaa.zzt);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final zzbn zzp() {
        zzau();
        return this.zzaa.zzi.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final zzbf zzq() {
        zzau();
        return this.zzaa.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzr() {
        zzau();
        if (!this.zzaa.zza.zzg()) {
            zzna zznaVar = this.zzaa;
            return zznaVar.zza.zze(zznaVar.zzb.zza);
        }
        int i = this.zzab;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzs() {
        zzau();
        int zzag = zzag(this.zzaa);
        if (zzag == -1) {
            return 0;
        }
        return zzag;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzt() {
        zzau();
        if (!zzx()) {
            zzbf zzq = zzq();
            return zzq.zzg() ? C1848C.TIME_UNSET : zzfq.zzs(zzq.zzb(zzs(), this.zza, 0L).zzm);
        }
        zzna zznaVar = this.zzaa;
        zzxt zzxtVar = zznaVar.zzb;
        zzbf zzbfVar = zznaVar.zza;
        Object obj = zzxtVar.zza;
        zzbd zzbdVar = this.zzp;
        zzbfVar.zzo(obj, zzbdVar);
        return zzfq.zzs(zzbdVar.zzh(zzxtVar.zzb, zzxtVar.zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzu() {
        zzau();
        return zzfq.zzs(zzai(this.zzaa));
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzv() {
        zzau();
        if (zzx()) {
            zzna zznaVar = this.zzaa;
            return zznaVar.zzk.equals(zznaVar.zzb) ? zzfq.zzs(this.zzaa.zzr) : zzt();
        }
        zzau();
        if (this.zzaa.zza.zzg()) {
            return this.zzac;
        }
        zzna zznaVar2 = this.zzaa;
        long j = 0;
        if (zznaVar2.zzk.zzd != zznaVar2.zzb.zzd) {
            return zzfq.zzs(zznaVar2.zza.zzb(zzs(), this.zza, 0L).zzm);
        }
        long j2 = zznaVar2.zzr;
        if (this.zzaa.zzk.zzb()) {
            zzna zznaVar3 = this.zzaa;
            zznaVar3.zza.zzo(zznaVar3.zzk.zza, this.zzp).zzc(this.zzaa.zzk.zzb);
        } else {
            j = j2;
        }
        zzna zznaVar4 = this.zzaa;
        zzap(zznaVar4.zza, zznaVar4.zzk, j);
        return zzfq.zzs(j);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzw() {
        zzau();
        return zzfq.zzs(this.zzaa.zzs);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final boolean zzx() {
        zzau();
        return this.zzaa.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzy() {
        zzau();
        if (zzx()) {
            return this.zzaa.zzb.zzb;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzz() {
        zzau();
        if (zzx()) {
            return this.zzaa.zzb.zzc;
        }
        return -1;
    }
}
