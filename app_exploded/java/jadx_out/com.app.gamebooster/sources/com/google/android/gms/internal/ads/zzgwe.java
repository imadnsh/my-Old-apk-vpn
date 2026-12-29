package com.google.android.gms.internal.ads;

import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgwe extends zzgvx {
    private final Object zza;

    public zzgwe(Object obj) {
        this.zza = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzgwe) {
            return this.zza.equals(((zzgwe) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        String obj = this.zza.toString();
        return GD0.m2530l("Optional.of(", obj, new StringBuilder(obj.length() + 13), ")");
    }

    @Override // com.google.android.gms.internal.ads.zzgvx
    public final Object zza(Object obj) {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgvx
    public final zzgvx zzb(zzgvq zzgvqVar) {
        Object apply = zzgvqVar.apply(this.zza);
        zzgvz.zzj(apply, "the Function passed to Optional.transform() must not return null.");
        return new zzgwe(apply);
    }
}
