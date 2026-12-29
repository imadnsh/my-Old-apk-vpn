package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.gms.common.util.Clock;
import java.io.IOException;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzckn extends zzcke implements zzcih {
    public static final /* synthetic */ int zzd = 0;
    private zzcii zze;
    private String zzf;
    private boolean zzg;
    private boolean zzh;
    private zzcjw zzi;
    private long zzj;
    private long zzk;

    public zzckn(zzcir zzcirVar, zzciq zzciqVar) {
        super(zzcirVar);
        zzclg zzclgVar = new zzclg(zzcirVar.getContext(), zzciqVar, (zzcir) this.zzc.get(), null);
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh("ExoPlayerAdapter initialized.");
        this.zze = zzclgVar;
        zzclgVar.zzs(this);
    }

    public static final String zzc(String str) {
        return "cache:".concat(String.valueOf(com.google.android.gms.ads.internal.util.client.zzf.zzg(str)));
    }

    private final void zzd(long j) {
        com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzckl
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzckn.this.zzb();
            }
        }, j);
    }

    private static String zzx(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        StringBuilder sb = new StringBuilder(MA2.m4672u(str.length(), 1, String.valueOf(canonicalName).length(), 1, String.valueOf(message).length()));
        AbstractC8323vk.m35210u(sb, str, "/", canonicalName, ":");
        sb.append(message);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzcke, com.google.android.gms.common.api.Releasable
    public final void release() {
        zzcii zzciiVar = this.zze;
        if (zzciiVar != null) {
            zzciiVar.zzs(null);
            this.zze.zzt();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzD() {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Precache onRenderedFirstFrame");
    }

    public final zzcii zza() {
        synchronized (this) {
            this.zzh = true;
            notify();
        }
        this.zze.zzs(null);
        zzcii zzciiVar = this.zze;
        this.zze = null;
        return zzciiVar;
    }

    public final /* synthetic */ void zzb() {
        long longValue;
        long intValue;
        boolean booleanValue;
        long j;
        long j2;
        long j3;
        String zzc = zzc(this.zzf);
        try {
            longValue = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzar)).longValue() * 1000;
            intValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzA)).intValue();
            booleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue();
        } catch (Exception e) {
            String str = this.zzf;
            String message = e.getMessage();
            String m35722h = AbstractC8432xM.m35722h(new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length()), "Failed to preload url ", str, " Exception: ", message);
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(m35722h);
            com.google.android.gms.ads.internal.zzt.zzh().zzi(e, "VideoStreamExoPlayerCache.preload");
            release();
            zzq(this.zzf, zzc, "error", zzx("error", e));
        }
        synchronized (this) {
            if (com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis() - this.zzj > longValue) {
                StringBuilder sb = new StringBuilder(String.valueOf(longValue).length() + 27);
                sb.append("Timeout reached. Limit: ");
                sb.append(longValue);
                sb.append(" ms");
                throw new IOException(sb.toString());
            }
            if (this.zzg) {
                throw new IOException("Abort requested before buffering finished. ");
            }
            if (!this.zzh) {
                if (!this.zze.zzB()) {
                    throw new IOException("ExoPlayer was released during preloading.");
                }
                long zzH = this.zze.zzH();
                if (zzH > 0) {
                    long zzN = this.zze.zzN();
                    if (zzN != this.zzk) {
                        boolean z = zzN > 0;
                        j2 = zzH;
                        j3 = zzN;
                        j = intValue;
                        zzm(this.zzf, zzc, j3, j2, z, booleanValue ? this.zze.zzI() : -1L, booleanValue ? this.zze.zzJ() : -1L, booleanValue ? this.zze.zzK() : -1L, zzcii.zzP(), zzcii.zzQ());
                        this.zzk = j3;
                    } else {
                        j = intValue;
                        j2 = zzH;
                        j3 = zzN;
                    }
                    if (j3 >= j2) {
                        zzp(this.zzf, zzc, j2);
                    } else if (this.zze.zzO() >= j && j3 > 0) {
                    }
                }
                zzd(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzas)).longValue());
                return;
            }
            com.google.android.gms.ads.internal.zzt.zzB().zzd(this.zzi);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcke
    public final boolean zze(String str) {
        return zzf(str, new String[]{str});
    }

    @Override // com.google.android.gms.internal.ads.zzcke
    public final boolean zzf(String str, String[] strArr) {
        Clock clock;
        String str2;
        String str3;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        this.zzf = str;
        String zzc = zzc(str);
        String str4 = " ms";
        String str5 = "Timeout reached. Limit: ";
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                uriArr[i] = Uri.parse(strArr[i]);
            }
            this.zze.zzq(uriArr, this.zzb);
            zzcir zzcirVar = (zzcir) this.zzc.get();
            if (zzcirVar != null) {
                zzcirVar.zzt(zzc, this);
            }
            Clock zzk = com.google.android.gms.ads.internal.zzt.zzk();
            long currentTimeMillis = zzk.currentTimeMillis();
            long longValue = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzas)).longValue();
            long longValue2 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzar)).longValue() * 1000;
            long intValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzA)).intValue();
            boolean booleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue();
            long j8 = -1;
            while (true) {
                synchronized (this) {
                    if (zzk.currentTimeMillis() - currentTimeMillis > longValue2) {
                        long j9 = longValue2;
                        StringBuilder sb = new StringBuilder(String.valueOf(j9).length() + 27);
                        sb.append(str5);
                        sb.append(j9);
                        sb.append(str4);
                        throw new IOException(sb.toString());
                    }
                    if (this.zzg) {
                        throw new IOException("Abort requested before buffering finished. ");
                    }
                    if (!this.zzh) {
                        if (!this.zze.zzB()) {
                            throw new IOException("ExoPlayer was released during preloading.");
                        }
                        long zzH = this.zze.zzH();
                        if (zzH > 0) {
                            clock = zzk;
                            long zzN = this.zze.zzN();
                            if (zzN != j8) {
                                if (zzN > 0) {
                                    j7 = longValue2;
                                    z = true;
                                } else {
                                    j7 = longValue2;
                                    z = false;
                                }
                                long j10 = longValue;
                                j5 = zzH;
                                str3 = str5;
                                j4 = j10;
                                str2 = str4;
                                j6 = zzN;
                                j2 = intValue;
                                j = j7;
                                zzm(str, zzc, j6, j5, z, booleanValue ? this.zze.zzI() : -1L, booleanValue ? this.zze.zzJ() : -1L, booleanValue ? this.zze.zzK() : -1L, zzcii.zzP(), zzcii.zzQ());
                                j8 = j6;
                            } else {
                                str3 = str5;
                                j4 = longValue;
                                j2 = intValue;
                                j5 = zzH;
                                str2 = str4;
                                j = longValue2;
                                j6 = zzN;
                            }
                            if (j6 >= j5) {
                                zzp(str, zzc, j5);
                            } else if (this.zze.zzO() < j2 || j6 <= 0) {
                                j3 = j4;
                            }
                        } else {
                            clock = zzk;
                            str2 = str4;
                            str3 = str5;
                            j = longValue2;
                            j2 = intValue;
                            j3 = longValue;
                        }
                        try {
                            wait(j3);
                        } catch (InterruptedException unused) {
                            throw new IOException("Wait interrupted.");
                        }
                    }
                }
                longValue = j3;
                str4 = str2;
                longValue2 = j;
                intValue = j2;
                str5 = str3;
                zzk = clock;
            }
            return true;
        } catch (Exception e) {
            String message = e.getMessage();
            String m35722h = AbstractC8432xM.m35722h(new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length()), "Failed to preload url ", str, " Exception: ", message);
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(m35722h);
            com.google.android.gms.ads.internal.zzt.zzh().zzi(e, "VideoStreamExoPlayerCache.preload");
            release();
            zzq(str, zzc, "error", zzx("error", e));
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcke
    public final boolean zzg(String str, String[] strArr, zzcjw zzcjwVar) {
        this.zzf = str;
        this.zzi = zzcjwVar;
        String zzc = zzc(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                uriArr[i] = Uri.parse(strArr[i]);
            }
            this.zze.zzq(uriArr, this.zzb);
            zzcir zzcirVar = (zzcir) this.zzc.get();
            if (zzcirVar != null) {
                zzcirVar.zzt(zzc, this);
            }
            this.zzj = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
            this.zzk = -1L;
            zzd(0L);
            return true;
        } catch (Exception e) {
            String message = e.getMessage();
            String m35722h = AbstractC8432xM.m35722h(new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length()), "Failed to preload url ", str, " Exception: ", message);
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(m35722h);
            com.google.android.gms.ads.internal.zzt.zzh().zzi(e, "VideoStreamExoPlayerCache.preload");
            release();
            zzq(str, zzc, "error", zzx("error", e));
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcke
    public final void zzh(int i) {
        this.zze.zzG(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcke
    public final void zzi(int i) {
        this.zze.zzF(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcke
    public final void zzj(int i) {
        this.zze.zzy(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcke
    public final void zzk(int i) {
        this.zze.zzz(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcke
    public final void zzl() {
        synchronized (this) {
            this.zzg = true;
            notify();
            release();
        }
        String str = this.zzf;
        if (str != null) {
            zzq(this.zzf, zzc(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzr(final boolean z, final long j) {
        final zzcir zzcirVar = (zzcir) this.zzc.get();
        if (zzcirVar != null) {
            zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzckm
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzcir.this.zzu(z, j);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzs(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzt(int i, int i2) {
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzu(String str, Exception exc) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Precache error", exc);
        com.google.android.gms.ads.internal.zzt.zzh().zzi(exc, "VideoStreamExoPlayerCache.onError");
    }

    @Override // com.google.android.gms.internal.ads.zzcih
    public final void zzv(String str, Exception exc) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("Precache exception", exc);
        com.google.android.gms.ads.internal.zzt.zzh().zzi(exc, "VideoStreamExoPlayerCache.onException");
    }
}
