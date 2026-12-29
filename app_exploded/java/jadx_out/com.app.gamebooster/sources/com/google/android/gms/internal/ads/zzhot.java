package com.google.android.gms.internal.ads;

import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzhot extends zzhgt {
    private final String zza;
    private final zzhgw zzb;

    public /* synthetic */ zzhot(String str, zzhgw zzhgwVar, byte[] bArr) {
        this.zza = str;
        this.zzb = zzhgwVar;
    }

    public final String toString() {
        return AbstractC0804Lz.m4594k("(typeUrl=", this.zza, ", outputPrefixType=", this.zzb.toString(), ")");
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzb != zzhgw.zzd;
    }
}
