package com.google.android.gms.internal.ads;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzaju implements zzao {
    public final int zza;
    public final String zzb;
    public final String zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final byte[] zzh;

    public zzaju(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.zza = i;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = i2;
        this.zze = i3;
        this.zzf = i4;
        this.zzg = i5;
        this.zzh = bArr;
    }

    public static zzaju zzb(zzey zzeyVar) {
        int zzB = zzeyVar.zzB();
        String zzh = zzas.zzh(zzeyVar.zzK(zzeyVar.zzB(), StandardCharsets.US_ASCII));
        String zzK = zzeyVar.zzK(zzeyVar.zzB(), StandardCharsets.UTF_8);
        int zzB2 = zzeyVar.zzB();
        int zzB3 = zzeyVar.zzB();
        int zzB4 = zzeyVar.zzB();
        int zzB5 = zzeyVar.zzB();
        int zzB6 = zzeyVar.zzB();
        byte[] bArr = new byte[zzB6];
        zzeyVar.zzm(bArr, 0, zzB6);
        return new zzaju(zzB, zzh, zzK, zzB2, zzB3, zzB4, zzB5, bArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaju.class == obj.getClass()) {
            zzaju zzajuVar = (zzaju) obj;
            if (this.zza == zzajuVar.zza && this.zzb.equals(zzajuVar.zzb) && this.zzc.equals(zzajuVar.zzc) && this.zzd == zzajuVar.zzd && this.zze == zzajuVar.zze && this.zzf == zzajuVar.zzf && this.zzg == zzajuVar.zzg && Arrays.equals(this.zzh, zzajuVar.zzh)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zza + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        int hashCode = this.zzb.hashCode() + (i * 31);
        int hashCode2 = this.zzc.hashCode() + (hashCode * 31);
        byte[] bArr = this.zzh;
        return Arrays.hashCode(bArr) + (((((((((hashCode2 * 31) + this.zzd) * 31) + this.zze) * 31) + this.zzf) * 31) + this.zzg) * 31);
    }

    public final String toString() {
        String str = this.zzb;
        int length = String.valueOf(str).length();
        String str2 = this.zzc;
        return AbstractC8432xM.m35722h(new StringBuilder(str2.length() + length + 32), "Picture: mimeType=", str, ", description=", str2);
    }

    @Override // com.google.android.gms.internal.ads.zzao
    public final void zza(zzam zzamVar) {
        zzamVar.zzf(this.zzh, this.zza);
    }
}
