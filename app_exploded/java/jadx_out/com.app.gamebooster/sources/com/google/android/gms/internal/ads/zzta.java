package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzta implements zzto {
    final /* synthetic */ zzth zza;

    public /* synthetic */ zzta(zzth zzthVar, byte[] bArr) {
        Objects.requireNonNull(zzthVar);
        this.zza = zzthVar;
    }

    @Override // com.google.android.gms.internal.ads.zzto
    public final void zza(long j) {
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 41);
        sb.append("Ignoring impossibly large audio latency: ");
        sb.append(j);
        zzeh.zzc("AudioTrackAudioOutput", sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzto
    public final void zzb(final long j) {
        zzth zzthVar = this.zza;
        if (zzthVar.zzv().zzb()) {
            zzeg zzv = zzthVar.zzv();
            zzv.zze(-1, new zzeb() { // from class: com.google.android.gms.internal.ads.zzsz
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj) {
                    ((zzrb) obj).zza(j);
                }
            });
            zzv.zzf();
        }
    }
}
