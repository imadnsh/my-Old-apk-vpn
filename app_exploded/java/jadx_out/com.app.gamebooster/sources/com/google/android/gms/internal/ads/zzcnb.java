package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcnb implements Runnable {
    private final WeakReference zza;

    public zzcnb(zzcnc zzcncVar) {
        this.zza = new WeakReference(zzcncVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcnc zzcncVar = (zzcnc) this.zza.get();
        if (zzcncVar != null) {
            zzcncVar.zzI();
        }
    }
}
