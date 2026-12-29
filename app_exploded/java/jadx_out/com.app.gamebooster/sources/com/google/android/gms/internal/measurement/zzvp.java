package com.google.android.gms.internal.measurement;

import java.util.UUID;
import p000.AbstractC12315ns0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzvp extends zzww {
    private final AbstractC12315ns0 zza;
    private final AbstractC12315ns0 zzb;
    private final UUID zzc;
    private final long zzd;

    public /* synthetic */ zzvp(AbstractC12315ns0 abstractC12315ns0, AbstractC12315ns0 abstractC12315ns02, UUID uuid, long j, byte[] bArr) {
        this.zza = abstractC12315ns0;
        this.zzb = abstractC12315ns02;
        this.zzc = uuid;
        this.zzd = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzww) {
            zzww zzwwVar = (zzww) obj;
            if (this.zza.equals(zzwwVar.zza()) && this.zzb.equals(zzwwVar.zzb()) && this.zzc.equals(zzwwVar.zzc()) && this.zzd == zzwwVar.zzd()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode()) * 1000003) ^ this.zzc.hashCode();
        long j = this.zzd;
        return (hashCode * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    @Override // com.google.android.gms.internal.measurement.zzww
    public final AbstractC12315ns0 zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzww
    public final AbstractC12315ns0 zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzww
    public final UUID zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzww
    public final long zzd() {
        return this.zzd;
    }
}
