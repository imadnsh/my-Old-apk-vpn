package com.google.android.gms.internal.ads;

import java.util.Objects;
import p000.AbstractC0804Lz;
import p000.AbstractC8432xM;
import p000.AbstractC9327Mm1;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhik extends zzhhq {
    private final int zza;
    private final int zzb;
    private final int zzc = 16;
    private final zzhij zzd;

    public /* synthetic */ zzhik(int i, int i2, int i3, zzhij zzhijVar, byte[] bArr) {
        this.zza = i;
        this.zzb = i2;
        this.zzd = zzhijVar;
    }

    public static zzhii zzb() {
        return new zzhii(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhik)) {
            return false;
        }
        zzhik zzhikVar = (zzhik) obj;
        return zzhikVar.zza == this.zza && zzhikVar.zzb == this.zzb && zzhikVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzhik.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), 16, this.zzd);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzd);
        int length = valueOf.length();
        int i = this.zzb;
        int length2 = String.valueOf(i).length();
        int length3 = String.valueOf(16).length();
        int i2 = this.zza;
        StringBuilder sb = new StringBuilder(AbstractC0804Lz.m4608y(MA2.m4672u(length, 30, length2, 10, length3), 15, String.valueOf(i2).length(), 10));
        AbstractC8432xM.m35733s(i, "AesEax Parameters (variant: ", valueOf, ", ", sb);
        return AbstractC9327Mm1.m4813t(sb, "-byte IV, 16-byte tag, and ", i2, "-byte key)");
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzd != zzhij.zzc;
    }

    public final int zzc() {
        return this.zza;
    }

    public final int zzd() {
        return this.zzb;
    }

    public final zzhij zze() {
        return this.zzd;
    }
}
