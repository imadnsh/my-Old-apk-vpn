package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfij implements zzfjh {
    private zzddk zza;
    private final Executor zzb = zzhey.zza();

    public final zzddk zza() {
        return this.zza;
    }

    public final ListenableFuture zzb(zzfji zzfjiVar, zzfjg zzfjgVar, zzddk zzddkVar) {
        zzddj zza = zzfjgVar.zza(zzfjiVar.zzb);
        zza.zzj(new zzfjl(true));
        zzddk zzddkVar2 = (zzddk) zza.zzh();
        this.zza = zzddkVar2;
        final zzdac zza2 = zzddkVar2.zza();
        final zzfoh zzfohVar = new zzfoh();
        zzhdy zzw = zzhdy.zzw(zza2.zzb());
        zzhdo zzhdoVar = new zzhdo(this) { // from class: com.google.android.gms.internal.ads.zzfii
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                zzfmb zzfmbVar = (zzfmb) obj;
                zzfohVar.zzb = zzfmbVar;
                Iterator it = zzfmbVar.zzb.zza.iterator();
                boolean z = false;
                loop0: while (true) {
                    if (it.hasNext()) {
                        Iterator it2 = ((zzflq) it.next()).zza.iterator();
                        while (it2.hasNext()) {
                            if (!((String) it2.next()).contains("FirstPartyRenderer")) {
                                break loop0;
                            }
                            z = true;
                        }
                    } else if (z) {
                        return zza2.zzc(zzheh.zza(zzfmbVar));
                    }
                }
                return zzheh.zza(null);
            }
        };
        Executor executor = this.zzb;
        return (zzhdy) zzheh.zzk((zzhdy) zzheh.zzj(zzw, zzhdoVar, executor), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzfih
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                zzfoh zzfohVar2 = zzfoh.this;
                zzfohVar2.zzc = (zzcyy) obj;
                return zzfohVar2;
            }
        }, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzfjh
    public final /* bridge */ /* synthetic */ ListenableFuture zzc(zzfji zzfjiVar, zzfjg zzfjgVar, Object obj) {
        return zzb(zzfjiVar, zzfjgVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfjh
    public final /* synthetic */ Object zzd() {
        return this.zza;
    }
}
