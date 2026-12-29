package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import io.sentry.android.core.AbstractC6925S;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import p000.AbstractC12931rf0;
import p000.C10522cs0;
import p000.InterfaceC0245Di;
import p000.InterfaceC11861l32;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzqe {
    private final Context zza;
    private final InterfaceC11861l32 zzb;
    private final InterfaceC11861l32 zzc;
    private final InterfaceC11861l32 zzd;
    private volatile int zze = 0;
    private final CopyOnWriteArrayList zzf = new CopyOnWriteArrayList();
    private final Object zzg = new Object();
    private volatile ListenableFuture zzh = null;

    public zzqe(Context context, InterfaceC11861l32 interfaceC11861l32, InterfaceC11861l32 interfaceC11861l322, InterfaceC11861l32 interfaceC11861l323) {
        this.zza = context;
        this.zzb = interfaceC11861l32;
        this.zzc = interfaceC11861l322;
        this.zzd = interfaceC11861l323;
    }

    public final ListenableFuture zza(zzabz zzabzVar, boolean z, zzqc zzqcVar) {
        final ListenableFuture listenableFuture;
        final zzqm zzqmVar = (zzqm) this.zzc.get();
        if (zzqmVar == null && !z) {
            return C10522cs0.f42856b;
        }
        int zza = 1 << zzabzVar.zza();
        if ((this.zze & zza) == 0) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.zzf;
            synchronized (copyOnWriteArrayList) {
                try {
                    int i = this.zze;
                    if ((i & zza) == 0) {
                        copyOnWriteArrayList.add(zzqcVar);
                        this.zze = zza | i;
                    }
                } finally {
                }
            }
        }
        ListenableFuture listenableFuture2 = this.zzh;
        if (listenableFuture2 != null) {
            return listenableFuture2;
        }
        synchronized (this.zzg) {
            try {
                listenableFuture = this.zzh;
                if (listenableFuture == null) {
                    if (zzqmVar == null) {
                        zzqmVar = zzqb.zza;
                    }
                    Context context = this.zza;
                    if (zzky.zzb(context)) {
                        zzpz zzpzVar = zzpz.zza;
                        InterfaceC11861l32 interfaceC11861l32 = this.zzb;
                        listenableFuture = AbstractC12931rf0.m33872g(zzky.zzd(context, Executors.callable(zzpzVar, null), (Executor) interfaceC11861l32.get()), new InterfaceC0245Di() { // from class: com.google.android.gms.internal.measurement.zzqa
                            @Override // p000.InterfaceC0245Di
                            public final /* synthetic */ ListenableFuture apply(Object obj) {
                                return zzqe.this.zzb(zzqmVar, (Void) obj);
                            }
                        }, (Executor) interfaceC11861l32.get());
                        this.zzh = listenableFuture;
                    } else {
                        listenableFuture = ((zzmj) this.zzd.get()).zze(new zzqd(this, zzqmVar));
                        listenableFuture.getClass();
                        this.zzh = listenableFuture;
                    }
                    listenableFuture.addListener(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzpy
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            try {
                                AbstractC12931rf0.m33867b(ListenableFuture.this);
                            } catch (Exception e) {
                                AbstractC6925S.m30742A("PhFlagUpdateRegistry", "Failed to register flag update listener which may lead to stale flags.", e);
                            }
                        }
                    }, (Executor) this.zzb.get());
                }
            } finally {
            }
        }
        return listenableFuture;
    }

    public final ListenableFuture zzb(zzqm zzqmVar, Void r3) {
        ListenableFuture zze = ((zzmj) this.zzd.get()).zze(new zzqd(this, zzqmVar));
        zze.getClass();
        return zze;
    }

    public final /* synthetic */ CopyOnWriteArrayList zzc() {
        return this.zzf;
    }
}
