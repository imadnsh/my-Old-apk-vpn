package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class zzbee implements Callable {
    protected final zzbcr zza;
    protected final String zzb;
    protected final String zzc;
    protected final zzayj zzd;
    protected Method zze;
    protected final int zzf;
    protected final int zzg;

    public zzbee(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i, int i2) {
        this.zza = zzbcrVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = zzayjVar;
        this.zzf = i;
        this.zzg = i2;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        int i;
        try {
            long nanoTime = System.nanoTime();
            zzbcr zzbcrVar = this.zza;
            Method zzo = zzbcrVar.zzo(this.zzb, this.zzc);
            this.zze = zzo;
            if (zzo == null) {
                return null;
            }
            zza();
            zzbbi zzh = zzbcrVar.zzh();
            if (zzh == null || (i = this.zzf) == Integer.MIN_VALUE) {
                return null;
            }
            zzh.zza(this.zzg, i, (System.nanoTime() - nanoTime) / 1000, null, null);
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public abstract void zza() throws IllegalAccessException, InvocationTargetException;
}
