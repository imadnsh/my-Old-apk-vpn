package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgme implements zzgmd {
    private final Context zza;
    private final zzgsw zzb;
    private final zzgjv zzc;
    private final String zzd;
    private final boolean zze;

    public zzgme(Context context, zzgsw zzgswVar, zzgjv zzgjvVar, zzgfx zzgfxVar) {
        this.zza = context;
        this.zzb = zzgswVar;
        this.zzc = zzgjvVar;
        this.zzd = zzgfxVar.zzd();
        this.zze = zzgfxVar.zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzgmd
    public final String zza(boolean z, long j) {
        String str = "E";
        try {
            this.zzb.zza(55).zza();
            zzazw zza = zzazx.zza();
            zza.zzb(this.zzd);
            zza.zza("0.960507516");
            Context context = this.zza;
            zza.zzd(context.getPackageName());
            zza.zzc(System.currentTimeMillis() / 1000);
            zza.zzf((System.currentTimeMillis() - j) / 1000);
            if (this.zze) {
                try {
                    Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
                    if (signatureArr != null && signatureArr.length > 0) {
                        byte[] digest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1).digest(signatureArr[0].toByteArray());
                        StringBuilder sb = new StringBuilder();
                        for (byte b : digest) {
                            String hexString = Integer.toHexString(b & 255);
                            if (hexString.length() == 1) {
                                sb.append('0');
                            }
                            sb.append(hexString);
                        }
                        str = Base64.encodeToString(sb.toString().getBytes(StandardCharsets.UTF_8), 11);
                    }
                } catch (Exception unused) {
                }
                zza.zzg(str);
            }
            try {
                Context context2 = this.zza;
                zza.zze(context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused2) {
                zza.zze(-1L);
            }
            zzgjv zzgjvVar = this.zzc;
            if (!zzgjvVar.zzc()) {
                zzgjvVar.zza();
            }
            zzbad zzf = zzgjvVar.zzf(((zzazx) zza.zzbu()).zzaN(), null);
            zzf.zzc(5);
            zzf.zzd(2);
            return zzggv.zza(((zzbae) zzf.zzbu()).zzaN(), true);
        } finally {
        }
    }
}
