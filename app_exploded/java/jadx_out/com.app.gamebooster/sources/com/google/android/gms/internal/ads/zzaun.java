package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzaun implements zzatz {
    private final Map zza = new HashMap();
    private final zzatm zzb;
    private final BlockingQueue zzc;
    private final zzatr zzd;

    public zzaun(zzatm zzatmVar, BlockingQueue blockingQueue, zzatr zzatrVar) {
        this.zzd = zzatrVar;
        this.zzb = zzatmVar;
        this.zzc = blockingQueue;
    }

    @Override // com.google.android.gms.internal.ads.zzatz
    public final void zza(zzaua zzauaVar, zzaug zzaugVar) {
        List list;
        zzatj zzatjVar = zzaugVar.zzb;
        if (zzatjVar == null || zzatjVar.zza(System.currentTimeMillis())) {
            zzb(zzauaVar);
            return;
        }
        String zzi = zzauaVar.zzi();
        synchronized (this) {
            list = (List) this.zza.remove(zzi);
        }
        if (list != null) {
            if (zzaum.zzb) {
                zzaum.zza("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(list.size()), zzi);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.zzd.zza((zzaua) it.next(), zzaugVar, null);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzatz
    public final synchronized void zzb(zzaua zzauaVar) {
        try {
            Map map = this.zza;
            String zzi = zzauaVar.zzi();
            List list = (List) map.remove(zzi);
            if (list == null || list.isEmpty()) {
                return;
            }
            if (zzaum.zzb) {
                zzaum.zza("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(list.size()), zzi);
            }
            zzaua zzauaVar2 = (zzaua) list.remove(0);
            map.put(zzi, list);
            zzauaVar2.zzu(this);
            try {
                this.zzc.put(zzauaVar2);
            } catch (InterruptedException e) {
                zzaum.zzc("Couldn't add request to queue. %s", e.toString());
                Thread.currentThread().interrupt();
                this.zzb.zza();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean zzc(zzaua zzauaVar) {
        try {
            Map map = this.zza;
            String zzi = zzauaVar.zzi();
            if (!map.containsKey(zzi)) {
                map.put(zzi, null);
                zzauaVar.zzu(this);
                if (zzaum.zzb) {
                    zzaum.zzb("new request, sending to network %s", zzi);
                }
                return false;
            }
            List list = (List) map.get(zzi);
            if (list == null) {
                list = new ArrayList();
            }
            zzauaVar.zzc("waiting-for-response");
            list.add(zzauaVar);
            map.put(zzi, list);
            if (zzaum.zzb) {
                zzaum.zzb("Request for cacheKey=%s is in flight, putting on hold.", zzi);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
