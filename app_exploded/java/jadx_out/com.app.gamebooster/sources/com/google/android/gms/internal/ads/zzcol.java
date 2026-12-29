package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.Mr2;
import p000.Or2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcol {
    private String zza;
    private zzikj zzb;
    private zziob zzc;
    private final ScheduledExecutorService zzd;
    private final AtomicBoolean zze = new AtomicBoolean(false);

    public zzcol(zzcny zzcnyVar, ScheduledExecutorService scheduledExecutorService) {
        this.zzd = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final void zze() {
        try {
            String m4833c = Or2.m5410b("GET_VARIATIONS_HEADER") ? Mr2.m4833c() : null;
            if (m4833c != null && !m4833c.isEmpty()) {
                this.zza = m4833c;
                byte[] decode = Base64.decode(m4833c, 10);
                this.zzb = zzikj.zzc(decode, zzigm.zzc());
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkv)).booleanValue()) {
                    this.zzc = zziob.zzc(decode, zzigm.zzc());
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkt)).booleanValue()) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzks)).booleanValue()) {
                        this.zzd.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcok
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzcol.this.zze();
                            }
                        }, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzku)).intValue(), TimeUnit.MINUTES);
                    }
                }
            }
        } catch (zzihu e) {
            e = e;
            com.google.android.gms.ads.internal.zzt.zzh().zzi(e, "ChromeVariations");
        } catch (IllegalArgumentException e2) {
            e = e2;
            com.google.android.gms.ads.internal.zzt.zzh().zzi(e, "ChromeVariations");
        }
    }

    public final void zza() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzks)).booleanValue() && !this.zze.getAndSet(true)) {
            zze();
        }
    }

    public final String zzb() {
        zziob zziobVar = this.zzc;
        if (zziobVar != null) {
            return Base64.encodeToString(zziobVar.zzaN(), 10);
        }
        return null;
    }

    public final String zzc() {
        return this.zza;
    }

    public final zzikj zzd() {
        return this.zzb;
    }
}
