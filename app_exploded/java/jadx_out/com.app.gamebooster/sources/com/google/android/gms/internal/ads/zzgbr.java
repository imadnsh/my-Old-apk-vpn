package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.media3.common.PlaybackException;
import com.vungle.ads.internal.protos.Sdk;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzgbr {
    private static final HashMap zza = new HashMap();
    private final Context zzb;
    private final zzgbs zzc;
    private final zzfzx zzd;
    private final zzfzs zze;
    private final boolean zzf;
    private zzgbg zzg;
    private final Object zzh = new Object();

    public zzgbr(Context context, zzgbs zzgbsVar, zzfzx zzfzxVar, zzfzs zzfzsVar, boolean z) {
        this.zzb = context;
        this.zzc = zzgbsVar;
        this.zzd = zzfzxVar;
        this.zze = zzfzsVar;
        this.zzf = z;
    }

    private final synchronized Class zzd(zzgbh zzgbhVar) throws zzgbq {
        try {
            if (zzgbhVar.zza() == null) {
                throw new zzgbq(4010, "mc");
            }
            String zza2 = zzgbhVar.zza().zza();
            HashMap hashMap = zza;
            Class cls = (Class) hashMap.get(zza2);
            if (cls != null) {
                return cls;
            }
            try {
                if (!this.zze.zza(zzgbhVar.zzb())) {
                    throw new zzgbq(2026, "VM did not pass signature verification");
                }
                try {
                    File zzc = zzgbhVar.zzc();
                    if (!zzc.exists()) {
                        zzc.mkdirs();
                    }
                    Class<?> loadClass = new DexClassLoader(zzgbhVar.zzb().getAbsolutePath(), zzc.getAbsolutePath(), null, this.zzb.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                    hashMap.put(zza2, loadClass);
                    return loadClass;
                } catch (ClassNotFoundException e) {
                    e = e;
                    throw new zzgbq(2008, e);
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    throw new zzgbq(2008, e);
                } catch (SecurityException e3) {
                    e = e3;
                    throw new zzgbq(2008, e);
                }
            } catch (GeneralSecurityException e4) {
                throw new zzgbq(2026, e4);
            }
        } finally {
        }
    }

    public final boolean zza(zzgbh zzgbhVar) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                zzgbg zzgbgVar = new zzgbg(zzd(zzgbhVar).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.zzb, "msa-r", zzgbhVar.zzd(), null, new Bundle(), 2), zzgbhVar, this.zzc, this.zzd, this.zzf);
                if (!zzgbgVar.zzf()) {
                    throw new zzgbq(Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE, "init failed");
                }
                int zzh = zzgbgVar.zzh();
                if (zzh != 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf(zzh).length() + 4);
                    sb.append("ci: ");
                    sb.append(zzh);
                    throw new zzgbq(PlaybackException.ERROR_CODE_DECODER_INIT_FAILED, sb.toString());
                }
                synchronized (this.zzh) {
                    zzgbg zzgbgVar2 = this.zzg;
                    if (zzgbgVar2 != null) {
                        try {
                            zzgbgVar2.zzg();
                        } catch (zzgbq e) {
                            this.zzd.zzc(e.zza(), -1L, e);
                        }
                    }
                    this.zzg = zzgbgVar;
                }
                this.zzd.zzb(3000, System.currentTimeMillis() - currentTimeMillis);
                return true;
            } catch (Exception e2) {
                throw new zzgbq(2004, e2);
            }
        } catch (zzgbq e3) {
            this.zzd.zzc(e3.zza(), System.currentTimeMillis() - currentTimeMillis, e3);
            return false;
        } catch (Exception e4) {
            this.zzd.zzc(4010, System.currentTimeMillis() - currentTimeMillis, e4);
            return false;
        }
    }

    public final zzgaa zzb() {
        zzgbg zzgbgVar;
        synchronized (this.zzh) {
            zzgbgVar = this.zzg;
        }
        return zzgbgVar;
    }

    public final zzgbh zzc() {
        synchronized (this.zzh) {
            try {
                zzgbg zzgbgVar = this.zzg;
                if (zzgbgVar == null) {
                    return null;
                }
                return zzgbgVar.zze();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
