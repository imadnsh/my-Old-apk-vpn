package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.media3.common.C1848C;
import java.util.List;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzag {
    public final Uri zza;
    public final String zzb;
    public final zzad zzc;
    public final zzy zzd;
    public final List zze;
    public final String zzf;
    public final zzgzb zzg;
    public final Object zzh;
    public final long zzi;

    static {
        String str = zzfq.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
    }

    public /* synthetic */ zzag(Uri uri, String str, zzad zzadVar, zzy zzyVar, List list, String str2, zzgzb zzgzbVar, Object obj, long j, byte[] bArr) {
        this.zza = uri;
        int i = zzas.zza;
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
        this.zze = list;
        this.zzf = null;
        this.zzg = zzgzbVar;
        int i2 = zzgzb.zzd;
        zzgyy zzgyyVar = new zzgyy();
        if (zzgzbVar.size() > 0) {
            throw null;
        }
        zzgyyVar.zzi();
        this.zzh = null;
        this.zzi = C1848C.TIME_UNSET;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzag)) {
            return false;
        }
        zzag zzagVar = (zzag) obj;
        return this.zza.equals(zzagVar.zza) && this.zze.equals(zzagVar.zze) && this.zzg.equals(zzagVar.zzg);
    }

    public final int hashCode() {
        return (int) (((this.zzg.hashCode() + AbstractC13186t92.m34586d(this.zza.hashCode() * 923521, 961, this.zze)) * 31 * 31) + C1848C.TIME_UNSET);
    }
}
