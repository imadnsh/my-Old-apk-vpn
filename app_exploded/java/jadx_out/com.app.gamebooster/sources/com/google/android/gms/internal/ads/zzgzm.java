package com.google.android.gms.internal.ads;

import com.ironsource.C5126m4;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzgzm extends zzgzh {
    public final zzgzm zzb(Object obj, Object... objArr) {
        List asList = Arrays.asList(objArr);
        if (obj == null) {
            Iterator it = asList.iterator();
            StringBuilder sb = new StringBuilder(C5126m4.j.f36037d);
            boolean z = true;
            while (it.hasNext()) {
                if (!z) {
                    sb.append(", ");
                }
                sb.append(it.next());
                z = false;
            }
            sb.append(']');
            throw new NullPointerException("null key in entry: null=".concat(sb.toString()));
        }
        Iterator it2 = asList.iterator();
        if (it2.hasNext()) {
            zzgyw zzgywVar = (zzgyw) zza().get(obj);
            if (zzgywVar == null) {
                zzgywVar = zzgzl.zzt(asList instanceof Set ? Math.max(4, ((Set) asList).size()) : 4);
                zza().put(obj, zzgywVar);
            }
            while (it2.hasNext()) {
                Object next = it2.next();
                zzgxx.zza(obj, next);
                zzgywVar.zzd(next);
            }
        }
        return this;
    }

    public final zzgzo zzc() {
        Map map = this.zza;
        if (map == null) {
            return zzgyp.zza;
        }
        zzgyd<Map.Entry> zzgydVar = new zzgyd((zzgyi) map, null);
        if (zzgydVar.isEmpty()) {
            return zzgyp.zza;
        }
        zzgzd zzgzdVar = new zzgzd(zzgydVar.zza.size());
        int i = 0;
        for (Map.Entry entry : zzgydVar) {
            Object key = entry.getKey();
            zzgzl zzp = zzgzl.zzp(((zzgzk) entry.getValue()).zzh());
            if (!zzp.isEmpty()) {
                zzgzdVar.zza(key, zzp);
                i += zzp.size();
            }
        }
        return new zzgzo(zzgzdVar.zzc(), i, null);
    }
}
