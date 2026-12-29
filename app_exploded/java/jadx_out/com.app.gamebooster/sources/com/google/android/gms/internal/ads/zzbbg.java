package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.media3.common.PlaybackException;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbbg implements zzbbj {
    private static zzbbg zzb;
    private final Context zzc;
    private final zzgbi zzd;
    private final zzgbp zze;
    private final zzgbr zzf;
    private final zzbcl zzg;
    private final zzfzx zzh;
    private final Executor zzi;
    private final zzbet zzj;
    private final zzgbo zzk;
    private final zzbda zzm;
    private final zzbcs zzn;
    private final zzbcj zzo;
    private volatile boolean zzq;
    private volatile boolean zzr;
    volatile long zza = 0;
    private final Object zzp = new Object();
    private final CountDownLatch zzl = new CountDownLatch(1);

    public zzbbg(Context context, zzfzx zzfzxVar, zzgbi zzgbiVar, zzgbp zzgbpVar, zzgbr zzgbrVar, zzbcl zzbclVar, Executor executor, zzfzs zzfzsVar, zzbet zzbetVar, zzbda zzbdaVar, zzbcs zzbcsVar, zzbcj zzbcjVar) {
        this.zzr = false;
        this.zzc = context;
        this.zzh = zzfzxVar;
        this.zzd = zzgbiVar;
        this.zze = zzgbpVar;
        this.zzf = zzgbrVar;
        this.zzg = zzbclVar;
        this.zzi = executor;
        this.zzj = zzbetVar;
        this.zzm = zzbdaVar;
        this.zzn = zzbcsVar;
        this.zzo = zzbcjVar;
        this.zzr = false;
        this.zzk = new zzbbe(this, zzfzsVar);
    }

    public static synchronized zzbbg zza(Context context, zzaxl zzaxlVar, boolean z) {
        zzbbg zzs;
        synchronized (zzbbg.class) {
            zzfzy zzh = zzfzz.zzh();
            zzh.zza(zzaxlVar.zza());
            zzh.zzb(zzaxlVar.zzb());
            zzs = zzs(context, Executors.newCachedThreadPool(), zzh.zzh(), z);
        }
        return zzs;
    }

    private static synchronized zzbbg zzs(Context context, Executor executor, zzfzz zzfzzVar, boolean z) {
        zzbbg zzbbgVar;
        synchronized (zzbbg.class) {
            try {
                if (zzb == null) {
                    zzfzx zza = zzfzx.zza(context, executor, z);
                    zzbbu zza2 = zzbbu.zza(context);
                    zzbda zza3 = zzbda.zza(context, executor);
                    zzbcs zzbcsVar = new zzbcs();
                    zzbcj zzbcjVar = new zzbcj();
                    zzgan zza4 = zzgan.zza(context, executor, zza, zzfzzVar);
                    zzbck zzbckVar = new zzbck(context);
                    zzbcl zzbclVar = new zzbcl(zzfzzVar, zza4, new zzbcy(context, zzbckVar), zzbckVar, zza2, zza3, zzbcsVar, zzbcjVar);
                    zzbet zzb2 = zzgav.zzb(context, zza);
                    zzfzs zzfzsVar = new zzfzs();
                    zzbbg zzbbgVar2 = new zzbbg(context, zza, new zzgbi(context, zzb2), new zzgbp(context, zzb2, new zzbbd(zza), ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdt)).booleanValue()), new zzgbr(context, zzbclVar, zza, zzfzsVar, false), zzbclVar, executor, zzfzsVar, zzb2, zza3, zzbcsVar, zzbcjVar);
                    zzb = zzbbgVar2;
                    zzbbgVar2.zzc();
                    zzb.zzm();
                }
                zzbbgVar = zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbbgVar;
    }

    private final zzgbh zzt(int i) {
        if (zzgav.zza(this.zzj)) {
            return ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdr)).booleanValue() ? this.zze.zzc(1) : this.zzd.zzb(1);
        }
        return null;
    }

    public final synchronized boolean zzb() {
        return this.zzr;
    }

    public final synchronized void zzc() {
        long currentTimeMillis = System.currentTimeMillis();
        zzgbh zzt = zzt(1);
        if (zzt == null) {
            this.zzh.zzb(4013, System.currentTimeMillis() - currentTimeMillis);
        } else if (this.zzf.zza(zzt)) {
            this.zzr = true;
            this.zzl.countDown();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzd(MotionEvent motionEvent) {
        zzgaa zzb2 = this.zzf.zzb();
        if (zzb2 != null) {
            try {
                zzb2.zzd(null, motionEvent);
            } catch (zzgbq e) {
                this.zzh.zzc(e.zza(), -1L, e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zze(int i, int i2, int i3) {
        DisplayMetrics displayMetrics;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznQ)).booleanValue() || (displayMetrics = this.zzc.getResources().getDisplayMetrics()) == null) {
            return;
        }
        float f = i;
        float f2 = displayMetrics.density;
        float f3 = i2;
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 0, f * f2, f3 * f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0);
        zzd(obtain);
        obtain.recycle();
        float f4 = displayMetrics.density;
        MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 2, f * f4, f3 * f4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0);
        zzd(obtain2);
        obtain2.recycle();
        float f5 = displayMetrics.density;
        MotionEvent obtain3 = MotionEvent.obtain(0L, i3, 1, f * f5, f3 * f5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0);
        zzd(obtain3);
        obtain3.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzf(Context context, String str, View view, Activity activity) {
        this.zzm.zzb();
        this.zzn.zzc();
        zzm();
        zzgaa zzb2 = this.zzf.zzb();
        if (zzb2 == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        String zzc = zzb2.zzc(context, null, str, view, activity);
        this.zzh.zzd(5000, System.currentTimeMillis() - currentTimeMillis, zzc, null);
        return zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzg(Context context, String str, View view) {
        return zzf(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzh(View view) {
        this.zzg.zza(view);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzi(StackTraceElement[] stackTraceElementArr) {
        this.zzo.zza(Arrays.asList(stackTraceElementArr));
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzj(Context context, View view, Activity activity) {
        this.zzm.zzb();
        this.zzn.zzb(context, view);
        zzm();
        zzgaa zzb2 = this.zzf.zzb();
        if (zzb2 == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        String zzb3 = zzb2.zzb(context, null, view, activity);
        this.zzh.zzd(5002, System.currentTimeMillis() - currentTimeMillis, zzb3, null);
        return zzb3;
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzk(Context context) {
        return "19";
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzl(Context context) {
        this.zzm.zzb();
        this.zzn.zza();
        zzm();
        zzgaa zzb2 = this.zzf.zzb();
        if (zzb2 == null) {
            return "";
        }
        long currentTimeMillis = System.currentTimeMillis();
        String zza = zzb2.zza(context, null);
        this.zzh.zzd(5001, System.currentTimeMillis() - currentTimeMillis, zza, null);
        return zza;
    }

    public final void zzm() {
        if (this.zzq) {
            return;
        }
        synchronized (this.zzp) {
            try {
                if (!this.zzq) {
                    if ((System.currentTimeMillis() / 1000) - this.zza < 3600) {
                        return;
                    }
                    zzgbh zzc = this.zzf.zzc();
                    if ((zzc == null || zzc.zze(3600L)) && zzgav.zza(this.zzj)) {
                        this.zzi.execute(new zzbbf(this));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ void zzn() {
        String str;
        String str2;
        int length;
        boolean zza;
        long currentTimeMillis = System.currentTimeMillis();
        zzgbh zzt = zzt(1);
        if (zzt != null) {
            String zza2 = zzt.zza().zza();
            str2 = zzt.zza().zzb();
            str = zza2;
        } else {
            str = null;
            str2 = null;
        }
        try {
            try {
                Context context = this.zzc;
                zzbet zzbetVar = this.zzj;
                zzfzx zzfzxVar = this.zzh;
                zzgbm zza3 = zzgag.zza(context, 1, zzbetVar, str, str2, "1", zzfzxVar);
                byte[] bArr = zza3.zzb;
                if (bArr == null || (length = bArr.length) == 0) {
                    zzfzxVar.zzb(IronSourceConstants.errorCode_adClosed, System.currentTimeMillis() - currentTimeMillis);
                } else {
                    try {
                        zzbev zzd = zzbev.zzd(zzifx.zzt(bArr, 0, length), zzigm.zzb());
                        if (!zzd.zza().zza().isEmpty()) {
                            if (!zzd.zza().zzb().isEmpty()) {
                                if (zzd.zzc().zzA().length != 0) {
                                    zzgbh zzt2 = zzt(1);
                                    if (zzt2 != null) {
                                        zzbfc zza4 = zzt2.zza();
                                        if (zza4 != null) {
                                            if (zzd.zza().zza().equals(zza4.zza())) {
                                                if (!zzd.zza().zzb().equals(zza4.zzb())) {
                                                }
                                            }
                                        }
                                    }
                                    zzgbo zzgboVar = this.zzk;
                                    int i = zza3.zzc;
                                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdr)).booleanValue()) {
                                        zza = this.zzd.zza(zzd, zzgboVar);
                                    } else if (i == 3) {
                                        zza = this.zze.zzb(zzd);
                                    } else {
                                        if (i == 4) {
                                            zza = this.zze.zza(zzd, zzgboVar);
                                        }
                                        this.zzh.zzb(4009, System.currentTimeMillis() - currentTimeMillis);
                                    }
                                    if (zza) {
                                        zzgbh zzt3 = zzt(1);
                                        if (zzt3 != null) {
                                            if (this.zzf.zza(zzt3)) {
                                                this.zzr = true;
                                            }
                                            this.zza = System.currentTimeMillis() / 1000;
                                        }
                                    }
                                    this.zzh.zzb(4009, System.currentTimeMillis() - currentTimeMillis);
                                }
                            }
                        }
                        this.zzh.zzb(IronSourceConstants.errorCode_destroy, System.currentTimeMillis() - currentTimeMillis);
                    } catch (NullPointerException unused) {
                        this.zzh.zzb(IronSourceError.ERROR_OLD_API_INIT_IN_PROGRESS, System.currentTimeMillis() - currentTimeMillis);
                    }
                }
            } catch (zzihu e) {
                this.zzh.zzc(PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED, System.currentTimeMillis() - currentTimeMillis, e);
            }
            this.zzl.countDown();
        } catch (Throwable th) {
            this.zzl.countDown();
            throw th;
        }
    }

    public final /* synthetic */ zzfzx zzo() {
        return this.zzh;
    }

    public final /* synthetic */ Object zzp() {
        return this.zzp;
    }

    public final /* synthetic */ boolean zzq() {
        return this.zzq;
    }

    public final /* synthetic */ void zzr(boolean z) {
        this.zzq = z;
    }
}
