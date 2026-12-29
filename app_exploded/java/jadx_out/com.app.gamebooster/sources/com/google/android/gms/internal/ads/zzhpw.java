package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhpw {
    private final Map zza = new HashMap();

    public final zzhpw zza(zzidx zzidxVar, Object obj) throws GeneralSecurityException {
        List list;
        if (zzidxVar.zzd() != 0 && zzidxVar.zzd() != 5) {
            throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
        }
        Map map = this.zza;
        if (map.containsKey(zzidxVar)) {
            list = (List) map.get(zzidxVar);
        } else {
            ArrayList arrayList = new ArrayList();
            map.put(zzidxVar, arrayList);
            list = arrayList;
        }
        list.add(obj);
        return this;
    }

    public final zzhpy zzb() {
        return new zzhpy(this.zza, null);
    }
}
