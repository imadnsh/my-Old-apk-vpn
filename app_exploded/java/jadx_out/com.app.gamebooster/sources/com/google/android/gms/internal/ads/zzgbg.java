package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.ironsource.C3531Na;
import com.ironsource.mediationsdk.C5142d;
import com.vungle.ads.internal.task.C6282f;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzgbg implements zzgaa {
    private final Object zza;
    private final zzgbh zzb;
    private final zzgbs zzc;
    private final zzfzx zzd;
    private final boolean zze;

    public zzgbg(Object obj, zzgbh zzgbhVar, zzgbs zzgbsVar, zzfzx zzfzxVar, boolean z) {
        this.zza = obj;
        this.zzb = zzgbhVar;
        this.zzc = zzgbsVar;
        this.zzd = zzfzxVar;
        this.zze = z;
    }

    private static String zzi(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        zzbad zza = zzbae.zza();
        zza.zzd(5);
        zza.zza(zzifx.zzt(bArr, 0, bArr.length));
        return Base64.encodeToString(((zzbae) zza.zzbu()).zzaN(), 11);
    }

    private final synchronized byte[] zzj(Map map, Map map2) {
        Object obj;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            obj = this.zza;
        } catch (Exception e) {
            this.zzd.zzc(2007, System.currentTimeMillis() - currentTimeMillis, e);
            return null;
        }
        return (byte[]) obj.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(obj, null, map2);
    }

    @Override // com.google.android.gms.internal.ads.zzgaa
    public final synchronized String zza(Context context, String str) {
        byte[] zzj;
        try {
            Map zzb = this.zzc.zzb();
            zzb.put(C6282f.f42590e, "q");
            zzb.put(C5142d.f36183E, context);
            zzb.put(C3531Na.f29020b, null);
            zzj = zzj(null, zzb);
            if (this.zze) {
                zzb.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzi(zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzgaa
    public final synchronized String zzb(Context context, String str, View view, Activity activity) {
        byte[] zzj;
        try {
            Map zzc = this.zzc.zzc();
            zzc.put(C6282f.f42590e, "v");
            zzc.put(C5142d.f36183E, context);
            zzc.put(C3531Na.f29020b, null);
            zzc.put(AdaptyUiEventListener.VIEW, view);
            zzc.put("act", activity);
            zzj = zzj(null, zzc);
            if (this.zze) {
                zzc.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzi(zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzgaa
    public final synchronized String zzc(Context context, String str, String str2, View view, Activity activity) {
        byte[] zzj;
        try {
            Map zzd = this.zzc.zzd();
            zzd.put(C6282f.f42590e, "c");
            zzd.put(C5142d.f36183E, context);
            zzd.put("cs", str2);
            zzd.put(C3531Na.f29020b, null);
            zzd.put(AdaptyUiEventListener.VIEW, view);
            zzd.put("act", activity);
            zzj = zzj(null, zzd);
            if (this.zze) {
                zzd.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzi(zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzgaa
    public final synchronized void zzd(String str, MotionEvent motionEvent) throws zzgbq {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            Map zze = this.zzc.zze();
            zze.put(C3531Na.f29020b, null);
            zze.put("evt", motionEvent);
            Object obj = this.zza;
            obj.getClass().getDeclaredMethod("he", Map.class).invoke(obj, zze);
            this.zzd.zzb(3003, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception e) {
            throw new zzgbq(2005, e);
        }
    }

    public final zzgbh zze() {
        return this.zzb;
    }

    public final synchronized boolean zzf() throws zzgbq {
        Object obj;
        try {
            obj = this.zza;
        } catch (Exception e) {
            throw new zzgbq(2001, e);
        }
        return ((Boolean) obj.getClass().getDeclaredMethod("init", null).invoke(obj, null)).booleanValue();
    }

    public final synchronized void zzg() throws zzgbq {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            Object obj = this.zza;
            obj.getClass().getDeclaredMethod(AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, null).invoke(obj, null);
            this.zzd.zzb(3001, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception e) {
            throw new zzgbq(2003, e);
        }
    }

    public final synchronized int zzh() throws zzgbq {
        Object obj;
        try {
            obj = this.zza;
        } catch (Exception e) {
            throw new zzgbq(2006, e);
        }
        return ((Integer) obj.getClass().getDeclaredMethod("lcs", null).invoke(obj, null)).intValue();
    }
}
