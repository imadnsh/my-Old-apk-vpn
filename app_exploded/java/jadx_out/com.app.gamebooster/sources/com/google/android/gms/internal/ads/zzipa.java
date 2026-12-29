package com.google.android.gms.internal.ads;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.LinkedHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class zzipa {
    final LinkedHashMap zza;

    public zzipa(int i) {
        this.zza = zzipc.zzc(i);
    }

    public final zzipa zza(Object obj, zzipo zzipoVar) {
        zzipn.zza(zzipoVar, IronSourceConstants.EVENTS_PROVIDER);
        this.zza.put(obj, zzipoVar);
        return this;
    }
}
