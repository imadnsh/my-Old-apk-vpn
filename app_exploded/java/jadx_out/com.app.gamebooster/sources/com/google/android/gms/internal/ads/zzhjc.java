package com.google.android.gms.internal.ads;

import java.util.Objects;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhjc extends zzhhq {
    private final int zza;
    private final zzhjb zzb;

    public /* synthetic */ zzhjc(int i, zzhjb zzhjbVar, byte[] bArr) {
        this.zza = i;
        this.zzb = zzhjbVar;
    }

    public static zzhja zzb() {
        return new zzhja(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhjc)) {
            return false;
        }
        zzhjc zzhjcVar = (zzhjc) obj;
        return zzhjcVar.zza == this.zza && zzhjcVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(zzhjc.class, Integer.valueOf(this.zza), this.zzb);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzb);
        int length = valueOf.length();
        int i = this.zza;
        StringBuilder sb = new StringBuilder(length + 33 + String.valueOf(i).length() + 10);
        AbstractC8432xM.m35733s(i, "AesGcmSiv Parameters (variant: ", valueOf, ", ", sb);
        sb.append("-byte key)");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzb != zzhjb.zzc;
    }

    public final int zzc() {
        return this.zza;
    }

    public final zzhjb zzd() {
        return this.zzb;
    }
}
