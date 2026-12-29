package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import java.lang.ref.WeakReference;
import p000.AbstractC0411GI;
import p000.AbstractServiceConnectionC1087QI;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzipw extends AbstractServiceConnectionC1087QI {
    private final WeakReference zza;

    public zzipw(zzbks zzbksVar) {
        this.zza = new WeakReference(zzbksVar);
    }

    @Override // p000.AbstractServiceConnectionC1087QI
    public final void onCustomTabsServiceConnected(ComponentName componentName, AbstractC0411GI abstractC0411GI) {
        zzbks zzbksVar = (zzbks) this.zza.get();
        if (zzbksVar != null) {
            zzbksVar.zzf(abstractC0411GI);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzbks zzbksVar = (zzbks) this.zza.get();
        if (zzbksVar != null) {
            zzbksVar.zzg();
        }
    }
}
