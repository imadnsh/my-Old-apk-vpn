package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfom {
    private final HashMap zza = new HashMap();

    public final zzfol zza(zzfoc zzfocVar, Context context, zzfnu zzfnuVar, zzfor zzforVar) {
        HashMap hashMap = this.zza;
        zzfol zzfolVar = (zzfol) hashMap.get(zzfocVar);
        if (zzfolVar != null) {
            return zzfolVar;
        }
        zzfnz zzfnzVar = new zzfnz(zzfof.zza(zzfocVar, context));
        zzfol zzfolVar2 = new zzfol(zzfnzVar, new zzfou(zzfnzVar, zzfnuVar, zzforVar));
        hashMap.put(zzfocVar, zzfolVar2);
        return zzfolVar2;
    }
}
