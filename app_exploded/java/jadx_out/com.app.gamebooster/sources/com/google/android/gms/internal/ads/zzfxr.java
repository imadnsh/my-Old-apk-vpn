package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfxr {
    private static final zzfxr zza = new zzfxr();
    private final ArrayList zzb = new ArrayList();
    private final ArrayList zzc = new ArrayList();

    private zzfxr() {
    }

    public static zzfxr zza() {
        return zza;
    }

    public final void zzb(zzfwk zzfwkVar) {
        this.zzb.add(zzfwkVar);
    }

    public final void zzc(zzfwk zzfwkVar) {
        ArrayList arrayList = this.zzc;
        boolean zzg = zzg();
        arrayList.add(zzfwkVar);
        if (zzg) {
            return;
        }
        zzfxz.zza().zzc();
    }

    public final void zzd(zzfwk zzfwkVar) {
        ArrayList arrayList = this.zzb;
        boolean zzg = zzg();
        arrayList.remove(zzfwkVar);
        this.zzc.remove(zzfwkVar);
        if (!zzg || zzg()) {
            return;
        }
        zzfxz.zza().zze();
    }

    public final Collection zze() {
        return Collections.unmodifiableCollection(this.zzb);
    }

    public final Collection zzf() {
        return Collections.unmodifiableCollection(this.zzc);
    }

    public final boolean zzg() {
        return this.zzc.size() > 0;
    }
}
