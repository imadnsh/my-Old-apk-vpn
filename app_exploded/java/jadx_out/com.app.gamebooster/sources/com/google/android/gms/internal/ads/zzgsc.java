package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgsc implements zzgrr, zzghy {
    private final Context zza;
    private final zzgsw zzb;
    private final zzher zzc;
    private final zzgfx zzd;
    private final zzghg zzf;
    private final AtomicBoolean zze = new AtomicBoolean(false);
    private ListenableFuture zzg = zzheh.zza(null);

    public zzgsc(Context context, zzgsw zzgswVar, zzher zzherVar, zzgfx zzgfxVar, zzgry zzgryVar, zzghg zzghgVar) {
        this.zza = context;
        this.zzb = zzgswVar;
        this.zzc = zzherVar;
        this.zzd = zzgfxVar;
        this.zzf = zzghgVar;
    }

    private final void zzh(final int i, final long j, final zzhfd zzhfdVar) {
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzgrz
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzgsc.this.zzf(zzhfdVar, i, j);
            }
        };
        if (j > 0) {
            this.zzf.zza(runnable, j);
        } else {
            runnable.run();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzghy
    public final ListenableFuture zza() {
        if (!this.zze.getAndSet(true) && this.zzd.zze()) {
            final zzhfd zze = zzhfd.zze();
            this.zzg = zze;
            this.zzb.zzf(53, new Runnable() { // from class: com.google.android.gms.internal.ads.zzgsb
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzgsc.this.zze(zze);
                }
            });
            return zzheh.zzb();
        }
        return zzheh.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzgrr
    public final void zzb(Map map) {
        map.put("gs", this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzgrr
    public final void zzc(Map map, Context context, View view) {
        map.put("gs", this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzgrr
    public final void zzd(Map map) {
        map.put("gs", this.zzg);
    }

    public final /* synthetic */ void zze(zzhfd zzhfdVar) {
        zzh(1, 0L, zzhfdVar);
    }

    public final /* synthetic */ void zzf(final zzhfd zzhfdVar, final int i, final long j) {
        this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgsa
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzgsc.this.zzg(zzhfdVar, i, j);
            }
        });
    }

    public final /* synthetic */ void zzg(zzhfd zzhfdVar, int i, long j) {
        try {
            Context context = this.zza;
            zzazk zza = zzgae.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
            if (zza != null && (!zza.zza() || zza.zzb() != 32768)) {
                zzhfdVar.zza(zza);
                return;
            }
        } catch (Throwable unused) {
        }
        if (i < 3) {
            zzh(i + 1, i == 1 ? 100L : j + j, zzhfdVar);
        } else {
            zzhfdVar.zza((Object) null);
        }
    }
}
