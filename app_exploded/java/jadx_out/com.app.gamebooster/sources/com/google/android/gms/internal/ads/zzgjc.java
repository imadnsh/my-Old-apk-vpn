package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgjc implements zzgim {
    private final ExecutorService zza;
    private final zzioz zzb;
    private final zzioz zzc;
    private final zzgrp zzd;
    private final zzioz zze;
    private final zzipu zzf;
    private final zzgfx zzg;

    public zzgjc(ExecutorService executorService, zzioz zziozVar, zzioz zziozVar2, zzgrp zzgrpVar, zzioz zziozVar3, zzipu zzipuVar, zzgfx zzgfxVar) {
        this.zza = executorService;
        this.zzb = zziozVar;
        this.zzc = zziozVar2;
        this.zzd = zzgrpVar;
        this.zze = zziozVar3;
        this.zzf = zzipuVar;
        this.zzg = zzgfxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final String zza() {
        return "1.960507516";
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final ListenableFuture zzb() {
        return zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgjb
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                zzgjc.this.zzh();
                return null;
            }
        }, this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final ListenableFuture zzc(Context context) {
        zzgjs zzh = ((zzgjs) this.zzf.zzb()).zzh(context);
        zzh.zzd(this.zzd.zzb());
        zzh.zzc(zzazk.zzl());
        zzh.zzb(zzggx.QUERY);
        return zzh.zza().zza().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final ListenableFuture zzd(Context context, String str, View view, Activity activity) {
        zzgjs zzh = ((zzgjs) this.zzf.zzb()).zzh(context);
        zzh.zzg(view);
        zzh.zzf(activity);
        zzh.zze(true != this.zzg.zzh() ? "" : null);
        zzh.zzd(this.zzd.zzc(context, view));
        zzh.zzc(zzazk.zzl());
        zzh.zzb(zzggx.VIEW);
        return zzh.zza().zza().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final ListenableFuture zze(Context context, String str, View view, Activity activity) {
        zzioz zziozVar = this.zze;
        Map zzd = this.zzd.zzd();
        ((zzgji) zziozVar.zzb()).zzb(zzd);
        zzgjs zzh = ((zzgjs) this.zzf.zzb()).zzh(context);
        zzh.zzg(view);
        zzh.zzf(null);
        zzh.zze(str);
        zzh.zzd(zzd);
        zzh.zzb(zzggx.CLICK);
        zzh.zzc(zzazk.zzl());
        return zzh.zza().zza().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final void zzf(InputEvent inputEvent) {
        ((zzgji) this.zze.zzb()).zza(inputEvent);
    }

    @Override // com.google.android.gms.internal.ads.zzgim
    public final int zzg() {
        return 2;
    }

    public final /* synthetic */ Void zzh() {
        ((zzgjv) this.zzc.zzb()).zza();
        ((zzgko) this.zzb.zzb()).zza();
        return null;
    }
}
