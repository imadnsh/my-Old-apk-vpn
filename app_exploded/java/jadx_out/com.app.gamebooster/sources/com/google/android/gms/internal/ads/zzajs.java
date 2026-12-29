package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import java.util.Objects;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzajs implements zzao {
    public final String zza;
    public final String zzb;
    public final long zzc;
    public final long zzd;
    public final byte[] zze;
    private int zzf;

    static {
        zzt zztVar = new zzt();
        zztVar.zzo(MimeTypes.APPLICATION_ID3);
        zztVar.zzQ();
        zzt zztVar2 = new zzt();
        zztVar2.zzo(MimeTypes.APPLICATION_SCTE35);
        zztVar2.zzQ();
    }

    public zzajs(String str, String str2, long j, long j2, byte[] bArr) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = j;
        this.zzd = j2;
        this.zze = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajs.class == obj.getClass()) {
            zzajs zzajsVar = (zzajs) obj;
            if (this.zzc == zzajsVar.zzc && this.zzd == zzajsVar.zzd && Objects.equals(this.zza, zzajsVar.zza) && Objects.equals(this.zzb, zzajsVar.zzb) && Arrays.equals(this.zze, zzajsVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzf;
        if (i != 0) {
            return i;
        }
        int hashCode = this.zza.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        int hashCode2 = this.zzb.hashCode() + (hashCode * 31);
        long j = this.zzc;
        long j2 = this.zzd;
        int hashCode3 = Arrays.hashCode(this.zze) + (((((hashCode2 * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) j2)) * 31);
        this.zzf = hashCode3;
        return hashCode3;
    }

    public final String toString() {
        long j = this.zzd;
        int length = String.valueOf(j).length();
        long j2 = this.zzc;
        int length2 = String.valueOf(j2).length();
        String str = this.zza;
        int length3 = str.length() + 18 + length + 13 + length2;
        String str2 = this.zzb;
        StringBuilder sb = new StringBuilder(str2.length() + length3 + 8);
        AbstractC0804Lz.m4606w("EMSG: scheme=", str, sb, ", id=");
        sb.append(j);
        AbstractC0804Lz.m4607x(sb, ", durationMs=", j2, ", value=");
        sb.append(str2);
        return sb.toString();
    }
}
