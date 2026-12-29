package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzug implements zzsj {
    final /* synthetic */ zzuh zza;

    public /* synthetic */ zzug(zzuh zzuhVar, byte[] bArr) {
        Objects.requireNonNull(zzuhVar);
        this.zza = zzuhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzsj
    public final void zza(Exception exc) {
        zzeh.zzf("MediaCodecAudioRenderer", "Audio sink error", exc);
        this.zza.zzaB().zzi(exc);
    }
}
