package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzijb implements Map.Entry, Comparable {
    final /* synthetic */ zzije zza;
    private final zzigq zzb;
    private Object zzc;

    public zzijb(zzije zzijeVar, zzigq zzigqVar, Object obj) {
        Objects.requireNonNull(zzijeVar);
        this.zza = zzijeVar;
        this.zzb = zzigqVar;
        this.zzc = obj;
    }

    private static final boolean zzb(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.zzb.compareTo(((zzijb) obj).zzb);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return zzb(this.zzb, entry.getKey()) && zzb(this.zzc, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.zzb;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.zzc;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        zzigq zzigqVar = this.zzb;
        int hashCode = zzigqVar == null ? 0 : zzigqVar.hashCode();
        Object obj = this.zzc;
        return hashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.zza.zze();
        Object obj2 = this.zzc;
        this.zzc = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzb);
        String valueOf2 = String.valueOf(this.zzc);
        return GD0.m2530l(valueOf, "=", new StringBuilder(valueOf.length() + 1 + valueOf2.length()), valueOf2);
    }

    public final zzigq zza() {
        return this.zzb;
    }
}
