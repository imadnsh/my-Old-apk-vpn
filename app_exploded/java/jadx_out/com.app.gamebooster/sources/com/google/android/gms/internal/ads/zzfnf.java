package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfnf {
    private static zzfnf zza;
    private final Context zzb;
    private final com.google.android.gms.ads.internal.client.zzcv zzc;
    private final AtomicReference zzd = new AtomicReference();

    public zzfnf(Context context, com.google.android.gms.ads.internal.client.zzcv zzcvVar) {
        this.zzb = context;
        this.zzc = zzcvVar;
    }

    public static zzfnf zza(Context context) {
        synchronized (zzfnf.class) {
            try {
                zzfnf zzfnfVar = zza;
                if (zzfnfVar != null) {
                    return zzfnfVar;
                }
                Context applicationContext = context.getApplicationContext();
                long longValue = ((Long) zzblt.zzb.zze()).longValue();
                com.google.android.gms.ads.internal.client.zzcv zzcvVar = null;
                if (longValue > 0 && longValue <= 263305000) {
                    zzcvVar = zzf(applicationContext);
                }
                zzfnf zzfnfVar2 = new zzfnf(applicationContext, zzcvVar);
                zza = zzfnfVar2;
                return zzfnfVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static com.google.android.gms.ads.internal.client.zzcv zzf(Context context) {
        try {
            return com.google.android.gms.ads.internal.client.zzcu.asInterface((IBinder) context.getClassLoader().loadClass("com.google.android.gms.ads.internal.client.LiteSdkInfo").getConstructor(Context.class).newInstance(context));
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Failed to retrieve lite SDK info.", e);
            return null;
        }
    }

    private final com.google.android.gms.ads.internal.client.zzez zzg() {
        com.google.android.gms.ads.internal.client.zzcv zzcvVar = this.zzc;
        if (zzcvVar != null) {
            try {
                return zzcvVar.getLiteSdkVersion();
            } catch (RemoteException unused) {
            }
        }
        return null;
    }

    public final VersionInfoParcel zzb(int i, boolean z, int i2) {
        com.google.android.gms.ads.internal.client.zzez zzg;
        com.google.android.gms.ads.internal.zzt.zzc();
        boolean zzH = com.google.android.gms.ads.internal.util.zzs.zzH(this.zzb);
        VersionInfoParcel versionInfoParcel = new VersionInfoParcel(ModuleDescriptor.MODULE_VERSION, i2, true, zzH);
        return (((Boolean) zzblt.zzc.zze()).booleanValue() && (zzg = zzg()) != null) ? new VersionInfoParcel(ModuleDescriptor.MODULE_VERSION, zzg.zza(), true, zzH) : versionInfoParcel;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzc(com.google.android.gms.internal.ads.zzbwg r4) {
        /*
            r3 = this;
            com.google.android.gms.internal.ads.zzblb r0 = com.google.android.gms.internal.ads.zzblt.zza
            java.lang.Object r0 = r0.zze()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto L2d
            com.google.android.gms.ads.internal.client.zzcv r0 = r3.zzc
            if (r0 != 0) goto L15
        L13:
            r0 = r1
            goto L19
        L15:
            com.google.android.gms.internal.ads.zzbwg r0 = r0.getAdapterCreator()     // Catch: android.os.RemoteException -> L13
        L19:
            java.util.concurrent.atomic.AtomicReference r2 = r3.zzd
            if (r0 == 0) goto L1e
            goto L1f
        L1e:
            r0 = r4
        L1f:
            boolean r4 = r2.compareAndSet(r1, r0)
            if (r4 == 0) goto L26
            goto L2c
        L26:
            java.lang.Object r4 = r2.get()
            if (r4 == 0) goto L1f
        L2c:
            return
        L2d:
            java.util.concurrent.atomic.AtomicReference r0 = r3.zzd
        L2f:
            boolean r2 = r0.compareAndSet(r1, r4)
            if (r2 == 0) goto L36
            return
        L36:
            java.lang.Object r2 = r0.get()
            if (r2 == 0) goto L2f
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfnf.zzc(com.google.android.gms.internal.ads.zzbwg):void");
    }

    public final zzbwg zzd() {
        return (zzbwg) this.zzd.get();
    }

    public final String zze() {
        com.google.android.gms.ads.internal.client.zzez zzg = zzg();
        if (zzg != null) {
            return zzg.zzb();
        }
        return null;
    }
}
