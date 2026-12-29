package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgfs {
    private static final Object zza = new Object();
    private static zzgfs zzb;
    private final zzgfq zzc;

    private zzgfs(Context context, ExecutorService executorService, zzgfx zzgfxVar) {
        zzggf zzggfVar = new zzggf(null);
        zzggfVar.zzc(context);
        zzggfVar.zzb(executorService);
        zzggfVar.zzd(zzgfxVar);
        this.zzc = (zzgfq) ((zzgge) zzggfVar.zza()).zzK.zzb();
    }

    public static zzgfs zza(Context context, ExecutorService executorService, zzgfx zzgfxVar) {
        zzgfs zzgfsVar;
        synchronized (zza) {
            try {
                if (zzb == null) {
                    zzb = new zzgfs(context, executorService, zzgfxVar);
                }
                zzgfsVar = zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzgfsVar;
    }

    public final ListenableFuture zzb() {
        return this.zzc.zza();
    }

    public final String zzc(Context context) {
        return this.zzc.zzb(context);
    }

    public final String zzd(Context context, String str, View view, Activity activity) {
        return this.zzc.zzc(context, null, view, activity);
    }

    public final String zze(Context context, String str, View view, Activity activity) {
        return this.zzc.zzd(context, str, view, null);
    }

    public final void zzf(List list) {
        this.zzc.zze(list);
    }

    public final void zzg(InputEvent inputEvent) {
        this.zzc.zzf(inputEvent);
    }

    public final int zzh() {
        return this.zzc.zzj();
    }
}
