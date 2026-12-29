package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzclg extends zzcii implements zziu, zznx {
    public static final /* synthetic */ int zza = 0;
    private final Context zzb;
    private final zzckq zzc;
    private final zzabi zzd;
    private final zzciq zze;
    private final WeakReference zzf;
    private final zzzd zzg;
    private zzkc zzh;
    private ByteBuffer zzi;
    private boolean zzj;
    private zzcih zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private final String zzo;
    private final int zzp;
    private Integer zzr;
    private final ArrayList zzs;
    private volatile zzckt zzt;
    private final Object zzq = new Object();
    private final Set zzu = new HashSet();

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00eb, code lost:
    
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(com.google.android.gms.internal.ads.zzbjr.zzcJ)).booleanValue() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ee, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f7, code lost:
    
        if (r9.zzl == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00f9, code lost:
    
        r10 = new com.google.android.gms.internal.ads.zzckw(r7, r8, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0110, code lost:
    
        if (r9.zzi == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0112, code lost:
    
        r9 = new com.google.android.gms.internal.ads.zzckz(r7, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x011a, code lost:
    
        r8 = r7.zzi;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x011c, code lost:
    
        if (r8 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0122, code lost:
    
        if (r8.limit() <= 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0124, code lost:
    
        r8 = new byte[r7.zzi.limit()];
        r7.zzi.get(r8);
        r9 = new com.google.android.gms.internal.ads.zzcla(r9, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0119, code lost:
    
        r9 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0101, code lost:
    
        if (r9.zzh <= 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0103, code lost:
    
        r10 = new com.google.android.gms.internal.ads.zzcky(r7, r8, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0109, code lost:
    
        r10 = new com.google.android.gms.internal.ads.zzckx(r7, r8, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f2, code lost:
    
        if (r9.zzi == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zzclg(android.content.Context r8, com.google.android.gms.internal.ads.zzciq r9, com.google.android.gms.internal.ads.zzcir r10, java.lang.Integer r11) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzclg.<init>(android.content.Context, com.google.android.gms.internal.ads.zzciq, com.google.android.gms.internal.ads.zzcir, java.lang.Integer):void");
    }

    private final boolean zzY() {
        return this.zzt != null && this.zzt.zzl();
    }

    public final void finalize() {
        zzcii.zzf().decrementAndGet();
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            com.google.android.gms.ads.internal.util.zze.zza("SimpleExoPlayerAdapter finalize ".concat(toString()));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzA(int i) {
        Iterator it = this.zzu.iterator();
        while (it.hasNext()) {
            zzckp zzckpVar = (zzckp) ((WeakReference) it.next()).get();
            if (zzckpVar != null) {
                zzckpVar.zzk(i);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final boolean zzB() {
        return this.zzh != null;
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final int zzC() {
        return this.zzh.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final long zzD() {
        return this.zzh.zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzE(boolean z) {
        this.zzh.zzj(z);
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzF(int i) {
        this.zzc.zzk(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzG(int i) {
        this.zzc.zzl(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final long zzH() {
        return this.zzh.zzt();
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final long zzI() {
        if (zzY()) {
            return 0L;
        }
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final long zzJ() {
        if (zzY() && this.zzt.zzm()) {
            return Math.min(this.zzl, this.zzt.zzo());
        }
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final long zzK() {
        if (zzY()) {
            return this.zzt.zzp();
        }
        synchronized (this.zzq) {
            while (true) {
                ArrayList arrayList = this.zzs;
                if (!arrayList.isEmpty()) {
                    long j = this.zzn;
                    Map zzj = ((zzip) arrayList.remove(0)).zzj();
                    long j2 = 0;
                    if (zzj != null) {
                        Iterator it = zzj.entrySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Map.Entry entry = (Map.Entry) it.next();
                            if (entry != null) {
                                try {
                                    if (entry.getKey() != null && zzgvh.zze("content-length", (CharSequence) entry.getKey()) && entry.getValue() != null && ((List) entry.getValue()).get(0) != null) {
                                        j2 = Long.parseLong((String) ((List) entry.getValue()).get(0));
                                        break;
                                    }
                                } catch (NumberFormatException unused) {
                                    continue;
                                }
                            }
                        }
                    }
                    this.zzn = j + j2;
                }
            }
        }
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final int zzL() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzM(boolean z) {
        if (this.zzh == null) {
            return;
        }
        int i = 0;
        while (true) {
            this.zzh.zzF();
            if (i >= 2) {
                return;
            }
            zzabi zzabiVar = this.zzd;
            zzaav zzd = zzabiVar.zze().zzd();
            zzd.zzy(i, !z);
            zzabiVar.zzh(zzd);
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final long zzN() {
        return this.zzh.zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final long zzO() {
        return this.zzl;
    }

    public final zzxv zzR(Uri uri) {
        zzz zzzVar = new zzz();
        zzzVar.zzb(uri);
        zzak zzc = zzzVar.zzc();
        zzzd zzzdVar = this.zzg;
        zzzdVar.zza(this.zze.zzf);
        return zzzdVar.zzb(zzc);
    }

    public final /* synthetic */ zzhw zzS(String str, boolean z) {
        zzclg zzclgVar = true != z ? null : this;
        zzciq zzciqVar = this.zze;
        return new zzclj(str, zzclgVar, zzciqVar.zzd, zzciqVar.zze, zzciqVar.zzm, zzciqVar.zzn);
    }

    public final /* synthetic */ zzhw zzT(String str, boolean z) {
        zzid zzidVar = new zzid();
        zzidVar.zzb(str);
        zzidVar.zzf(true != z ? null : this);
        zzciq zzciqVar = this.zze;
        zzidVar.zzc(zzciqVar.zzd);
        zzidVar.zzd(zzciqVar.zze);
        zzidVar.zze(true);
        return zzidVar.zza();
    }

    public final /* synthetic */ zzhw zzU(String str, boolean z) {
        zzclg zzclgVar = true != z ? null : this;
        zzciq zzciqVar = this.zze;
        zzckp zzckpVar = new zzckp(str, zzclgVar, zzciqVar.zzd, zzciqVar.zze, zzciqVar.zzh);
        this.zzu.add(new WeakReference(zzckpVar));
        return zzckpVar;
    }

    public final /* synthetic */ zzhw zzV(zzhv zzhvVar) {
        zzhw zza2 = zzhvVar.zza();
        zzckr zzckrVar = new zzckr() { // from class: com.google.android.gms.internal.ads.zzcle
            @Override // com.google.android.gms.internal.ads.zzckr
            public final /* synthetic */ void zza(boolean z, long j) {
                zzclg.this.zzX(z, j);
            }
        };
        return new zzckt(this.zzb, zza2, this.zzo, this.zzp, this, zzckrVar);
    }

    public final /* synthetic */ zzni[] zzW(Handler handler, zzaff zzaffVar, zzsd zzsdVar, zzaaa zzaaaVar, zzws zzwsVar) {
        zzwh zzwhVar = zzwh.zzb;
        Context context = this.zzb;
        zzuh zzuhVar = new zzuh(context, new zzvm(context, null, null), zzwhVar, false, handler, zzsdVar, new zztu(context).zza());
        zzadr zzadrVar = new zzadr(context);
        zzadrVar.zza(zzwhVar);
        zzadrVar.zzb(handler);
        zzadrVar.zzc(zzaffVar);
        return new zzni[]{zzuhVar, zzadrVar.zzd()};
    }

    public final /* synthetic */ void zzX(boolean z, long j) {
        zzcih zzcihVar = this.zzk;
        if (zzcihVar != null) {
            zzcihVar.zzr(z, j);
        }
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final void zza(zzhw zzhwVar, zzia zziaVar, boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final void zzb(zzhw zzhwVar, zzia zziaVar, boolean z) {
        if (zzhwVar instanceof zzip) {
            synchronized (this.zzq) {
                this.zzs.add((zzip) zzhwVar);
            }
        } else if (zzhwVar instanceof zzckt) {
            this.zzt = (zzckt) zzhwVar;
            final zzcir zzcirVar = (zzcir) this.zzf.get();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue() && zzcirVar != null && this.zzt.zzk()) {
                final HashMap hashMap = new HashMap();
                hashMap.put("gcacheHit", String.valueOf(this.zzt.zzm()));
                hashMap.put("gcacheDownloaded", String.valueOf(this.zzt.zzn()));
                com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzclf
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        int i = zzclg.zza;
                        zzcir.this.zze("onGcacheInfoEvent", hashMap);
                    }
                });
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final void zzc(zzhw zzhwVar, zzia zziaVar, boolean z, int i) {
        this.zzl += i;
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final void zzd(zzhw zzhwVar, zzia zziaVar, boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zze(zznv zznvVar, int i) {
        zzcih zzcihVar = this.zzk;
        if (zzcihVar != null) {
            zzcihVar.zzs(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzg(zznv zznvVar, zzau zzauVar) {
        zzcih zzcihVar = this.zzk;
        if (zzcihVar != null) {
            zzcihVar.zzu("onPlayerError", zzauVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzh(zznv zznvVar, zzxk zzxkVar, zzxp zzxpVar, IOException iOException, boolean z) {
        zzcih zzcihVar = this.zzk;
        if (zzcihVar != null) {
            if (this.zze.zzj) {
                zzcihVar.zzv("onLoadException", iOException);
            } else {
                zzcihVar.zzu("onLoadError", iOException);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final Integer zzj() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzk(zznv zznvVar, zzv zzvVar, zzjj zzjjVar) {
        zzcir zzcirVar = (zzcir) this.zzf.get();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue() || zzcirVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        String str = zzvVar.zzo;
        if (str != null) {
            hashMap.put("audioMime", str);
        }
        String str2 = zzvVar.zzp;
        if (str2 != null) {
            hashMap.put("audioSampleMime", str2);
        }
        String str3 = zzvVar.zzk;
        if (str3 != null) {
            hashMap.put("audioCodec", str3);
        }
        zzcirVar.zze("onMetadataEvent", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzl(zznv zznvVar, zzv zzvVar, zzjj zzjjVar) {
        zzcir zzcirVar = (zzcir) this.zzf.get();
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue() || zzcirVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("frameRate", String.valueOf(zzvVar.zzA));
        hashMap.put("bitRate", String.valueOf(zzvVar.zzj));
        int i = zzvVar.zzw;
        int i2 = zzvVar.zzx;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 1 + String.valueOf(i2).length());
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        hashMap.put("resolution", sb.toString());
        String str = zzvVar.zzo;
        if (str != null) {
            hashMap.put("videoMime", str);
        }
        String str2 = zzvVar.zzp;
        if (str2 != null) {
            hashMap.put("videoSampleMime", str2);
        }
        String str3 = zzvVar.zzk;
        if (str3 != null) {
            hashMap.put("videoCodec", str3);
        }
        zzcirVar.zze("onMetadataEvent", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzm(zznv zznvVar, int i, long j) {
        this.zzm += i;
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzn(Integer num) {
        this.zzr = num;
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzo(zznv zznvVar, Object obj, long j) {
        zzcih zzcihVar = this.zzk;
        if (zzcihVar != null) {
            zzcihVar.zzD();
        }
    }

    @Override // com.google.android.gms.internal.ads.zznx
    public final void zzp(zznv zznvVar, zzbv zzbvVar) {
        zzcih zzcihVar = this.zzk;
        if (zzcihVar != null) {
            zzcihVar.zzt(zzbvVar.zzb, zzbvVar.zzc);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzq(Uri[] uriArr, String str) {
        zzr(uriArr, str, ByteBuffer.allocate(0), false);
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzr(Uri[] uriArr, String str, ByteBuffer byteBuffer, boolean z) {
        zzxv zzykVar;
        if (this.zzh != null) {
            this.zzi = byteBuffer;
            this.zzj = z;
            int length = uriArr.length;
            if (length == 1) {
                zzykVar = zzR(uriArr[0]);
            } else {
                zzxv[] zzxvVarArr = new zzxv[length];
                for (int i = 0; i < uriArr.length; i++) {
                    zzxvVarArr[i] = zzR(uriArr[i]);
                }
                zzykVar = new zzyk(false, false, new zzxd(), zzxvVarArr);
            }
            this.zzh.zzG(zzykVar);
            this.zzh.zzg();
            zzcii.zzi().incrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzs(zzcih zzcihVar) {
        this.zzk = zzcihVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzt() {
        zzkc zzkcVar = this.zzh;
        if (zzkcVar != null) {
            zzkcVar.zzE(this);
            this.zzh.zzH();
            this.zzh = null;
            zzcii.zzi().decrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzu(Surface surface, boolean z) {
        if (surface != null && !surface.isValid()) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Skipping setVideoSurface on invalid surface.");
        } else {
            zzkc zzkcVar = this.zzh;
            if (zzkcVar != null) {
                zzkcVar.zzC(surface);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzv(float f, boolean z) {
        zzkc zzkcVar = this.zzh;
        if (zzkcVar != null) {
            zzkcVar.zzB(f);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzw() {
        this.zzh.zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzx(long j) {
        this.zzh.zzb(j);
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzy(int i) {
        this.zzc.zzm(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcii
    public final void zzz(int i) {
        this.zzc.zzn(i);
    }
}
