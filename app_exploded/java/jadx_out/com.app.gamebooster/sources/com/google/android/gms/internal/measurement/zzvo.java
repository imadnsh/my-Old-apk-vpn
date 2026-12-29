package com.google.android.gms.internal.measurement;

import java.util.UUID;
import p000.AbstractC12315ns0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzvo extends zzwv {
    private AbstractC12315ns0 zza;
    private AbstractC12315ns0 zzb;
    private UUID zzc;
    private long zzd;
    private byte zze;

    @Override // com.google.android.gms.internal.measurement.zzwv
    public final zzwv zza(AbstractC12315ns0 abstractC12315ns0) {
        if (abstractC12315ns0 == null) {
            throw new NullPointerException("Null spansNames");
        }
        this.zza = abstractC12315ns0;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzwv
    public final zzwv zzb(AbstractC12315ns0 abstractC12315ns0) {
        if (abstractC12315ns0 == null) {
            throw new NullPointerException("Null extras");
        }
        this.zzb = abstractC12315ns0;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzwv
    public final zzwv zzc(UUID uuid) {
        if (uuid == null) {
            throw new NullPointerException("Null rootTraceId");
        }
        this.zzc = uuid;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzwv
    public final zzwv zzd(long j) {
        this.zzd = -1L;
        this.zze = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzwv
    public final zzww zze() {
        AbstractC12315ns0 abstractC12315ns0;
        AbstractC12315ns0 abstractC12315ns02;
        UUID uuid;
        if (this.zze == 1 && (abstractC12315ns0 = this.zza) != null && (abstractC12315ns02 = this.zzb) != null && (uuid = this.zzc) != null) {
            return new zzvp(abstractC12315ns0, abstractC12315ns02, uuid, this.zzd, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" spansNames");
        }
        if (this.zzb == null) {
            sb.append(" extras");
        }
        if (this.zzc == null) {
            sb.append(" rootTraceId");
        }
        if (this.zze == 0) {
            sb.append(" rootDurationMs");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
