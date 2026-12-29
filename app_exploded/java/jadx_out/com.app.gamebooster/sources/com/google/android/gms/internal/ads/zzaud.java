package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzaud {
    private final AtomicInteger zza;
    private final Set zzb;
    private final PriorityBlockingQueue zzc;
    private final PriorityBlockingQueue zzd;
    private final zzatk zze;
    private final zzatt zzf;
    private final zzatu[] zzg;
    private zzatm zzh;
    private final List zzi;
    private final List zzj;
    private final zzatr zzk;

    public zzaud(zzatk zzatkVar, zzatt zzattVar, int i) {
        zzatr zzatrVar = new zzatr(new Handler(Looper.getMainLooper()));
        this.zza = new AtomicInteger();
        this.zzb = new HashSet();
        this.zzc = new PriorityBlockingQueue();
        this.zzd = new PriorityBlockingQueue();
        this.zzi = new ArrayList();
        this.zzj = new ArrayList();
        this.zze = zzatkVar;
        this.zzf = zzattVar;
        this.zzg = new zzatu[4];
        this.zzk = zzatrVar;
    }

    public final void zza() {
        zzatm zzatmVar = this.zzh;
        if (zzatmVar != null) {
            zzatmVar.zza();
        }
        zzatu[] zzatuVarArr = this.zzg;
        for (int i = 0; i < 4; i++) {
            zzatu zzatuVar = zzatuVarArr[i];
            if (zzatuVar != null) {
                zzatuVar.zza();
            }
        }
        PriorityBlockingQueue priorityBlockingQueue = this.zzc;
        PriorityBlockingQueue priorityBlockingQueue2 = this.zzd;
        zzatk zzatkVar = this.zze;
        zzatr zzatrVar = this.zzk;
        zzatm zzatmVar2 = new zzatm(priorityBlockingQueue, priorityBlockingQueue2, zzatkVar, zzatrVar);
        this.zzh = zzatmVar2;
        zzatmVar2.start();
        for (int i2 = 0; i2 < 4; i2++) {
            zzatu zzatuVar2 = new zzatu(priorityBlockingQueue2, this.zzf, zzatkVar, zzatrVar);
            zzatuVarArr[i2] = zzatuVar2;
            zzatuVar2.start();
        }
    }

    public final zzaua zzb(zzaua zzauaVar) {
        zzauaVar.zzf(this);
        Set set = this.zzb;
        synchronized (set) {
            set.add(zzauaVar);
        }
        zzauaVar.zzg(this.zza.incrementAndGet());
        zzauaVar.zzc("add-to-queue");
        zzd(zzauaVar, 0);
        this.zzc.add(zzauaVar);
        return zzauaVar;
    }

    public final void zzc(zzaua zzauaVar) {
        Set set = this.zzb;
        synchronized (set) {
            set.remove(zzauaVar);
        }
        List list = this.zzi;
        synchronized (list) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((zzauc) it.next()).zza();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzd(zzauaVar, 5);
    }

    public final void zzd(zzaua zzauaVar, int i) {
        List list = this.zzj;
        synchronized (list) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((zzaub) it.next()).zza();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
