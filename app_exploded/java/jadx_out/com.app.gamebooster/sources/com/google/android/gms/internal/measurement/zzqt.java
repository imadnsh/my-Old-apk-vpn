package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.os.Build;
import android.os.Process;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import p000.AbstractC12931rf0;
import p000.HP0;
import p000.V11;
import p000.Ye2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzqt {
    private static Boolean zza;
    private final zzlk zzb;
    private final Uri zzc;
    private final String zzd;
    private final String zze = "";

    public zzqt(zzlk zzlkVar, String str, String str2, boolean z) {
        this.zzb = zzlkVar;
        this.zzd = str;
        zzrz zza2 = zzsa.zza(zzlkVar.zzc());
        zza2.zzb("phenotype");
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 4);
        sb.append("/");
        sb.append(str);
        sb.append(".pb");
        zza2.zzc(sb.toString());
        this.zzc = zza2.zzd();
    }

    private static boolean zzf() {
        boolean isIsolated;
        if (zza == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                isIsolated = Process.isIsolated();
                zza = Boolean.valueOf(isIsolated);
            } else {
                try {
                    Object invoke = Process.class.getMethod("isIsolated", null).invoke(Process.class, null);
                    invoke.getClass();
                    zza = (Boolean) invoke;
                } catch (ReflectiveOperationException unused) {
                    zza = Boolean.FALSE;
                }
            }
        }
        return zza.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.zzqs zza() {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzqt.zza():com.google.android.gms.internal.measurement.zzqs");
    }

    public final boolean zzb() {
        return this.zzb.zzd().zzb(false, zzabz.FILE);
    }

    public final ListenableFuture zzc(final zzqv zzqvVar) {
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.measurement.zzqq
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                zzqt.this.zze(zzqvVar);
                return null;
            }
        };
        HP0 zzg = this.zzb.zzg();
        Ye2 ye2 = new Ye2(callable);
        ((V11) zzg).execute(ye2);
        return ye2;
    }

    public final ListenableFuture zzd(String str) {
        zzlk zzlkVar = this.zzb;
        return AbstractC12931rf0.m33871f(zzlkVar.zzh().zza(this.zzd, ""), zzqp.zza, zzlkVar.zzg());
    }

    public final /* synthetic */ Void zze(zzqv zzqvVar) {
        zzse zzseVar = new zzse();
        try {
            zzru zzi = this.zzb.zzi();
            Uri uri = this.zzc;
            zzsv zzb = zzsv.zzb(zzqvVar);
            zzb.zzc(zzseVar);
            return null;
        } catch (IOException | RuntimeException e) {
            zzlz.zzb(Level.WARNING, this.zzb.zzg(), e, "Failed to update snapshot for %s flags may be stale.", this.zzd);
            return null;
        }
    }
}
