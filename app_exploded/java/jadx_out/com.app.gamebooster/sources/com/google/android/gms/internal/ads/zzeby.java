package com.google.android.gms.internal.ads;

import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzeby extends zzecc {
    private final long zza;
    private final int zzb;

    public /* synthetic */ zzeby(long j, int i, byte[] bArr) {
        this.zza = j;
        this.zzb = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzecc) {
            zzecc zzeccVar = (zzecc) obj;
            if (this.zza == zzeccVar.zza() && this.zzb == zzeccVar.zzb()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.zza;
        return ((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.zzb;
    }

    public final String toString() {
        long j = this.zza;
        int length = String.valueOf(j).length();
        int i = this.zzb;
        StringBuilder sb = new StringBuilder(length + 34 + String.valueOf(i).length() + 1);
        AbstractC0804Lz.m4607x(sb, "OnDeviceStorageKey{id=", j, ", eventType=");
        return AbstractC0804Lz.m4590g(i, "}", sb);
    }

    @Override // com.google.android.gms.internal.ads.zzecc
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzecc
    public final int zzb() {
        return this.zzb;
    }
}
