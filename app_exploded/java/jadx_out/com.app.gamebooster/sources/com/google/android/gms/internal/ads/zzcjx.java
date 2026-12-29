package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzcjx implements Iterable {
    private final List zza = new ArrayList();

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.zza.iterator();
    }

    public final boolean zza(zzcir zzcirVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterator();
        while (it.hasNext()) {
            zzcjw zzcjwVar = (zzcjw) it.next();
            if (zzcjwVar.zza == zzcirVar) {
                arrayList.add(zzcjwVar);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((zzcjw) it2.next()).zzb.zzl();
        }
        return true;
    }

    public final zzcjw zzb(zzcir zzcirVar) {
        Iterator it = iterator();
        while (it.hasNext()) {
            zzcjw zzcjwVar = (zzcjw) it.next();
            if (zzcjwVar.zza == zzcirVar) {
                return zzcjwVar;
            }
        }
        return null;
    }

    public final void zzc(zzcjw zzcjwVar) {
        this.zza.add(zzcjwVar);
    }

    public final void zzd(zzcjw zzcjwVar) {
        this.zza.remove(zzcjwVar);
    }
}
