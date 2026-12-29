package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.apache.commons.p027io.FilenameUtils;

@Deprecated
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbkg {
    private final List zza = new LinkedList();
    private final Map zzb;
    private final Object zzc;

    public zzbkg(boolean z, String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.zzb = linkedHashMap;
        this.zzc = new Object();
        linkedHashMap.put("action", "make_wv");
        linkedHashMap.put("ad_format", str2);
    }

    public static final zzbkd zzf() {
        return new zzbkd(com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime(), null, null);
    }

    public final void zza(zzbkg zzbkgVar) {
        synchronized (this.zzc) {
        }
    }

    public final boolean zzb(zzbkd zzbkdVar, long j, String... strArr) {
        synchronized (this.zzc) {
            this.zza.add(new zzbkd(j, strArr[0], zzbkdVar));
        }
        return true;
    }

    public final zzbkf zzc() {
        zzbkf zzbkfVar;
        boolean booleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue();
        StringBuilder sb = new StringBuilder();
        HashMap hashMap = new HashMap();
        synchronized (this.zzc) {
            try {
                List<zzbkd> list = this.zza;
                for (zzbkd zzbkdVar : list) {
                    long zza = zzbkdVar.zza();
                    String zzb = zzbkdVar.zzb();
                    zzbkd zzc = zzbkdVar.zzc();
                    if (zzc != null && zza > 0) {
                        long zza2 = zza - zzc.zza();
                        sb.append(zzb);
                        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                        sb.append(zza2);
                        sb.append(',');
                        if (booleanValue) {
                            if (hashMap.containsKey(Long.valueOf(zzc.zza()))) {
                                StringBuilder sb2 = (StringBuilder) hashMap.get(Long.valueOf(zzc.zza()));
                                sb2.append('+');
                                sb2.append(zzb);
                            } else {
                                hashMap.put(Long.valueOf(zzc.zza()), new StringBuilder(zzb));
                            }
                        }
                    }
                }
                list.clear();
                String str = null;
                if (!TextUtils.isEmpty(null)) {
                    sb.append((String) null);
                } else if (sb.length() > 0) {
                    sb.setLength(sb.length() - 1);
                }
                StringBuilder sb3 = new StringBuilder();
                if (booleanValue) {
                    for (Map.Entry entry : hashMap.entrySet()) {
                        sb3.append((CharSequence) entry.getValue());
                        sb3.append(FilenameUtils.EXTENSION_SEPARATOR);
                        sb3.append((((Long) entry.getKey()).longValue() - com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime()) + com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
                        sb3.append(',');
                    }
                    if (sb3.length() > 0) {
                        sb3.setLength(sb3.length() - 1);
                    }
                    str = sb3.toString();
                }
                zzbkfVar = new zzbkf(sb.toString(), str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbkfVar;
    }

    public final void zzd(String str, String str2) {
        zzbjw zza;
        if (TextUtils.isEmpty(str2) || (zza = com.google.android.gms.ads.internal.zzt.zzh().zza()) == null) {
            return;
        }
        synchronized (this.zzc) {
            zzbkc zzd = zza.zzd(str);
            Map map = this.zzb;
            map.put(str, zzd.zza((String) map.get(str), str2));
        }
    }

    public final Map zze() {
        Map map;
        synchronized (this.zzc) {
            com.google.android.gms.ads.internal.zzt.zzh().zza();
            map = this.zzb;
        }
        return map;
    }
}
