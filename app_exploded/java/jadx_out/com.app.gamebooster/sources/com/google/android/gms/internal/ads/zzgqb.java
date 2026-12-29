package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgqb implements zzgpm {
    private final Context zza;
    private final ExecutorService zzb;
    private final zzggz zzc;
    private final String zzd;
    private final String zze;
    private final zzgsw zzf;
    private final zzgqd zzg;
    private final int zzh;

    public zzgqb(Context context, ExecutorService executorService, zzgfx zzgfxVar, zzggz zzggzVar, zzgsw zzgswVar, zzgqd zzgqdVar) {
        this.zza = context;
        this.zzb = executorService;
        this.zzc = zzggzVar;
        this.zzf = zzgswVar;
        this.zzg = zzgqdVar;
        this.zzd = zzgfxVar.zzd();
        this.zzh = zzbew.zzb(zzgfw.zza(zzgfxVar.zzP()));
        this.zze = zzgfxVar.zzk().zzc();
    }

    private static zzgij zze(int i) {
        zzgii zzd = zzgij.zzd();
        zzd.zzd(i);
        return (zzgij) zzd.zzbu();
    }

    @Override // com.google.android.gms.internal.ads.zzgpm
    public final ListenableFuture zza() {
        int i;
        zzbek zza = zzbel.zza();
        byte[] zza2 = zzavx.zza();
        zzifx zzifxVar = zzifx.zza;
        zza.zza(zzifx.zzt(zza2, 0, zza2.length));
        zza.zzb(Build.VERSION.SDK_INT);
        zza.zzc(Build.MODEL);
        Context context = this.zza;
        zza.zzd(context.getPackageName());
        try {
            i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i = -1;
        }
        zzggz zzggzVar = this.zzc;
        zzgsw zzgswVar = this.zzf;
        zza.zze(i);
        zza.zzf(this.zzd);
        zza.zzg(3);
        zza.zzh(this.zzh);
        zzhdy zzhdyVar = (zzhdy) zzheh.zzg((zzhdy) zzheh.zzg((zzhdy) zzheh.zzk(zzhdy.zzw(zzggzVar.zza(Uri.parse(this.zze).buildUpon().appendQueryParameter("aspq", zzggv.zza(((zzbel) zza.zzbu()).zzaN(), true)).build().toString())), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgqa
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return zzgqb.this.zzb((zzggy) obj);
            }
        }, this.zzb), UnknownHostException.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgpy
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return zzgqb.this.zzc((UnknownHostException) obj);
            }
        }, zzhey.zza()), SocketException.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgpz
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return zzgqb.this.zzd((SocketException) obj);
            }
        }, zzhey.zza());
        zzgswVar.zze(20002, zzhdyVar);
        return zzhdyVar;
    }

    public final /* synthetic */ zzgij zzb(zzggy zzggyVar) {
        if (zzggyVar.zza() != 200) {
            this.zzf.zzc(20003, new String(zzavx.zza(), StandardCharsets.UTF_8));
            return zze(7);
        }
        try {
            String zzb = zzggyVar.zzb();
            if (TextUtils.isEmpty(zzb)) {
                this.zzf.zzb(20004);
                return zze(8);
            }
            zzben zzc = zzben.zzc(zzggv.zzb(zzb, true), zzigm.zzc());
            if (zzc.zza().zzc() && zzc.zza().zza()) {
                if (!this.zzg.zza(zzc)) {
                    this.zzf.zzb(20006);
                    return zze(12);
                }
                zzgii zzd = zzgij.zzd();
                zzgik zzh = zzgil.zzh();
                zzh.zzb(zzc.zza().zzb());
                zzh.zzd(zzc.zzb());
                zzd.zza((zzgil) zzh.zzbu());
                zzd.zzb(zzc.zza().zzd());
                zzd.zzd(2);
                return (zzgij) zzd.zzbu();
            }
            this.zzf.zzb(20004);
            return zze(8);
        } catch (Throwable th) {
            this.zzf.zzd(20005, th);
            return zze(6);
        }
    }

    public final /* synthetic */ zzgij zzc(UnknownHostException unknownHostException) {
        this.zzf.zzb(20007);
        return zze(13);
    }

    public final /* synthetic */ zzgij zzd(SocketException socketException) {
        this.zzf.zzb(20008);
        return zze(13);
    }
}
