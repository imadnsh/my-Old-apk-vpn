package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzipj extends zzipb {
    static {
        zzipg.zza(Collections.EMPTY_MAP);
    }

    public /* synthetic */ zzipj(Map map, zziph zziphVar) {
        super(map);
    }

    public static zzipi zzc(int i) {
        return new zzipi(i, null);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    /* renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final Map zzb() {
        LinkedHashMap zzc = zzipc.zzc(zza().size());
        for (Map.Entry entry : zza().entrySet()) {
            zzc.put(entry.getKey(), ((zzipo) entry.getValue()).zzb());
        }
        return Collections.unmodifiableMap(zzc);
    }
}
