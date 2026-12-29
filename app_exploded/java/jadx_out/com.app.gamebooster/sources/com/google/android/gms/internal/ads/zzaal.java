package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final /* synthetic */ class zzaal implements Comparator {
    static final /* synthetic */ zzaal zza = new zzaal();

    private /* synthetic */ zzaal() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        List list = (List) obj2;
        List list2 = (List) obj;
        return zzgyo.zzg().zza((zzabh) Collections.max(list2, zzabg.zza), (zzabh) Collections.max(list, zzabb.zza), zzabc.zza).zzb(list2.size(), list.size()).zza((zzabh) Collections.max(list2, zzabd.zza), (zzabh) Collections.max(list, zzabe.zza), zzabf.zza).zze();
    }
}
