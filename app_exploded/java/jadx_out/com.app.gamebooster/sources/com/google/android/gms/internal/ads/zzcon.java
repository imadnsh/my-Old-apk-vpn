package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.ironsource.C4933c7;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcon implements zzbbj {
    private final Context zza;
    private final zzgfs zzb;

    public zzcon(Context context, VersionInfoParcel versionInfoParcel) {
        this.zza = context;
        int zzb = zzb(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdL)).intValue());
        zzggr zze = zzggs.zze();
        zze.zza(((Float) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdS)).floatValue());
        zzggs zzggsVar = (zzggs) zze.zzbu();
        zzggt zzi = zzggu.zzi();
        zzi.zza(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdT)).booleanValue());
        zzi.zzb(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdV)).longValue());
        zzggu zzgguVar = (zzggu) zzi.zzbu();
        zzgfv zzz = zzgfx.zzz();
        zzz.zzm(zzb);
        zzz.zzn(zzb(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdM)).intValue()));
        zzz.zzd(versionInfoParcel.afmaVersion);
        zzz.zzo(3);
        zzz.zza(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzds)).booleanValue());
        zzz.zzb(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdW)).booleanValue());
        zzz.zzc(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdX)).booleanValue());
        zzz.zzl(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdY)).booleanValue());
        zzz.zzj(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdI)).intValue() == -1);
        zzz.zzi(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdK)).intValue());
        zzz.zzg(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdU)).longValue());
        zzz.zzf(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdJ)).intValue());
        zzz.zze(zzggsVar);
        zzz.zzh(zzgguVar);
        zzz.zzk(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeB)).booleanValue());
        zzgfs zza = zzgfs.zza(context, zzcgv.zza, (zzgfx) zzz.zzbu());
        this.zzb = zza;
        zza.zzb();
    }

    private static int zzb(int i) {
        if (i != 1) {
            return i != 3 ? 3 : 4;
        }
        return 2;
    }

    public final String zza() {
        int zzh = this.zzb.zzh() - 1;
        return zzh != 1 ? zzh != 2 ? zzh != 3 ? "uns" : "3.0" : C4933c7.f34706k0 : "1.0";
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzd(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        this.zzb.zzg(motionEvent);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    @Deprecated
    public final void zze(int i, int i2, int i3) {
        com.google.android.gms.ads.internal.client.zzay.zza();
        Context context = this.zza;
        float zzE = com.google.android.gms.ads.internal.util.client.zzf.zzE(context, i);
        com.google.android.gms.ads.internal.client.zzay.zza();
        float zzE2 = com.google.android.gms.ads.internal.util.client.zzf.zzE(context, i2);
        zzgfs zzgfsVar = this.zzb;
        long j = i3;
        MotionEvent obtain = MotionEvent.obtain(0L, j, 0, zzE, zzE2, 0);
        zzgfsVar.zzg(obtain);
        obtain.recycle();
        com.google.android.gms.ads.internal.client.zzay.zza();
        float zzE3 = com.google.android.gms.ads.internal.util.client.zzf.zzE(context, i);
        com.google.android.gms.ads.internal.client.zzay.zza();
        MotionEvent obtain2 = MotionEvent.obtain(0L, j, 2, zzE3, com.google.android.gms.ads.internal.util.client.zzf.zzE(context, i2), 0);
        zzgfsVar.zzg(obtain2);
        obtain2.recycle();
        com.google.android.gms.ads.internal.client.zzay.zza();
        float zzE4 = com.google.android.gms.ads.internal.util.client.zzf.zzE(context, i);
        com.google.android.gms.ads.internal.client.zzay.zza();
        MotionEvent obtain3 = MotionEvent.obtain(0L, j, 1, zzE4, com.google.android.gms.ads.internal.util.client.zzf.zzE(context, i2), 0);
        zzgfsVar.zzg(obtain3);
        obtain3.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzf(Context context, String str, View view, Activity activity) {
        return this.zzb.zze(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzg(Context context, String str, View view) {
        return this.zzb.zze(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzh(View view) {
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzi(StackTraceElement[] stackTraceElementArr) {
        this.zzb.zzf(Arrays.asList(stackTraceElementArr));
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzj(Context context, View view, Activity activity) {
        return this.zzb.zzd(context, null, view, activity);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzk(Context context) {
        return this.zzb.zzc(context);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzl(Context context) {
        return this.zzb.zzc(context);
    }
}
