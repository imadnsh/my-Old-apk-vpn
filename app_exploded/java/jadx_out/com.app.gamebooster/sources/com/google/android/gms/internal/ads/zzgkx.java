package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgkx implements zzglv {
    private final Map zza;
    private final zzayj zzb;
    private final zzgsw zzc;
    private final zzgsu zzd;
    private final long zze;

    public zzgkx(zzayj zzayjVar, Map map, zzgfx zzgfxVar, zzgsw zzgswVar) {
        this.zza = map;
        this.zzb = zzayjVar;
        this.zzc = zzgswVar;
        this.zzd = zzgswVar.zza(112);
        this.zze = zzgfxVar.zzl();
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zza();
        return null;
    }

    public final Void zza() throws Exception {
        zzgsu zzgsuVar;
        zzazk zzazkVar;
        try {
            try {
                try {
                    try {
                        this.zzd.zza();
                        ListenableFuture listenableFuture = (ListenableFuture) this.zza.get("gs");
                        if (listenableFuture != null && (zzazkVar = (zzazk) listenableFuture.get(this.zze, TimeUnit.MILLISECONDS)) != null) {
                            zzayj zzayjVar = this.zzb;
                            synchronized (zzayjVar) {
                                zzayjVar.zzak(zzazkVar.zzj());
                                zzayjVar.zzQ(zzazkVar.zzg());
                            }
                        }
                        zzgsuVar = this.zzd;
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        zzgsuVar = this.zzd;
                    }
                } catch (ClassCastException e) {
                    zzgsu zzgsuVar2 = this.zzd;
                    zzgsuVar2.zzb(e);
                    zzgsuVar2.zzc();
                    return null;
                }
            } catch (ExecutionException e2) {
                e = e2;
                Throwable cause = e.getCause();
                zzgsu zzgsuVar3 = this.zzd;
                if (cause != null) {
                    e = cause;
                }
                zzgsuVar3.zzb(e);
                zzgsuVar3.zzc();
                return null;
            } catch (TimeoutException unused2) {
                this.zzc.zzb(127);
                zzgsuVar = this.zzd;
            }
            zzgsuVar.zzc();
            return null;
        } catch (Throwable th) {
            this.zzd.zzc();
            throw th;
        }
    }
}
