package com.google.android.gms.internal.ads;

import com.unity3d.services.UnityAdsConstants;
import java.util.Objects;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzalk implements zzao {
    public final float zza;
    public final zzalj zzb;
    public final zzalj zzc;

    private zzalk(float f, zzalj zzaljVar, zzalj zzaljVar2) {
        this.zza = f;
        this.zzb = zzaljVar;
        this.zzc = zzaljVar2;
    }

    public static zzalk zzb(float f, int i, int i2) {
        zzalj zza = zzalj.zza(i);
        zzalj zza2 = zzalj.zza(i2);
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && zza == null && zza2 == null) {
            return null;
        }
        return new zzalk(f, zza, zza2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzalk)) {
            return false;
        }
        zzalk zzalkVar = (zzalk) obj;
        return Float.compare(this.zza, zzalkVar.zza) == 0 && Objects.equals(this.zzb, zzalkVar.zzb) && Objects.equals(this.zzc, zzalkVar.zzc);
    }

    public final int hashCode() {
        int hashCode = Float.hashCode(this.zza) * 31;
        zzalj zzaljVar = this.zzb;
        int hashCode2 = (hashCode + (zzaljVar != null ? zzaljVar.hashCode() : 0)) * 31;
        zzalj zzaljVar2 = this.zzc;
        return hashCode2 + (zzaljVar2 != null ? zzaljVar2.hashCode() : 0);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzb);
        String valueOf2 = String.valueOf(this.zzc);
        float f = this.zza;
        int length = String.valueOf(f).length();
        StringBuilder sb = new StringBuilder(length + 37 + valueOf.length() + 10 + valueOf2.length());
        sb.append("ReplayGain Xing/Info: peak=");
        sb.append(f);
        sb.append(", field 1=");
        sb.append(valueOf);
        return AbstractC0804Lz.m4595l(", field 2=", valueOf2, sb);
    }
}
