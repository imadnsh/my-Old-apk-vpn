package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzadh {
    final /* synthetic */ zzadi zza;
    private zzv zzb;

    public /* synthetic */ zzadh(zzadi zzadiVar, byte[] bArr) {
        Objects.requireNonNull(zzadiVar);
        this.zza = zzadiVar;
    }

    public final void zza(final zzbv zzbvVar) {
        zzt zztVar = new zzt();
        zztVar.zzv(zzbvVar.zzb);
        zztVar.zzw(zzbvVar.zzc);
        zztVar.zzo(MimeTypes.VIDEO_RAW);
        this.zzb = zztVar.zzQ();
        this.zza.zzC().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzadg
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzadh.this.zza.zzB().zzd(zzbvVar);
            }
        });
    }

    public final void zzb(long j, long j2, boolean z) {
        if (z) {
            zzadi zzadiVar = this.zza;
            if (zzadiVar.zzA() != null) {
                zzadiVar.zzC().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzade
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzadh.this.zza.zzB().zzb();
                    }
                });
            }
        }
        zzv zzvVar = this.zzb;
        if (zzvVar == null) {
            zzvVar = new zzt().zzQ();
        }
        zzv zzvVar2 = zzvVar;
        zzadi zzadiVar2 = this.zza;
        zzadiVar2.zzD().zzcT(j2, j, zzvVar2, null);
        ((zzafi) zzadiVar2.zzz().remove()).zza(j);
    }
}
