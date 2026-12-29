package com.google.android.gms.internal.ads;

import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgtf extends zzgtn {
    private final String zza;
    private final String zzb;

    public /* synthetic */ zzgtf(String str, String str2, byte[] bArr) {
        this.zza = str;
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgtn) {
            zzgtn zzgtnVar = (zzgtn) obj;
            String str = this.zza;
            if (str != null ? str.equals(zzgtnVar.zza()) : zzgtnVar.zza() == null) {
                String str2 = this.zzb;
                if (str2 != null ? str2.equals(zzgtnVar.zzb()) : zzgtnVar.zzb() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zza;
        int hashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        return ((hashCode ^ 1000003) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 50 + String.valueOf(str2).length() + 1);
        AbstractC8323vk.m35210u(sb, "OverlayDisplayDismissRequest{sessionToken=", str, ", appId=", str2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgtn
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgtn
    public final String zzb() {
        return this.zzb;
    }
}
