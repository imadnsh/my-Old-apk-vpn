package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzaby {
    private final CopyOnWriteArrayList zza = new CopyOnWriteArrayList();

    public final void zza(Handler handler, zzabz zzabzVar) {
        zzb(zzabzVar);
        this.zza.add(new zzabx(handler, zzabzVar));
    }

    public final void zzb(zzabz zzabzVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.zza;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            zzabx zzabxVar = (zzabx) it.next();
            if (zzabxVar.zzc() == zzabzVar) {
                zzabxVar.zza();
                copyOnWriteArrayList.remove(zzabxVar);
            }
        }
    }

    public final void zzc(final int i, final long j, final long j2) {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            final zzabx zzabxVar = (zzabx) it.next();
            if (!zzabxVar.zzd()) {
                zzabxVar.zzb().post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzabw
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzabx.this.zzc().zzX(i, j, j2);
                    }
                });
            }
        }
    }
}
