package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzgzd {
    Object[] zza;
    int zzb;
    zzgzc zzc;

    public zzgzd() {
        this(4);
    }

    private final void zze(int i) {
        Object[] objArr = this.zza;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            this.zza = Arrays.copyOf(objArr, zzgyw.zze(length, i2));
        }
    }

    private final zzgze zzf(boolean z) {
        zzgzc zzgzcVar;
        zzgzc zzgzcVar2;
        if (z && (zzgzcVar2 = this.zzc) != null) {
            throw zzgzcVar2.zza();
        }
        zzhbb zzh = zzhbb.zzh(this.zzb, this.zza, this);
        if (!z || (zzgzcVar = this.zzc) == null) {
            return zzh;
        }
        throw zzgzcVar.zza();
    }

    public final zzgzd zza(Object obj, Object obj2) {
        zze(this.zzb + 1);
        zzgxx.zza(obj, obj2);
        Object[] objArr = this.zza;
        int i = this.zzb;
        int i2 = i + i;
        objArr[i2] = obj;
        objArr[i2 + 1] = obj2;
        this.zzb = i + 1;
        return this;
    }

    public final zzgzd zzb(Iterable iterable) {
        if (iterable instanceof Collection) {
            zze(((Collection) iterable).size() + this.zzb);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zza(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final zzgze zzc() {
        return zzf(true);
    }

    public final zzgze zzd() {
        return zzf(false);
    }

    public zzgzd(int i) {
        this.zza = new Object[i + i];
        this.zzb = 0;
    }
}
