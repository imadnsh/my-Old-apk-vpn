package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzgzk extends zzgyv {
    Object[] zzd;
    private int zze;

    public zzgzk() {
        super(4);
    }

    @Override // com.google.android.gms.internal.ads.zzgyv, com.google.android.gms.internal.ads.zzgyw
    public final /* bridge */ /* synthetic */ zzgyw zzd(Object obj) {
        zzf(obj);
        return this;
    }

    public final zzgzk zzf(Object obj) {
        obj.getClass();
        if (this.zzd != null) {
            int zzo = zzgzl.zzo(this.zzb);
            Object[] objArr = this.zzd;
            if (zzo <= objArr.length) {
                int length = objArr.length - 1;
                int hashCode = obj.hashCode();
                int zza = zzgyu.zza(hashCode);
                while (true) {
                    int i = zza & length;
                    Object[] objArr2 = this.zzd;
                    Object obj2 = objArr2[i];
                    if (obj2 == null) {
                        objArr2[i] = obj;
                        this.zze += hashCode;
                        zza(obj);
                        return this;
                    }
                    if (obj2.equals(obj)) {
                        return this;
                    }
                    zza = i + 1;
                }
            }
        }
        this.zzd = null;
        zza(obj);
        return this;
    }

    public final zzgzk zzg(Iterable iterable) {
        iterable.getClass();
        if (this.zzd == null) {
            zzc(iterable);
            return this;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzf(it.next());
        }
        return this;
    }

    public final zzgzl zzh() {
        zzgzl zzw;
        boolean zzx;
        int i = this.zzb;
        if (i == 0) {
            return zzhbc.zza;
        }
        if (i == 1) {
            Object obj = this.zza[0];
            Objects.requireNonNull(obj);
            return new zzhbm(obj);
        }
        if (this.zzd == null || zzgzl.zzo(i) != this.zzd.length) {
            zzw = zzgzl.zzw(this.zzb, this.zza);
            this.zzb = zzw.size();
        } else {
            int i2 = this.zzb;
            Object[] objArr = this.zza;
            zzx = zzgzl.zzx(i2, objArr.length);
            if (zzx) {
                objArr = Arrays.copyOf(objArr, i2);
            }
            zzw = new zzhbc(objArr, this.zze, this.zzd, r6.length - 1, this.zzb);
        }
        this.zzc = true;
        this.zzd = null;
        return zzw;
    }

    public zzgzk(int i, boolean z) {
        super(i);
        this.zzd = new Object[zzgzl.zzo(i)];
    }
}
