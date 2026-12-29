package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
abstract class zzhdi extends zzhdm {
    private static final zzhep zza = new zzhep(zzhdi.class);
    private zzgyx zzb;
    private final boolean zzc;
    private final boolean zzd;

    public zzhdi(zzgyx zzgyxVar, boolean z, boolean z2) {
        super(zzgyxVar.size());
        this.zzb = zzgyxVar;
        this.zzc = z;
        this.zzd = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzD, reason: merged with bridge method [inline-methods] */
    public final void zzy(int i, ListenableFuture listenableFuture) {
        try {
            if (listenableFuture.isCancelled()) {
                this.zzb = null;
                cancel(false);
            } else {
                zzG(i, listenableFuture);
            }
            zzz(null);
        } catch (Throwable th) {
            zzz(null);
            throw th;
        }
    }

    private final void zzE(Throwable th) {
        th.getClass();
        if (this.zzc && !zzb(th) && zzI(zzB(), th)) {
            zzF(th);
        } else if (th instanceof Error) {
            zzF(th);
        }
    }

    private static void zzF(Throwable th) {
        zza.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", CreativeInfo.f40177f, true != (th instanceof Error) ? "Got more than one input Future failure. Logging failures after the first" : "Input Future failed with Error", th);
    }

    private final void zzG(int i, ListenableFuture listenableFuture) {
        try {
            zzw(i, zzhfl.zza(listenableFuture));
        } catch (ExecutionException e) {
            zzE(e.getCause());
        } catch (Throwable th) {
            zzE(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzH, reason: merged with bridge method [inline-methods] */
    public final void zzz(zzgyx zzgyxVar) {
        int zzC = zzC();
        int i = 0;
        zzgvz.zzi(zzC >= 0, "Less than 0 remaining futures");
        if (zzC == 0) {
            if (zzgyxVar != null) {
                zzhbp it = zzgyxVar.iterator();
                while (it.hasNext()) {
                    ListenableFuture listenableFuture = (ListenableFuture) it.next();
                    if (!listenableFuture.isCancelled()) {
                        zzG(i, listenableFuture);
                    }
                    i++;
                }
            }
            this.seenExceptionsField = null;
            zzx();
            zzA(2);
        }
    }

    private static boolean zzI(Set set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    public void zzA(int i) {
        this.zzb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhcz
    public final void zzc() {
        zzgyx zzgyxVar = this.zzb;
        zzA(1);
        if ((zzgyxVar != null) && isCancelled()) {
            boolean zzj = zzj();
            zzhbp it = zzgyxVar.iterator();
            while (it.hasNext()) {
                ((ListenableFuture) it.next()).cancel(zzj);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcz
    public final String zzd() {
        zzgyx zzgyxVar = this.zzb;
        return zzgyxVar != null ? "futures=".concat(zzgyxVar.toString()) : super.zzd();
    }

    public final void zze() {
        Objects.requireNonNull(this.zzb);
        if (this.zzb.isEmpty()) {
            zzx();
            return;
        }
        if (this.zzc) {
            zzhbp it = this.zzb.iterator();
            final int i = 0;
            while (it.hasNext()) {
                final ListenableFuture listenableFuture = (ListenableFuture) it.next();
                int i2 = i + 1;
                if (listenableFuture.isDone()) {
                    zzy(i, listenableFuture);
                } else {
                    listenableFuture.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzhdh
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzhdi.this.zzy(i, listenableFuture);
                        }
                    }, zzhdv.INSTANCE);
                }
                i = i2;
            }
            return;
        }
        zzgyx zzgyxVar = this.zzb;
        final zzgyx zzgyxVar2 = true != this.zzd ? null : zzgyxVar;
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzhdg
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzhdi.this.zzz(zzgyxVar2);
            }
        };
        zzhbp it2 = zzgyxVar.iterator();
        while (it2.hasNext()) {
            ListenableFuture listenableFuture2 = (ListenableFuture) it2.next();
            if (listenableFuture2.isDone()) {
                zzz(zzgyxVar2);
            } else {
                listenableFuture2.addListener(runnable, zzhdv.INSTANCE);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhdm
    public final void zzf(Set set) {
        set.getClass();
        if (isCancelled()) {
            return;
        }
        Throwable zzl = zzl();
        Objects.requireNonNull(zzl);
        zzI(set, zzl);
    }

    public abstract void zzw(int i, Object obj);

    public abstract void zzx();
}
