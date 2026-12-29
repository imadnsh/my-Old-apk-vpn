package com.google.android.gms.internal.ads;

import java.util.Map;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzies implements Map.Entry {
    zzies zza;
    zzies zzb;
    zzies zzc;
    zzies zzd;
    zzies zze;
    final Object zzf;
    final boolean zzg;
    Object zzh;
    int zzi;

    public zzies(boolean z) {
        this.zzf = null;
        this.zzg = z;
        this.zze = this;
        this.zzd = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.zzf;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.zzh;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zzf;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.zzh;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.zzf;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.zzh;
        return hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.zzg) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.zzh;
        this.zzh = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzf);
        String valueOf2 = String.valueOf(this.zzh);
        return GD0.m2530l(valueOf, "=", new StringBuilder(valueOf.length() + 1 + valueOf2.length()), valueOf2);
    }

    public zzies(boolean z, zzies zziesVar, Object obj, zzies zziesVar2, zzies zziesVar3) {
        this.zza = zziesVar;
        this.zzf = obj;
        this.zzg = z;
        this.zzi = 1;
        this.zzd = zziesVar2;
        this.zze = zziesVar3;
        zziesVar3.zzd = this;
        zziesVar2.zze = this;
    }
}
