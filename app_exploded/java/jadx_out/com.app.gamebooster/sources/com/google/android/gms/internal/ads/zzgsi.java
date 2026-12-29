package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.safedk.android.analytics.brandsafety.C5626m;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgsi implements zzgrr {
    private final List zza = new ArrayList();

    public final synchronized void zza(List list) {
        List list2 = this.zza;
        list2.clear();
        list2.addAll(list);
    }

    @Override // com.google.android.gms.internal.ads.zzgrr
    public final void zzb(Map map) {
    }

    @Override // com.google.android.gms.internal.ads.zzgrr
    public final synchronized void zzc(Map map, Context context, View view) {
        List list = this.zza;
        map.put(C5626m.f40432B, new ArrayList(list));
        list.clear();
    }

    @Override // com.google.android.gms.internal.ads.zzgrr
    public final void zzd(Map map) {
    }
}
