package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzfvc {
    private final zzfvx zzc;
    private final zzfuy zzd;
    private final Context zze;
    private volatile ConnectivityManager zzf;
    private final Clock zzh;
    private AtomicInteger zzi;
    private final AtomicBoolean zzg = new AtomicBoolean(false);
    private final ConcurrentMap zza = new ConcurrentHashMap();
    private final ConcurrentMap zzb = new ConcurrentHashMap();

    public zzfvc(zzfvx zzfvxVar, zzfuy zzfuyVar, Context context, Clock clock) {
        this.zzc = zzfvxVar;
        this.zzd = zzfuyVar;
        this.zze = context;
        this.zzh = clock;
    }

    public static String zzh(String str, AdFormat adFormat) {
        String name = adFormat == null ? "NULL" : adFormat.name();
        return GD0.m2530l(str, "#", new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(name).length()), name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzk, reason: merged with bridge method [inline-methods] */
    public final synchronized void zzi(boolean z) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzC)).booleanValue()) {
            zzj(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzl, reason: merged with bridge method [inline-methods] */
    public final synchronized void zzj(boolean z) {
        try {
            if (z) {
                Iterator it = this.zza.values().iterator();
                while (it.hasNext()) {
                    ((zzfvw) it.next()).zzj();
                }
            } else {
                Iterator it2 = this.zza.values().iterator();
                while (it2.hasNext()) {
                    ((zzfvw) it2.next()).zzi();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f2, code lost:
    
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(com.google.android.gms.internal.ads.zzbjr.zzF)).booleanValue() != false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final synchronized java.util.List zzm(java.util.List r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            java.util.HashSet r0 = new java.util.HashSet     // Catch: java.lang.Throwable -> L46
            r0.<init>()     // Catch: java.lang.Throwable -> L46
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L46
            r1.<init>()     // Catch: java.lang.Throwable -> L46
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L46
        Lf:
            boolean r2 = r9.hasNext()     // Catch: java.lang.Throwable -> L46
            if (r2 == 0) goto L7a
            java.lang.Object r2 = r9.next()     // Catch: java.lang.Throwable -> L46
            com.google.android.gms.ads.internal.client.zzfp r2 = (com.google.android.gms.ads.internal.client.zzfp) r2     // Catch: java.lang.Throwable -> L46
            java.lang.String r3 = r2.zza     // Catch: java.lang.Throwable -> L46
            int r4 = r2.zzb     // Catch: java.lang.Throwable -> L46
            com.google.android.gms.ads.AdFormat r4 = com.google.android.gms.ads.AdFormat.getAdFormat(r4)     // Catch: java.lang.Throwable -> L46
            java.lang.String r3 = zzh(r3, r4)     // Catch: java.lang.Throwable -> L46
            r0.add(r3)     // Catch: java.lang.Throwable -> L46
            java.util.concurrent.ConcurrentMap r4 = r8.zza     // Catch: java.lang.Throwable -> L46
            java.lang.Object r5 = r4.get(r3)     // Catch: java.lang.Throwable -> L46
            com.google.android.gms.internal.ads.zzfvw r5 = (com.google.android.gms.internal.ads.zzfvw) r5     // Catch: java.lang.Throwable -> L46
            if (r5 == 0) goto L4f
            boolean r6 = r5.zzk(r2)     // Catch: java.lang.Throwable -> L46
            if (r6 != 0) goto L49
            java.util.concurrent.ConcurrentMap r6 = r8.zzb     // Catch: java.lang.Throwable -> L46
            r6.put(r3, r5)     // Catch: java.lang.Throwable -> L46
            r4.remove(r3)     // Catch: java.lang.Throwable -> L46
            r1.add(r2)     // Catch: java.lang.Throwable -> L46
            goto Lf
        L46:
            r9 = move-exception
            goto L103
        L49:
            int r2 = r2.zzd     // Catch: java.lang.Throwable -> L46
            r5.zzA(r2)     // Catch: java.lang.Throwable -> L46
            goto Lf
        L4f:
            java.util.concurrent.ConcurrentMap r5 = r8.zzb     // Catch: java.lang.Throwable -> L46
            boolean r6 = r5.containsKey(r3)     // Catch: java.lang.Throwable -> L46
            if (r6 == 0) goto L76
            java.lang.Object r6 = r5.get(r3)     // Catch: java.lang.Throwable -> L46
            com.google.android.gms.internal.ads.zzfvw r6 = (com.google.android.gms.internal.ads.zzfvw) r6     // Catch: java.lang.Throwable -> L46
            boolean r7 = r6.zzk(r2)     // Catch: java.lang.Throwable -> L46
            if (r7 == 0) goto L72
            int r2 = r2.zzd     // Catch: java.lang.Throwable -> L46
            r6.zzA(r2)     // Catch: java.lang.Throwable -> L46
            r6.zzj()     // Catch: java.lang.Throwable -> L46
            r4.put(r3, r6)     // Catch: java.lang.Throwable -> L46
            r5.remove(r3)     // Catch: java.lang.Throwable -> L46
            goto Lf
        L72:
            r1.add(r2)     // Catch: java.lang.Throwable -> L46
            goto Lf
        L76:
            r1.add(r2)     // Catch: java.lang.Throwable -> L46
            goto Lf
        L7a:
            java.util.concurrent.ConcurrentMap r9 = r8.zza     // Catch: java.lang.Throwable -> L46
            java.util.Set r9 = r9.entrySet()     // Catch: java.lang.Throwable -> L46
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L46
        L84:
            boolean r2 = r9.hasNext()     // Catch: java.lang.Throwable -> L46
            if (r2 == 0) goto Lb1
            java.lang.Object r2 = r9.next()     // Catch: java.lang.Throwable -> L46
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L46
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Throwable -> L46
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L46
            boolean r3 = r0.contains(r3)     // Catch: java.lang.Throwable -> L46
            if (r3 != 0) goto L84
            java.util.concurrent.ConcurrentMap r3 = r8.zzb     // Catch: java.lang.Throwable -> L46
            java.lang.Object r4 = r2.getKey()     // Catch: java.lang.Throwable -> L46
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L46
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L46
            com.google.android.gms.internal.ads.zzfvw r2 = (com.google.android.gms.internal.ads.zzfvw) r2     // Catch: java.lang.Throwable -> L46
            r3.put(r4, r2)     // Catch: java.lang.Throwable -> L46
            r9.remove()     // Catch: java.lang.Throwable -> L46
            goto L84
        Lb1:
            java.util.concurrent.ConcurrentMap r9 = r8.zzb     // Catch: java.lang.Throwable -> L46
            java.util.Set r9 = r9.entrySet()     // Catch: java.lang.Throwable -> L46
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L46
        Lbb:
            boolean r0 = r9.hasNext()     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L101
            java.lang.Object r0 = r9.next()     // Catch: java.lang.Throwable -> L46
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L46
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L46
            com.google.android.gms.internal.ads.zzfvw r0 = (com.google.android.gms.internal.ads.zzfvw) r0     // Catch: java.lang.Throwable -> L46
            r0.zzh()     // Catch: java.lang.Throwable -> L46
            com.google.android.gms.internal.ads.zzbji r2 = com.google.android.gms.internal.ads.zzbjr.zzE     // Catch: java.lang.Throwable -> L46
            com.google.android.gms.internal.ads.zzbjp r3 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch: java.lang.Throwable -> L46
            java.lang.Object r2 = r3.zzd(r2)     // Catch: java.lang.Throwable -> L46
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L46
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L46
            if (r2 != 0) goto Lf4
            com.google.android.gms.internal.ads.zzbji r2 = com.google.android.gms.internal.ads.zzbjr.zzF     // Catch: java.lang.Throwable -> L46
            com.google.android.gms.internal.ads.zzbjp r3 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch: java.lang.Throwable -> L46
            java.lang.Object r2 = r3.zzd(r2)     // Catch: java.lang.Throwable -> L46
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L46
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L46
            if (r2 == 0) goto Lf7
        Lf4:
            r0.zzv()     // Catch: java.lang.Throwable -> L46
        Lf7:
            boolean r0 = r0.zzf()     // Catch: java.lang.Throwable -> L46
            if (r0 != 0) goto Lbb
            r9.remove()     // Catch: java.lang.Throwable -> L46
            goto Lbb
        L101:
            monitor-exit(r8)
            return r1
        L103:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L46
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfvc.zzm(java.util.List):java.util.List");
    }

    private final synchronized void zzn(String str, zzfvw zzfvwVar) {
        zzfvwVar.zzd();
        this.zza.put(str, zzfvwVar);
    }

    private final synchronized boolean zzo(String str, AdFormat adFormat) {
        boolean z;
        try {
            Clock clock = this.zzh;
            long currentTimeMillis = clock.currentTimeMillis();
            zzfvw zzq = zzq(str, adFormat);
            int i = 0;
            z = zzq != null && zzq.zzf();
            Long valueOf = z ? Long.valueOf(clock.currentTimeMillis()) : null;
            zzfvf zzfvfVar = new zzfvf(new zzfve(str, adFormat), null);
            zzfuy zzfuyVar = this.zzd;
            int zzs = zzq == null ? 0 : zzq.zzs();
            if (zzq != null) {
                i = zzq.zzt();
            }
            zzfuyVar.zzd(zzs, i, currentTimeMillis, valueOf, zzq != null ? zzq.zzl() : null, zzfvfVar, "1");
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }

    private final synchronized Object zzp(Class cls, String str, AdFormat adFormat) {
        zzfvf zzfvfVar = new zzfvf(new zzfve(str, adFormat), null);
        zzfuy zzfuyVar = this.zzd;
        Clock clock = this.zzh;
        zzfuyVar.zzf(clock.currentTimeMillis(), zzfvfVar, -1, -1, "1");
        zzfvw zzq = zzq(str, adFormat);
        if (zzq == null) {
            return null;
        }
        try {
            String zzl = zzq.zzl();
            Object zzg = zzq.zzg();
            Object cast = zzg == null ? null : cls.cast(zzg);
            if (cast != null) {
                zzfuyVar.zzh(clock.currentTimeMillis(), zzq.zzs(), zzq.zzt(), zzl, zzfvfVar, "1");
            }
            return cast;
        } catch (ClassCastException e) {
            com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "PreloadAdManager.pollAd");
            com.google.android.gms.ads.internal.util.zze.zzb("Unable to cast ad to the requested type:".concat(cls.getName()), e);
            return null;
        }
    }

    private final synchronized zzfvw zzq(String str, AdFormat adFormat) {
        return (zzfvw) this.zza.get(zzh(str, adFormat));
    }

    public final synchronized void zza(List list, com.google.android.gms.ads.internal.client.zzcb zzcbVar) {
        try {
            if (!this.zzg.getAndSet(true)) {
                if (this.zzf == null) {
                    synchronized (this) {
                        if (this.zzf == null) {
                            try {
                                this.zzf = (ConnectivityManager) this.zze.getSystemService("connectivity");
                            } catch (ClassCastException e) {
                                int i = com.google.android.gms.ads.internal.util.zze.zza;
                                com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to get connectivity manager", e);
                            }
                        }
                    }
                }
                if (!PlatformVersion.isAtLeastO() || this.zzf == null) {
                    this.zzi = new AtomicInteger(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzL)).intValue());
                } else {
                    try {
                        this.zzf.registerDefaultNetworkCallback(new zzfvb(this));
                    } catch (RuntimeException e2) {
                        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to register network callback", e2);
                        this.zzi = new AtomicInteger(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzL)).intValue());
                    }
                }
                com.google.android.gms.ads.internal.zzt.zzg().zzb(new zzfva(this));
            }
            List<com.google.android.gms.ads.internal.client.zzfp> zzm = zzm(list);
            EnumMap enumMap = new EnumMap(AdFormat.class);
            for (com.google.android.gms.ads.internal.client.zzfp zzfpVar : zzm) {
                String str = zzfpVar.zza;
                AdFormat adFormat = AdFormat.getAdFormat(zzfpVar.zzb);
                zzfvw zza = this.zzc.zza(zzfpVar, zzcbVar);
                if (adFormat != null && zza != null) {
                    AtomicInteger atomicInteger = this.zzi;
                    if (atomicInteger != null) {
                        zza.zzn(atomicInteger.get());
                    }
                    zzfuy zzfuyVar = this.zzd;
                    zza.zzm(zzfuyVar);
                    zzn(zzh(str, adFormat), zza);
                    enumMap.put((EnumMap) adFormat, (AdFormat) Integer.valueOf(((Integer) com.google.android.gms.ads.internal.util.client.zzf.zzd(enumMap, adFormat, 0)).intValue() + 1));
                    zzfuyVar.zza(zzfpVar.zzd, this.zzh.currentTimeMillis(), new zzfvf(new zzfve(str, adFormat), null), "1");
                }
            }
            this.zzd.zzb(enumMap, this.zzh.currentTimeMillis(), "1");
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean zzb(String str) {
        return zzo(str, AdFormat.REWARDED);
    }

    public final synchronized zzcdm zzc(String str) {
        return (zzcdm) zzp(zzcdm.class, str, AdFormat.REWARDED);
    }

    public final synchronized boolean zzd(String str) {
        return zzo(str, AdFormat.APP_OPEN_AD);
    }

    public final synchronized zzbhk zze(String str) {
        return (zzbhk) zzp(zzbhk.class, str, AdFormat.APP_OPEN_AD);
    }

    public final synchronized boolean zzf(String str) {
        return zzo(str, AdFormat.INTERSTITIAL);
    }

    public final synchronized com.google.android.gms.ads.internal.client.zzbu zzg(String str) {
        return (com.google.android.gms.ads.internal.client.zzbu) zzp(com.google.android.gms.ads.internal.client.zzbu.class, str, AdFormat.INTERSTITIAL);
    }
}
