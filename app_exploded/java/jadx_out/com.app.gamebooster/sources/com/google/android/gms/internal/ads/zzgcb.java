package com.google.android.gms.internal.ads;

import p000.AbstractC8323vk;
import p000.GD0;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzgcb extends zzgch {
    private final String zzb;
    private final int zzc;
    private final int zzd;

    public /* synthetic */ zzgcb(String str, boolean z, int i, zzgbz zzgbzVar, int i2, byte[] bArr) {
        this.zzb = str;
        this.zzc = i;
        this.zzd = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgch) {
            zzgch zzgchVar = (zzgch) obj;
            if (this.zzb.equals(zzgchVar.zza())) {
                zzgchVar.zzb();
                int i = this.zzc;
                int zzd = zzgchVar.zzd();
                if (i == 0) {
                    throw null;
                }
                if (i == zzd) {
                    zzgchVar.zzc();
                    int i2 = this.zzd;
                    int zze = zzgchVar.zze();
                    if (i2 == 0) {
                        throw null;
                    }
                    if (zze == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.zzb.hashCode() ^ 1000003;
        int i = this.zzc;
        if (i == 0) {
            throw null;
        }
        int i2 = (((hashCode * 1000003) ^ 1237) * 1000003) ^ i;
        if (this.zzd != 0) {
            return (i2 * (-721379959)) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        int i = this.zzc;
        String str = i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "NO_CHECKS" : "SKIP_SECURITY_CHECK" : "SKIP_COMPLIANCE_CHECK" : "ALL_CHECKS";
        String str2 = this.zzd == 1 ? "READ_AND_WRITE" : "null";
        String str3 = this.zzb;
        StringBuilder sb = new StringBuilder(str2.length() + MA2.m4656e(MA2.m4657f(73, str3), 52, str) + 1);
        AbstractC8323vk.m35210u(sb, "FileComplianceOptions{fileOwner=", str3, ", hasDifferentDmaOwner=false, fileChecks=", str);
        return GD0.m2530l(", multipleProductIdGroupsResolver=null, filePurpose=", str2, sb, "}");
    }

    @Override // com.google.android.gms.internal.ads.zzgch
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgch
    public final boolean zzb() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgch
    public final zzgbz zzc() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgch
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgch
    public final int zze() {
        return this.zzd;
    }
}
