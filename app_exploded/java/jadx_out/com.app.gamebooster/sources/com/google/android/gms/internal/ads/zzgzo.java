package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class zzgzo<K, V> extends zzgzj<K, V> implements zzhaj<K, V> {
    private final transient zzgzl<V> emptySet;
    private transient zzgzl zza;

    public zzgzo(zzgze zzgzeVar, int i, Comparator comparator) {
        super(zzgzeVar, i);
        this.emptySet = zzhbc.zza;
    }

    public final zzgzl zza() {
        zzgzl zzgzlVar = this.zza;
        if (zzgzlVar != null) {
            return zzgzlVar;
        }
        zzgzn zzgznVar = new zzgzn(this);
        this.zza = zzgznVar;
        return zzgznVar;
    }
}
