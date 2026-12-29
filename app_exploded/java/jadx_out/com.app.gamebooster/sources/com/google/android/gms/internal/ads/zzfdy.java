package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfdy {
    private final Context zza;
    private final Set zzb;
    private final Executor zzc;
    private final zzfrt zzd;

    public zzfdy(Context context, Executor executor, Set set, zzfrt zzfrtVar) {
        this.zza = context;
        this.zzc = executor;
        this.zzb = set;
        this.zzd = zzfrtVar;
    }

    public final ListenableFuture zza(final Object obj, final Bundle bundle) {
        zzfrj zzn = zzfrj.zzn(this.zza, 8);
        zzn.zza();
        Set<zzfdv> set = this.zzb;
        final ArrayList arrayList = new ArrayList(set.size());
        List arrayList2 = new ArrayList();
        zzbji zzbjiVar = zzbjr.zznD;
        if (!((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).isEmpty()) {
            arrayList2 = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).split(","));
        }
        final Bundle bundle2 = new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() && bundle != null) {
            long currentTimeMillis = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
            if (obj instanceof Bundle) {
                bundle.putLong(zzeaf.CLIENT_SIGNALS_START.zza(), currentTimeMillis);
            } else {
                bundle.putLong(zzeaf.GMS_SIGNALS_START.zza(), currentTimeMillis);
            }
        }
        for (final zzfdv zzfdvVar : set) {
            if (!arrayList2.contains(String.valueOf(zzfdvVar.zzb()))) {
                final long elapsedRealtime = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime();
                ListenableFuture zza = zzfdvVar.zza();
                zza.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfdw
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        long elapsedRealtime2 = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime() - elapsedRealtime;
                        boolean booleanValue = ((Boolean) zzblu.zza.zze()).booleanValue();
                        Bundle bundle3 = bundle2;
                        zzfdv zzfdvVar2 = zzfdvVar;
                        if (booleanValue) {
                            String zza2 = zzgwq.zza(zzfdvVar2.getClass().getCanonicalName());
                            StringBuilder sb = new StringBuilder(zza2.length() + 25 + String.valueOf(elapsedRealtime2).length());
                            AbstractC0804Lz.m4606w("Signal runtime (ms) : ", zza2, sb, " = ");
                            sb.append(elapsedRealtime2);
                            com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
                        }
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue()) {
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdb)).booleanValue()) {
                                synchronized (zzfdy.this) {
                                    int zzb = zzfdvVar2.zzb();
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(zzb).length() + 3);
                                    sb2.append("sig");
                                    sb2.append(zzb);
                                    bundle3.putLong(sb2.toString(), elapsedRealtime2);
                                }
                            }
                        }
                    }
                }, zzcgv.zzh);
                arrayList.add(zza);
            }
        }
        ListenableFuture zza2 = zzheh.zzp(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzfdx
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                Object obj2;
                Bundle bundle3;
                Iterator it = arrayList.iterator();
                while (true) {
                    obj2 = obj;
                    if (!it.hasNext()) {
                        break;
                    }
                    zzfdt zzfdtVar = (zzfdt) ((ListenableFuture) it.next()).get();
                    if (zzfdtVar != null) {
                        zzfdtVar.zza(obj2);
                    }
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() && (bundle3 = bundle) != null) {
                    Bundle bundle4 = bundle2;
                    long currentTimeMillis2 = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
                    if (obj2 instanceof Bundle) {
                        bundle3.putLong(zzeaf.CLIENT_SIGNALS_END.zza(), currentTimeMillis2);
                        bundle3.putBundle("client_sig_latency_key", bundle4);
                        return obj2;
                    }
                    bundle3.putLong(zzeaf.GMS_SIGNALS_END.zza(), currentTimeMillis2);
                    bundle3.putBundle("gms_sig_latency_key", bundle4);
                }
                return obj2;
            }
        }, this.zzc);
        if (zzfrw.zza()) {
            zzfrs.zzd(zza2, this.zzd, zzn);
        }
        return zza2;
    }
}
